package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import android.R;
import com.mysugr.bluecandy.service.deviceinfo.systemid.SystemId;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mysugr/bluecandy/service/deviceinfo/systemid/SystemId;", "", "isInstant", "(Lcom/mysugr/bluecandy/service/deviceinfo/systemid/SystemId;)Z", "isGuide", "isGuideMe", "Llt/v;", "ROCHE_OUI", "I", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class VerifyModelControllerActionKt {
    public static final int ROCHE_OUI = 24601;

    public static final boolean isGuide(SystemId systemId) {
        q.f(systemId, "<this>");
        return systemId.m932getOuipVg5ArA() == 24601 && Long.compareUnsigned(systemId.m931getManufacturerIdsVKNKU(), ((long) R.layout.activity_list_item) & 4294967295L) >= 0 && Long.compareUnsigned(systemId.m931getManufacturerIdsVKNKU(), ((long) 85777919) & 4294967295L) <= 0;
    }

    public static final boolean isGuideMe(SystemId systemId) {
        q.f(systemId, "<this>");
        return systemId.m932getOuipVg5ArA() == 24601 && Long.compareUnsigned(systemId.m931getManufacturerIdsVKNKU(), ((long) 139312128) & 4294967295L) >= 0 && Long.compareUnsigned(systemId.m931getManufacturerIdsVKNKU(), ((long) 149347327) & 4294967295L) <= 0;
    }

    public static final boolean isInstant(SystemId systemId) {
        q.f(systemId, "<this>");
        return systemId.m932getOuipVg5ArA() == 24601 && Long.compareUnsigned(systemId.m931getManufacturerIdsVKNKU(), ((long) 85777920) & 4294967295L) >= 0 && Long.compareUnsigned(systemId.m931getManufacturerIdsVKNKU(), ((long) 139312127) & 4294967295L) <= 0;
    }
}
