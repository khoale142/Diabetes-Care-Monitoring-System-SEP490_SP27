package com.mysugr.bluecandy.service.glucose.glucosemeassurement;

import ea.d;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import tt.a;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003 !\"B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration;", "", "value", "", "unit", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Unit;", "type", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Type;", "sampleLocation", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$SampleLocation;", "<init>", "(FLcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Unit;Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Type;Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$SampleLocation;)V", "getValue", "()F", "getUnit", "()Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Unit;", "getType", "()Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Type;", "getSampleLocation", "()Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$SampleLocation;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "", "Unit", "Type", "SampleLocation", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GlucoseConcentration {
    private final SampleLocation sampleLocation;
    private final Type type;
    private final Unit unit;
    private final float value;

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$SampleLocation;", "", "<init>", "(Ljava/lang/String;I)V", "RESERVED", "FINGER", "ALTERNATE_SITE_TEST", "EARLOBE", "CONTROL_SOLUTION", "VALUE_NOT_AVAILABLE", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SampleLocation {
        RESERVED,
        FINGER,
        ALTERNATE_SITE_TEST,
        EARLOBE,
        CONTROL_SOLUTION,
        VALUE_NOT_AVAILABLE;

        private static final /* synthetic */ a $ENTRIES = d.f0(values());

        public static a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Type;", "", "<init>", "(Ljava/lang/String;I)V", "RESERVED", "CAPILLARY_WHOLE_BLOOD", "CAPILLARY_PLASMA", "VENOUS_WHOLE_BLOOD", "VENOUS_PLASMA", "ARTERIAL_WHOLE_BLOOD", "ARTERIAL_PLASMA", "UNDETERMINED_WHOLE_BLOOD", "UNDETERMINED_PLASMA", "INTERSTITIAL_FLUID", "CONTROL_SOLUTION", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        RESERVED,
        CAPILLARY_WHOLE_BLOOD,
        CAPILLARY_PLASMA,
        VENOUS_WHOLE_BLOOD,
        VENOUS_PLASMA,
        ARTERIAL_WHOLE_BLOOD,
        ARTERIAL_PLASMA,
        UNDETERMINED_WHOLE_BLOOD,
        UNDETERMINED_PLASMA,
        INTERSTITIAL_FLUID,
        CONTROL_SOLUTION;

        private static final /* synthetic */ a $ENTRIES = d.f0(values());

        public static a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseConcentration$Unit;", "", "<init>", "(Ljava/lang/String;I)V", "KG_PER_L", "MOL_PER_L", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Unit {
        KG_PER_L,
        MOL_PER_L;

        private static final /* synthetic */ a $ENTRIES = d.f0(values());

        public static a getEntries() {
            return $ENTRIES;
        }
    }

    public GlucoseConcentration(float f10, Unit unit, Type type, SampleLocation sampleLocation) {
        q.f(unit, "unit");
        q.f(type, "type");
        q.f(sampleLocation, "sampleLocation");
        this.value = f10;
        this.unit = unit;
        this.type = type;
        this.sampleLocation = sampleLocation;
    }

    public static /* synthetic */ GlucoseConcentration copy$default(GlucoseConcentration glucoseConcentration, float f10, Unit unit, Type type, SampleLocation sampleLocation, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            f10 = glucoseConcentration.value;
        }
        if ((i5 & 2) != 0) {
            unit = glucoseConcentration.unit;
        }
        if ((i5 & 4) != 0) {
            type = glucoseConcentration.type;
        }
        if ((i5 & 8) != 0) {
            sampleLocation = glucoseConcentration.sampleLocation;
        }
        return glucoseConcentration.copy(f10, unit, type, sampleLocation);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Unit getUnit() {
        return this.unit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SampleLocation getSampleLocation() {
        return this.sampleLocation;
    }

    public final GlucoseConcentration copy(float value, Unit unit, Type type, SampleLocation sampleLocation) {
        q.f(unit, "unit");
        q.f(type, "type");
        q.f(sampleLocation, "sampleLocation");
        return new GlucoseConcentration(value, unit, type, sampleLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!GlucoseConcentration.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        q.d(other, "null cannot be cast to non-null type com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseConcentration");
        GlucoseConcentration glucoseConcentration = (GlucoseConcentration) other;
        return Math.abs(this.value - glucoseConcentration.value) <= this.value * 1.0E-5f && this.unit == glucoseConcentration.unit && this.type == glucoseConcentration.type && this.sampleLocation == glucoseConcentration.sampleLocation;
    }

    public final SampleLocation getSampleLocation() {
        return this.sampleLocation;
    }

    public final Type getType() {
        return this.type;
    }

    public final Unit getUnit() {
        return this.unit;
    }

    public final float getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.sampleLocation.hashCode() + ((this.type.hashCode() + ((this.unit.hashCode() + (Double.hashCode(Math.rint(((double) this.value) / ((double) 1.0E-5f))) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "GlucoseConcentration(value=" + this.value + ", unit=" + this.unit + ", type=" + this.type + ", sampleLocation=" + this.sampleLocation + ")";
    }
}
