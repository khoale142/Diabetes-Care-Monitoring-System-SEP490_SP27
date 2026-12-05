package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controller;

import com.mysugr.async.coroutine.DispatcherProvider;
import com.mysugr.bluecandy.rpc.fragmentation.CommandFragmenter;
import com.mysugr.bluecandy.rpc.fragmentation.CommandReassembler;
import com.mysugr.logbook.common.devicestore.api.DeviceStore;
import com.mysugr.logbook.common.enabledfeature.api.EnabledFeatureProvider;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ExecuteRpcOperationsControllerAction;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.ImportMeasurementsControllerAction;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifyModelControllerAction;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions.VerifySerialNumberControllerAction;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class GlucometerControllerFactory_Factory implements d {
    private final g commandFragmenterProvider;
    private final g commandReassemblerProvider;
    private final g deviceStoreProvider;
    private final g dispatcherProvider;
    private final g enabledFeatureProvider;
    private final g executeRpcOperationsControllerActionProvider;
    private final g importMeasurementsControllerActionProvider;
    private final g verifyModelControllerActionProvider;
    private final g verifySerialNumberControllerActionProvider;

    private GlucometerControllerFactory_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8, g gVar9) {
        this.deviceStoreProvider = gVar;
        this.enabledFeatureProvider = gVar2;
        this.verifySerialNumberControllerActionProvider = gVar3;
        this.importMeasurementsControllerActionProvider = gVar4;
        this.verifyModelControllerActionProvider = gVar5;
        this.executeRpcOperationsControllerActionProvider = gVar6;
        this.dispatcherProvider = gVar7;
        this.commandFragmenterProvider = gVar8;
        this.commandReassemblerProvider = gVar9;
    }

    public static GlucometerControllerFactory_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8, g gVar9) {
        return new GlucometerControllerFactory_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9);
    }

    public static GlucometerControllerFactory newInstance(DeviceStore deviceStore, EnabledFeatureProvider enabledFeatureProvider, VerifySerialNumberControllerAction verifySerialNumberControllerAction, ImportMeasurementsControllerAction importMeasurementsControllerAction, VerifyModelControllerAction verifyModelControllerAction, ExecuteRpcOperationsControllerAction executeRpcOperationsControllerAction, DispatcherProvider dispatcherProvider, CommandFragmenter commandFragmenter, CommandReassembler commandReassembler) {
        return new GlucometerControllerFactory(deviceStore, enabledFeatureProvider, verifySerialNumberControllerAction, importMeasurementsControllerAction, verifyModelControllerAction, executeRpcOperationsControllerAction, dispatcherProvider, commandFragmenter, commandReassembler);
    }

    @Override // kt.a
    public GlucometerControllerFactory get() {
        return newInstance((DeviceStore) this.deviceStoreProvider.get(), (EnabledFeatureProvider) this.enabledFeatureProvider.get(), (VerifySerialNumberControllerAction) this.verifySerialNumberControllerActionProvider.get(), (ImportMeasurementsControllerAction) this.importMeasurementsControllerActionProvider.get(), (VerifyModelControllerAction) this.verifyModelControllerActionProvider.get(), (ExecuteRpcOperationsControllerAction) this.executeRpcOperationsControllerActionProvider.get(), (DispatcherProvider) this.dispatcherProvider.get(), (CommandFragmenter) this.commandFragmenterProvider.get(), (CommandReassembler) this.commandReassemblerProvider.get());
    }
}
