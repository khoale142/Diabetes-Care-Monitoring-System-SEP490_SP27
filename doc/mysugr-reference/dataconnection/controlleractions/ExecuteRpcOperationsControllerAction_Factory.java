package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import com.mysugr.bluecandy.rpc.protocol.RpcCommandDataConverter;
import com.mysugr.logbook.common.rpc.api.commands.RpcCommandConverterFactory;
import com.mysugr.logbook.common.rpc.api.communication.Authenticator;
import com.mysugr.logbook.common.rpc.api.deviceoperation.DeviceOperationHolder;
import com.mysugr.logbook.common.rpc.api.key.KeyChallengeSigner;
import com.mysugr.logbook.common.rpc.api.key.KeyHolder;
import com.mysugr.logbook.common.rpc.api.utils.RPCStatus;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecuteRpcOperationsControllerAction_Factory implements d {
    private final g authenticatorProvider;
    private final g commandConverterFactoryProvider;
    private final g commandDataConverterProvider;
    private final g deviceOperationHolderProvider;
    private final g keyChallengeSignerProvider;
    private final g keyHolderProvider;
    private final g rpcStatusProvider;

    private ExecuteRpcOperationsControllerAction_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7) {
        this.commandDataConverterProvider = gVar;
        this.commandConverterFactoryProvider = gVar2;
        this.keyHolderProvider = gVar3;
        this.keyChallengeSignerProvider = gVar4;
        this.authenticatorProvider = gVar5;
        this.deviceOperationHolderProvider = gVar6;
        this.rpcStatusProvider = gVar7;
    }

    public static ExecuteRpcOperationsControllerAction_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7) {
        return new ExecuteRpcOperationsControllerAction_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7);
    }

    public static ExecuteRpcOperationsControllerAction newInstance(RpcCommandDataConverter rpcCommandDataConverter, RpcCommandConverterFactory rpcCommandConverterFactory, KeyHolder keyHolder, KeyChallengeSigner keyChallengeSigner, Authenticator authenticator, DeviceOperationHolder deviceOperationHolder, RPCStatus rPCStatus) {
        return new ExecuteRpcOperationsControllerAction(rpcCommandDataConverter, rpcCommandConverterFactory, keyHolder, keyChallengeSigner, authenticator, deviceOperationHolder, rPCStatus);
    }

    @Override // kt.a
    public ExecuteRpcOperationsControllerAction get() {
        return newInstance((RpcCommandDataConverter) this.commandDataConverterProvider.get(), (RpcCommandConverterFactory) this.commandConverterFactoryProvider.get(), (KeyHolder) this.keyHolderProvider.get(), (KeyChallengeSigner) this.keyChallengeSignerProvider.get(), (Authenticator) this.authenticatorProvider.get(), (DeviceOperationHolder) this.deviceOperationHolderProvider.get(), (RPCStatus) this.rpcStatusProvider.get());
    }
}
