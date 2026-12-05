package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller;

import com.mysugr.async.coroutine.DispatcherProvider;
import com.mysugr.bluecandy.api.gatt.specification.DelegatedReadOnlyProperty;
import com.mysugr.bluecandy.rpc.fragmentation.CommandFragmenter;
import com.mysugr.bluecandy.rpc.fragmentation.CommandReassembler;
import com.mysugr.bluecandy.rpc.fragmentation.RpcFragmentationProtocol;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifyModelControllerAction;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifySerialNumberControllerAction;
import ju.x;
import kotlin.Metadata;
import kotlin.jvm.internal.b0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.q;
import qt.d;
import st.c;
import st.e;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controller/RpcGlucometerController;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controller/DefaultGlucometerController;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifySerialNumberControllerAction;", "verifySerialNumberControllerAction", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ImportMeasurementsControllerAction;", "importMeasurementsControllerAction", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifyModelControllerAction;", "verifyModelControllerAction", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ExecuteRpcOperationsControllerAction;", "executeRpcOperationsControllerAction", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "bloodGlucoseMeterDevice", "Lcom/mysugr/async/coroutine/DispatcherProvider;", "dispatcherProvider", "Lcom/mysugr/bluecandy/rpc/fragmentation/CommandFragmenter;", "commandFragmenter", "Lcom/mysugr/bluecandy/rpc/fragmentation/CommandReassembler;", "commandReassembler", "<init>", "(Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifySerialNumberControllerAction;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ImportMeasurementsControllerAction;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/VerifyModelControllerAction;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ExecuteRpcOperationsControllerAction;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;Lcom/mysugr/async/coroutine/DispatcherProvider;Lcom/mysugr/bluecandy/rpc/fragmentation/CommandFragmenter;Lcom/mysugr/bluecandy/rpc/fragmentation/CommandReassembler;)V", "", "run", "(Lqt/d;)Ljava/lang/Object;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ExecuteRpcOperationsControllerAction;", "Lcom/mysugr/bluecandy/rpc/fragmentation/RpcFragmentationProtocol;", "rpcFragmentationProtocol$delegate", "Lcom/mysugr/bluecandy/api/gatt/specification/DelegatedReadOnlyProperty;", "getRpcFragmentationProtocol", "()Lcom/mysugr/bluecandy/rpc/fragmentation/RpcFragmentationProtocol;", "rpcFragmentationProtocol", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RpcGlucometerController extends DefaultGlucometerController {
    static final /* synthetic */ x[] $$delegatedProperties = {l0.f21765a.g(new b0(RpcGlucometerController.class, "rpcFragmentationProtocol", "getRpcFragmentationProtocol()Lcom/mysugr/bluecandy/rpc/fragmentation/RpcFragmentationProtocol;", 0))};
    private final ExecuteRpcOperationsControllerAction executeRpcOperationsControllerAction;

    /* JADX INFO: renamed from: rpcFragmentationProtocol$delegate, reason: from kotlin metadata */
    private final DelegatedReadOnlyProperty rpcFragmentationProtocol;

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.RpcGlucometerController$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.RpcGlucometerController", f = "RpcGlucometerController.kt", l = {36, 37}, m = "run", v = 1)
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RpcGlucometerController.this.run(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RpcGlucometerController(VerifySerialNumberControllerAction verifySerialNumberControllerAction, ImportMeasurementsControllerAction importMeasurementsControllerAction, VerifyModelControllerAction verifyModelControllerAction, ExecuteRpcOperationsControllerAction executeRpcOperationsControllerAction, BlueCandyManagedGlucometerTrait bloodGlucoseMeterDevice, DispatcherProvider dispatcherProvider, CommandFragmenter commandFragmenter, CommandReassembler commandReassembler) {
        super(verifySerialNumberControllerAction, importMeasurementsControllerAction, verifyModelControllerAction, bloodGlucoseMeterDevice, dispatcherProvider);
        q.f(verifySerialNumberControllerAction, "verifySerialNumberControllerAction");
        q.f(importMeasurementsControllerAction, "importMeasurementsControllerAction");
        q.f(verifyModelControllerAction, "verifyModelControllerAction");
        q.f(executeRpcOperationsControllerAction, "executeRpcOperationsControllerAction");
        q.f(bloodGlucoseMeterDevice, "bloodGlucoseMeterDevice");
        q.f(dispatcherProvider, "dispatcherProvider");
        q.f(commandFragmenter, "commandFragmenter");
        q.f(commandReassembler, "commandReassembler");
        this.executeRpcOperationsControllerAction = executeRpcOperationsControllerAction;
        this.rpcFragmentationProtocol = requiredProtocol(new RpcFragmentationProtocol(commandFragmenter, commandReassembler));
    }

    private final RpcFragmentationProtocol getRpcFragmentationProtocol() {
        return (RpcFragmentationProtocol) this.rpcFragmentationProtocol.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r1.run(r2, r3, r4, r5, r6) == r0) goto L22;
     */
    @Override // com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.DefaultGlucometerController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object run(qt.d<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.RpcGlucometerController.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r8
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.RpcGlucometerController$run$1 r0 = (com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.RpcGlucometerController.AnonymousClass1) r0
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
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.RpcGlucometerController$run$1 r0 = new com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.RpcGlucometerController$run$1
            r0.<init>(r8)
            goto L12
        L1a:
            java.lang.Object r8 = r6.result
            rt.a r0 = rt.a.f27981a
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kh.v1.z0(r8)
            goto L60
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kh.v1.z0(r8)
            goto L44
        L38:
            kh.v1.z0(r8)
            r6.label = r3
            java.lang.Object r8 = super.run(r6)
            if (r8 != r0) goto L44
            goto L5f
        L44:
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction r1 = r7.executeRpcOperationsControllerAction
            r8 = r2
            com.mysugr.bluecandy.rpc.fragmentation.RpcFragmentationProtocol r2 = r7.getRpcFragmentationProtocol()
            com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait r3 = r7.getBlueCandyBgmDevice()
            com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData r4 = r7.getActionData()
            gx.d0 r5 = r7.getScope()
            r6.label = r8
            java.lang.Object r7 = r1.run(r2, r3, r4, r5, r6)
            if (r7 != r0) goto L60
        L5f:
            return r0
        L60:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller.RpcGlucometerController.run(qt.d):java.lang.Object");
    }
}
