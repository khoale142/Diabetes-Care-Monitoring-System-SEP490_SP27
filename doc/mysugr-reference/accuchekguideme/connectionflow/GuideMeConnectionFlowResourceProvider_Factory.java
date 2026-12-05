package com.mysugr.logbook.feature.glucometer.accuchekguideme.connectionflow;

import com.mysugr.logbook.common.connectionflow.shared.ErrorResourceIdProvider;
import com.mysugr.logbook.common.connectionflow.shared.api.DeviceConnectionStrategyResolver;
import com.mysugr.logbook.common.connectionflow.shared.device.DefaultDeviceNameResolver;
import com.mysugr.logbook.common.device.bluetooth.DefaultBluetoothDeviceRemover;
import com.mysugr.logbook.common.legacy.userpreferences.UserPreferences;
import com.mysugr.logbook.feature.glucometer.accuchekguideme.AccuChekGuideMeFactory;
import com.mysugr.resources.tools.ResourceProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class GuideMeConnectionFlowResourceProvider_Factory implements d {
    private final g accuChekGuideMeFactoryProvider;
    private final g bluetoothDeviceRemoverProvider;
    private final g deviceConnectionStrategyResolverProvider;
    private final g deviceNameResolverProvider;
    private final g errorResourceIdProvider;
    private final g resourceProvider;
    private final g userPreferencesProvider;

    private GuideMeConnectionFlowResourceProvider_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7) {
        this.resourceProvider = gVar;
        this.userPreferencesProvider = gVar2;
        this.deviceConnectionStrategyResolverProvider = gVar3;
        this.deviceNameResolverProvider = gVar4;
        this.accuChekGuideMeFactoryProvider = gVar5;
        this.bluetoothDeviceRemoverProvider = gVar6;
        this.errorResourceIdProvider = gVar7;
    }

    public static GuideMeConnectionFlowResourceProvider_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7) {
        return new GuideMeConnectionFlowResourceProvider_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7);
    }

    public static GuideMeConnectionFlowResourceProvider newInstance(ResourceProvider resourceProvider, UserPreferences userPreferences, DeviceConnectionStrategyResolver deviceConnectionStrategyResolver, DefaultDeviceNameResolver defaultDeviceNameResolver, AccuChekGuideMeFactory accuChekGuideMeFactory, DefaultBluetoothDeviceRemover defaultBluetoothDeviceRemover, ErrorResourceIdProvider errorResourceIdProvider) {
        return new GuideMeConnectionFlowResourceProvider(resourceProvider, userPreferences, deviceConnectionStrategyResolver, defaultDeviceNameResolver, accuChekGuideMeFactory, defaultBluetoothDeviceRemover, errorResourceIdProvider);
    }

    @Override // kt.a
    public GuideMeConnectionFlowResourceProvider get() {
        return newInstance((ResourceProvider) this.resourceProvider.get(), (UserPreferences) this.userPreferencesProvider.get(), (DeviceConnectionStrategyResolver) this.deviceConnectionStrategyResolverProvider.get(), (DefaultDeviceNameResolver) this.deviceNameResolverProvider.get(), (AccuChekGuideMeFactory) this.accuChekGuideMeFactoryProvider.get(), (DefaultBluetoothDeviceRemover) this.bluetoothDeviceRemoverProvider.get(), (ErrorResourceIdProvider) this.errorResourceIdProvider.get());
    }
}
