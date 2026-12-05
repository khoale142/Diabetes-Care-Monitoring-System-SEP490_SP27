package com.mysugr.logbook.feature.glucometer.accuchekinstant.connectionflow;

import com.mysugr.async.coroutine.DispatcherProvider;
import com.mysugr.bluecandy.api.scanning.LeScanner;
import com.mysugr.resources.tools.ResourceProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class InstantFlowDeviceScanner_Factory implements d {
    private final g dispatcherProvider;
    private final g leScannerProvider;
    private final g resourceProvider;

    private InstantFlowDeviceScanner_Factory(g gVar, g gVar2, g gVar3) {
        this.leScannerProvider = gVar;
        this.resourceProvider = gVar2;
        this.dispatcherProvider = gVar3;
    }

    public static InstantFlowDeviceScanner_Factory create(g gVar, g gVar2, g gVar3) {
        return new InstantFlowDeviceScanner_Factory(gVar, gVar2, gVar3);
    }

    public static InstantFlowDeviceScanner newInstance(LeScanner leScanner, ResourceProvider resourceProvider, DispatcherProvider dispatcherProvider) {
        return new InstantFlowDeviceScanner(leScanner, resourceProvider, dispatcherProvider);
    }

    @Override // kt.a
    public InstantFlowDeviceScanner get() {
        return newInstance((LeScanner) this.leScannerProvider.get(), (ResourceProvider) this.resourceProvider.get(), (DispatcherProvider) this.dispatcherProvider.get());
    }
}
