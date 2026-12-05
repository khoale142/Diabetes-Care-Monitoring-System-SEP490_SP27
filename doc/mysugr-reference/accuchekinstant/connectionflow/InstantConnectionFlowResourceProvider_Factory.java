package com.mysugr.logbook.feature.glucometer.accuchekinstant.connectionflow;

import com.mysugr.logbook.common.connectionflow.shared.ErrorResourceIdProvider;
import com.mysugr.logbook.common.connectionflow.shared.api.DeviceConnectionStrategyResolver;
import com.mysugr.logbook.common.connectionflow.shared.device.DefaultDeviceNameResolver;
import com.mysugr.logbook.common.connectionflow.shared.device.glucometer.RPCConfigurationResolver;
import com.mysugr.logbook.common.device.bluetooth.DefaultBluetoothDeviceRemover;
import com.mysugr.logbook.common.legacy.userpreferences.UserPreferences;
import com.mysugr.logbook.feature.glucometer.accuchekinstant.AccuChekInstantFactory;
import com.mysugr.resources.tools.ResourceProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class InstantConnectionFlowResourceProvider_Factory implements d {
    private final g accuChekInstantFactoryProvider;
    private final g bluetoothDeviceRemoverProvider;
    private final g deviceConnectionStrategyResolverProvider;
    private final g deviceNameResolverProvider;
    private final g errorResourceIdProvider;
    private final g resourceProvider;
    private final g rpcConfigurationResolverProvider;
    private final g userPreferencesProvider;

    private InstantConnectionFlowResourceProvider_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8) {
        this.resourceProvider = gVar;
        this.userPreferencesProvider = gVar2;
        this.deviceConnectionStrategyResolverProvider = gVar3;
        this.deviceNameResolverProvider = gVar4;
        this.accuChekInstantFactoryProvider = gVar5;
        this.bluetoothDeviceRemoverProvider = gVar6;
        this.errorResourceIdProvider = gVar7;
        this.rpcConfigurationResolverProvider = gVar8;
    }

    public static InstantConnectionFlowResourceProvider_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8) {
        return new InstantConnectionFlowResourceProvider_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8);
    }

    public static InstantConnectionFlowResourceProvider newInstance(ResourceProvider resourceProvider, UserPreferences userPreferences, DeviceConnectionStrategyResolver deviceConnectionStrategyResolver, DefaultDeviceNameResolver defaultDeviceNameResolver, AccuChekInstantFactory accuChekInstantFactory, DefaultBluetoothDeviceRemover defaultBluetoothDeviceRemover, ErrorResourceIdProvider errorResourceIdProvider, RPCConfigurationResolver rPCConfigurationResolver) {
        return new InstantConnectionFlowResourceProvider(resourceProvider, userPreferences, deviceConnectionStrategyResolver, defaultDeviceNameResolver, accuChekInstantFactory, defaultBluetoothDeviceRemover, errorResourceIdProvider, rPCConfigurationResolver);
    }

    @Override // kt.a
    public InstantConnectionFlowResourceProvider get() {
        return newInstance((ResourceProvider) this.resourceProvider.get(), (UserPreferences) this.userPreferencesProvider.get(), (DeviceConnectionStrategyResolver) this.deviceConnectionStrategyResolverProvider.get(), (DefaultDeviceNameResolver) this.deviceNameResolverProvider.get(), (AccuChekInstantFactory) this.accuChekInstantFactoryProvider.get(), (DefaultBluetoothDeviceRemover) this.bluetoothDeviceRemoverProvider.get(), (ErrorResourceIdProvider) this.errorResourceIdProvider.get(), (RPCConfigurationResolver) this.rpcConfigurationResolverProvider.get());
    }
}
