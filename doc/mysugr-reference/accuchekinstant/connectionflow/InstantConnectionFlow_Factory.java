package com.mysugr.logbook.feature.glucometer.accuchekinstant.connectionflow;

import com.mysugr.logbook.common.connectionflow.shared.ConnectionFlowStateMachine;
import com.mysugr.logbook.common.connectionflow.shared.coordinator.ConfigurationCoordinator;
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
public final class InstantConnectionFlow_Factory implements d {
    private final g commonResourceProvider;
    private final g configurationCoordinatorProvider;
    private final g glucometerResourceProvider;
    private final g leBondingCoordinatorProvider;
    private final g overviewCoordinatorProvider;
    private final g resourceProvider;
    private final g scanCoordinatorProvider;
    private final g stateMachineProvider;
    private final g successCoordinatorProvider;

    private InstantConnectionFlow_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8, g gVar9) {
        this.overviewCoordinatorProvider = gVar;
        this.scanCoordinatorProvider = gVar2;
        this.configurationCoordinatorProvider = gVar3;
        this.leBondingCoordinatorProvider = gVar4;
        this.successCoordinatorProvider = gVar5;
        this.stateMachineProvider = gVar6;
        this.commonResourceProvider = gVar7;
        this.glucometerResourceProvider = gVar8;
        this.resourceProvider = gVar9;
    }

    public static InstantConnectionFlow_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8, g gVar9) {
        return new InstantConnectionFlow_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9);
    }

    public static InstantConnectionFlow newInstance(DeviceOverviewCoordinator deviceOverviewCoordinator, ScanCoordinator scanCoordinator, ConfigurationCoordinator configurationCoordinator, LeBondingCoordinator leBondingCoordinator, SuccessCoordinator successCoordinator, ConnectionFlowStateMachine connectionFlowStateMachine, CommonDeviceConnectionFlowResourceProvider commonDeviceConnectionFlowResourceProvider, GlucometerConnectionFlowResourceProvider glucometerConnectionFlowResourceProvider, InstantConnectionFlowResourceProvider instantConnectionFlowResourceProvider) {
        return new InstantConnectionFlow(deviceOverviewCoordinator, scanCoordinator, configurationCoordinator, leBondingCoordinator, successCoordinator, connectionFlowStateMachine, commonDeviceConnectionFlowResourceProvider, glucometerConnectionFlowResourceProvider, instantConnectionFlowResourceProvider);
    }

    @Override // kt.a
    public InstantConnectionFlow get() {
        return newInstance((DeviceOverviewCoordinator) this.overviewCoordinatorProvider.get(), (ScanCoordinator) this.scanCoordinatorProvider.get(), (ConfigurationCoordinator) this.configurationCoordinatorProvider.get(), (LeBondingCoordinator) this.leBondingCoordinatorProvider.get(), (SuccessCoordinator) this.successCoordinatorProvider.get(), (ConnectionFlowStateMachine) this.stateMachineProvider.get(), (CommonDeviceConnectionFlowResourceProvider) this.commonResourceProvider.get(), (GlucometerConnectionFlowResourceProvider) this.glucometerResourceProvider.get(), (InstantConnectionFlowResourceProvider) this.resourceProvider.get());
    }
}
