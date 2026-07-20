package com.ahmedeid.clinic.constant.routes.payment;

public class PaymentRoute {

    private PaymentRoute() {}

    public static final String BASE = "/api/payments";
    public static final String TAG = "payments";

    public static final String GET_INVOICES = "/invoice/{invoiceId}";
    public static final String PAY_REPORT = "/pay-report";
}
