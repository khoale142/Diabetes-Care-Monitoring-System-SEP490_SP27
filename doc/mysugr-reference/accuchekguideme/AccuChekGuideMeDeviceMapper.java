package com.mysugr.logbook.feature.glucometer.accuchekguideme;

import com.mysugr.logbook.common.device.api.DeviceId;
import com.mysugr.logbook.common.device.api.VerificationSourceClassDeviceKt;
import com.mysugr.logbook.common.devicestore.newdeviceintegration.AbstractDeviceMapper;
import com.mysugr.logbook.common.devicestore.newdeviceintegration.DBDeviceEntity;
import com.mysugr.measurement.glucose.GlucoseConcentrationUnit;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/accuchekguideme/AccuChekGuideMeDeviceMapper;", "Lcom/mysugr/logbook/common/devicestore/newdeviceintegration/AbstractDeviceMapper;", "Lcom/mysugr/logbook/feature/glucometer/accuchekguideme/AccuChekGuideMe;", "<init>", "()V", "mapToDevice", "dbEntity", "Lcom/mysugr/logbook/common/devicestore/newdeviceintegration/DBDeviceEntity;", "mapToDB", VerificationSourceClassDeviceKt.VERIFICATION_SOURCE_CLASS_DEVICE, "logbook-android.feature.glucometer.glucometer-accuchek-guideme_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccuChekGuideMeDeviceMapper extends AbstractDeviceMapper<AccuChekGuideMe> {
    @Override // com.mysugr.logbook.common.devicestore.newdeviceintegration.AbstractDeviceMapper, com.mysugr.logbook.common.devicestore.newdeviceintegration.DeviceMapper
    public DBDeviceEntity mapToDB(AccuChekGuideMe device) {
        q.f(device, "device");
        return DBDeviceEntity.copy$default(toDeviceEntity(device), 0L, null, null, null, false, null, null, device.getDisplayUnit(), null, null, device.getMacAddress(), Long.valueOf(device.getLastSyncedSequenceNumber()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -3201, null);
    }

    @Override // com.mysugr.logbook.common.devicestore.newdeviceintegration.AbstractDeviceMapper, com.mysugr.logbook.common.devicestore.newdeviceintegration.DeviceMapper
    public AccuChekGuideMe mapToDevice(DBDeviceEntity dbEntity) {
        q.f(dbEntity, "dbEntity");
        OffsetDateTime createdAt = dbEntity.getCreatedAt();
        long jM2953constructorimpl = DeviceId.m2953constructorimpl(dbEntity.getId());
        String friendlyName = dbEntity.getFriendlyName();
        boolean enabled = dbEntity.getEnabled();
        String serialNumber = dbEntity.getSerialNumber();
        OffsetDateTime lastSyncTime = dbEntity.getLastSyncTime();
        GlucoseConcentrationUnit bgmDisplayUnit = dbEntity.getBgmDisplayUnit();
        String btMacAddress = dbEntity.getBtMacAddress();
        if (btMacAddress == null) {
            btMacAddress = "";
        }
        String str = btMacAddress;
        Long lastSequenceNumber = dbEntity.getLastSequenceNumber();
        return new AccuChekGuideMe(createdAt, jM2953constructorimpl, friendlyName, enabled, serialNumber, lastSyncTime, bgmDisplayUnit, str, lastSequenceNumber != null ? lastSequenceNumber.longValue() : 0L, null);
    }
}
