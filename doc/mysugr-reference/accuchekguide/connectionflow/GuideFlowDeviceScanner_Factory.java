package com.mysugr.logbook.feature.glucometer.accuchekguide.connectionflow;

import com.mysugr.async.coroutine.DispatcherProvider;
import com.mysugr.bluecandy.api.scanning.LeScanner;
import com.mysugr.resources.tools.ResourceProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class GuideFlowDeviceScanner_Factory implements d {
    private final g dispatcherProvider;
    private final g leScannerProvider;
    private final g resourceProvider;

    private GuideFlowDeviceScanner_Factory(g gVar, g gVar2, g gVar3) {
        this.leScannerProvider = gVar;
        this.resourceProvider = gVar2;
        this.dispatcherProvider = gVar3;
    }

    public static GuideFlowDeviceScanner_Factory create(g gVar, g gVar2, g gVar3) {
        return new GuideFlowDeviceScanner_Factory(gVar, gVar2, gVar3);
    }

    public static GuideFlowDeviceScanner newInstance(LeScanner leScanner, ResourceProvider resourceProvider, DispatcherProvider dispatcherProvider) {
        return new GuideFlowDeviceScanner(leScanner, resourceProvider, dispatcherProvider);
    }

    @Override // kt.a
    public GuideFlowDeviceScanner get() {
        return newInstance((LeScanner) this.leScannerProvider.get(), (ResourceProvider) this.resourceProvider.get(), (DispatcherProvider) this.dispatcherProvider.get());
    }
}
