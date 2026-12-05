package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import com.mysugr.bluecandy.api.gatt.protocol.Protocol;
import com.mysugr.bluecandy.rpc.protocol.RpcCommandDataConverter;
import com.mysugr.logbook.common.rpc.api.commands.RpcCommandConverterFactory;
import com.mysugr.logbook.common.rpc.api.communication.Authenticator;
import com.mysugr.logbook.common.rpc.api.deviceoperation.DeviceOperationHolder;
import com.mysugr.logbook.common.rpc.api.key.KeyChallengeSigner;
import com.mysugr.logbook.common.rpc.api.key.KeyHolder;
import com.mysugr.logbook.common.rpc.api.utils.RPCStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import qt.d;
import st.c;
import st.e;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u001c\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u0012\"\u000e\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u0015\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$¨\u0006%"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/ExecuteRpcOperationsControllerAction;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerAction;", "Lcom/mysugr/bluecandy/rpc/protocol/RpcCommandDataConverter;", "commandDataConverter", "Lcom/mysugr/logbook/common/rpc/api/commands/RpcCommandConverterFactory;", "commandConverterFactory", "Lcom/mysugr/logbook/common/rpc/api/key/KeyHolder;", "keyHolder", "Lcom/mysugr/logbook/common/rpc/api/key/KeyChallengeSigner;", "keyChallengeSigner", "Lcom/mysugr/logbook/common/rpc/api/communication/Authenticator;", "authenticator", "Lcom/mysugr/logbook/common/rpc/api/deviceoperation/DeviceOperationHolder;", "deviceOperationHolder", "Lcom/mysugr/logbook/common/rpc/api/utils/RPCStatus;", "rpcStatus", "<init>", "(Lcom/mysugr/bluecandy/rpc/protocol/RpcCommandDataConverter;Lcom/mysugr/logbook/common/rpc/api/commands/RpcCommandConverterFactory;Lcom/mysugr/logbook/common/rpc/api/key/KeyHolder;Lcom/mysugr/logbook/common/rpc/api/key/KeyChallengeSigner;Lcom/mysugr/logbook/common/rpc/api/communication/Authenticator;Lcom/mysugr/logbook/common/rpc/api/deviceoperation/DeviceOperationHolder;Lcom/mysugr/logbook/common/rpc/api/utils/RPCStatus;)V", "TDefinition", "Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;", "TProtocol", "protocol", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "blueCandyBgmDevice", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "actionData", "Lgx/d0;", "scope", "run", "(Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;Lgx/d0;Lqt/d;)Ljava/lang/Object;", "Lcom/mysugr/bluecandy/rpc/protocol/RpcCommandDataConverter;", "Lcom/mysugr/logbook/common/rpc/api/commands/RpcCommandConverterFactory;", "Lcom/mysugr/logbook/common/rpc/api/key/KeyHolder;", "Lcom/mysugr/logbook/common/rpc/api/key/KeyChallengeSigner;", "Lcom/mysugr/logbook/common/rpc/api/communication/Authenticator;", "Lcom/mysugr/logbook/common/rpc/api/deviceoperation/DeviceOperationHolder;", "Lcom/mysugr/logbook/common/rpc/api/utils/RPCStatus;", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExecuteRpcOperationsControllerAction implements GlucometerControllerAction {
    private final Authenticator authenticator;
    private final RpcCommandConverterFactory commandConverterFactory;
    private final RpcCommandDataConverter commandDataConverter;
    private final DeviceOperationHolder deviceOperationHolder;
    private final KeyChallengeSigner keyChallengeSigner;
    private final KeyHolder keyHolder;
    private final RPCStatus rpcStatus;

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction", f = "ExecuteRpcOperationsControllerAction.kt", l = {52, 59, 61, 62, 63, 64}, m = "run", v = 1)
    public static final class AnonymousClass1<TDefinition, TProtocol extends Protocol<TDefinition>> extends c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecuteRpcOperationsControllerAction.this.run(null, null, null, null, this);
        }
    }

    public ExecuteRpcOperationsControllerAction(RpcCommandDataConverter commandDataConverter, RpcCommandConverterFactory commandConverterFactory, KeyHolder keyHolder, KeyChallengeSigner keyChallengeSigner, Authenticator authenticator, DeviceOperationHolder deviceOperationHolder, RPCStatus rpcStatus) {
        q.f(commandDataConverter, "commandDataConverter");
        q.f(commandConverterFactory, "commandConverterFactory");
        q.f(keyHolder, "keyHolder");
        q.f(keyChallengeSigner, "keyChallengeSigner");
        q.f(authenticator, "authenticator");
        q.f(deviceOperationHolder, "deviceOperationHolder");
        q.f(rpcStatus, "rpcStatus");
        this.commandDataConverter = commandDataConverter;
        this.commandConverterFactory = commandConverterFactory;
        this.keyHolder = keyHolder;
        this.keyChallengeSigner = keyChallengeSigner;
        this.authenticator = authenticator;
        this.deviceOperationHolder = deviceOperationHolder;
        this.rpcStatus = rpcStatus;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0180 A[Catch: all -> 0x0055, PHI: r1 r3 r4 r10 r11 r12
      0x0180: PHI (r1v22 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol) = 
      (r1v8 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
      (r1v19 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
      (r1v24 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
     binds: [B:45:0x017b, B:58:0x020b, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0180: PHI (r3v29 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData) = 
      (r3v7 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
      (r3v26 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
      (r3v35 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
     binds: [B:45:0x017b, B:58:0x020b, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0180: PHI (r4v21 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait) = 
      (r4v5 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
      (r4v18 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
      (r4v23 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
     binds: [B:45:0x017b, B:58:0x020b, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0180: PHI (r10v23 int) = (r10v11 int), (r10v19 int), (r10v24 int) binds: [B:45:0x017b, B:58:0x020b, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0180: PHI (r11v20 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction) = 
      (r11v6 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
      (r11v17 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
      (r11v22 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
     binds: [B:45:0x017b, B:58:0x020b, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0180: PHI (r12v20 java.lang.String) = (r12v3 java.lang.String), (r12v17 java.lang.String), (r12v22 java.lang.String) binds: [B:45:0x017b, B:58:0x020b, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x0055, blocks: (B:14:0x0050, B:46:0x0180, B:49:0x01a0, B:51:0x01a8, B:54:0x01c6, B:57:0x01e6, B:60:0x020e, B:24:0x00b0, B:27:0x00d7), top: B:77:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x019f  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a0 A[Catch: all -> 0x0055, PHI: r1 r3 r4 r10 r11 r12 r14
      0x01a0: PHI (r1v21 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol) = 
      (r1v13 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
      (r1v22 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
     binds: [B:27:0x00d7, B:47:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r3v28 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData) = 
      (r3v15 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
      (r3v29 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
     binds: [B:27:0x00d7, B:47:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r4v20 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait) = 
      (r4v7 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
      (r4v21 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
     binds: [B:27:0x00d7, B:47:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r10v21 int) = (r10v15 int), (r10v23 int) binds: [B:27:0x00d7, B:47:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r11v19 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction) = 
      (r11v11 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
      (r11v20 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
     binds: [B:27:0x00d7, B:47:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r12v19 java.lang.String) = (r12v11 java.lang.String), (r12v20 java.lang.String) binds: [B:27:0x00d7, B:47:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r14v17 java.lang.Object) = (r14v1 java.lang.Object), (r14v23 java.lang.Object) binds: [B:27:0x00d7, B:47:0x019d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0055, blocks: (B:14:0x0050, B:46:0x0180, B:49:0x01a0, B:51:0x01a8, B:54:0x01c6, B:57:0x01e6, B:60:0x020e, B:24:0x00b0, B:27:0x00d7), top: B:77:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01a8 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:14:0x0050, B:46:0x0180, B:49:0x01a0, B:51:0x01a8, B:54:0x01c6, B:57:0x01e6, B:60:0x020e, B:24:0x00b0, B:27:0x00d7), top: B:77:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c6 A[Catch: all -> 0x0055, PHI: r1 r3 r4 r10 r11 r12 r14
      0x01c6: PHI (r1v20 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol) = 
      (r1v15 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
      (r1v21 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
     binds: [B:24:0x00b0, B:52:0x01c3] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r3v27 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData) = 
      (r3v21 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
      (r3v28 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
     binds: [B:24:0x00b0, B:52:0x01c3] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r4v19 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait) = 
      (r4v9 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
      (r4v20 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
     binds: [B:24:0x00b0, B:52:0x01c3] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r10v20 int) = (r10v16 int), (r10v21 int) binds: [B:24:0x00b0, B:52:0x01c3] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r11v18 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction) = 
      (r11v13 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
      (r11v19 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
     binds: [B:24:0x00b0, B:52:0x01c3] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r12v18 java.lang.String) = (r12v13 java.lang.String), (r12v19 java.lang.String) binds: [B:24:0x00b0, B:52:0x01c3] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r14v15 java.lang.Object) = (r14v1 java.lang.Object), (r14v21 java.lang.Object) binds: [B:24:0x00b0, B:52:0x01c3] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0055, blocks: (B:14:0x0050, B:46:0x0180, B:49:0x01a0, B:51:0x01a8, B:54:0x01c6, B:57:0x01e6, B:60:0x020e, B:24:0x00b0, B:27:0x00d7), top: B:77:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e6 A[Catch: all -> 0x0055, PHI: r1 r3 r4 r10 r11 r12 r14
      0x01e6: PHI (r1v19 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol) = 
      (r1v18 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
      (r1v20 com.mysugr.logbook.common.rpc.api.communication.RpcProtocol)
     binds: [B:20:0x0081, B:55:0x01e3] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r3v26 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData) = 
      (r3v25 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
      (r3v27 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData)
     binds: [B:20:0x0081, B:55:0x01e3] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r4v18 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait) = 
      (r4v17 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
      (r4v19 com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait)
     binds: [B:20:0x0081, B:55:0x01e3] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r10v19 int) = (r10v17 int), (r10v20 int) binds: [B:20:0x0081, B:55:0x01e3] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r11v17 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction) = 
      (r11v16 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
      (r11v18 com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction)
     binds: [B:20:0x0081, B:55:0x01e3] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r12v17 java.lang.String) = (r12v16 java.lang.String), (r12v18 java.lang.String) binds: [B:20:0x0081, B:55:0x01e3] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r14v12 com.mysugr.logbook.common.rpc.api.deviceoperation.DeviceOperation) = 
      (r14v11 com.mysugr.logbook.common.rpc.api.deviceoperation.DeviceOperation)
      (r14v16 com.mysugr.logbook.common.rpc.api.deviceoperation.DeviceOperation)
     binds: [B:20:0x0081, B:55:0x01e3] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0055, blocks: (B:14:0x0050, B:46:0x0180, B:49:0x01a0, B:51:0x01a8, B:54:0x01c6, B:57:0x01e6, B:60:0x020e, B:24:0x00b0, B:27:0x00d7), top: B:77:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x020b -> B:46:0x0180). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerAction
    public <TDefinition, TProtocol extends com.mysugr.bluecandy.api.gatt.protocol.Protocol<TDefinition>> java.lang.Object run(TProtocol r10, com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait r11, com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData r12, gx.d0 r13, qt.d<? super com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData> r14) {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction.run(com.mysugr.bluecandy.api.gatt.protocol.Protocol, com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait, com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.GlucometerControllerActionData, gx.d0, qt.d):java.lang.Object");
    }
}
