package com.mysugr.bluecandy.service.glucose.glucosemeassurement;

import com.mysugr.binarydata.DataReader;
import com.mysugr.binarydata.DataReaderKt;
import com.mysugr.binarydata.DataReaderLittleEndian;
import com.mysugr.binarydata.DataWriter;
import com.mysugr.binarydata.DataWriterEndian;
import com.mysugr.binarydata.DataWriterLittleEndian;
import com.mysugr.binarydata.UInt4Kt;
import com.mysugr.binarydata.UInt8Kt;
import com.mysugr.bluecandy.api.gatt.dataconverters.DataConverter;
import com.mysugr.bluecandy.api.gatt.dataconverters.DataConverterException;
import com.mysugr.bluecandy.api.gatt.dataconverters.DateTime;
import com.mysugr.bluecandy.service.cgm.opscontrolpoint.Request;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.q;
import lt.s;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J%\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010(J%\u0010.\u001a\u00020-2\u0006\u0010+\u001a\u00020*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020-2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00022\u0006\u0010\f\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00105¨\u00066"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementDataConverter;", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DataConverter;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DateTime;", "dateTimeDataConverter", "<init>", "(Lcom/mysugr/bluecandy/api/gatt/dataconverters/DataConverter;)V", "", "glucoseConcentrationPresent", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Unit;", "glucoseConcentrationUnit", "Lcom/mysugr/binarydata/DataReaderLittleEndian;", "dataReader", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration;", "glucoseConcentrationToValue", "(ZLcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Unit;Lcom/mysugr/binarydata/DataReaderLittleEndian;)Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration;", "flag", "getGlucoseConcentrationUnitFromFlag", "(Z)Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Unit;", "value", "getGlucoseConcentrationUnitFlag", "(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;)Z", "", "data", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Type;", "glucoseConcentrationTypeToValue", "(I)Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Type;", "glucoseConcentrationTypeToData", "(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Type;)I", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$SampleLocation;", "sampleLocationToValue", "(I)Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$SampleLocation;", "sampleLocationToData", "(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$SampleLocation;)I", "Llt/s;", "byteLow", "byteHigh", "", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/SensorStatus;", "sensorStatusAnnunciationToValue-YVftJsw", "(BB)Ljava/util/Set;", "sensorStatusAnnunciationToValue", "Lcom/mysugr/binarydata/DataWriter;", "dataWriter", "sensorStatus", "", "writeSensorStatusAnnunciation", "(Lcom/mysugr/binarydata/DataWriter;Ljava/util/Set;)V", "toGattData", "(Lcom/mysugr/binarydata/DataWriter;Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;)V", "Lcom/mysugr/binarydata/DataReader;", "toValue", "(Lcom/mysugr/binarydata/DataReader;)Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DataConverter;", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlucoseMeasurementDataConverter implements DataConverter<GlucoseMeasurementValue> {
    private final DataConverter<DateTime> dateTimeDataConverter;

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[GlucoseConcentration.Unit.values().length];
            try {
                iArr[GlucoseConcentration.Unit.KG_PER_L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GlucoseConcentration.Unit.MOL_PER_L.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[GlucoseConcentration.Type.values().length];
            try {
                iArr2[GlucoseConcentration.Type.CAPILLARY_WHOLE_BLOOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[GlucoseConcentration.Type.CAPILLARY_PLASMA.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GlucoseConcentration.Type.VENOUS_WHOLE_BLOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GlucoseConcentration.Type.VENOUS_PLASMA.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[GlucoseConcentration.Type.ARTERIAL_WHOLE_BLOOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[GlucoseConcentration.Type.ARTERIAL_PLASMA.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[GlucoseConcentration.Type.UNDETERMINED_WHOLE_BLOOD.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[GlucoseConcentration.Type.UNDETERMINED_PLASMA.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[GlucoseConcentration.Type.INTERSTITIAL_FLUID.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[GlucoseConcentration.Type.CONTROL_SOLUTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[GlucoseConcentration.SampleLocation.values().length];
            try {
                iArr3[GlucoseConcentration.SampleLocation.FINGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[GlucoseConcentration.SampleLocation.ALTERNATE_SITE_TEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[GlucoseConcentration.SampleLocation.EARLOBE.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[GlucoseConcentration.SampleLocation.CONTROL_SOLUTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[GlucoseConcentration.SampleLocation.VALUE_NOT_AVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[SensorStatus.values().length];
            try {
                iArr4[SensorStatus.BATTERY_LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[SensorStatus.SENSOR_MALFUNCTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[SensorStatus.SAMPLE_SIZE_INSUFFICIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[SensorStatus.STRIP_INSERTION_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[SensorStatus.STRIP_TYPE_INCORRECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[SensorStatus.SENSOR_RESULT_TOO_HIGH.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr4[SensorStatus.SENSOR_RESULT_TOO_LOW.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr4[SensorStatus.SENSOR_TEMPERATURE_TOO_HIGH.ordinal()] = 8;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr4[SensorStatus.SENSOR_TEMPERATURE_TOO_LOW.ordinal()] = 9;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr4[SensorStatus.SENSOR_READ_INTERRUPTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr4[SensorStatus.GENERAL_DEVICE_FAULT.ordinal()] = 11;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr4[SensorStatus.TIME_FAULT.ordinal()] = 12;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public GlucoseMeasurementDataConverter(DataConverter<DateTime> dateTimeDataConverter) {
        q.f(dateTimeDataConverter, "dateTimeDataConverter");
        this.dateTimeDataConverter = dateTimeDataConverter;
    }

    private final boolean getGlucoseConcentrationUnitFlag(GlucoseMeasurementValue value) {
        if (value.getGlucoseConcentration() != null) {
            int i5 = WhenMappings.$EnumSwitchMapping$0[value.getGlucoseConcentration().getUnit().ordinal()];
            if (i5 != 1) {
                if (i5 == 2) {
                    return true;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return false;
    }

    private final GlucoseConcentration.Unit getGlucoseConcentrationUnitFromFlag(boolean flag) {
        return flag ? GlucoseConcentration.Unit.MOL_PER_L : GlucoseConcentration.Unit.KG_PER_L;
    }

    private final GlucoseConcentration glucoseConcentrationToValue(boolean glucoseConcentrationPresent, GlucoseConcentration.Unit glucoseConcentrationUnit, DataReaderLittleEndian dataReader) {
        if (!glucoseConcentrationPresent) {
            return null;
        }
        float sFloatIEEE11073 = dataReader.readSFloatIEEE11073();
        byte bMo151readUInt8w2LRezQ = dataReader.mo151readUInt8w2LRezQ();
        return new GlucoseConcentration(sFloatIEEE11073, glucoseConcentrationUnit, glucoseConcentrationTypeToValue(UInt4Kt.m285getUInt4Low7apg3OU(bMo151readUInt8w2LRezQ) & Request.SetCommunicationInterval.COMMUNICATION_INTERVAL_FASTEST), sampleLocationToValue(UInt4Kt.m284getUInt4High7apg3OU(bMo151readUInt8w2LRezQ) & Request.SetCommunicationInterval.COMMUNICATION_INTERVAL_FASTEST));
    }

    private final int glucoseConcentrationTypeToData(GlucoseConcentration.Type value) throws DataConverterException {
        switch (WhenMappings.$EnumSwitchMapping$1[value.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            default:
                throw new DataConverterException("Cannot convert GlucoseConcentration.Type to data: " + value + "\nIf you are trying to use a RESERVED value, please define a new meaningful enum value for it first");
        }
    }

    private final GlucoseConcentration.Type glucoseConcentrationTypeToValue(int data) {
        switch (data) {
            case 1:
                return GlucoseConcentration.Type.CAPILLARY_WHOLE_BLOOD;
            case 2:
                return GlucoseConcentration.Type.CAPILLARY_PLASMA;
            case 3:
                return GlucoseConcentration.Type.VENOUS_WHOLE_BLOOD;
            case 4:
                return GlucoseConcentration.Type.VENOUS_PLASMA;
            case 5:
                return GlucoseConcentration.Type.ARTERIAL_WHOLE_BLOOD;
            case 6:
                return GlucoseConcentration.Type.ARTERIAL_PLASMA;
            case 7:
                return GlucoseConcentration.Type.UNDETERMINED_WHOLE_BLOOD;
            case 8:
                return GlucoseConcentration.Type.UNDETERMINED_PLASMA;
            case 9:
                return GlucoseConcentration.Type.INTERSTITIAL_FLUID;
            case 10:
                return GlucoseConcentration.Type.CONTROL_SOLUTION;
            default:
                return GlucoseConcentration.Type.RESERVED;
        }
    }

    private final int sampleLocationToData(GlucoseConcentration.SampleLocation value) throws DataConverterException {
        int i5 = WhenMappings.$EnumSwitchMapping$2[value.ordinal()];
        int i10 = 1;
        if (i5 != 1) {
            i10 = 2;
            if (i5 != 2) {
                i10 = 3;
                if (i5 != 3) {
                    i10 = 4;
                    if (i5 != 4) {
                        if (i5 == 5) {
                            return 15;
                        }
                        throw new DataConverterException("Cannot convert GlucoseConcentration.SampleLocation to data: " + value + "\nIf you are trying to use a RESERVED value, please define a new meaningful enum value for it first");
                    }
                }
            }
        }
        return i10;
    }

    private final GlucoseConcentration.SampleLocation sampleLocationToValue(int data) {
        if (data == 1) {
            return GlucoseConcentration.SampleLocation.FINGER;
        }
        if (data == 2) {
            return GlucoseConcentration.SampleLocation.ALTERNATE_SITE_TEST;
        }
        if (data == 3) {
            return GlucoseConcentration.SampleLocation.EARLOBE;
        }
        if (data != 4) {
            return data != 15 ? GlucoseConcentration.SampleLocation.RESERVED : GlucoseConcentration.SampleLocation.VALUE_NOT_AVAILABLE;
        }
        return GlucoseConcentration.SampleLocation.CONTROL_SOLUTION;
    }

    /* JADX INFO: renamed from: sensorStatusAnnunciationToValue-YVftJsw, reason: not valid java name */
    private final Set<SensorStatus> m940sensorStatusAnnunciationToValueYVftJsw(byte byteLow, byte byteHigh) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (UInt8Kt.m327getBit07apg3OU(byteLow)) {
            linkedHashSet.add(SensorStatus.BATTERY_LOW);
        }
        if (UInt8Kt.m328getBit17apg3OU(byteLow)) {
            linkedHashSet.add(SensorStatus.SENSOR_MALFUNCTION);
        }
        if (UInt8Kt.m329getBit27apg3OU(byteLow)) {
            linkedHashSet.add(SensorStatus.SAMPLE_SIZE_INSUFFICIENT);
        }
        if (UInt8Kt.m330getBit37apg3OU(byteLow)) {
            linkedHashSet.add(SensorStatus.STRIP_INSERTION_ERROR);
        }
        if (UInt8Kt.m331getBit47apg3OU(byteLow)) {
            linkedHashSet.add(SensorStatus.STRIP_TYPE_INCORRECT);
        }
        if (UInt8Kt.m332getBit57apg3OU(byteLow)) {
            linkedHashSet.add(SensorStatus.SENSOR_RESULT_TOO_HIGH);
        }
        if (UInt8Kt.m333getBit67apg3OU(byteLow)) {
            linkedHashSet.add(SensorStatus.SENSOR_RESULT_TOO_LOW);
        }
        if (UInt8Kt.m334getBit77apg3OU(byteLow)) {
            linkedHashSet.add(SensorStatus.SENSOR_TEMPERATURE_TOO_HIGH);
        }
        if (UInt8Kt.m327getBit07apg3OU(byteHigh)) {
            linkedHashSet.add(SensorStatus.SENSOR_TEMPERATURE_TOO_LOW);
        }
        if (UInt8Kt.m328getBit17apg3OU(byteHigh)) {
            linkedHashSet.add(SensorStatus.SENSOR_READ_INTERRUPTED);
        }
        if (UInt8Kt.m329getBit27apg3OU(byteHigh)) {
            linkedHashSet.add(SensorStatus.GENERAL_DEVICE_FAULT);
        }
        if (UInt8Kt.m330getBit37apg3OU(byteHigh)) {
            linkedHashSet.add(SensorStatus.TIME_FAULT);
        }
        if (UInt8Kt.m331getBit47apg3OU(byteHigh)) {
            linkedHashSet.add(SensorStatus.RESERVED);
        }
        if (UInt8Kt.m332getBit57apg3OU(byteHigh)) {
            linkedHashSet.add(SensorStatus.RESERVED);
        }
        if (UInt8Kt.m333getBit67apg3OU(byteHigh)) {
            linkedHashSet.add(SensorStatus.RESERVED);
        }
        if (UInt8Kt.m334getBit77apg3OU(byteHigh)) {
            linkedHashSet.add(SensorStatus.RESERVED);
        }
        return linkedHashSet;
    }

    private final void writeSensorStatusAnnunciation(DataWriter dataWriter, Set<? extends SensorStatus> sensorStatus) throws DataConverterException {
        byte bM338setBit0ky7B_Q = (byte) 0;
        byte bM338setBit0ky7B_Q2 = bM338setBit0ky7B_Q;
        for (SensorStatus sensorStatus2 : sensorStatus) {
            switch (WhenMappings.$EnumSwitchMapping$3[sensorStatus2.ordinal()]) {
                case 1:
                    bM338setBit0ky7B_Q = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q, 0);
                    break;
                case 2:
                    bM338setBit0ky7B_Q = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q, 1);
                    break;
                case 3:
                    bM338setBit0ky7B_Q = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q, 2);
                    break;
                case 4:
                    bM338setBit0ky7B_Q = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q, 3);
                    break;
                case 5:
                    bM338setBit0ky7B_Q = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q, 4);
                    break;
                case 6:
                    bM338setBit0ky7B_Q = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q, 5);
                    break;
                case 7:
                    bM338setBit0ky7B_Q = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q, 6);
                    break;
                case 8:
                    bM338setBit0ky7B_Q = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q, 7);
                    break;
                case 9:
                    bM338setBit0ky7B_Q2 = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q2, 0);
                    break;
                case 10:
                    bM338setBit0ky7B_Q2 = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q2, 1);
                    break;
                case 11:
                    bM338setBit0ky7B_Q2 = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q2, 2);
                    break;
                case 12:
                    bM338setBit0ky7B_Q2 = UInt8Kt.m338setBit0ky7B_Q(bM338setBit0ky7B_Q2, 3);
                    break;
                default:
                    throw new DataConverterException("Cannot convert SensorStatus to data: " + sensorStatus2 + "\nIf you are trying to use a RESERVED value, please define a new meaningful enum value for it first");
            }
        }
        dataWriter.mo154writeUInt87apg3OU(bM338setBit0ky7B_Q);
        dataWriter.mo154writeUInt87apg3OU(bM338setBit0ky7B_Q2);
    }

    @Override // com.mysugr.bluecandy.api.gatt.dataconverters.DataConverter
    public void toGattData(DataWriter dataWriter, GlucoseMeasurementValue value) throws DataConverterException {
        q.f(dataWriter, "dataWriter");
        q.f(value, "value");
        DataWriterLittleEndian dataWriterLittleEndianLittleEndian = dataWriter.littleEndian();
        dataWriterLittleEndianLittleEndian.mo154writeUInt87apg3OU(UInt8Kt.ofBits$default(s.f22707b, value.getTimeOffset() != null, value.getGlucoseConcentration() != null, getGlucoseConcentrationUnitFlag(value), value.getSensorStatusAnnunciation() != null, value.getContextInformationFollows(), false, false, false, 224, null));
        dataWriterLittleEndianLittleEndian.mo174writeUInt16xj2QHRw(value.m944getSequenceNumberMh2AYeg());
        this.dateTimeDataConverter.toGattData(dataWriter, value.getBaseTime());
        if (value.getTimeOffset() != null) {
            dataWriterLittleEndianLittleEndian.writeSInt16(value.getTimeOffset().shortValue());
        }
        if (value.getGlucoseConcentration() != null) {
            DataWriterEndian.DefaultImpls.writeSFloatIEEE11073$default(dataWriterLittleEndianLittleEndian, value.getGlucoseConcentration().getValue(), null, 2, null);
            dataWriterLittleEndianLittleEndian.mo154writeUInt87apg3OU(UInt4Kt.m290setUInt4HighYVftJsw(UInt4Kt.m291setUInt4LowYVftJsw((byte) 0, UInt8Kt.safeToUInt8(glucoseConcentrationTypeToData(value.getGlucoseConcentration().getType()))), UInt8Kt.safeToUInt8(sampleLocationToData(value.getGlucoseConcentration().getSampleLocation()))));
        }
        if (value.getSensorStatusAnnunciation() != null) {
            writeSensorStatusAnnunciation(dataWriterLittleEndianLittleEndian, value.getSensorStatusAnnunciation());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mysugr.bluecandy.api.gatt.dataconverters.DataConverter
    public GlucoseMeasurementValue toValue(DataReader dataReader) {
        q.f(dataReader, "dataReader");
        DataReaderLittleEndian dataReaderLittleEndianLittleEndian = DataReaderKt.littleEndian(dataReader);
        byte bMo151readUInt8w2LRezQ = dataReaderLittleEndianLittleEndian.mo151readUInt8w2LRezQ();
        boolean zM327getBit07apg3OU = UInt8Kt.m327getBit07apg3OU(bMo151readUInt8w2LRezQ);
        boolean zM328getBit17apg3OU = UInt8Kt.m328getBit17apg3OU(bMo151readUInt8w2LRezQ);
        GlucoseConcentration.Unit glucoseConcentrationUnitFromFlag = getGlucoseConcentrationUnitFromFlag(UInt8Kt.m329getBit27apg3OU(bMo151readUInt8w2LRezQ));
        boolean zM330getBit37apg3OU = UInt8Kt.m330getBit37apg3OU(bMo151readUInt8w2LRezQ);
        return new GlucoseMeasurementValue(dataReaderLittleEndianLittleEndian.mo165readUInt16Mh2AYeg(), this.dateTimeDataConverter.toValue(dataReaderLittleEndianLittleEndian), zM327getBit07apg3OU ? Short.valueOf(dataReaderLittleEndianLittleEndian.readSInt16()) : null, glucoseConcentrationToValue(zM328getBit17apg3OU, glucoseConcentrationUnitFromFlag, dataReaderLittleEndianLittleEndian), zM330getBit37apg3OU ? m940sensorStatusAnnunciationToValueYVftJsw(dataReaderLittleEndianLittleEndian.mo151readUInt8w2LRezQ(), dataReaderLittleEndianLittleEndian.mo151readUInt8w2LRezQ()) : null, UInt8Kt.m331getBit47apg3OU(bMo151readUInt8w2LRezQ), null);
    }
}
