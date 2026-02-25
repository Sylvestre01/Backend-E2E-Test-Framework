package com.e2e;

import com.client.ApiClient;
import com.github.javafaker.Faker;
import com.model.*;
import com.utils.ConfigReader;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Locale;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class UserFlowTest {

    private ApiClient apiClient;
    private Faker faker;

    @BeforeEach
    void setUp() {
        apiClient = new ApiClient();
        faker = new Faker(Locale.UK);
    }

    @Test
    @DisplayName("Should successfully register, submit personal data, add funds, and verify updated balance")
    void shouldSuccessfullyCompleteFullUserJourneyAndVerifyBalance() {
        // Generate dynamic test data using Faker
        String email = faker.internet().emailAddress(); // unique email
        String password = ConfigReader.getProperty("test.user.password");

        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        int personalId = faker.number().numberBetween(100000, 999999);

        String accountHolderFullName = firstName + " " + lastName;
        String accountHolderPersonalId = String.valueOf(personalId); // or reuse personalId
        String investorId = faker.idNumber().valid();
        String bookingDate = LocalDate.now().toString();

        // 1. Register a new user
        RegistrationRequestDTO signUpRequest = new RegistrationRequestDTO(
                email,
                password
        );
        Response signUpResponse = apiClient.signUp(signUpRequest);
        assertThat(signUpResponse.getStatusCode()).isEqualTo(200);
        System.out.println("User registered successfully");

        // 2. Submit personal data
        UpdatePersonalDataRequestDTO personalData = new UpdatePersonalDataRequestDTO(
                firstName,
                lastName,
                personalId
        );
        Response personalDataResponse = apiClient.submitPersonalData(personalData);
        assertThat(personalDataResponse.getStatusCode()).isEqualTo(201);
        System.out.println("User details submitted successfully");

        // 3. Add funds
        AmountDTO amount = new AmountDTO(
                ConfigReader.getProperty("test.transaction.currency"),
                new BigDecimal(ConfigReader.getProperty("test.transaction.amount"))
        );
        TransactionRequestDTO addFundsRequest = new TransactionRequestDTO(
                accountHolderFullName,
                accountHolderPersonalId,
                ConfigReader.getProperty("test.transaction.transactionType"),
                investorId,
                amount,
                bookingDate,
                ConfigReader.getProperty("test.transaction.accountNumber")
        );
        Response addFundsResponse = apiClient.addFunds(addFundsRequest);
        assertThat(addFundsResponse.getStatusCode()).isEqualTo(200);
        System.out.println("Funds added successfully");

        // 4. Verify balance
        Response balanceResponse = apiClient.getBalance();
        assertThat(balanceResponse.getStatusCode()).isEqualTo(200);
        BalanceResponse balance = balanceResponse.as(BalanceResponse.class);
        assertThat(balance.getBalance())
                .as("Balance should equal added amount")
                .isEqualByComparingTo(new BigDecimal(ConfigReader.getProperty("test.transaction.amount")));
        System.out.println("Balance updated successfully");

        // 5. (Optional) Verify payments history
        Response paymentsResponse = apiClient.getPayments();
        assertThat(paymentsResponse.getStatusCode()).as("Payments history should return 200 OK")
                .isEqualTo(200);
        PaymentDTO[] payments = paymentsResponse.as(PaymentDTO[].class);
        assertThat(payments)
                .as("Payments list should not be empty")
                .isNotEmpty();
        PaymentDTO latestPayment = payments[payments.length - 1];
        assertThat(latestPayment.getAmount())
                .as("Latest payment amount should match added funds")
                .isEqualByComparingTo(new BigDecimal(ConfigReader.getProperty("test.transaction.amount")));
        System.out.println("Payment history validated successfully");
    }
}
