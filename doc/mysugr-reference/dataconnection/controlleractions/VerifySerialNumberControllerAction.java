package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import a9.z;
import com.mysugr.bluecandy.api.gatt.protocol.Protocol;
import com.mysugr.bluecandy.service.deviceinfo.DeviceInformationProtocol;
import com.mysugr.logbook.common.device.api.Device;
import com.mysugr.logbook.common.device.api.DeviceId;
import com.mysugr.logbook.common.device.tracking.LoggingKt;
import com.mysugr.logbook.common.devicestore.api.DeviceStore;
import com.mysugr.logbook.common.devicestore.api.extension.DeviceTraitExtensionsKt;
import com.mysugr.logbook.common.devicestore.api.filter.DeviceTraitOperation;
import com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import com.mysugr.logbook.feature.cgm.generic.revocation.b;
import com.mysugr.ui.components.graph.android.MySugrGraphView;
import gx.d0;
import kh.v1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.q;
import qt.d;
import rt.a;
import st.c;
import st.e;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJF\u0010\u0017\u001a\u00020\u0013\"\u0004\b\u0000\u0010\r\"\u000e\b\u0001\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifySerialNumberControllerAction;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerAction;", "Lcom/mysugr/logbook/common/devicestore/api/DeviceStore;", "deviceStore", "<init>", "(Lcom/mysugr/logbook/common/devicestore/api/DeviceStore;)V", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseMeterDevice;", "bloodGlucoseMeterDevice", "", "serialNumber", "", "saveSerialNumber", "(Lcom/mysugr/logbook/common/devicestore/api/DeviceStore;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseMeterDevice;Ljava/lang/String;Lqt/d;)Ljava/lang/Object;", "TDefinition", "Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;", "TProtocol", "protocol", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "blueCandyBgmDevice", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "actionData", "Lgx/d0;", "scope", "run", "(Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;Lgx/d0;Lqt/d;)Ljava/lang/Object;", "Lcom/mysugr/logbook/common/devicestore/api/DeviceStore;", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VerifySerialNumberControllerAction implements GlucometerControllerAction {
    private final DeviceStore deviceStore;

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifySerialNumberControllerAction$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifySerialNumberControllerAction", f = "VerifySerialNumberControllerAction.kt", l = {MySugrGraphView.DEFAULT_STYLE_CACHE_SIZE, 36}, m = "run", v = 1)
    public static final class AnonymousClass1<TDefinition, TProtocol extends Protocol<TDefinition>> extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VerifySerialNumberControllerAction.this.run(null, null, null, null, this);
        }
    }

    public VerifySerialNumberControllerAction(DeviceStore deviceStore) {
        q.f(deviceStore, "deviceStore");
        this.deviceStore = deviceStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveSerialNumber(DeviceStore deviceStore, BloodGlucoseMeterDevice bloodGlucoseMeterDevice, String str, d<? super Unit> dVar) {
        Object objSaveSingle = new DeviceTraitOperation(deviceStore, null, BloodGlucoseMeterDevice.class, new b(bloodGlucoseMeterDevice, 10), 2, null).saveSingle(new z(str, 25), dVar);
        return objSaveSingle == a.f27981a ? objSaveSingle : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean saveSerialNumber$lambda$0(BloodGlucoseMeterDevice bloodGlucoseMeterDevice, BloodGlucoseMeterDevice it) {
        q.f(it, "it");
        return DeviceId.m2955equalsimpl0(it.mo2773getStoreIdr7sCFAQ(), DeviceTraitExtensionsKt.device(bloodGlucoseMeterDevice).mo2773getStoreIdr7sCFAQ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveSerialNumber$lambda$1(String str, BloodGlucoseMeterDevice it) {
        q.f(it, "it");
        it.setSerialNumber(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerAction
    public <TDefinition, TProtocol extends Protocol<TDefinition>> Object run(TProtocol tprotocol, BlueCandyManagedGlucometerTrait blueCandyManagedGlucometerTrait, GlucometerControllerActionData glucometerControllerActionData, d0 d0Var, d<? super GlucometerControllerActionData> dVar) {
        AnonymousClass1 anonymousClass1;
        String str;
        GlucometerControllerActionData glucometerControllerActionData2;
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
        Object serialNumber = anonymousClass1.result;
        Object obj = a.f27981a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            v1.z0(serialNumber);
            LoggingKt.setControllerStateInfo("VerifySerialNumberControllerAction");
            q.d(tprotocol, "null cannot be cast to non-null type com.mysugr.bluecandy.service.deviceinfo.DeviceInformationProtocol");
            q.d(blueCandyManagedGlucometerTrait, "null cannot be cast to non-null type com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice");
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = blueCandyManagedGlucometerTrait;
            anonymousClass1.L$2 = glucometerControllerActionData;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 1;
            serialNumber = ((DeviceInformationProtocol) tprotocol).readSerialNumber(anonymousClass1);
            if (serialNumber != obj) {
            }
            return obj;
        }
        if (i10 == 1) {
            glucometerControllerActionData = (GlucometerControllerActionData) anonymousClass1.L$2;
            blueCandyManagedGlucometerTrait = (BlueCandyManagedGlucometerTrait) anonymousClass1.L$1;
            v1.z0(serialNumber);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$6;
            glucometerControllerActionData2 = (GlucometerControllerActionData) anonymousClass1.L$2;
            v1.z0(serialNumber);
        }
        glucometerControllerActionData2.setSerialNumber(str);
        return glucometerControllerActionData2;
        String strSanitize = blueCandyManagedGlucometerTrait.getSerialSanitizer().sanitize((String) serialNumber);
        Device device = (Device) blueCandyManagedGlucometerTrait;
        if (device.getSerialNumber() != null) {
            if (q.b(device.getSerialNumber(), strSanitize)) {
                glucometerControllerActionData.setSerialNumber(strSanitize);
                return glucometerControllerActionData;
            }
            LoggingKt.logNoImportChangedSerialNumber(device.getModelIdentifier().getId());
            return glucometerControllerActionData;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = glucometerControllerActionData;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.L$5 = null;
        anonymousClass1.L$6 = strSanitize;
        anonymousClass1.label = 2;
        if (saveSerialNumber(this.deviceStore, (BloodGlucoseMeterDevice) blueCandyManagedGlucometerTrait, strSanitize, anonymousClass1) != obj) {
            str = strSanitize;
            glucometerControllerActionData2 = glucometerControllerActionData;
            glucometerControllerActionData2.setSerialNumber(str);
            return glucometerControllerActionData2;
        }
        return obj;
    }
}
