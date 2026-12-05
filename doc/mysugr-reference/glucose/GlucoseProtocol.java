package com.mysugr.bluecandy.service.glucose;

import com.mysugr.async.coroutine.DispatcherProvider;
import com.mysugr.binarydata.UInt16Kt;
import com.mysugr.bluecandy.api.BluetoothException;
import com.mysugr.bluecandy.api.gatt.dataconverters.ClientCharacteristicConfigurationValue;
import com.mysugr.bluecandy.api.gatt.protocol.Protocol;
import com.mysugr.bluecandy.api.gatt.specification.NotifyWritableCharacteristicSpecification;
import com.mysugr.bluecandy.api.gatt.specification.ReadWritableDescriptorSpecification;
import com.mysugr.bluecandy.converter.racp.RacpOpCode;
import com.mysugr.bluecandy.converter.racp.RacpQuery;
import com.mysugr.bluecandy.converter.racp.RacpResponseCode;
import com.mysugr.bluecandy.converter.racp.RacpValue;
import com.mysugr.bluecandy.core.util.CompletableSharedFlow;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurement;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue;
import com.mysugr.cgm.common.idprovider.CgmIdProvider;
import com.mysugr.monitoring.log.Log;
import cu.p;
import cu.q;
import gx.d0;
import gx.f0;
import jx.b0;
import jx.f2;
import jx.g1;
import jx.j;
import jx.w;
import kh.v1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.k;
import qt.d;
import rt.a;
import st.c;
import st.e;
import st.i;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u0014*\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0014¢\u0006\u0004\b#\u0010$J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b\u0012\u0010'J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010)R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/GlucoseProtocol;", "Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;", "Lcom/mysugr/bluecandy/service/glucose/GlucoseServiceDefinition;", "Lcom/mysugr/async/coroutine/DispatcherProvider;", "dispatcherProvider", "<init>", "(Lcom/mysugr/async/coroutine/DispatcherProvider;)V", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;", CgmIdProvider.MEASUREMENT_BASE, "", "emitMeasurement", "(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;Lqt/d;)Ljava/lang/Object;", "Ljx/j;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "measurementContextFlow", "(Lqt/d;)Ljava/lang/Object;", "Lcom/mysugr/bluecandy/converter/racp/RacpQuery;", "query", "import", "(Lcom/mysugr/bluecandy/converter/racp/RacpQuery;)Ljx/j;", "", "finishLiveMeasurement", "finishImport", "(ZLqt/d;)Ljava/lang/Object;", "Lcom/mysugr/bluecandy/converter/racp/RacpValue;", "racpValue", "onRecordAccessControlPointResponse", "(Lcom/mysugr/bluecandy/converter/racp/RacpValue;Lqt/d;)Ljava/lang/Object;", "isExpectedImportResponse", "(Lcom/mysugr/bluecandy/converter/racp/RacpValue;)Z", "expected", "actual", "activeImport", "logUnexpectedRacpResponse", "(Lcom/mysugr/bluecandy/converter/racp/RacpValue;Lcom/mysugr/bluecandy/converter/racp/RacpValue;Z)V", "onStart", "()V", "", "startSequenceNumber", "(I)Ljx/j;", "importAll", "()Ljx/j;", "Lgx/d0;", "scope", "Lgx/d0;", "Lcom/mysugr/bluecandy/core/util/CompletableSharedFlow;", "currentMeasurementImport", "Lcom/mysugr/bluecandy/core/util/CompletableSharedFlow;", "isImportCommandSent", "Z", "onLiveMeasurementSharedFlow", "onLiveMeasurement", "Ljx/j;", "getOnLiveMeasurement", "Lcom/mysugr/bluecandy/service/glucose/GlucoseMeasurementCache;", "measurementCache", "Lcom/mysugr/bluecandy/service/glucose/GlucoseMeasurementCache;", "isImporting", "()Z", "Companion", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlucoseProtocol extends Protocol<GlucoseServiceDefinition> {
    private static final Companion Companion = new Companion(null);
    private static final int FLOW_REPLAY = 64;
    private CompletableSharedFlow<GlucoseMeasurement> currentMeasurementImport;
    private boolean isImportCommandSent;
    private final GlucoseMeasurementCache measurementCache;
    private final j onLiveMeasurement;
    private final CompletableSharedFlow<GlucoseMeasurement> onLiveMeasurementSharedFlow;
    private final d0 scope;

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/GlucoseProtocol$Companion;", "", "<init>", "()V", "FLOW_REPLAY", "", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$finishImport$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol", f = "GlucoseProtocol.kt", l = {164, 167}, m = "finishImport", v = 1)
    public static final class AnonymousClass1 extends c {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GlucoseProtocol.this.finishImport(false, this);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$import$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljx/k;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;", "", "<anonymous>", "(Ljx/k;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$import$1", f = "GlucoseProtocol.kt", l = {156}, m = "invokeSuspend", v = 1)
    public static final class C02201 extends i implements p {
        final /* synthetic */ RacpQuery $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02201(RacpQuery racpQuery, d<? super C02201> dVar) {
            super(2, dVar);
            this.$query = racpQuery;
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            return GlucoseProtocol.this.new C02201(this.$query, dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseProtocol glucoseProtocol = GlucoseProtocol.this;
                NotifyWritableCharacteristicSpecification<RacpValue> recordAccessControlPoint = GlucoseServiceDefinition.INSTANCE.getRecordAccessControlPoint();
                RacpValue.ReportStoredRecords reportStoredRecords = new RacpValue.ReportStoredRecords(this.$query);
                this.label = 1;
                if (glucoseProtocol.write(recordAccessControlPoint, reportStoredRecords, (d<? super Unit>) this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            GlucoseProtocol.this.isImportCommandSent = true;
            return Unit.INSTANCE;
        }

        @Override // cu.p
        public final Object invoke(jx.k kVar, d<? super Unit> dVar) {
            return ((C02201) create(kVar, dVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol$State;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$2", f = "GlucoseProtocol.kt", l = {62}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass2 extends i implements p {
        int label;

        public AnonymousClass2(d<? super AnonymousClass2> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            return GlucoseProtocol.this.new AnonymousClass2(dVar);
        }

        @Override // cu.p
        public final Object invoke(Protocol.State state, d<? super Unit> dVar) {
            return ((AnonymousClass2) create(state, dVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseProtocol glucoseProtocol = GlucoseProtocol.this;
                this.label = 1;
                if (glucoseProtocol.finishImport(true, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljx/k;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "", "<anonymous>", "(Ljx/k;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$3", f = "GlucoseProtocol.kt", l = {69}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass3 extends i implements p {
        int label;

        public AnonymousClass3(d<? super AnonymousClass3> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            return GlucoseProtocol.this.new AnonymousClass3(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseProtocol glucoseProtocol = GlucoseProtocol.this;
                ReadWritableDescriptorSpecification<ClientCharacteristicConfigurationValue> configuration = GlucoseServiceDefinition.INSTANCE.getGlucoseMeasurement().getConfiguration();
                ClientCharacteristicConfigurationValue clientCharacteristicConfigurationValue = new ClientCharacteristicConfigurationValue(true, false, 2, null);
                this.label = 1;
                if (glucoseProtocol.write(configuration, clientCharacteristicConfigurationValue, (d<? super Unit>) this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // cu.p
        public final Object invoke(jx.k kVar, d<? super Unit> dVar) {
            return ((AnonymousClass3) create(kVar, dVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$4", f = "GlucoseProtocol.kt", l = {71}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass4 extends i implements p {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(d<? super AnonymousClass4> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            AnonymousClass4 anonymousClass4 = GlucoseProtocol.this.new AnonymousClass4(dVar);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // cu.p
        public final Object invoke(GlucoseMeasurementValue glucoseMeasurementValue, d<? super Unit> dVar) {
            return ((AnonymousClass4) create(glucoseMeasurementValue, dVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            GlucoseMeasurementValue glucoseMeasurementValue = (GlucoseMeasurementValue) this.L$0;
            a aVar = a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseMeasurementCache glucoseMeasurementCache = GlucoseProtocol.this.measurementCache;
                this.L$0 = null;
                this.label = 1;
                if (glucoseMeasurementCache.onMeasurementValue(glucoseMeasurementValue, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljx/k;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "", "it", "", "<anonymous>", "(Ljx/k;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$5", f = "GlucoseProtocol.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass5 extends i implements q {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass5(d<? super AnonymousClass5> dVar) {
            super(3, dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            a aVar = a.f27981a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v1.z0(obj);
            Log.INSTANCE.logNonFatalCrash(th);
            return Unit.INSTANCE;
        }

        @Override // cu.q
        public final Object invoke(jx.k kVar, Throwable th, d<? super Unit> dVar) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(dVar);
            anonymousClass5.L$0 = th;
            return anonymousClass5.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgx/d0;", "", "<anonymous>", "(Lgx/d0;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$6", f = "GlucoseProtocol.kt", l = {76}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass6 extends i implements p {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$6$1", f = "GlucoseProtocol.kt", l = {77}, m = "invokeSuspend", v = 1)
        public static final class AnonymousClass1 extends i implements p {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ GlucoseProtocol this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(GlucoseProtocol glucoseProtocol, d<? super AnonymousClass1> dVar) {
                super(2, dVar);
                this.this$0 = glucoseProtocol;
            }

            @Override // st.a
            public final d<Unit> create(Object obj, d<?> dVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, dVar);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // cu.p
            public final Object invoke(GlucoseMeasurementContext glucoseMeasurementContext, d<? super Unit> dVar) {
                return ((AnonymousClass1) create(glucoseMeasurementContext, dVar)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // st.a
            public final Object invokeSuspend(Object obj) {
                GlucoseMeasurementContext glucoseMeasurementContext = (GlucoseMeasurementContext) this.L$0;
                a aVar = a.f27981a;
                int i5 = this.label;
                if (i5 == 0) {
                    v1.z0(obj);
                    GlucoseMeasurementCache glucoseMeasurementCache = this.this$0.measurementCache;
                    this.L$0 = null;
                    this.label = 1;
                    if (glucoseMeasurementCache.onMeasurementContext(glucoseMeasurementContext, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v1.z0(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$6$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljx/k;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "", "it", "", "<anonymous>", "(Ljx/k;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$6$2", f = "GlucoseProtocol.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class AnonymousClass2 extends i implements q {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(d<? super AnonymousClass2> dVar) {
                super(3, dVar);
            }

            @Override // st.a
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                a aVar = a.f27981a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
                Log.INSTANCE.logNonFatalCrash(th);
                return Unit.INSTANCE;
            }

            @Override // cu.q
            public final Object invoke(jx.k kVar, Throwable th, d<? super Unit> dVar) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(dVar);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass6(d<? super AnonymousClass6> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            AnonymousClass6 anonymousClass6 = GlucoseProtocol.this.new AnonymousClass6(dVar);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // cu.p
        public final Object invoke(d0 d0Var, d<? super Unit> dVar) {
            return ((AnonymousClass6) create(d0Var, dVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            d0 d0Var = (d0) this.L$0;
            a aVar = a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseProtocol glucoseProtocol = GlucoseProtocol.this;
                this.L$0 = d0Var;
                this.label = 1;
                obj = glucoseProtocol.measurementContextFlow(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            w.C(d0Var, new b0(new g1(0, (j) obj, new AnonymousClass1(GlucoseProtocol.this, null)), new AnonymousClass2(null)));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljx/k;", "Lcom/mysugr/bluecandy/converter/racp/RacpValue;", "", "<anonymous>", "(Ljx/k;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$7", f = "GlucoseProtocol.kt", l = {86}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass7 extends i implements p {
        int label;

        public AnonymousClass7(d<? super AnonymousClass7> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            return GlucoseProtocol.this.new AnonymousClass7(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseProtocol glucoseProtocol = GlucoseProtocol.this;
                ReadWritableDescriptorSpecification<ClientCharacteristicConfigurationValue> configuration = GlucoseServiceDefinition.INSTANCE.getRecordAccessControlPoint().getConfiguration();
                ClientCharacteristicConfigurationValue clientCharacteristicConfigurationValue = new ClientCharacteristicConfigurationValue(false, true, 1, null);
                this.label = 1;
                if (glucoseProtocol.write(configuration, clientCharacteristicConfigurationValue, (d<? super Unit>) this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // cu.p
        public final Object invoke(jx.k kVar, d<? super Unit> dVar) {
            return ((AnonymousClass7) create(kVar, dVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mysugr/bluecandy/converter/racp/RacpValue;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$8", f = "GlucoseProtocol.kt", l = {88}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass8 extends i implements p {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass8(d<? super AnonymousClass8> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            AnonymousClass8 anonymousClass8 = GlucoseProtocol.this.new AnonymousClass8(dVar);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // cu.p
        public final Object invoke(RacpValue racpValue, d<? super Unit> dVar) {
            return ((AnonymousClass8) create(racpValue, dVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            RacpValue racpValue = (RacpValue) this.L$0;
            a aVar = a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseProtocol glucoseProtocol = GlucoseProtocol.this;
                this.L$0 = null;
                this.label = 1;
                if (glucoseProtocol.onRecordAccessControlPointResponse(racpValue, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljx/k;", "Lcom/mysugr/bluecandy/converter/racp/RacpValue;", "", "it", "", "<anonymous>", "(Ljx/k;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$9", f = "GlucoseProtocol.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass9 extends i implements q {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass9(d<? super AnonymousClass9> dVar) {
            super(3, dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            a aVar = a.f27981a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v1.z0(obj);
            Log.INSTANCE.logNonFatalCrash(th);
            return Unit.INSTANCE;
        }

        @Override // cu.q
        public final Object invoke(jx.k kVar, Throwable th, d<? super Unit> dVar) {
            AnonymousClass9 anonymousClass9 = new AnonymousClass9(dVar);
            anonymousClass9.L$0 = th;
            return anonymousClass9.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlucoseProtocol(DispatcherProvider dispatcherProvider) {
        super(GlucoseServiceDefinition.INSTANCE);
        kotlin.jvm.internal.q.f(dispatcherProvider, "dispatcherProvider");
        this.scope = f0.a(dispatcherProvider.getIo().plus(f0.d()));
        CompletableSharedFlow<GlucoseMeasurement> completableSharedFlow = new CompletableSharedFlow<>(64);
        this.onLiveMeasurementSharedFlow = completableSharedFlow;
        this.onLiveMeasurement = CompletableSharedFlow.asFlow$default(completableSharedFlow, null, 1, null);
        this.measurementCache = new GlucoseMeasurementCache(new GlucoseProtocol$measurementCache$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x000c  */
    public final Object emitMeasurement(GlucoseMeasurement glucoseMeasurement, d<? super Unit> dVar) {
        CompletableSharedFlow<GlucoseMeasurement> completableSharedFlow = this.currentMeasurementImport;
        if (completableSharedFlow == null) {
            completableSharedFlow = this.onLiveMeasurementSharedFlow;
        } else {
            if (!this.isImportCommandSent) {
                completableSharedFlow = null;
            }
            if (completableSharedFlow == null) {
                completableSharedFlow = this.onLiveMeasurementSharedFlow;
            }
        }
        Object objEmit = completableSharedFlow.emit(glucoseMeasurement, dVar);
        return objEmit == a.f27981a ? objEmit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r5.complete(r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object finishImport(boolean r6, qt.d<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.mysugr.bluecandy.service.glucose.GlucoseProtocol.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.mysugr.bluecandy.service.glucose.GlucoseProtocol$finishImport$1 r0 = (com.mysugr.bluecandy.service.glucose.GlucoseProtocol.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.mysugr.bluecandy.service.glucose.GlucoseProtocol$finishImport$1 r0 = new com.mysugr.bluecandy.service.glucose.GlucoseProtocol$finishImport$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            rt.a r1 = rt.a.f27981a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kh.v1.z0(r7)
            goto L64
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            boolean r6 = r0.Z$0
            kh.v1.z0(r7)
            goto L52
        L38:
            kh.v1.z0(r7)
            com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache r7 = r5.measurementCache
            r7.finish()
            r7 = 0
            r5.isImportCommandSent = r7
            com.mysugr.bluecandy.core.util.CompletableSharedFlow<com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurement> r7 = r5.currentMeasurementImport
            if (r7 == 0) goto L52
            r0.Z$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.complete(r0)
            if (r7 != r1) goto L52
            goto L63
        L52:
            r7 = 0
            r5.currentMeasurementImport = r7
            if (r6 == 0) goto L67
            com.mysugr.bluecandy.core.util.CompletableSharedFlow<com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurement> r5 = r5.onLiveMeasurementSharedFlow
            r0.Z$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.complete(r0)
            if (r5 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L67:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysugr.bluecandy.service.glucose.GlucoseProtocol.finishImport(boolean, qt.d):java.lang.Object");
    }

    private final boolean isExpectedImportResponse(RacpValue racpValue) {
        return (racpValue instanceof RacpValue.ResponseCode) && ((RacpValue.ResponseCode) racpValue).getRequestOpCode() == RacpOpCode.ReportStoredRecords;
    }

    private final boolean isImporting() {
        return this.currentMeasurementImport != null;
    }

    private final void logUnexpectedRacpResponse(RacpValue expected, RacpValue actual, boolean activeImport) {
        Log.INSTANCE.logNonFatalCrash(new Throwable("Unexpected racp response in GlucoseProtocol received.\nactiveImport=" + activeImport + "\nexpected=" + expected + "\nactual=" + actual));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object measurementContextFlow(d<? super j> dVar) throws Throwable {
        qt.k kVar = new qt.k(ea.d.p0(dVar));
        f0.z(this.scope, null, null, new GlucoseProtocol$measurementContextFlow$2$1(this, kVar, null), 3);
        Object objA = kVar.a();
        a aVar = a.f27981a;
        return objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onRecordAccessControlPointResponse(RacpValue racpValue, d<? super Unit> dVar) {
        if (isImporting() && isExpectedImportResponse(racpValue)) {
            Object objFinishImport = finishImport(false, dVar);
            return objFinishImport == a.f27981a ? objFinishImport : Unit.INSTANCE;
        }
        logUnexpectedRacpResponse(new RacpValue.ResponseCode(RacpOpCode.ReportStoredRecords, RacpResponseCode.Success), racpValue, isImporting());
        return Unit.INSTANCE;
    }

    public final j getOnLiveMeasurement() {
        return this.onLiveMeasurement;
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final j m934import(int startSequenceNumber) {
        return m933import(new RacpQuery.GreaterThanOrEqualToSequenceNumber(UInt16Kt.safeToUInt16(startSequenceNumber), null));
    }

    public final j importAll() {
        return m933import(RacpQuery.AllRecords.INSTANCE);
    }

    @Override // com.mysugr.bluecandy.api.gatt.protocol.Protocol
    public void onStart() {
        final f2 state = getState();
        w.C(this.scope, new g1(0, new j() { // from class: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$$inlined$filter$1

            /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements jx.k {
                final /* synthetic */ jx.k $this_unsafeFlow;

                /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$onStart$$inlined$filter$1$2", f = "GlucoseProtocol.kt", l = {50}, m = "emit", v = 1)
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

                public AnonymousClass2(jx.k kVar) {
                    this.$this_unsafeFlow = kVar;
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
                        jx.k kVar = this.$this_unsafeFlow;
                        if (((Protocol.State) obj) == Protocol.State.Disconnected) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (kVar.emit(obj, anonymousClass1) == aVar) {
                                return aVar;
                            }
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
            public Object collect(jx.k kVar, d dVar) {
                Object objCollect = state.collect(new AnonymousClass2(kVar), dVar);
                return objCollect == a.f27981a ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(null)));
        GlucoseServiceDefinition glucoseServiceDefinition = GlucoseServiceDefinition.INSTANCE;
        int i5 = 0;
        w.C(this.scope, new b0(new g1(i5, new b0(new AnonymousClass3(null), observeChanges(glucoseServiceDefinition.getGlucoseMeasurement())), new AnonymousClass4(null)), new AnonymousClass5(null)));
        f0.z(this.scope, null, null, new AnonymousClass6(null), 3);
        int i10 = 0;
        w.C(this.scope, new b0(new g1(i10, new b0(new AnonymousClass7(null), observeChanges(glucoseServiceDefinition.getRecordAccessControlPoint())), new AnonymousClass8(null)), new AnonymousClass9(null)));
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    private final synchronized j m933import(RacpQuery query) {
        CompletableSharedFlow<GlucoseMeasurement> completableSharedFlow;
        if (isImporting()) {
            throw new BluetoothException("Already importing", null, 2, null);
        }
        completableSharedFlow = new CompletableSharedFlow<>(64);
        this.currentMeasurementImport = completableSharedFlow;
        return completableSharedFlow.asFlow(new C02201(query, null));
    }
}
