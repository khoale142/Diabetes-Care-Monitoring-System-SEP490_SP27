package com.mysugr.bluecandy.service.glucose.glucosemeassurement;

import ea.d;
import kotlin.Metadata;
import tt.a;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/SensorStatus;", "", "<init>", "(Ljava/lang/String;I)V", "BATTERY_LOW", "SENSOR_MALFUNCTION", "SAMPLE_SIZE_INSUFFICIENT", "STRIP_INSERTION_ERROR", "STRIP_TYPE_INCORRECT", "SENSOR_RESULT_TOO_HIGH", "SENSOR_RESULT_TOO_LOW", "SENSOR_TEMPERATURE_TOO_HIGH", "SENSOR_TEMPERATURE_TOO_LOW", "SENSOR_READ_INTERRUPTED", "GENERAL_DEVICE_FAULT", "TIME_FAULT", "RESERVED", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SensorStatus {
    BATTERY_LOW,
    SENSOR_MALFUNCTION,
    SAMPLE_SIZE_INSUFFICIENT,
    STRIP_INSERTION_ERROR,
    STRIP_TYPE_INCORRECT,
    SENSOR_RESULT_TOO_HIGH,
    SENSOR_RESULT_TOO_LOW,
    SENSOR_TEMPERATURE_TOO_HIGH,
    SENSOR_TEMPERATURE_TOO_LOW,
    SENSOR_READ_INTERRUPTED,
    GENERAL_DEVICE_FAULT,
    TIME_FAULT,
    RESERVED;

    private static final /* synthetic */ a $ENTRIES = d.f0(values());

    public static a getEntries() {
        return $ENTRIES;
    }
}
