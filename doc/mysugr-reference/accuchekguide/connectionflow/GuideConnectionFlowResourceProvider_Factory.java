package com.mysugr.logbook.feature.glucometer.accuchekguide.connectionflow;

import com.mysugr.logbook.common.connectionflow.shared.ErrorResourceIdProvider;
import com.mysugr.logbook.common.connectionflow.shared.api.DeviceConnectionStrategyResolver;
import com.mysugr.logbook.common.connectionflow.shared.device.DefaultDeviceNameResolver;
import com.mysugr.logbook.common.device.bluetooth.DefaultBluetoothDeviceRemover;
import com.mysugr.logbook.common.glucometer.ordering.GlucometerOrderUseCase;
import com.mysugr.logbook.common.legacy.userpreferences.UserPreferences;
import com.mysugr.logbook.feature.glucometer.accuchekguide.AccuChekGuideFactory;
import com.mysugr.resources.tools.ResourceProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class GuideConnectionFlowResourceProvider_Factory implements d {
    private final g accuChekGuideFactoryProvider;
    private final g bluetoothDeviceRemoverProvider;
    private final g deviceConnectionStrategyResolverProvider;
    private final g deviceNameResolverProvider;
    private final g errorResourceIdProvider;
    private final g glucometerOrderUseCaseProvider;
    private final g resourceProvider;
    private final g userPreferencesProvider;

    private GuideConnectionFlowResourceProvider_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8) {
        this.resourceProvider = gVar;
        this.userPreferencesProvider = gVar2;
        this.deviceConnectionStrategyResolverProvider = gVar3;
        this.deviceNameResolverProvider = gVar4;
        this.accuChekGuideFactoryProvider = gVar5;
        this.bluetoothDeviceRemoverProvider = gVar6;
        this.errorResourceIdProvider = gVar7;
        this.glucometerOrderUseCaseProvider = gVar8;
    }

    public static GuideConnectionFlowResourceProvider_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8) {
        return new GuideConnectionFlowResourceProvider_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8);
    }

    public static GuideConnectionFlowResourceProvider newInstance(ResourceProvider resourceProvider, UserPreferences userPreferences, DeviceConnectionStrategyResolver deviceConnectionStrategyResolver, DefaultDeviceNameResolver defaultDeviceNameResolver, AccuChekGuideFactory accuChekGuideFactory, DefaultBluetoothDeviceRemover defaultBluetoothDeviceRemover, ErrorResourceIdProvider errorResourceIdProvider, GlucometerOrderUseCase glucometerOrderUseCase) {
        return new GuideConnectionFlowResourceProvider(resourceProvider, userPreferences, deviceConnectionStrategyResolver, defaultDeviceNameResolver, accuChekGuideFactory, defaultBluetoothDeviceRemover, errorResourceIdProvider, glucometerOrderUseCase);
    }

    @Override // kt.a
    public GuideConnectionFlowResourceProvider get() {
        return newInstance((ResourceProvider) this.resourceProvider.get(), (UserPreferences) this.userPreferencesProvider.get(), (DeviceConnectionStrategyResolver) this.deviceConnectionStrategyResolverProvider.get(), (DefaultDeviceNameResolver) this.deviceNameResolverProvider.get(), (AccuChekGuideFactory) this.accuChekGuideFactoryProvider.get(), (DefaultBluetoothDeviceRemover) this.bluetoothDeviceRemoverProvider.get(), (ErrorResourceIdProvider) this.errorResourceIdProvider.get(), (GlucometerOrderUseCase) this.glucometerOrderUseCaseProvider.get());
    }
}
