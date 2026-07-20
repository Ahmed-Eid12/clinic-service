package com.ahmedeid.clinic.constant.routes.appointment;

public class AppointmentRoute {

    private AppointmentRoute() {}

    public static final String BASE = "/api/appointments";
    public static final String TAG = "appointments";

    public static final String APPOINTMENT_UPDATE = "/{id}";
    public static final String APPOINTMENT_CANCEL = "/{id}/cancel";
    public static final String APPOINTMENT_COMPLETE = "/{id}/complete";
    public static final String APPOINTMENT_CALENDAR = "/calendar";
    public static final String APPOINTMENT_SEARCH = "/search";
    public static final String APPOINTMENT_TODAY = "/today";
}
