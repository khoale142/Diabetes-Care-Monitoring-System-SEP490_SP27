package com.mysugr.logbook.feature.glucometer.accuchekinstant.connectionflow;

import com.mysugr.logbook.common.connectionflow.shared.ErrorResourceIdProvider;
import com.mysugr.logbook.common.connectionflow.shared.api.DeviceConnectionStrategy;
import com.mysugr.logbook.common.connectionflow.shared.api.DeviceConnectionStrategyResolver;
import com.mysugr.logbook.common.connectionflow.shared.device.DefaultDeviceNameResolver;
import com.mysugr.logbook.common.connectionflow.shared.device.glucometer.RPCConfigurationResolver;
import com.mysugr.logbook.common.connectionflow.shared.ui.bonding.BondingViewFlowRes;
import com.mysugr.logbook.common.connectionflow.shared.ui.configuration.ConfigurationFlowRes;
import com.mysugr.logbook.common.connectionflow.shared.ui.device.disconnect.DisconnectDeviceFlowRes;
import com.mysugr.logbook.common.connectionflow.shared.ui.device.overview.DeviceOverviewBodyItem;
import com.mysugr.logbook.common.connectionflow.shared.ui.device.overview.DeviceOverviewFlowRes;
import com.mysugr.logbook.common.connectionflow.shared.ui.device.overview.DeviceOverviewImageType;
import com.mysugr.logbook.common.connectionflow.shared.ui.scanning.ScanMode;
import com.mysugr.logbook.common.connectionflow.shared.ui.scanning.ScanViewFlowRes;
import com.mysugr.logbook.common.device.api.Device;
import com.mysugr.logbook.common.device.api.NoOrderUseCase;
import com.mysugr.logbook.common.device.bluetooth.DefaultBluetoothDeviceRemover;
import com.mysugr.logbook.common.legacy.userpreferences.UserPreferences;
import com.mysugr.logbook.common.legacy.userpreferences.UserPreferencesExtensionsKt;
import com.mysugr.logbook.feature.glucometer.accuchekinstant.AccuChekInstantDeviceModel;
import com.mysugr.logbook.feature.glucometer.accuchekinstant.AccuChekInstantFactory;
import com.mysugr.logbook.feature.glucometer.accuchekinstant.R;
import com.mysugr.resources.tools.ResourceProvider;
import com.mysugr.ui.components.instructionview.api.InstructionList;
import com.mysugr.ui.components.instructionview.api.InstructionListKt;
import ea.d;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import wk.b;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\u0018\u0000 )2\u00020\u0001:\u0001)BI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0006\u0010 \u001a\u00020!J#\u0010\"\u001a\u00020#2\b\b\u0001\u0010$\u001a\u00020\u001d2\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0002\u0010&J\u0012\u0010'\u001a\u00020(2\b\b\u0001\u0010$\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/accuchekinstant/connectionflow/InstantConnectionFlowResourceProvider;", "", "resourceProvider", "Lcom/mysugr/resources/tools/ResourceProvider;", "userPreferences", "Lcom/mysugr/logbook/common/legacy/userpreferences/UserPreferences;", "deviceConnectionStrategyResolver", "Lcom/mysugr/logbook/common/connectionflow/shared/api/DeviceConnectionStrategyResolver;", "deviceNameResolver", "Lcom/mysugr/logbook/common/connectionflow/shared/device/DefaultDeviceNameResolver;", "accuChekInstantFactory", "Lcom/mysugr/logbook/feature/glucometer/accuchekinstant/AccuChekInstantFactory;", "bluetoothDeviceRemover", "Lcom/mysugr/logbook/common/device/bluetooth/DefaultBluetoothDeviceRemover;", "errorResourceIdProvider", "Lcom/mysugr/logbook/common/connectionflow/shared/ErrorResourceIdProvider;", "rpcConfigurationResolver", "Lcom/mysugr/logbook/common/connectionflow/shared/device/glucometer/RPCConfigurationResolver;", "<init>", "(Lcom/mysugr/resources/tools/ResourceProvider;Lcom/mysugr/logbook/common/legacy/userpreferences/UserPreferences;Lcom/mysugr/logbook/common/connectionflow/shared/api/DeviceConnectionStrategyResolver;Lcom/mysugr/logbook/common/connectionflow/shared/device/DefaultDeviceNameResolver;Lcom/mysugr/logbook/feature/glucometer/accuchekinstant/AccuChekInstantFactory;Lcom/mysugr/logbook/common/device/bluetooth/DefaultBluetoothDeviceRemover;Lcom/mysugr/logbook/common/connectionflow/shared/ErrorResourceIdProvider;Lcom/mysugr/logbook/common/connectionflow/shared/device/glucometer/RPCConfigurationResolver;)V", "createOverviewFlowRes", "Lcom/mysugr/logbook/common/connectionflow/shared/ui/device/overview/DeviceOverviewFlowRes;", "createDisconnectDeviceFlowRes", "Lcom/mysugr/logbook/common/connectionflow/shared/ui/device/disconnect/DisconnectDeviceFlowRes;", "createScanFlowRes", "Lcom/mysugr/logbook/common/connectionflow/shared/ui/scanning/ScanViewFlowRes;", "createBondingFlowRes", "Lcom/mysugr/logbook/common/connectionflow/shared/ui/bonding/BondingViewFlowRes;", "getDeviceImage", "", "createScanInstructionsList", "Lcom/mysugr/ui/components/instructionview/api/InstructionList;", "createConfigurationResource", "Lcom/mysugr/logbook/common/connectionflow/shared/ui/configuration/ConfigurationFlowRes;", "getString", "", "res", "formatArg", "(ILjava/lang/Integer;)Ljava/lang/String;", "getMarkdown", "", "Companion", "logbook-android.feature.glucometer.glucometer-accuchek-instant_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InstantConnectionFlowResourceProvider {
    public static final String INSTANT_FACTORY_ID = "instant_factory";
    private final AccuChekInstantFactory accuChekInstantFactory;
    private final DefaultBluetoothDeviceRemover bluetoothDeviceRemover;
    private final DeviceConnectionStrategyResolver deviceConnectionStrategyResolver;
    private final DefaultDeviceNameResolver deviceNameResolver;
    private final ErrorResourceIdProvider errorResourceIdProvider;
    private final ResourceProvider resourceProvider;
    private final RPCConfigurationResolver rpcConfigurationResolver;
    private final UserPreferences userPreferences;

    public InstantConnectionFlowResourceProvider(ResourceProvider resourceProvider, UserPreferences userPreferences, DeviceConnectionStrategyResolver deviceConnectionStrategyResolver, DefaultDeviceNameResolver deviceNameResolver, AccuChekInstantFactory accuChekInstantFactory, DefaultBluetoothDeviceRemover bluetoothDeviceRemover, ErrorResourceIdProvider errorResourceIdProvider, RPCConfigurationResolver rpcConfigurationResolver) {
        q.f(resourceProvider, "resourceProvider");
        q.f(userPreferences, "userPreferences");
        q.f(deviceConnectionStrategyResolver, "deviceConnectionStrategyResolver");
        q.f(deviceNameResolver, "deviceNameResolver");
        q.f(accuChekInstantFactory, "accuChekInstantFactory");
        q.f(bluetoothDeviceRemover, "bluetoothDeviceRemover");
        q.f(errorResourceIdProvider, "errorResourceIdProvider");
        q.f(rpcConfigurationResolver, "rpcConfigurationResolver");
        this.resourceProvider = resourceProvider;
        this.userPreferences = userPreferences;
        this.deviceConnectionStrategyResolver = deviceConnectionStrategyResolver;
        this.deviceNameResolver = deviceNameResolver;
        this.accuChekInstantFactory = accuChekInstantFactory;
        this.bluetoothDeviceRemover = bluetoothDeviceRemover;
        this.errorResourceIdProvider = errorResourceIdProvider;
        this.rpcConfigurationResolver = rpcConfigurationResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int createOverviewFlowRes$lambda$0(Device it) {
        q.f(it, "it");
        return R.drawable.ic_akku_chek_instant_outline;
    }

    private final InstructionList createScanInstructionsList() {
        return InstructionListKt.numberedBulletInstructionsOf(true, getMarkdown(com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_scanning_instructions_accu_chek_instant_step_1), getMarkdown(com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_scanning_instructions_accu_chek_instant_step_2));
    }

    private final int getDeviceImage() {
        return UserPreferencesExtensionsKt.hasUserSetMgDlUnit(this.userPreferences) ? R.drawable.device_accu_chek_instant_mgdl : R.drawable.device_accu_chek_instant_mmol;
    }

    private final CharSequence getMarkdown(int res) {
        return this.resourceProvider.getMarkdown(res);
    }

    private final String getString(int res, Integer formatArg) {
        if (formatArg == null) {
            return this.resourceProvider.getString(res);
        }
        ResourceProvider resourceProvider = this.resourceProvider;
        return resourceProvider.getString(res, resourceProvider.getString(formatArg.intValue()));
    }

    public static /* synthetic */ String getString$default(InstantConnectionFlowResourceProvider instantConnectionFlowResourceProvider, int i5, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        return instantConnectionFlowResourceProvider.getString(i5, num);
    }

    public final BondingViewFlowRes createBondingFlowRes() {
        return new BondingViewFlowRes(R.drawable.device_accu_chek_instant_pin, getString$default(this, com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_bonding_headline, null, 2, null), getMarkdown(com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_bonding_description_accu_chek_instant), getMarkdown(com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_scanning_instructions_hint), getString$default(this, com.mysugr.logbook.common.strings.R.string.connections_bluetooth_spinner, null, 2, null), getString$default(this, com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_bonding_enter_pin_action_title, null, 2, null), false, this.accuChekInstantFactory, this.errorResourceIdProvider);
    }

    public final ConfigurationFlowRes createConfigurationResource() {
        return new ConfigurationFlowRes(getMarkdown(com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_bonding_headline), getMarkdown(com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_prebondingaction_description), getMarkdown(com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_prebondingaction_progressDescription), this.rpcConfigurationResolver);
    }

    public final DisconnectDeviceFlowRes createDisconnectDeviceFlowRes() {
        return new DisconnectDeviceFlowRes(AccuChekInstantDeviceModel.INSTANCE, getString$default(this, com.mysugr.logbook.common.strings.R.string.connections_bluetooth_disconnect_prompt_confirmation_header, null, 2, null), getString$default(this, com.mysugr.logbook.common.strings.R.string.connections_bluetooth_disconnect_prompt_header, null, 2, null), getString$default(this, com.mysugr.logbook.common.strings.R.string.connections_bluetooth_disconnect_prompt_confirmation_confirm_cta, null, 2, null), getString$default(this, com.mysugr.logbook.common.strings.R.string.connections_bluetooth_disconnect_prompt_confirmation_cancel_cta, null, 2, null), this.deviceConnectionStrategyResolver, this.deviceNameResolver, this.bluetoothDeviceRemover);
    }

    public final DeviceOverviewFlowRes createOverviewFlowRes() {
        return new DeviceOverviewFlowRes(getString$default(this, com.mysugr.logbook.common.strings.R.string.hardware_integration_simplified_settings_devices_accu_chek_instant, null, 2, null), DeviceOverviewImageType.VERTICAL, getDeviceImage(), new b(8), Integer.valueOf(com.mysugr.logbook.common.connectionflow.shared.device.R.drawable.ic_device_protocol_bluetooth), getString$default(this, com.mysugr.logbook.common.strings.R.string.bluetoothWirelessTech, null, 2, null), true, this.deviceConnectionStrategyResolver, DeviceConnectionStrategy.ONE_PER_MODEL, this.deviceNameResolver, d.s0(AccuChekInstantDeviceModel.INSTANCE), false, NoOrderUseCase.INSTANCE, getString$default(this, com.mysugr.logbook.common.strings.R.string.last_imported, null, 2, null), getString$default(this, com.mysugr.logbook.common.strings.R.string.st_import, null, 2, null), false, d.t0(new DeviceOverviewBodyItem.DescriptionTitle(com.mysugr.logbook.common.strings.R.string.howDeviceWork, d.s0(Integer.valueOf(com.mysugr.logbook.common.strings.R.string.hardware_integration_simplified_settings_devices_accu_chek_instant)), false, 4, null), new DeviceOverviewBodyItem.DescriptionText(com.mysugr.logbook.common.strings.R.string.hardwareMeterAccuChekDetailDescriptionInstant, null, false, 6, null), new DeviceOverviewBodyItem.DescriptionTitle(com.mysugr.logbook.common.strings.R.string.informationImported, null, false, 6, null), new DeviceOverviewBodyItem.DescriptionText(com.mysugr.logbook.common.strings.R.string.bloodSugarValues, null, false, 6, null)), 34816, null);
    }

    public final ScanViewFlowRes createScanFlowRes() {
        return new ScanViewFlowRes(getString(com.mysugr.logbook.common.strings.R.string.connectDevice, Integer.valueOf(com.mysugr.logbook.common.strings.R.string.hardware_integration_simplified_settings_devices_accu_chek_instant)), createScanInstructionsList(), getString$default(this, com.mysugr.logbook.common.strings.R.string.connections_bluetooth_pairing_flow_scanning_looking_for_devices, null, 2, null), getString(com.mysugr.logbook.common.strings.R.string.selectYourDevice, Integer.valueOf(com.mysugr.logbook.common.strings.R.string.hardware_integration_simplified_settings_devices_accu_chek_instant)), R.drawable.ic_akku_chek_instant_outline, INSTANT_FACTORY_ID, ScanMode.CONTINUOUS, null, 128, null);
    }
}
