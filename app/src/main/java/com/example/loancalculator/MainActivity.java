package com.example.loancalculator;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import android.widget.TextView;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // UI Components
    private TextInputLayout tilLoanAmount, tilInterestRate, tilLoanTenure, tilCibilScore;
    private TextInputEditText etLoanAmount, etInterestRate, etLoanTenure, etCibilScore;
    private AutoCompleteTextView actLoanType, actProfile;
    private MaterialButton btnCalculate;
    private MaterialCardView cardResults;
    private TextView tvEmiResult, tvTotalAmountResult, tvTotalInterestResult;

    // Number formatter for currency display
    private NumberFormat currencyFormatter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupDropdowns();
        setupClickListeners();
        
        // Initialize currency formatter
        currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
    }

    private void initializeViews() {
        // Text Input Layouts
        tilLoanAmount = findViewById(R.id.tilLoanAmount);
        tilInterestRate = findViewById(R.id.tilInterestRate);
        tilLoanTenure = findViewById(R.id.tilLoanTenure);
        tilCibilScore = findViewById(R.id.tilCibilScore);

        // Text Input Edit Texts
        etLoanAmount = findViewById(R.id.etLoanAmount);
        etInterestRate = findViewById(R.id.etInterestRate);
        etLoanTenure = findViewById(R.id.etLoanTenure);
        etCibilScore = findViewById(R.id.etCibilScore);

        // Dropdowns
        actLoanType = findViewById(R.id.actLoanType);
        actProfile = findViewById(R.id.actProfile);

        // Button and Card
        btnCalculate = findViewById(R.id.btnCalculate);
        cardResults = findViewById(R.id.cardResults);

        // Result TextViews
        tvEmiResult = findViewById(R.id.tvEmiResult);
        tvTotalAmountResult = findViewById(R.id.tvTotalAmountResult);
        tvTotalInterestResult = findViewById(R.id.tvTotalInterestResult);
    }

    private void setupDropdowns() {
        // Setup Loan Type dropdown
        String[] loanTypes = getResources().getStringArray(R.array.loan_types);
        ArrayAdapter<String> loanTypeAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_dropdown_item_1line, loanTypes);
        loanTypeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        actLoanType.setAdapter(loanTypeAdapter);
        actLoanType.setDropDownBackgroundResource(android.R.color.white);

        // Setup Profile Type dropdown
        String[] profileTypes = getResources().getStringArray(R.array.profile_types);
        ArrayAdapter<String> profileAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_dropdown_item_1line, profileTypes);
        profileAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        actProfile.setAdapter(profileAdapter);
        actProfile.setDropDownBackgroundResource(android.R.color.white);

        // Set default selections
        actLoanType.setText(loanTypes[0], false); // Home Loan
        actProfile.setText(profileTypes[0], false); // Salaried

        // Auto-populate interest rate based on selections
        setupAutoInterestRate();
    }

    private void setupAutoInterestRate() {
        // Listen for changes in loan type, profile, and CIBIL score to auto-populate interest rate
        View.OnClickListener updateRateListener = v -> updateInterestRate();
        
        actLoanType.setOnItemClickListener((parent, view, position, id) -> updateInterestRate());
        actProfile.setOnItemClickListener((parent, view, position, id) -> updateInterestRate());
    }

    private void updateInterestRate() {
        String loanType = actLoanType.getText().toString();
        String profile = actProfile.getText().toString();
        String cibilScore = etCibilScore.getText().toString();
        String loanAmountText = etLoanAmount.getText().toString();

        if (!TextUtils.isEmpty(loanAmountText)) {
            try {
                double loanAmount = Double.parseDouble(loanAmountText);
                String ticketSize = getTicketSizeCategory(loanAmount);
                
                double suggestedRate = LoanCalculator.getInterestRate(loanType, profile, cibilScore, ticketSize);
                etInterestRate.setText(String.valueOf(suggestedRate));
            } catch (NumberFormatException e) {
                // Invalid loan amount, skip auto-rate update
            }
        }
    }

    private String getTicketSizeCategory(double amount) {
        if (amount >= 1500000 && amount <= 2000000) {
            return "15-20 Lacs";
        } else if (amount > 2000000) {
            return ">20 Lacs";
        } else {
            return "<15 Lacs";
        }
    }

    private void setupClickListeners() {
        btnCalculate.setOnClickListener(v -> calculateLoan());
    }

    private void calculateLoan() {
        // Clear previous errors
        clearErrors();

        // Get input values
        String loanAmountText = etLoanAmount.getText().toString().trim();
        String interestRateText = etInterestRate.getText().toString().trim();
        String loanTenureText = etLoanTenure.getText().toString().trim();

        // Validate inputs
        if (!validateInputs(loanAmountText, interestRateText, loanTenureText)) {
            return;
        }

        try {
            // Parse input values
            double loanAmount = Double.parseDouble(loanAmountText);
            double interestRate = Double.parseDouble(interestRateText);
            int loanTenure = Integer.parseInt(loanTenureText);

            // Validate using LoanCalculator
            LoanCalculator.ValidationResult validation = 
                LoanCalculator.validateInputs(loanAmount, interestRate, loanTenure);
            
            if (!validation.isValid) {
                showToast(validation.errorMessage);
                return;
            }

            // Calculate EMI, total amount, and total interest
            double emi = LoanCalculator.calculateEMI(loanAmount, interestRate, loanTenure);
            double totalAmount = LoanCalculator.calculateTotalAmount(emi, loanTenure);
            double totalInterest = LoanCalculator.calculateTotalInterest(totalAmount, loanAmount);

            // Display results
            displayResults(emi, totalAmount, totalInterest);

        } catch (NumberFormatException e) {
            showToast("Please enter valid numeric values");
        } catch (Exception e) {
            showToast("Error in calculation. Please check your inputs.");
        }
    }

    private boolean validateInputs(String loanAmount, String interestRate, String tenure) {
        boolean isValid = true;

        if (TextUtils.isEmpty(loanAmount)) {
            tilLoanAmount.setError("Loan amount is required");
            isValid = false;
        }

        if (TextUtils.isEmpty(interestRate)) {
            tilInterestRate.setError("Interest rate is required");
            isValid = false;
        }

        if (TextUtils.isEmpty(tenure)) {
            tilLoanTenure.setError("Loan tenure is required");
            isValid = false;
        }

        return isValid;
    }

    private void clearErrors() {
        tilLoanAmount.setError(null);
        tilInterestRate.setError(null);
        tilLoanTenure.setError(null);
        tilCibilScore.setError(null);
    }

    private void displayResults(double emi, double totalAmount, double totalInterest) {
        // Format currency values
        tvEmiResult.setText(formatCurrency(emi));
        tvTotalAmountResult.setText(formatCurrency(totalAmount));
        tvTotalInterestResult.setText(formatCurrency(totalInterest));

        // Show results card with animation
        cardResults.setVisibility(View.VISIBLE);
        cardResults.setAlpha(0f);
        cardResults.animate()
                .alpha(1f)
                .setDuration(300)
                .start();
    }

    private String formatCurrency(double amount) {
        return currencyFormatter.format(amount);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}