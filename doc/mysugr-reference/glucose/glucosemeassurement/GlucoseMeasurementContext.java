package com.mysugr.bluecandy.service.glucose.glucosemeassurement;

import ea.d;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import lt.c0;
import tt.a;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "", "Llt/c0;", "sequenceNumber", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext$Meal;", "meal", "<init>", "(SLcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext$Meal;Lkotlin/jvm/internal/k;)V", "component1-Mh2AYeg", "()S", "component1", "component2", "()Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext$Meal;", "copy-vckuEUM", "(SLcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext$Meal;)Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "S", "getSequenceNumber-Mh2AYeg", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext$Meal;", "getMeal", "Meal", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GlucoseMeasurementContext {
    private final Meal meal;
    private final short sequenceNumber;

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext$Meal;", "", "<init>", "(Ljava/lang/String;I)V", "RESERVED", "BEFORE_MEAL", "AFTER_MEAL", "FASTING", "SNACK", "BEDTIME", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Meal {
        RESERVED,
        BEFORE_MEAL,
        AFTER_MEAL,
        FASTING,
        SNACK,
        BEDTIME;

        private static final /* synthetic */ a $ENTRIES = d.f0(values());

        public static a getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ GlucoseMeasurementContext(short s6, Meal meal, k kVar) {
        this(s6, meal);
    }

    /* JADX INFO: renamed from: copy-vckuEUM$default, reason: not valid java name */
    public static /* synthetic */ GlucoseMeasurementContext m936copyvckuEUM$default(GlucoseMeasurementContext glucoseMeasurementContext, short s6, Meal meal, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            s6 = glucoseMeasurementContext.sequenceNumber;
        }
        if ((i5 & 2) != 0) {
            meal = glucoseMeasurementContext.meal;
        }
        return glucoseMeasurementContext.m938copyvckuEUM(s6, meal);
    }

    /* JADX INFO: renamed from: component1-Mh2AYeg, reason: not valid java name and from getter */
    public final short getSequenceNumber() {
        return this.sequenceNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Meal getMeal() {
        return this.meal;
    }

    /* JADX INFO: renamed from: copy-vckuEUM, reason: not valid java name */
    public final GlucoseMeasurementContext m938copyvckuEUM(short sequenceNumber, Meal meal) {
        return new GlucoseMeasurementContext(sequenceNumber, meal, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlucoseMeasurementContext)) {
            return false;
        }
        GlucoseMeasurementContext glucoseMeasurementContext = (GlucoseMeasurementContext) other;
        return this.sequenceNumber == glucoseMeasurementContext.sequenceNumber && this.meal == glucoseMeasurementContext.meal;
    }

    public final Meal getMeal() {
        return this.meal;
    }

    /* JADX INFO: renamed from: getSequenceNumber-Mh2AYeg, reason: not valid java name */
    public final short m939getSequenceNumberMh2AYeg() {
        return this.sequenceNumber;
    }

    public int hashCode() {
        int iHashCode = Short.hashCode(this.sequenceNumber) * 31;
        Meal meal = this.meal;
        return iHashCode + (meal == null ? 0 : meal.hashCode());
    }

    public String toString() {
        return "GlucoseMeasurementContext(sequenceNumber=" + c0.a(this.sequenceNumber) + ", meal=" + this.meal + ")";
    }

    private GlucoseMeasurementContext(short s6, Meal meal) {
        this.sequenceNumber = s6;
        this.meal = meal;
    }
}
