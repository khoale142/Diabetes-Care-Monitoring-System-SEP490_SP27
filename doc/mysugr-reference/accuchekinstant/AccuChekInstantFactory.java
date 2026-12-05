package com.mysugr.logbook.feature.glucometer.accuchekinstant;

import com.mysugr.logbook.common.device.api.DeviceFactory;
import com.mysugr.logbook.common.device.api.DeviceId;
import com.mysugr.time.core.CurrentTimeProvider;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/accuchekinstant/AccuChekInstantFactory;", "Lcom/mysugr/logbook/common/device/api/DeviceFactory;", "currentTimeProvider", "Lcom/mysugr/time/core/CurrentTimeProvider;", "<init>", "(Lcom/mysugr/time/core/CurrentTimeProvider;)V", "create", "Lcom/mysugr/logbook/feature/glucometer/accuchekinstant/AccuChekInstant;", "macAddress", "", "logbook-android.feature.glucometer.glucometer-accuchek-instant_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccuChekInstantFactory implements DeviceFactory {
    private final CurrentTimeProvider currentTimeProvider;

    public AccuChekInstantFactory(CurrentTimeProvider currentTimeProvider) {
        q.f(currentTimeProvider, "currentTimeProvider");
        this.currentTimeProvider = currentTimeProvider;
    }

    @Override // com.mysugr.logbook.common.device.api.DeviceFactory
    public AccuChekInstant create(String macAddress) {
        q.f(macAddress, "macAddress");
        OffsetDateTime offsetDateTimeAtOffset = this.currentTimeProvider.getClock().instant().atOffset(ZoneOffset.UTC);
        q.e(offsetDateTimeAtOffset, "atOffset(...)");
        return new AccuChekInstant(offsetDateTimeAtOffset, DeviceId.INSTANCE.m2961getNEWr7sCFAQ(), AccuChekInstantDeviceModel.INSTANCE.getName(), true, null, null, null, null, macAddress, 0L, null);
    }
}
