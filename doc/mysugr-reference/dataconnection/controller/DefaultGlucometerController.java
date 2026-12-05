package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller;

import a1.u;
import com.mysugr.async.coroutine.DispatcherProvider;
import com.mysugr.bluecandy.api.gatt.controller.DeviceController;
import com.mysugr.bluecandy.api.gatt.specification.DelegatedReadOnlyProperty;
import com.mysugr.bluecandy.service.deviceinfo.DeviceInformationProtocol;
import com.mysugr.bluecandy.service.glucose.GlucoseProtocol;
import com.mysugr.logbook.common.device.api.DisconnectBehavior;
import com.mysugr.logbook.common.device.tracking.LoggingKt;
import com.mysugr.logbook.common.devicestore.api.extension.DeviceTraitExtensionsKt;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifyModelControllerAction;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifySerialNumberControllerAction;
import java.util.concurrent.CancellationException;
import ju.x;
import kh.v1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.b0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.q;
import qt.d;
import rt.a;
import st.c;
import st.e;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0094@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R$\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010)\u001a\u00020(8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controller/DefaultGlucometerController;", "Lcom/mysugr/bluecandy/api/gatt/controller/DeviceController;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifySerialNumberControllerAction;", "verifySerialNumberControllerAction", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ImportMeasurementsControllerAction;", "importMeasurementsControllerAction", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifyModelControllerAction;", "verifyModelControllerAction", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "bloodGlucoseMeterDevice", "Lcom/mysugr/async/coroutine/DispatcherProvider;", "dispatcherProvider", "<init>", "(Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifySerialNumberControllerAction;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ImportMeasurementsControllerAction;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifyModelControllerAction;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;Lcom/mysugr/async/coroutine/DispatcherProvider;)V", "", "finish", "()V", "onPerform", "(Lqt/d;)Ljava/lang/Object;", "run", "onDisconnected", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifySerialNumberControllerAction;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ImportMeasurementsControllerAction;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifyModelControllerAction;", "Lcom/mysugr/bluecandy/service/deviceinfo/DeviceInformationProtocol;", "deviceInformationProtocol$delegate", "Lcom/mysugr/bluecandy/api/gatt/specification/DelegatedReadOnlyProperty;", "getDeviceInformationProtocol", "()Lcom/mysugr/bluecandy/service/deviceinfo/DeviceInformationProtocol;", "deviceInformationProtocol", "Lcom/mysugr/bluecandy/service/glucose/GlucoseProtocol;", "glucoseProtocol$delegate", "getGlucoseProtocol", "()Lcom/mysugr/bluecandy/service/glucose/GlucoseProtocol;", "glucoseProtocol", "value", "blueCandyBgmDevice", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "getBlueCandyBgmDevice", "()Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "actionData", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "getActionData", "()Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "", "hasDisconnected", "Z", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DefaultGlucometerController extends DeviceController {
    static final /* synthetic */ x[] $$delegatedProperties;
    private final GlucometerControllerActionData actionData;
    private BlueCandyManagedGlucometerTrait blueCandyBgmDevice;

    /* JADX INFO: renamed from: deviceInformationProtocol$delegate, reason: from kotlin metadata */
    private final DelegatedReadOnlyProperty deviceInformationProtocol;

    /* JADX INFO: renamed from: glucoseProtocol$delegate, reason: from kotlin metadata */
    private final DelegatedReadOnlyProperty glucoseProtocol;
    private boolean hasDisconnected;
    private final ImportMeasurementsControllerAction importMeasurementsControllerAction;
    private final VerifyModelControllerAction verifyModelControllerAction;
    private final VerifySerialNumberControllerAction verifySerialNumberControllerAction;

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController$onPerform$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController", f = "DefaultGlucometerController.kt", l = {47}, m = "onPerform$suspendImpl", v = 1)
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultGlucometerController.onPerform$suspendImpl(DefaultGlucometerController.this, (d<? super Unit>) this);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController", f = "DefaultGlucometerController.kt", l = {61, 63, 65}, m = "run$suspendImpl", v = 1)
    public static final class C07071 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07071(d<? super C07071> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultGlucometerController.run$suspendImpl(DefaultGlucometerController.this, this);
        }
    }

    static {
        b0 b0Var = new b0(DefaultGlucometerController.class, "deviceInformationProtocol", "getDeviceInformationProtocol()Lcom/mysugr/bluecandy/service/deviceinfo/DeviceInformationProtocol;", 0);
        m0 m0Var = l0.f21765a;
        $$delegatedProperties = new x[]{m0Var.g(b0Var), u.x(DefaultGlucometerController.class, "glucoseProtocol", "getGlucoseProtocol()Lcom/mysugr/bluecandy/service/glucose/GlucoseProtocol;", 0, m0Var)};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultGlucometerController(VerifySerialNumberControllerAction verifySerialNumberControllerAction, ImportMeasurementsControllerAction importMeasurementsControllerAction, VerifyModelControllerAction verifyModelControllerAction, BlueCandyManagedGlucometerTrait bloodGlucoseMeterDevice, DispatcherProvider dispatcherProvider) {
        super(dispatcherProvider, null, 2, 0 == true ? 1 : 0);
        q.f(verifySerialNumberControllerAction, "verifySerialNumberControllerAction");
        q.f(importMeasurementsControllerAction, "importMeasurementsControllerAction");
        q.f(verifyModelControllerAction, "verifyModelControllerAction");
        q.f(bloodGlucoseMeterDevice, "bloodGlucoseMeterDevice");
        q.f(dispatcherProvider, "dispatcherProvider");
        this.verifySerialNumberControllerAction = verifySerialNumberControllerAction;
        this.importMeasurementsControllerAction = importMeasurementsControllerAction;
        this.verifyModelControllerAction = verifyModelControllerAction;
        this.deviceInformationProtocol = requiredProtocol(new DeviceInformationProtocol());
        this.glucoseProtocol = requiredProtocol(new GlucoseProtocol(dispatcherProvider));
        this.blueCandyBgmDevice = bloodGlucoseMeterDevice;
        this.actionData = new GlucometerControllerActionData(null, false, 3, null);
    }

    private final DeviceInformationProtocol getDeviceInformationProtocol() {
        return (DeviceInformationProtocol) this.deviceInformationProtocol.getValue(this, $$delegatedProperties[0]);
    }

    private final GlucoseProtocol getGlucoseProtocol() {
        return (GlucoseProtocol) this.glucoseProtocol.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object onPerform$suspendImpl(DefaultGlucometerController defaultGlucometerController, d<? super Unit> dVar) {
        AnonymousClass1 anonymousClass1;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i5 = anonymousClass1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i5 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = defaultGlucometerController.new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = defaultGlucometerController.new AnonymousClass1(dVar);
        }
        Object obj = anonymousClass1.result;
        a aVar = a.f27981a;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                v1.z0(obj);
                LoggingKt.setControllerStateInfo("start");
                anonymousClass1.L$0 = defaultGlucometerController;
                anonymousClass1.label = 1;
                if (defaultGlucometerController.run(anonymousClass1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                defaultGlucometerController = (DefaultGlucometerController) anonymousClass1.L$0;
                v1.z0(obj);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof CancellationException)) {
                LoggingKt.logControllerException(DeviceTraitExtensionsKt.device(defaultGlucometerController.blueCandyBgmDevice).getModelIdentifier().getId(), e10);
            }
        } finally {
            defaultGlucometerController.finish();
            LoggingKt.setControllerStateInfo("end");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (r1.run(r2, r3, r4, r5, r6) == r0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object run$suspendImpl(com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController r9, qt.d<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController.C07071
            if (r0 == 0) goto L14
            r0 = r10
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController$run$1 r0 = (com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController.C07071) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController$run$1 r0 = new com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController$run$1
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            rt.a r0 = rt.a.f27981a
            int r1 = r6.label
            r7 = 3
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L4b
            if (r1 == r2) goto L43
            if (r1 == r8) goto L3b
            if (r1 != r7) goto L33
            java.lang.Object r9 = r6.L$0
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController r9 = (com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController) r9
            kh.v1.z0(r10)
            goto L9b
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            java.lang.Object r9 = r6.L$0
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController r9 = (com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController) r9
            kh.v1.z0(r10)
            goto L81
        L43:
            java.lang.Object r9 = r6.L$0
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController r9 = (com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController) r9
            kh.v1.z0(r10)
            goto L68
        L4b:
            kh.v1.z0(r10)
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifySerialNumberControllerAction r1 = r9.verifySerialNumberControllerAction
            r10 = r2
            com.mysugr.bluecandy.service.deviceinfo.DeviceInformationProtocol r2 = r9.getDeviceInformationProtocol()
            com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait r3 = r9.blueCandyBgmDevice
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData r4 = r9.actionData
            gx.d0 r5 = r9.getScope()
            r6.L$0 = r9
            r6.label = r10
            java.lang.Object r10 = r1.run(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L68
            goto L9a
        L68:
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction r1 = r9.importMeasurementsControllerAction
            com.mysugr.bluecandy.service.glucose.GlucoseProtocol r2 = r9.getGlucoseProtocol()
            com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait r3 = r9.blueCandyBgmDevice
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData r4 = r9.actionData
            gx.d0 r5 = r9.getScope()
            r6.L$0 = r9
            r6.label = r8
            java.lang.Object r10 = r1.run(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L81
            goto L9a
        L81:
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifyModelControllerAction r1 = r9.verifyModelControllerAction
            com.mysugr.bluecandy.service.deviceinfo.DeviceInformationProtocol r2 = r9.getDeviceInformationProtocol()
            com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait r3 = r9.blueCandyBgmDevice
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData r4 = r9.actionData
            gx.d0 r5 = r9.getScope()
            r9 = 0
            r6.L$0 = r9
            r6.label = r7
            java.lang.Object r9 = r1.run(r2, r3, r4, r5, r6)
            if (r9 != r0) goto L9b
        L9a:
            return r0
        L9b:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController.run$suspendImpl(com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController, qt.d):java.lang.Object");
    }

    public final void finish() {
        LoggingKt.setControllerStateInfo("finish");
        if (this.blueCandyBgmDevice.getDisconnectBehaviour() != DisconnectBehavior.DisconnectOnFinish || this.hasDisconnected) {
            return;
        }
        disconnect();
    }

    public final GlucometerControllerActionData getActionData() {
        return this.actionData;
    }

    public final BlueCandyManagedGlucometerTrait getBlueCandyBgmDevice() {
        return this.blueCandyBgmDevice;
    }

    @Override // com.mysugr.bluecandy.api.gatt.controller.DeviceController
    public void onDisconnected() {
        this.hasDisconnected = true;
    }

    @Override // com.mysugr.bluecandy.api.gatt.controller.DeviceController
    public Object onPerform(d<? super Unit> dVar) {
        return onPerform$suspendImpl(this, dVar);
    }

    public Object run(d<? super Unit> dVar) {
        return run$suspendImpl(this, dVar);
    }
}
