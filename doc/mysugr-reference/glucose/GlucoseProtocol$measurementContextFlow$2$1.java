package com.mysugr.bluecandy.service.glucose;

import com.mysugr.bluecandy.api.BluetoothException;
import com.mysugr.bluecandy.api.gatt.dataconverters.ClientCharacteristicConfigurationValue;
import com.mysugr.bluecandy.api.gatt.specification.NotifiableCharacteristicSpecification;
import com.mysugr.bluecandy.api.gatt.specification.ReadWritableDescriptorSpecification;
import com.mysugr.bluecandy.api.gatt.specification.ServiceDefinition;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext;
import cu.p;
import gx.d0;
import jx.j;
import jx.k;
import jx.s1;
import kh.v1;
import kotlin.Metadata;
import kotlin.Unit;
import qt.d;
import rt.a;
import st.e;
import st.i;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgx/d0;", "", "<anonymous>", "(Lgx/d0;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$measurementContextFlow$2$1", f = "GlucoseProtocol.kt", l = {101}, m = "invokeSuspend", v = 1)
public final class GlucoseProtocol$measurementContextFlow$2$1 extends i implements p {
    final /* synthetic */ d<j> $continuation;
    int label;
    final /* synthetic */ GlucoseProtocol this$0;

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$measurementContextFlow$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/mysugr/bluecandy/api/gatt/specification/NotifiableCharacteristicSpecification;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$measurementContextFlow$2$1$1", f = "GlucoseProtocol.kt", l = {104}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass1 extends i implements p {
        final /* synthetic */ d<j> $continuation;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ GlucoseProtocol this$0;

        /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$measurementContextFlow$2$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljx/k;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "", "<anonymous>", "(Ljx/k;)V"}, k = 3, mv = {2, 2, 0})
        @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseProtocol$measurementContextFlow$2$1$1$1", f = "GlucoseProtocol.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class C00051 extends i implements p {
            final /* synthetic */ BluetoothException $e;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00051(BluetoothException bluetoothException, d<? super C00051> dVar) {
                super(2, dVar);
                this.$e = bluetoothException;
            }

            @Override // st.a
            public final d<Unit> create(Object obj, d<?> dVar) {
                return new C00051(this.$e, dVar);
            }

            @Override // st.a
            public final Object invokeSuspend(Object obj) throws BluetoothException {
                a aVar = a.f27981a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
                throw new BluetoothException("Error during writing ClientCharacteristicConfiguration for GlucoseMeasurementContext", this.$e);
            }

            @Override // cu.p
            public final Object invoke(k kVar, d<? super Unit> dVar) {
                return ((C00051) create(kVar, dVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(GlucoseProtocol glucoseProtocol, d<? super j> dVar, d<? super AnonymousClass1> dVar2) {
            super(2, dVar2);
            this.this$0 = glucoseProtocol;
            this.$continuation = dVar;
        }

        @Override // st.a
        public final d<Unit> create(Object obj, d<?> dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$continuation, dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // cu.p
        public final Object invoke(NotifiableCharacteristicSpecification<GlucoseMeasurementContext> notifiableCharacteristicSpecification, d<? super Unit> dVar) {
            return ((AnonymousClass1) create(notifiableCharacteristicSpecification, dVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            NotifiableCharacteristicSpecification notifiableCharacteristicSpecification = (NotifiableCharacteristicSpecification) this.L$0;
            a aVar = a.f27981a;
            int i5 = this.label;
            try {
                if (i5 == 0) {
                    v1.z0(obj);
                    GlucoseProtocol glucoseProtocol = this.this$0;
                    ReadWritableDescriptorSpecification<ClientCharacteristicConfigurationValue> configuration = notifiableCharacteristicSpecification.getConfiguration();
                    ClientCharacteristicConfigurationValue clientCharacteristicConfigurationValue = new ClientCharacteristicConfigurationValue(true, false, 2, null);
                    this.L$0 = notifiableCharacteristicSpecification;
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
                this.$continuation.resumeWith(this.this$0.observeChanges(notifiableCharacteristicSpecification));
            } catch (BluetoothException e10) {
                this.$continuation.resumeWith(new s1(new C00051(e10, null)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GlucoseProtocol$measurementContextFlow$2$1(GlucoseProtocol glucoseProtocol, d<? super j> dVar, d<? super GlucoseProtocol$measurementContextFlow$2$1> dVar2) {
        super(2, dVar2);
        this.this$0 = glucoseProtocol;
        this.$continuation = dVar;
    }

    @Override // st.a
    public final d<Unit> create(Object obj, d<?> dVar) {
        return new GlucoseProtocol$measurementContextFlow$2$1(this.this$0, this.$continuation, dVar);
    }

    @Override // cu.p
    public final Object invoke(d0 d0Var, d<? super Unit> dVar) {
        return ((GlucoseProtocol$measurementContextFlow$2$1) create(d0Var, dVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // st.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f27981a;
        int i5 = this.label;
        if (i5 == 0) {
            v1.z0(obj);
            GlucoseProtocol glucoseProtocol = this.this$0;
            ServiceDefinition.OptionalCharacteristic<NotifiableCharacteristicSpecification<GlucoseMeasurementContext>> glucoseMeasurementContext = GlucoseServiceDefinition.INSTANCE.getGlucoseMeasurementContext();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$continuation, null);
            final d<j> dVar = this.$continuation;
            cu.a aVar2 = new cu.a() { // from class: com.mysugr.bluecandy.service.glucose.GlucoseProtocol$measurementContextFlow$2$1.2
                @Override // cu.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m935invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m935invoke() {
                    dVar.resumeWith(jx.i.f20665a);
                }
            };
            this.label = 1;
            if (glucoseProtocol.ifPresent(glucoseMeasurementContext, anonymousClass1, aVar2, this) == aVar) {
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
