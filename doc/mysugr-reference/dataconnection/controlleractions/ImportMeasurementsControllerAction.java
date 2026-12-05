package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import com.mysugr.binarydata.Int64Kt;
import com.mysugr.bluecandy.api.gatt.protocol.Protocol;
import com.mysugr.bluecandy.service.glucose.GlucoseProtocol;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurement;
import com.mysugr.logbook.common.device.api.Device;
import com.mysugr.logbook.common.device.api.trait.LastSyncedSequenceNumberTrait;
import com.mysugr.logbook.common.device.tracking.LoggingKt;
import com.mysugr.logbook.common.devicestore.api.extension.DeviceTraitExtensionsKt;
import com.mysugr.logbook.common.glucometer.api.dataconnection.GlucoseReading;
import com.mysugr.logbook.common.glucometer.api.dataconnection.GlucoseReadingImporterFactory;
import com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading.GlucoseReadingCollector;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading.GlucoseReadingExtractor;
import cu.p;
import cu.q;
import gx.d0;
import jx.b0;
import jx.g1;
import jx.j;
import jx.k;
import jx.w;
import jx.z;
import kh.v1;
import kotlin.Metadata;
import kotlin.Unit;
import qt.d;
import rt.a;
import st.c;
import st.e;
import st.i;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0011\u001a\u00020\u0010*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u001a\u001a\u00020\u0010\"\f\b\u0000\u0010\u0015*\u00020\u0013*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJF\u0010\"\u001a\u00020 \"\u0004\b\u0000\u0010\u001c\"\u000e\b\u0001\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u001f\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\bH\u0096@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ImportMeasurementsControllerAction;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerAction;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingExtractor;", "glucoseReadingExtractor", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReadingImporterFactory;", "glucometerReadingImporterFactory", "<init>", "(Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingExtractor;Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReadingImporterFactory;)V", "Lgx/d0;", "", "deviceId", "serialNumber", "macAddress", "Ljx/j;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;", "flow", "", "subscribeGlucoseReadingCollector", "(Lgx/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljx/j;)V", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseMeterDevice;", "T", "scope", "blueCandyBgmDevice", "Lcom/mysugr/bluecandy/service/glucose/GlucoseProtocol;", "glucoseProtocol", "runImport", "(Lgx/d0;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;Ljava/lang/String;Lcom/mysugr/bluecandy/service/glucose/GlucoseProtocol;Lqt/d;)Ljava/lang/Object;", "TDefinition", "Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;", "TProtocol", "protocol", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "actionData", "run", "(Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;Lgx/d0;Lqt/d;)Ljava/lang/Object;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingExtractor;", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReadingImporterFactory;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingCollector;", "glucoseReadingCollector", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingCollector;", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImportMeasurementsControllerAction implements GlucometerControllerAction {
    private final GlucoseReadingImporterFactory glucometerReadingImporterFactory;
    private GlucoseReadingCollector glucoseReadingCollector;
    private final GlucoseReadingExtractor glucoseReadingExtractor;

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction", f = "ImportMeasurementsControllerAction.kt", l = {97}, m = "run", v = 1)
    public static final class AnonymousClass1<TDefinition, TProtocol extends Protocol<TDefinition>> extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ImportMeasurementsControllerAction.this.run(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$subscribeGlucoseReadingCollector$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljx/k;", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReading;", "", "it", "", "<anonymous>", "(Ljx/k;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$subscribeGlucoseReadingCollector$2", f = "ImportMeasurementsControllerAction.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass2 extends i implements q {
        final /* synthetic */ String $deviceId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, d<? super AnonymousClass2> dVar) {
            super(3, dVar);
            this.$deviceId = str;
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            a aVar = a.f27981a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v1.z0(obj);
            LoggingKt.logControllerException(this.$deviceId, th);
            return Unit.INSTANCE;
        }

        @Override // cu.q
        public final Object invoke(k kVar, Throwable th, d<? super Unit> dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$deviceId, dVar);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$subscribeGlucoseReadingCollector$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReading;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$subscribeGlucoseReadingCollector$3", f = "ImportMeasurementsControllerAction.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass3 extends i implements p {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(d<? super AnonymousClass3> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            AnonymousClass3 anonymousClass3 = ImportMeasurementsControllerAction.this.new AnonymousClass3(dVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // cu.p
        public final Object invoke(GlucoseReading glucoseReading, d<? super Unit> dVar) {
            return ((AnonymousClass3) create(glucoseReading, dVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            GlucoseReading glucoseReading = (GlucoseReading) this.L$0;
            a aVar = a.f27981a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v1.z0(obj);
            GlucoseReadingCollector glucoseReadingCollector = ImportMeasurementsControllerAction.this.glucoseReadingCollector;
            if (glucoseReadingCollector != null) {
                glucoseReadingCollector.addGlucoseReading(glucoseReading);
                return Unit.INSTANCE;
            }
            kotlin.jvm.internal.q.l("glucoseReadingCollector");
            throw null;
        }
    }

    public ImportMeasurementsControllerAction(GlucoseReadingExtractor glucoseReadingExtractor, GlucoseReadingImporterFactory glucometerReadingImporterFactory) {
        kotlin.jvm.internal.q.f(glucoseReadingExtractor, "glucoseReadingExtractor");
        kotlin.jvm.internal.q.f(glucometerReadingImporterFactory, "glucometerReadingImporterFactory");
        this.glucoseReadingExtractor = glucoseReadingExtractor;
        this.glucometerReadingImporterFactory = glucometerReadingImporterFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends BlueCandyManagedGlucometerTrait & BloodGlucoseMeterDevice> Object runImport(d0 d0Var, T t10, String str, GlucoseProtocol glucoseProtocol, d<? super Unit> dVar) throws Throwable {
        qt.k kVar = new qt.k(ea.d.p0(dVar));
        subscribeGlucoseReadingCollector(d0Var, ((Device) t10).getModelIdentifier().getId(), str, DeviceTraitExtensionsKt.bluetooth(t10).getMacAddress(), glucoseProtocol.getOnLiveMeasurement());
        GlucoseReadingCollector glucoseReadingCollector = this.glucoseReadingCollector;
        if (glucoseReadingCollector == null) {
            kotlin.jvm.internal.q.l("glucoseReadingCollector");
            throw null;
        }
        glucoseReadingCollector.startImport();
        kotlin.jvm.internal.q.d(t10, "null cannot be cast to non-null type com.mysugr.logbook.common.device.api.trait.LastSyncedSequenceNumberTrait");
        subscribeGlucoseReadingCollector(d0Var, ((Device) t10).getModelIdentifier().getId(), str, DeviceTraitExtensionsKt.bluetooth(t10).getMacAddress(), new z(t10.getImportCommandFactory().mo2975import(glucoseProtocol, Int64Kt.safeToInt(((LastSyncedSequenceNumberTrait) t10).getLastSyncedSequenceNumber())), new ImportMeasurementsControllerAction$runImport$2$importFlow$1(this, kVar, t10, null)));
        Object objA = kVar.a();
        return objA == a.f27981a ? objA : Unit.INSTANCE;
    }

    private final void subscribeGlucoseReadingCollector(d0 d0Var, final String str, final String str2, final String str3, final j jVar) {
        w.C(d0Var, new g1(0, new a9.p(new b0(new j() { // from class: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$subscribeGlucoseReadingCollector$$inlined$map$1

            /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$subscribeGlucoseReadingCollector$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements k {
                final /* synthetic */ String $deviceId$inlined;
                final /* synthetic */ String $macAddress$inlined;
                final /* synthetic */ String $serialNumber$inlined;
                final /* synthetic */ k $this_unsafeFlow;
                final /* synthetic */ ImportMeasurementsControllerAction this$0;

                /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$subscribeGlucoseReadingCollector$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction$subscribeGlucoseReadingCollector$$inlined$map$1$2", f = "ImportMeasurementsControllerAction.kt", l = {50}, m = "emit", v = 1)
                public static final class AnonymousClass1 extends c {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(d dVar) {
                        super(dVar);
                    }

                    @Override // st.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(k kVar, ImportMeasurementsControllerAction importMeasurementsControllerAction, String str, String str2, String str3) {
                    this.$this_unsafeFlow = kVar;
                    this.this$0 = importMeasurementsControllerAction;
                    this.$deviceId$inlined = str;
                    this.$macAddress$inlined = str2;
                    this.$serialNumber$inlined = str3;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // jx.k
                public final Object emit(Object obj, d dVar) {
                    AnonymousClass1 anonymousClass1;
                    if (dVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) dVar;
                        int i5 = anonymousClass1.label;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i5 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(dVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    a aVar = a.f27981a;
                    int i10 = anonymousClass1.label;
                    if (i10 == 0) {
                        v1.z0(obj2);
                        k kVar = this.$this_unsafeFlow;
                        GlucoseReading glucoseReadingExtractReading = this.this$0.glucoseReadingExtractor.extractReading((GlucoseMeasurement) obj, this.$deviceId$inlined, this.$macAddress$inlined, this.$serialNumber$inlined);
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (kVar.emit(glucoseReadingExtractReading, anonymousClass1) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v1.z0(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // jx.j
            public Object collect(k kVar, d dVar) {
                Object objCollect = jVar.collect(new AnonymousClass2(kVar, this, str, str3, str2), dVar);
                return objCollect == a.f27981a ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(str, null)), 5), new AnonymousClass3(null)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerAction
    public <TDefinition, TProtocol extends Protocol<TDefinition>> Object run(TProtocol tprotocol, BlueCandyManagedGlucometerTrait blueCandyManagedGlucometerTrait, GlucometerControllerActionData glucometerControllerActionData, d0 d0Var, d<? super GlucometerControllerActionData> dVar) {
        AnonymousClass1 anonymousClass1;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i5 = anonymousClass1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i5 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(dVar);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object obj2 = a.f27981a;
        int i10 = anonymousClass2.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            GlucometerControllerActionData glucometerControllerActionData2 = (GlucometerControllerActionData) anonymousClass2.L$2;
            v1.z0(obj);
            return glucometerControllerActionData2;
        }
        v1.z0(obj);
        LoggingKt.setControllerStateInfo("ImportMeasurementsControllerAction");
        kotlin.jvm.internal.q.d(tprotocol, "null cannot be cast to non-null type com.mysugr.bluecandy.service.glucose.GlucoseProtocol");
        GlucoseProtocol glucoseProtocol = (GlucoseProtocol) tprotocol;
        kotlin.jvm.internal.q.d(blueCandyManagedGlucometerTrait, "null cannot be cast to non-null type com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice");
        this.glucoseReadingCollector = new GlucoseReadingCollector((BloodGlucoseMeterDevice) blueCandyManagedGlucometerTrait, this.glucometerReadingImporterFactory);
        if (glucometerControllerActionData.getSerialNumber().length() <= 0) {
            LoggingKt.logNoImportMissingSerialNumber(((Device) blueCandyManagedGlucometerTrait).getModelIdentifier().getId());
            return glucometerControllerActionData;
        }
        String serialNumber = glucometerControllerActionData.getSerialNumber();
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.L$2 = glucometerControllerActionData;
        anonymousClass2.L$3 = null;
        anonymousClass2.L$4 = null;
        anonymousClass2.label = 1;
        return runImport(d0Var, blueCandyManagedGlucometerTrait, serialNumber, glucoseProtocol, anonymousClass2) == obj2 ? obj2 : glucometerControllerActionData;
    }
}
