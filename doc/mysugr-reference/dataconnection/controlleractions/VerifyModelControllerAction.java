package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import com.mysugr.bluecandy.api.gatt.protocol.Protocol;
import com.mysugr.bluecandy.roche.device.metainfo.RocheGlucometerId;
import com.mysugr.bluecandy.service.deviceinfo.DeviceInformationProtocol;
import com.mysugr.bluecandy.service.deviceinfo.systemid.SystemId;
import com.mysugr.logbook.common.device.api.Device;
import com.mysugr.logbook.common.device.tracking.LoggingKt;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import com.mysugr.monitoring.log.Log;
import gx.d0;
import kh.v1;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import qt.d;
import rt.a;
import st.c;
import st.e;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u000e\u001a\u00020\n\"\u0004\b\u0000\u0010\u0004\"\u000e\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00028\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifyModelControllerAction;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerAction;", "<init>", "()V", "TDefinition", "Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;", "TProtocol", "protocol", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "blueCandyBgmDevice", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "actionData", "Lgx/d0;", "scope", "run", "(Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;Lgx/d0;Lqt/d;)Ljava/lang/Object;", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VerifyModelControllerAction implements GlucometerControllerAction {

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifyModelControllerAction$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifyModelControllerAction", f = "VerifyModelControllerAction.kt", l = {26, 43, 44}, m = "run", v = 1)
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
            return VerifyModelControllerAction.this.run(null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerAction
    public <TDefinition, TProtocol extends Protocol<TDefinition>> Object run(TProtocol tprotocol, BlueCandyManagedGlucometerTrait blueCandyManagedGlucometerTrait, GlucometerControllerActionData glucometerControllerActionData, d0 d0Var, d<? super GlucometerControllerActionData> dVar) {
        AnonymousClass1 anonymousClass1;
        DeviceInformationProtocol deviceInformationProtocol;
        BlueCandyManagedGlucometerTrait blueCandyManagedGlucometerTrait2;
        GlucometerControllerActionData glucometerControllerActionData2;
        String str;
        Object modelNumber;
        String str2;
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
        Object systemId = anonymousClass1.result;
        a aVar = a.f27981a;
        int i10 = anonymousClass1.label;
        boolean zIsGuideMe = true;
        if (i10 == 0) {
            v1.z0(systemId);
            q.d(tprotocol, "null cannot be cast to non-null type com.mysugr.bluecandy.service.deviceinfo.DeviceInformationProtocol");
            deviceInformationProtocol = (DeviceInformationProtocol) tprotocol;
            q.d(blueCandyManagedGlucometerTrait, "null cannot be cast to non-null type com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice");
            LoggingKt.setControllerStateInfo("VerifyModelControllerAction");
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = blueCandyManagedGlucometerTrait;
            anonymousClass1.L$2 = glucometerControllerActionData;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = deviceInformationProtocol;
            anonymousClass1.label = 1;
            systemId = deviceInformationProtocol.readSystemId(anonymousClass1);
            if (systemId != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            deviceInformationProtocol = (DeviceInformationProtocol) anonymousClass1.L$4;
            glucometerControllerActionData = (GlucometerControllerActionData) anonymousClass1.L$2;
            blueCandyManagedGlucometerTrait = (BlueCandyManagedGlucometerTrait) anonymousClass1.L$1;
            v1.z0(systemId);
        } else {
            if (i10 == 2) {
                deviceInformationProtocol = (DeviceInformationProtocol) anonymousClass1.L$4;
                glucometerControllerActionData2 = (GlucometerControllerActionData) anonymousClass1.L$2;
                blueCandyManagedGlucometerTrait2 = (BlueCandyManagedGlucometerTrait) anonymousClass1.L$1;
                v1.z0(systemId);
                str = (String) systemId;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = blueCandyManagedGlucometerTrait2;
                anonymousClass1.L$2 = glucometerControllerActionData2;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = str;
                anonymousClass1.label = 3;
                modelNumber = deviceInformationProtocol.readModelNumber(anonymousClass1);
                if (modelNumber != aVar) {
                    str2 = str;
                    systemId = modelNumber;
                }
                return aVar;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$6;
            glucometerControllerActionData2 = (GlucometerControllerActionData) anonymousClass1.L$2;
            blueCandyManagedGlucometerTrait2 = (BlueCandyManagedGlucometerTrait) anonymousClass1.L$1;
            v1.z0(systemId);
        }
        Log log = Log.INSTANCE;
        log.setValue("expected id", ((Device) blueCandyManagedGlucometerTrait2).getModelIdentifier().getId());
        log.setValue("actual id", str2 + " / " + ((String) systemId));
        log.logNonFatalCrash(new Throwable("Crosspaired device detected"));
        return glucometerControllerActionData2;
        SystemId systemId2 = (SystemId) systemId;
        String id2 = ((Device) blueCandyManagedGlucometerTrait).getModelIdentifier().getId();
        switch (id2.hashCode()) {
            case -2086837611:
                if (id2.equals(RocheGlucometerId.ACCU_CHEK_GUIDE_ME)) {
                    zIsGuideMe = VerifyModelControllerActionKt.isGuideMe(systemId2);
                }
                break;
            case -502525246:
                if (id2.equals(RocheGlucometerId.ACCU_CHEK_INSTANT)) {
                    zIsGuideMe = VerifyModelControllerActionKt.isInstant(systemId2);
                }
                break;
            case 1327889499:
                if (id2.equals(RocheGlucometerId.RELI_ON_PLATINUM)) {
                    zIsGuideMe = VerifyModelControllerActionKt.isInstant(systemId2);
                }
                break;
            case 1575480349:
                if (id2.equals(RocheGlucometerId.ACCU_CHEK_GUIDE)) {
                    zIsGuideMe = VerifyModelControllerActionKt.isGuide(systemId2);
                }
                break;
            case 1626124214:
                if (id2.equals(RocheGlucometerId.EXACTA_GLANCE)) {
                    zIsGuideMe = VerifyModelControllerActionKt.isInstant(systemId2);
                }
                break;
        }
        glucometerControllerActionData.setModelVerified(zIsGuideMe);
        if (glucometerControllerActionData.getModelVerified()) {
            return glucometerControllerActionData;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = blueCandyManagedGlucometerTrait;
        anonymousClass1.L$2 = glucometerControllerActionData;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = deviceInformationProtocol;
        anonymousClass1.L$5 = null;
        anonymousClass1.label = 2;
        systemId = deviceInformationProtocol.readManufacturerName(anonymousClass1);
        if (systemId != aVar) {
            GlucometerControllerActionData glucometerControllerActionData3 = glucometerControllerActionData;
            blueCandyManagedGlucometerTrait2 = blueCandyManagedGlucometerTrait;
            glucometerControllerActionData2 = glucometerControllerActionData3;
            str = (String) systemId;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = blueCandyManagedGlucometerTrait2;
            anonymousClass1.L$2 = glucometerControllerActionData2;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.L$5 = null;
            anonymousClass1.L$6 = str;
            anonymousClass1.label = 3;
            modelNumber = deviceInformationProtocol.readModelNumber(anonymousClass1);
            if (modelNumber != aVar) {
                str2 = str;
                systemId = modelNumber;
                Log log2 = Log.INSTANCE;
                log2.setValue("expected id", ((Device) blueCandyManagedGlucometerTrait2).getModelIdentifier().getId());
                log2.setValue("actual id", str2 + " / " + ((String) systemId));
                log2.logNonFatalCrash(new Throwable("Crosspaired device detected"));
                return glucometerControllerActionData2;
            }
        }
        return aVar;
    }
}
