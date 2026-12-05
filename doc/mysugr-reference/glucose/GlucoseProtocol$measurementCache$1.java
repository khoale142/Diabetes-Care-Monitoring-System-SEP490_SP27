package com.mysugr.bluecandy.service.glucose;

import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurement;
import cu.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.o;
import qt.d;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class GlucoseProtocol$measurementCache$1 extends o implements p {
    public GlucoseProtocol$measurementCache$1(Object obj) {
        super(2, 0, GlucoseProtocol.class, obj, "emitMeasurement", "emitMeasurement(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
    }

    @Override // cu.p
    public final Object invoke(GlucoseMeasurement glucoseMeasurement, d<? super Unit> dVar) {
        return ((GlucoseProtocol) this.receiver).emitMeasurement(glucoseMeasurement, dVar);
    }
}
