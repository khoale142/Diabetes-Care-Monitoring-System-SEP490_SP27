package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import com.mysugr.logbook.common.devicestore.api.DeviceStore;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class VerifySerialNumberControllerAction_Factory implements d {
    private final g deviceStoreProvider;

    private VerifySerialNumberControllerAction_Factory(g gVar) {
        this.deviceStoreProvider = gVar;
    }

    public static VerifySerialNumberControllerAction_Factory create(g gVar) {
        return new VerifySerialNumberControllerAction_Factory(gVar);
    }

    public static VerifySerialNumberControllerAction newInstance(DeviceStore deviceStore) {
        return new VerifySerialNumberControllerAction(deviceStore);
    }

    @Override // kt.a
    public VerifySerialNumberControllerAction get() {
        return newInstance((DeviceStore) this.deviceStoreProvider.get());
    }
}
