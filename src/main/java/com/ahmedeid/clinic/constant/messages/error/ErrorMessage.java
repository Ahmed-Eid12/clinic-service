package com.ahmedeid.clinic.constant.messages.error;

public final class ErrorMessage {

    private ErrorMessage() {}

    public static final String PATIENT_NOT_FOUND = "Patient not found ";

    public static final String APPOINTMENT_DOCTOR_BOOKED = "Doctor already has appointment";

    public static final String INVOICE_NOT_FOUND = "Invoice not found";

    public static final String FILE_LOADER_INVALID = "Sorry can not load target file";
    public static final String BASE64_INVALID = "Sorry can not generate base64 file";

    public static final String INVOICE_PAID = "Invoice is already fully paid.";

    public static final String INVALID_USERNAME_PASSWORD = "Invalid username or password";
    public static final String USER_NOT_FOUND = "User not found";
}