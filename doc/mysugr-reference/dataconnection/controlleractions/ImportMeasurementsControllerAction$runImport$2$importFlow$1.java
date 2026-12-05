package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import com.mysugr.logbook.common.device.api.Device;
import com.mysugr.logbook.common.device.tracking.LoggingKt;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading.GlucoseReadingCollector;
import com.mysugr.pumpcontrol.feature.bolus.Track;
import cu.q;
import jx.k;
import kh.v1;
import kotlin.Metadata;
import kotlin.Unit;
import qt.d;
import rt.a;
import st.e;
import st.i;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljx/k;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;", "", Track.KEY_THROWABLE, "", "<anonymous>", "(Ljx/k;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$runImport$2$importFlow$1", f = "ImportMeasurementsControllerAction.kt", l = {}, m = "invokeSuspend", v = 1)
public final class ImportMeasurementsControllerAction$runImport$2$importFlow$1 extends i implements q {

    /* JADX INFO: Incorrect field signature: TT; */
    final /* synthetic */ BlueCandyManagedGlucometerTrait $blueCandyBgmDevice;
    final /* synthetic */ d<Unit> $continuation;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ImportMeasurementsControllerAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ImportMeasurementsControllerAction;Lqt/d<-Lkotlin/Unit;>;TT;Lqt/d<-Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ImportMeasurementsControllerAction$runImport$2$importFlow$1;>;)V */
    public ImportMeasurementsControllerAction$runImport$2$importFlow$1(ImportMeasurementsControllerAction importMeasurementsControllerAction, d dVar, BlueCandyManagedGlucometerTrait blueCandyManagedGlucometerTrait, d dVar2) {
        super(3, dVar2);
        this.this$0 = importMeasurementsControllerAction;
        this.$continuation = dVar;
        this.$blueCandyBgmDevice = blueCandyManagedGlucometerTrait;
    }

    @Override // st.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th = (Throwable) this.L$0;
        a aVar = a.f27981a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        v1.z0(obj);
        GlucoseReadingCollector glucoseReadingCollector = this.this$0.glucoseReadingCollector;
        if (glucoseReadingCollector == null) {
            kotlin.jvm.internal.q.l("glucoseReadingCollector");
            throw null;
        }
        glucoseReadingCollector.endImport();
        if (th != null) {
            LoggingKt.logControllerException(((Device) this.$blueCandyBgmDevice).getModelIdentifier().getId(), th);
        }
        d<Unit> dVar = this.$continuation;
        Unit unit = Unit.INSTANCE;
        dVar.resumeWith(unit);
        return unit;
    }

    @Override // cu.q
    public final Object invoke(k kVar, Throwable th, d<? super Unit> dVar) {
        ImportMeasurementsControllerAction$runImport$2$importFlow$1 importMeasurementsControllerAction$runImport$2$importFlow$1 = new ImportMeasurementsControllerAction$runImport$2$importFlow$1(this.this$0, this.$continuation, this.$blueCandyBgmDevice, dVar);
        importMeasurementsControllerAction$runImport$2$importFlow$1.L$0 = th;
        return importMeasurementsControllerAction$runImport$2$importFlow$1.invokeSuspend(Unit.INSTANCE);
    }
}
