package com.mysugr.logbook.feature.glucometer.accuchekguideme.connectionflow;

import com.mysugr.async.coroutine.DispatcherProvider;
import com.mysugr.bluecandy.api.scanning.LeScanner;
import com.mysugr.bluecandy.roche.device.metainfo.RocheGlucometerBleAdvertisingId;
import com.mysugr.bluecandy.service.glucose.GlucoseService;
import com.mysugr.logbook.common.connectionflow.shared.device.BleConnectionFlowDeviceScanner;
import com.mysugr.logbook.common.connectionflow.shared.device.SerialNumberFormatter;
import com.mysugr.logbook.common.strings.R;
import com.mysugr.resources.tools.ResourceProvider;
import ea.d;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import lt.c0;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/accuchekguideme/connectionflow/GuideMeFlowDeviceScanner;", "Lcom/mysugr/logbook/common/connectionflow/shared/device/BleConnectionFlowDeviceScanner;", "leScanner", "Lcom/mysugr/bluecandy/api/scanning/LeScanner;", "resourceProvider", "Lcom/mysugr/resources/tools/ResourceProvider;", "dispatcherProvider", "Lcom/mysugr/async/coroutine/DispatcherProvider;", "<init>", "(Lcom/mysugr/bluecandy/api/scanning/LeScanner;Lcom/mysugr/resources/tools/ResourceProvider;Lcom/mysugr/async/coroutine/DispatcherProvider;)V", "logbook-android.feature.glucometer.glucometer-accuchek-guideme_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuideMeFlowDeviceScanner extends BleConnectionFlowDeviceScanner {
    /* JADX WARN: Illegal instructions before constructor call */
    public GuideMeFlowDeviceScanner(LeScanner leScanner, ResourceProvider resourceProvider, DispatcherProvider dispatcherProvider) {
        q.f(leScanner, "leScanner");
        q.f(resourceProvider, "resourceProvider");
        q.f(dispatcherProvider, "dispatcherProvider");
        List listS0 = d.s0(GlucoseService.INSTANCE.getUuid());
        Pattern patternCompile = Pattern.compile("meter\\+[0-9]+");
        q.e(patternCompile, "compile(...)");
        super(leScanner, listS0, patternCompile, new SerialNumberFormatter("SN ", 3, 8, null), resourceProvider.getString(R.string.hardware_integration_simplified_settings_devices_accu_chek_guideme), new c0(RocheGlucometerBleAdvertisingId.ACCUCHEK_GUIDE_ME), 0L, dispatcherProvider, 64, null);
    }
}
