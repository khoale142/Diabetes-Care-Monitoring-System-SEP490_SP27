package com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading;

import com.mysugr.binarydata.DataReader;
import com.mysugr.bluecandy.api.gatt.dataconverters.DataConverter;
import com.mysugr.bluecandy.api.gatt.dataconverters.DateTime;
import com.mysugr.bluecandy.service.cgm.opscontrolpoint.Request;
import com.mysugr.bluecandy.service.glucose.GlucoseService;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseConcentration;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurement;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.SensorStatus;
import com.mysugr.logbook.common.glucometer.api.dataconnection.GlucoseReading;
import java.time.ZonedDateTime;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.q;
import mt.x;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J8\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u000eJ0\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u00142\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u000eR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingExtractor;", "", "glucoseMeasurementDataConverter", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DataConverter;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "<init>", "(Lcom/mysugr/bluecandy/api/gatt/dataconverters/DataConverter;)V", "extractReading", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReading;", "characteristicUuid", "Ljava/util/UUID;", "dataReader", "Lcom/mysugr/binarydata/DataReader;", "sourceType", "", "Lcom/mysugr/bluecandy/api/TypeId;", "sourceMacAddress", "Lcom/mysugr/bluecandy/api/BluetoothAddress;", "serialNumber", "glucoseMeasurement", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;", "Companion", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlucoseReadingExtractor {
    private static final int FACTOR_KGPERLITER_TO_MGPERDECILITER = 100000;
    private static final int FACTOR_MOLPERLITER_TO_MMOLPERLITER = 1000;
    private final DataConverter<GlucoseMeasurementValue> glucoseMeasurementDataConverter;

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlucoseConcentration.Unit.values().length];
            try {
                iArr[GlucoseConcentration.Unit.MOL_PER_L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GlucoseConcentration.Unit.KG_PER_L.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GlucoseReadingExtractor(DataConverter<GlucoseMeasurementValue> glucoseMeasurementDataConverter) {
        q.f(glucoseMeasurementDataConverter, "glucoseMeasurementDataConverter");
        this.glucoseMeasurementDataConverter = glucoseMeasurementDataConverter;
    }

    public final GlucoseReading extractReading(UUID characteristicUuid, DataReader dataReader, String sourceType, String sourceMacAddress, String serialNumber) {
        q.f(characteristicUuid, "characteristicUuid");
        q.f(dataReader, "dataReader");
        q.f(sourceType, "sourceType");
        q.f(sourceMacAddress, "sourceMacAddress");
        q.f(serialNumber, "serialNumber");
        if (characteristicUuid.equals(GlucoseService.INSTANCE.getGlucoseMeasurement().getUuid())) {
            return extractReading(new GlucoseMeasurement(this.glucoseMeasurementDataConverter.toValue(dataReader), null, 2, null), sourceType, sourceMacAddress, serialNumber);
        }
        return null;
    }

    public final GlucoseReading extractReading(GlucoseMeasurement glucoseMeasurement, String sourceType, String sourceMacAddress, String serialNumber) {
        int i5;
        q.f(glucoseMeasurement, "glucoseMeasurement");
        q.f(sourceType, "sourceType");
        q.f(sourceMacAddress, "sourceMacAddress");
        q.f(serialNumber, "serialNumber");
        GlucoseMeasurementValue glucoseMeasurementValue = glucoseMeasurement.getGlucoseMeasurementValue();
        GlucoseMeasurementContext glucoseMeasurementContext = glucoseMeasurement.getGlucoseMeasurementContext();
        int iM944getSequenceNumberMh2AYeg = glucoseMeasurementValue.m944getSequenceNumberMh2AYeg() & Request.GetCalibrationValue.LAST_CALIBRATION_RECORD;
        DateTime baseTime = glucoseMeasurementValue.getBaseTime();
        Short timeOffset = glucoseMeasurementValue.getTimeOffset();
        ZonedDateTime zonedDateTimeConvertToZonedDatetime = GlucoseReadingExtractorKt.convertToZonedDatetime(baseTime, timeOffset != null ? timeOffset.shortValue() : 0L);
        GlucoseConcentration glucoseConcentration = glucoseMeasurementValue.getGlucoseConcentration();
        if (glucoseConcentration == null) {
            return null;
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[glucoseConcentration.getUnit().ordinal()];
        if (i10 == 1) {
            i5 = 1000;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i5 = 100000;
        }
        float value = glucoseConcentration.getValue() * i5;
        boolean z5 = glucoseConcentration.getUnit() == GlucoseConcentration.Unit.MOL_PER_L;
        GlucoseConcentration.Type type = glucoseConcentration.getType();
        GlucoseConcentration.SampleLocation sampleLocation = glucoseConcentration.getSampleLocation();
        Set<SensorStatus> sensorStatusAnnunciation = glucoseMeasurementValue.getSensorStatusAnnunciation();
        if (sensorStatusAnnunciation == null) {
            sensorStatusAnnunciation = x.f23412a;
        }
        return new GlucoseReading(sourceType, sourceMacAddress, serialNumber, z5, iM944getSequenceNumberMh2AYeg, zonedDateTimeConvertToZonedDatetime, value, type, sampleLocation, sensorStatusAnnunciation, glucoseMeasurementContext != null ? glucoseMeasurementContext.getMeal() : null);
    }
}
