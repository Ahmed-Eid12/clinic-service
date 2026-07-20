package com.ahmedeid.clinic.constant.routes.lookup;

public final class LookupRoute {

    private LookupRoute() {}

    public static final String BASE = "/api/lookups";
    public static final String TAG = "lookups";

    public static final String LOOKUP_USER = "/users";
    public static final String LOOKUP_PATIENT = "/patients";
    public static final String LOOKUP_UNPAID_APPOINTMENTS = "/unpaid-appointments-by-patient-id/{patientId}";
    public static final String LOOKUP_UNPAID_INVOICES = "/unpaid-by-patient-id/{patientId}";
}