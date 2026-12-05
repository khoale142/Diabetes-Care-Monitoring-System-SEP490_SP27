package com.mysugr.bluecandy.service.glucose.glucosemeassurement;

import com.mysugr.binarydata.DataReader;
import com.mysugr.binarydata.DataReaderKt;
import com.mysugr.binarydata.DataReaderLittleEndian;
import com.mysugr.binarydata.DataWriter;
import com.mysugr.binarydata.DataWriterLittleEndian;
import com.mysugr.binarydata.UInt8Kt;
import com.mysugr.bluecandy.api.gatt.dataconverters.DataConverter;
import com.mysugr.bluecandy.service.cgm.opscontrolpoint.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import lt.s;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\u0011"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContextDataConverter;", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DataConverter;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "<init>", "()V", "toGattData", "", "dataWriter", "Lcom/mysugr/binarydata/DataWriter;", "value", "toValue", "dataReader", "Lcom/mysugr/binarydata/DataReader;", "glucoseContextMealToValue", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext$Meal;", "mealPresent", "", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlucoseMeasurementContextDataConverter implements DataConverter<GlucoseMeasurementContext> {
    private final GlucoseMeasurementContext.Meal glucoseContextMealToValue(boolean mealPresent, DataReader dataReader) {
        if (!mealPresent) {
            return null;
        }
        int iMo151readUInt8w2LRezQ = dataReader.mo151readUInt8w2LRezQ() & Request.SetCommunicationInterval.COMMUNICATION_INTERVAL_FASTEST;
        if (iMo151readUInt8w2LRezQ == 1) {
            return GlucoseMeasurementContext.Meal.BEFORE_MEAL;
        }
        if (iMo151readUInt8w2LRezQ == 2) {
            return GlucoseMeasurementContext.Meal.AFTER_MEAL;
        }
        if (iMo151readUInt8w2LRezQ == 3) {
            return GlucoseMeasurementContext.Meal.FASTING;
        }
        if (iMo151readUInt8w2LRezQ != 4) {
            return iMo151readUInt8w2LRezQ != 5 ? GlucoseMeasurementContext.Meal.RESERVED : GlucoseMeasurementContext.Meal.BEDTIME;
        }
        return GlucoseMeasurementContext.Meal.SNACK;
    }

    @Override // com.mysugr.bluecandy.api.gatt.dataconverters.DataConverter
    public void toGattData(DataWriter dataWriter, GlucoseMeasurementContext value) {
        q.f(dataWriter, "dataWriter");
        q.f(value, "value");
        DataWriterLittleEndian dataWriterLittleEndianLittleEndian = dataWriter.littleEndian();
        dataWriterLittleEndianLittleEndian.mo154writeUInt87apg3OU(UInt8Kt.ofBits(s.f22707b, false, value.getMeal() != null, false, false, false, false, false, false));
        dataWriterLittleEndianLittleEndian.mo174writeUInt16xj2QHRw(value.m939getSequenceNumberMh2AYeg());
        GlucoseMeasurementContext.Meal meal = value.getMeal();
        if (meal != null) {
            dataWriterLittleEndianLittleEndian.mo154writeUInt87apg3OU((byte) meal.ordinal());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mysugr.bluecandy.api.gatt.dataconverters.DataConverter
    public GlucoseMeasurementContext toValue(DataReader dataReader) {
        q.f(dataReader, "dataReader");
        DataReaderLittleEndian dataReaderLittleEndianLittleEndian = DataReaderKt.littleEndian(dataReader);
        byte bMo151readUInt8w2LRezQ = dataReaderLittleEndianLittleEndian.mo151readUInt8w2LRezQ();
        boolean zM327getBit07apg3OU = UInt8Kt.m327getBit07apg3OU(bMo151readUInt8w2LRezQ);
        boolean zM328getBit17apg3OU = UInt8Kt.m328getBit17apg3OU(bMo151readUInt8w2LRezQ);
        boolean zM334getBit77apg3OU = UInt8Kt.m334getBit77apg3OU(bMo151readUInt8w2LRezQ);
        short sMo165readUInt16Mh2AYeg = dataReaderLittleEndianLittleEndian.mo165readUInt16Mh2AYeg();
        if (zM334getBit77apg3OU) {
            dataReaderLittleEndianLittleEndian.mo151readUInt8w2LRezQ();
        }
        if (zM327getBit07apg3OU) {
            dataReaderLittleEndianLittleEndian.mo151readUInt8w2LRezQ();
            dataReaderLittleEndianLittleEndian.readSFloatIEEE11073();
        }
        return new GlucoseMeasurementContext(sMo165readUInt16Mh2AYeg, glucoseContextMealToValue(zM328getBit17apg3OU, dataReaderLittleEndianLittleEndian), null);
    }
}
