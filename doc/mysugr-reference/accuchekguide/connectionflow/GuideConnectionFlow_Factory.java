package com.mysugr.logbook.feature.glucometer.accuchekguide.connectionflow;

import com.mysugr.logbook.common.connectionflow.shared.ConnectionFlowStateMachine;
import com.mysugr.logbook.common.connectionflow.shared.coordinator.DeviceOverviewCoordinator;
import com.mysugr.logbook.common.connectionflow.shared.coordinator.LeBondingCoordinator;
import com.mysugr.logbook.common.connectionflow.shared.coordinator.ScanCoordinator;
import com.mysugr.logbook.common.connectionflow.shared.coordinator.SuccessCoordinator;
import com.mysugr.logbook.common.connectionflow.shared.device.CommonDeviceConnectionFlowResourceProvider;
import com.mysugr.logbook.common.connectionflow.shared.device.glucometer.GlucometerConnectionFlowResourceProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class GuideConnectionFlow_Factory implements d {
    private final g commonResourceProvider;
    private final g glucometerResourceProvider;
    private final g leBondingCoordinatorProvider;
    private final g overviewCoordinatorProvider;
    private final g resourceProvider;
    private final g scanCoordinatorProvider;
    private final g stateMachineProvider;
    private final g successCoordinatorProvider;

    private GuideConnectionFlow_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8) {
        this.overviewCoordinatorProvider = gVar;
        this.scanCoordinatorProvider = gVar2;
        this.leBondingCoordinatorProvider = gVar3;
        this.successCoordinatorProvider = gVar4;
        this.stateMachineProvider = gVar5;
        this.commonResourceProvider = gVar6;
        this.glucometerResourceProvider = gVar7;
        this.resourceProvider = gVar8;
    }

    public static GuideConnectionFlow_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8) {
        return new GuideConnectionFlow_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8);
    }

    public static GuideConnectionFlow newInstance(DeviceOverviewCoordinator deviceOverviewCoordinator, ScanCoordinator scanCoordinator, LeBondingCoordinator leBondingCoordinator, SuccessCoordinator successCoordinator, ConnectionFlowStateMachine connectionFlowStateMachine, CommonDeviceConnectionFlowResourceProvider commonDeviceConnectionFlowResourceProvider, GlucometerConnectionFlowResourceProvider glucometerConnectionFlowResourceProvider, GuideConnectionFlowResourceProvider guideConnectionFlowResourceProvider) {
        return new GuideConnectionFlow(deviceOverviewCoordinator, scanCoordinator, leBondingCoordinator, successCoordinator, connectionFlowStateMachine, commonDeviceConnectionFlowResourceProvider, glucometerConnectionFlowResourceProvider, guideConnectionFlowResourceProvider);
    }

    @Override // kt.a
    public GuideConnectionFlow get() {
        return newInstance((DeviceOverviewCoordinator) this.overviewCoordinatorProvider.get(), (ScanCoordinator) this.scanCoordinatorProvider.get(), (LeBondingCoordinator) this.leBondingCoordinatorProvider.get(), (SuccessCoordinator) this.successCoordinatorProvider.get(), (ConnectionFlowStateMachine) this.stateMachineProvider.get(), (CommonDeviceConnectionFlowResourceProvider) this.commonResourceProvider.get(), (GlucometerConnectionFlowResourceProvider) this.glucometerResourceProvider.get(), (GuideConnectionFlowResourceProvider) this.resourceProvider.get());
    }
}
