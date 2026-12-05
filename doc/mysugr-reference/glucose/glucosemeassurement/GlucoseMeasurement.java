package com.mysugr.bluecandy.service.glucose.glucosemeassurement;

import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;", "", "glucoseMeasurementValue", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "glucoseMeasurementContext", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "<init>", "(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;)V", "getGlucoseMeasurementValue", "()Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "getGlucoseMeasurementContext", "()Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "setGlucoseMeasurementContext", "(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GlucoseMeasurement {
    private GlucoseMeasurementContext glucoseMeasurementContext;
    private final GlucoseMeasurementValue glucoseMeasurementValue;

    public GlucoseMeasurement(GlucoseMeasurementValue glucoseMeasurementValue, GlucoseMeasurementContext glucoseMeasurementContext) {
        q.f(glucoseMeasurementValue, "glucoseMeasurementValue");
        this.glucoseMeasurementValue = glucoseMeasurementValue;
        this.glucoseMeasurementContext = glucoseMeasurementContext;
    }

    public static /* synthetic */ GlucoseMeasurement copy$default(GlucoseMeasurement glucoseMeasurement, GlucoseMeasurementValue glucoseMeasurementValue, GlucoseMeasurementContext glucoseMeasurementContext, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            glucoseMeasurementValue = glucoseMeasurement.glucoseMeasurementValue;
        }
        if ((i5 & 2) != 0) {
            glucoseMeasurementContext = glucoseMeasurement.glucoseMeasurementContext;
        }
        return glucoseMeasurement.copy(glucoseMeasurementValue, glucoseMeasurementContext);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GlucoseMeasurementValue getGlucoseMeasurementValue() {
        return this.glucoseMeasurementValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GlucoseMeasurementContext getGlucoseMeasurementContext() {
        return this.glucoseMeasurementContext;
    }

    public final GlucoseMeasurement copy(GlucoseMeasurementValue glucoseMeasurementValue, GlucoseMeasurementContext glucoseMeasurementContext) {
        q.f(glucoseMeasurementValue, "glucoseMeasurementValue");
        return new GlucoseMeasurement(glucoseMeasurementValue, glucoseMeasurementContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlucoseMeasurement)) {
            return false;
        }
        GlucoseMeasurement glucoseMeasurement = (GlucoseMeasurement) other;
        return q.b(this.glucoseMeasurementValue, glucoseMeasurement.glucoseMeasurementValue) && q.b(this.glucoseMeasurementContext, glucoseMeasurement.glucoseMeasurementContext);
    }

    public final GlucoseMeasurementContext getGlucoseMeasurementContext() {
        return this.glucoseMeasurementContext;
    }

    public final GlucoseMeasurementValue getGlucoseMeasurementValue() {
        return this.glucoseMeasurementValue;
    }

    public int hashCode() {
        int iHashCode = this.glucoseMeasurementValue.hashCode() * 31;
        GlucoseMeasurementContext glucoseMeasurementContext = this.glucoseMeasurementContext;
        return iHashCode + (glucoseMeasurementContext == null ? 0 : glucoseMeasurementContext.hashCode());
    }

    public final void setGlucoseMeasurementContext(GlucoseMeasurementContext glucoseMeasurementContext) {
        this.glucoseMeasurementContext = glucoseMeasurementContext;
    }

    public String toString() {
        return "GlucoseMeasurement(glucoseMeasurementValue=" + this.glucoseMeasurementValue + ", glucoseMeasurementContext=" + this.glucoseMeasurementContext + ")";
    }

    public /* synthetic */ GlucoseMeasurement(GlucoseMeasurementValue glucoseMeasurementValue, GlucoseMeasurementContext glucoseMeasurementContext, int i5, k kVar) {
        this(glucoseMeasurementValue, (i5 & 2) != 0 ? null : glucoseMeasurementContext);
    }
}
