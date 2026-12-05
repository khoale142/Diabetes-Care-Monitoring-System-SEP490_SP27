package com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading;

import com.mysugr.bluecandy.api.gatt.dataconverters.DateTime;
import com.mysugr.bluecandy.service.cgm.opscontrolpoint.Request;
import com.mysugr.time.core.CurrentTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"convertToZonedDatetime", "Ljava/time/ZonedDateTime;", "baseTime", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DateTime;", "offsetToBaseTimeInMinutes", "", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class GlucoseReadingExtractorKt {
    public static final ZonedDateTime convertToZonedDatetime(DateTime baseTime, long j) {
        q.f(baseTime, "baseTime");
        ZonedDateTime zonedDateTimeAtZoneSimilarLocal = OffsetDateTime.of(baseTime.m378getYearMh2AYeg() & Request.GetCalibrationValue.LAST_CALIBRATION_RECORD, baseTime.m376getMonthw2LRezQ() & Request.SetCommunicationInterval.COMMUNICATION_INTERVAL_FASTEST, baseTime.m373getDayw2LRezQ() & Request.SetCommunicationInterval.COMMUNICATION_INTERVAL_FASTEST, baseTime.m374getHoursw2LRezQ() & Request.SetCommunicationInterval.COMMUNICATION_INTERVAL_FASTEST, baseTime.m375getMinutesw2LRezQ() & Request.SetCommunicationInterval.COMMUNICATION_INTERVAL_FASTEST, baseTime.m377getSecondsw2LRezQ() & Request.SetCommunicationInterval.COMMUNICATION_INTERVAL_FASTEST, 0, ZoneOffset.ofHours(0)).plusMinutes(j).atZoneSimilarLocal(CurrentTime.getClock().getZone());
        q.e(zonedDateTimeAtZoneSimilarLocal, "atZoneSimilarLocal(...)");
        return zonedDateTimeAtZoneSimilarLocal;
    }
}
