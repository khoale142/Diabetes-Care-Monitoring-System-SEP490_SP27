package com.mysugr.bluecandy.roche.device.metainfo;

import ea.d;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mysugr/bluecandy/roche/device/metainfo/RocheGlucometerId;", "", "<init>", "()V", "ACCU_CHEK_AVIVA", "", "ACCU_CHEK_GUIDE", "ACCU_CHEK_GUIDE_ME", "ACCU_CHEK_INSTANT", "ACCU_CHEK_MOBILE", "ACCU_CHEK_PERFORMA", "EXACTA_GLANCE", "RELI_ON_PLATINUM", "ACCU_CHEK_METERS_IDS", "", "getACCU_CHEK_METERS_IDS", "()Ljava/util/List;", "shared-android.mysugr.bluecandy.bluecandy-roche-device-metainfo"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RocheGlucometerId {
    public static final String EXACTA_GLANCE = "ExactaGlance";
    public static final String RELI_ON_PLATINUM = "ReliOnPlatinum";
    public static final RocheGlucometerId INSTANCE = new RocheGlucometerId();
    public static final String ACCU_CHEK_AVIVA = "AccuChekAviva";
    public static final String ACCU_CHEK_GUIDE = "AccuChekGuide";
    public static final String ACCU_CHEK_GUIDE_ME = "AccuChekGuideMe";
    public static final String ACCU_CHEK_INSTANT = "AccuChekInstant";
    public static final String ACCU_CHEK_MOBILE = "AccuChekMobile";
    public static final String ACCU_CHEK_PERFORMA = "AccuChekPerforma";
    private static final List<String> ACCU_CHEK_METERS_IDS = d.t0(ACCU_CHEK_AVIVA, ACCU_CHEK_GUIDE, ACCU_CHEK_GUIDE_ME, ACCU_CHEK_INSTANT, ACCU_CHEK_MOBILE, ACCU_CHEK_PERFORMA);

    private RocheGlucometerId() {
    }

    public final List<String> getACCU_CHEK_METERS_IDS() {
        return ACCU_CHEK_METERS_IDS;
    }
}
