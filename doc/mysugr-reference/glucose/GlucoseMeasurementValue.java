package com.mysugr.bluecandy.service.glucose.glucosemeassurement;

import com.mysugr.bluecandy.api.gatt.dataconverters.DateTime;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.q;
import lt.c0;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJX\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u0019R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u0010\u001bR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b5\u0010\u001d¨\u00066"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "", "Llt/c0;", "sequenceNumber", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DateTime;", "baseTime", "", "timeOffset", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration;", "glucoseConcentration", "", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/SensorStatus;", "sensorStatusAnnunciation", "", "contextInformationFollows", "<init>", "(SLcom/mysugr/bluecandy/api/gatt/dataconverters/DateTime;Ljava/lang/Short;Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration;Ljava/util/Set;ZLkotlin/jvm/internal/k;)V", "component1-Mh2AYeg", "()S", "component1", "component2", "()Lcom/mysugr/bluecandy/api/gatt/dataconverters/DateTime;", "component3", "()Ljava/lang/Short;", "component4", "()Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration;", "component5", "()Ljava/util/Set;", "component6", "()Z", "copy-97kQ5Pw", "(SLcom/mysugr/bluecandy/api/gatt/dataconverters/DateTime;Ljava/lang/Short;Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration;Ljava/util/Set;Z)Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "S", "getSequenceNumber-Mh2AYeg", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DateTime;", "getBaseTime", "Ljava/lang/Short;", "getTimeOffset", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration;", "getGlucoseConcentration", "Ljava/util/Set;", "getSensorStatusAnnunciation", "Z", "getContextInformationFollows", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GlucoseMeasurementValue {
    private final DateTime baseTime;
    private final boolean contextInformationFollows;
    private final GlucoseConcentration glucoseConcentration;
    private final Set<SensorStatus> sensorStatusAnnunciation;
    private final short sequenceNumber;
    private final Short timeOffset;

    public /* synthetic */ GlucoseMeasurementValue(short s6, DateTime dateTime, Short sh2, GlucoseConcentration glucoseConcentration, Set set, boolean z5, k kVar) {
        this(s6, dateTime, sh2, glucoseConcentration, set, z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-97kQ5Pw$default, reason: not valid java name */
    public static /* synthetic */ GlucoseMeasurementValue m941copy97kQ5Pw$default(GlucoseMeasurementValue glucoseMeasurementValue, short s6, DateTime dateTime, Short sh2, GlucoseConcentration glucoseConcentration, Set set, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            s6 = glucoseMeasurementValue.sequenceNumber;
        }
        if ((i5 & 2) != 0) {
            dateTime = glucoseMeasurementValue.baseTime;
        }
        if ((i5 & 4) != 0) {
            sh2 = glucoseMeasurementValue.timeOffset;
        }
        if ((i5 & 8) != 0) {
            glucoseConcentration = glucoseMeasurementValue.glucoseConcentration;
        }
        if ((i5 & 16) != 0) {
            set = glucoseMeasurementValue.sensorStatusAnnunciation;
        }
        if ((i5 & 32) != 0) {
            z5 = glucoseMeasurementValue.contextInformationFollows;
        }
        Set set2 = set;
        boolean z10 = z5;
        return glucoseMeasurementValue.m943copy97kQ5Pw(s6, dateTime, sh2, glucoseConcentration, set2, z10);
    }

    /* JADX INFO: renamed from: component1-Mh2AYeg, reason: not valid java name and from getter */
    public final short getSequenceNumber() {
        return this.sequenceNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DateTime getBaseTime() {
        return this.baseTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Short getTimeOffset() {
        return this.timeOffset;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GlucoseConcentration getGlucoseConcentration() {
        return this.glucoseConcentration;
    }

    public final Set<SensorStatus> component5() {
        return this.sensorStatusAnnunciation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getContextInformationFollows() {
        return this.contextInformationFollows;
    }

    /* JADX INFO: renamed from: copy-97kQ5Pw, reason: not valid java name */
    public final GlucoseMeasurementValue m943copy97kQ5Pw(short sequenceNumber, DateTime baseTime, Short timeOffset, GlucoseConcentration glucoseConcentration, Set<? extends SensorStatus> sensorStatusAnnunciation, boolean contextInformationFollows) {
        q.f(baseTime, "baseTime");
        return new GlucoseMeasurementValue(sequenceNumber, baseTime, timeOffset, glucoseConcentration, sensorStatusAnnunciation, contextInformationFollows, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlucoseMeasurementValue)) {
            return false;
        }
        GlucoseMeasurementValue glucoseMeasurementValue = (GlucoseMeasurementValue) other;
        return this.sequenceNumber == glucoseMeasurementValue.sequenceNumber && q.b(this.baseTime, glucoseMeasurementValue.baseTime) && q.b(this.timeOffset, glucoseMeasurementValue.timeOffset) && q.b(this.glucoseConcentration, glucoseMeasurementValue.glucoseConcentration) && q.b(this.sensorStatusAnnunciation, glucoseMeasurementValue.sensorStatusAnnunciation) && this.contextInformationFollows == glucoseMeasurementValue.contextInformationFollows;
    }

    public final DateTime getBaseTime() {
        return this.baseTime;
    }

    public final boolean getContextInformationFollows() {
        return this.contextInformationFollows;
    }

    public final GlucoseConcentration getGlucoseConcentration() {
        return this.glucoseConcentration;
    }

    public final Set<SensorStatus> getSensorStatusAnnunciation() {
        return this.sensorStatusAnnunciation;
    }

    /* JADX INFO: renamed from: getSequenceNumber-Mh2AYeg, reason: not valid java name */
    public final short m944getSequenceNumberMh2AYeg() {
        return this.sequenceNumber;
    }

    public final Short getTimeOffset() {
        return this.timeOffset;
    }

    public int hashCode() {
        int iHashCode = (this.baseTime.hashCode() + (Short.hashCode(this.sequenceNumber) * 31)) * 31;
        Short sh2 = this.timeOffset;
        int iHashCode2 = (iHashCode + (sh2 == null ? 0 : sh2.hashCode())) * 31;
        GlucoseConcentration glucoseConcentration = this.glucoseConcentration;
        int iHashCode3 = (iHashCode2 + (glucoseConcentration == null ? 0 : glucoseConcentration.hashCode())) * 31;
        Set<SensorStatus> set = this.sensorStatusAnnunciation;
        return Boolean.hashCode(this.contextInformationFollows) + ((iHashCode3 + (set != null ? set.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "GlucoseMeasurementValue(sequenceNumber=" + c0.a(this.sequenceNumber) + ", baseTime=" + this.baseTime + ", timeOffset=" + this.timeOffset + ", glucoseConcentration=" + this.glucoseConcentration + ", sensorStatusAnnunciation=" + this.sensorStatusAnnunciation + ", contextInformationFollows=" + this.contextInformationFollows + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private GlucoseMeasurementValue(short s6, DateTime baseTime, Short sh2, GlucoseConcentration glucoseConcentration, Set<? extends SensorStatus> set, boolean z5) {
        q.f(baseTime, "baseTime");
        this.sequenceNumber = s6;
        this.baseTime = baseTime;
        this.timeOffset = sh2;
        this.glucoseConcentration = glucoseConcentration;
        this.sensorStatusAnnunciation = set;
        this.contextInformationFollows = z5;
    }
}
