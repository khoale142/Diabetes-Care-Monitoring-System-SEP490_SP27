package com.mysugr.logbook.feature.glucometer.accuchekguideme;

import a1.e;
import a1.u;
import com.mysugr.android.boluscalculator.common.settings.api.model.a;
import com.mysugr.android.database.RealmBluetoothDevice;
import com.mysugr.android.database.RealmPump;
import com.mysugr.logbook.common.device.api.DeviceId;
import com.mysugr.logbook.common.device.api.DeviceModel;
import com.mysugr.logbook.common.device.api.DisconnectBehavior;
import com.mysugr.logbook.common.device.api.trait.BluetoothHandler;
import com.mysugr.logbook.common.device.api.trait.BluetoothTrait;
import com.mysugr.logbook.common.device.api.trait.BluetoothType;
import com.mysugr.logbook.common.device.api.trait.LastSyncedSequenceNumberTrait;
import com.mysugr.logbook.common.glucometer.api.dataconnection.ImportCommandFactory;
import com.mysugr.logbook.common.glucometer.api.dataconnection.SerialSanitizer;
import com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import com.mysugr.logbook.common.glucometer.generic.dataconnection.DefaultImportCommandFactory;
import com.mysugr.logbook.common.glucometer.generic.dataconnection.NoOpSerialSanitizer;
import com.mysugr.measurement.glucose.GlucoseConcentrationUnit;
import e4.c;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.q;
import y.x;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BU\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0012\u0010!\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0010\u0010$\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b$\u0010\u0019Jp\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b(\u0010\u001cJ\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b1\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010\u0019R\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u00107R\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u00108\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u0010;R$\u0010\r\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u00104\u001a\u0004\b<\u0010\u001c\"\u0004\b=\u00107R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u00100\u001a\u0004\b>\u0010\u0017\"\u0004\b?\u0010@R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010\"\"\u0004\bC\u0010DR\u001a\u0010\u0011\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\bE\u0010\u001cR\"\u0010\u0013\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u00102\u001a\u0004\bF\u0010\u0019\"\u0004\bG\u0010HR\u001a\u0010J\u001a\u00020I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010O\u001a\u00020N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010T\u001a\u00020S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010Y\u001a\u00020X8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010^\u001a\u00020]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010c\u001a\u00020b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010f¨\u0006g"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/accuchekguideme/AccuChekGuideMe;", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseMeterDevice;", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothTrait;", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "Lcom/mysugr/logbook/common/device/api/trait/LastSyncedSequenceNumberTrait;", "Ljava/time/OffsetDateTime;", RealmPump.CREATED_AT, "Lcom/mysugr/logbook/common/device/api/DeviceId;", "storeId", "", "friendlyName", "", "enabled", "serialNumber", "lastSyncTime", "Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;", "displayUnit", "macAddress", "", RealmBluetoothDevice.LAST_SYNCED_SEQUENCE_NUMBER, "<init>", "(Ljava/time/OffsetDateTime;JLjava/lang/String;ZLjava/lang/String;Ljava/time/OffsetDateTime;Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;Ljava/lang/String;JLkotlin/jvm/internal/k;)V", "component1", "()Ljava/time/OffsetDateTime;", "component2-r7sCFAQ", "()J", "component2", "component3", "()Ljava/lang/String;", "component4", "()Z", "component5", "component6", "component7", "()Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;", "component8", "component9", "copy-2HBrJIY", "(Ljava/time/OffsetDateTime;JLjava/lang/String;ZLjava/lang/String;Ljava/time/OffsetDateTime;Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;Ljava/lang/String;J)Lcom/mysugr/logbook/feature/glucometer/accuchekguideme/AccuChekGuideMe;", "copy", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/OffsetDateTime;", "getCreatedAt", "J", "getStoreId-r7sCFAQ", "Ljava/lang/String;", "getFriendlyName", "setFriendlyName", "(Ljava/lang/String;)V", "Z", "getEnabled", "setEnabled", "(Z)V", "getSerialNumber", "setSerialNumber", "getLastSyncTime", "setLastSyncTime", "(Ljava/time/OffsetDateTime;)V", "Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;", "getDisplayUnit", "setDisplayUnit", "(Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;)V", "getMacAddress", "getLastSyncedSequenceNumber", "setLastSyncedSequenceNumber", "(J)V", "Lcom/mysugr/logbook/common/device/api/DeviceModel;", "modelIdentifier", "Lcom/mysugr/logbook/common/device/api/DeviceModel;", "getModelIdentifier", "()Lcom/mysugr/logbook/common/device/api/DeviceModel;", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothType;", "bluetoothType", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothType;", "getBluetoothType", "()Lcom/mysugr/logbook/common/device/api/trait/BluetoothType;", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothHandler;", "bluetoothHandler", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothHandler;", "getBluetoothHandler", "()Lcom/mysugr/logbook/common/device/api/trait/BluetoothHandler;", "Lcom/mysugr/logbook/common/device/api/DisconnectBehavior;", "disconnectBehaviour", "Lcom/mysugr/logbook/common/device/api/DisconnectBehavior;", "getDisconnectBehaviour", "()Lcom/mysugr/logbook/common/device/api/DisconnectBehavior;", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/SerialSanitizer;", "serialSanitizer", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/SerialSanitizer;", "getSerialSanitizer", "()Lcom/mysugr/logbook/common/glucometer/api/dataconnection/SerialSanitizer;", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/ImportCommandFactory;", "importCommandFactory", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/ImportCommandFactory;", "getImportCommandFactory", "()Lcom/mysugr/logbook/common/glucometer/api/dataconnection/ImportCommandFactory;", "logbook-android.feature.glucometer.glucometer-accuchek-guideme_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AccuChekGuideMe implements BloodGlucoseMeterDevice, BluetoothTrait, BlueCandyManagedGlucometerTrait, LastSyncedSequenceNumberTrait {
    private final BluetoothHandler bluetoothHandler;
    private final BluetoothType bluetoothType;
    private final OffsetDateTime createdAt;
    private final DisconnectBehavior disconnectBehaviour;
    private GlucoseConcentrationUnit displayUnit;
    private boolean enabled;
    private String friendlyName;
    private final ImportCommandFactory importCommandFactory;
    private OffsetDateTime lastSyncTime;
    private long lastSyncedSequenceNumber;
    private final String macAddress;
    private final DeviceModel modelIdentifier;
    private String serialNumber;
    private final SerialSanitizer serialSanitizer;
    private final long storeId;

    public /* synthetic */ AccuChekGuideMe(OffsetDateTime offsetDateTime, long j, String str, boolean z5, String str2, OffsetDateTime offsetDateTime2, GlucoseConcentrationUnit glucoseConcentrationUnit, String str3, long j10, k kVar) {
        this(offsetDateTime, j, str, z5, str2, offsetDateTime2, glucoseConcentrationUnit, str3, j10);
    }

    /* JADX INFO: renamed from: copy-2HBrJIY$default, reason: not valid java name */
    public static /* synthetic */ AccuChekGuideMe m3690copy2HBrJIY$default(AccuChekGuideMe accuChekGuideMe, OffsetDateTime offsetDateTime, long j, String str, boolean z5, String str2, OffsetDateTime offsetDateTime2, GlucoseConcentrationUnit glucoseConcentrationUnit, String str3, long j10, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            offsetDateTime = accuChekGuideMe.createdAt;
        }
        if ((i5 & 2) != 0) {
            j = accuChekGuideMe.storeId;
        }
        if ((i5 & 4) != 0) {
            str = accuChekGuideMe.friendlyName;
        }
        if ((i5 & 8) != 0) {
            z5 = accuChekGuideMe.enabled;
        }
        if ((i5 & 16) != 0) {
            str2 = accuChekGuideMe.serialNumber;
        }
        if ((i5 & 32) != 0) {
            offsetDateTime2 = accuChekGuideMe.lastSyncTime;
        }
        if ((i5 & 64) != 0) {
            glucoseConcentrationUnit = accuChekGuideMe.displayUnit;
        }
        if ((i5 & 128) != 0) {
            str3 = accuChekGuideMe.macAddress;
        }
        if ((i5 & 256) != 0) {
            j10 = accuChekGuideMe.lastSyncedSequenceNumber;
        }
        long j11 = j10;
        GlucoseConcentrationUnit glucoseConcentrationUnit2 = glucoseConcentrationUnit;
        String str4 = str3;
        return accuChekGuideMe.m3692copy2HBrJIY(offsetDateTime, j, str, z5, str2, offsetDateTime2, glucoseConcentrationUnit2, str4, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2-r7sCFAQ, reason: not valid java name and from getter */
    public final long getStoreId() {
        return this.storeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFriendlyName() {
        return this.friendlyName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OffsetDateTime getLastSyncTime() {
        return this.lastSyncTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GlucoseConcentrationUnit getDisplayUnit() {
        return this.displayUnit;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getLastSyncedSequenceNumber() {
        return this.lastSyncedSequenceNumber;
    }

    /* JADX INFO: renamed from: copy-2HBrJIY, reason: not valid java name */
    public final AccuChekGuideMe m3692copy2HBrJIY(OffsetDateTime createdAt, long storeId, String friendlyName, boolean enabled, String serialNumber, OffsetDateTime lastSyncTime, GlucoseConcentrationUnit displayUnit, String macAddress, long lastSyncedSequenceNumber) {
        q.f(createdAt, "createdAt");
        q.f(friendlyName, "friendlyName");
        q.f(macAddress, "macAddress");
        return new AccuChekGuideMe(createdAt, storeId, friendlyName, enabled, serialNumber, lastSyncTime, displayUnit, macAddress, lastSyncedSequenceNumber, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccuChekGuideMe)) {
            return false;
        }
        AccuChekGuideMe accuChekGuideMe = (AccuChekGuideMe) other;
        return q.b(this.createdAt, accuChekGuideMe.createdAt) && DeviceId.m2955equalsimpl0(this.storeId, accuChekGuideMe.storeId) && q.b(this.friendlyName, accuChekGuideMe.friendlyName) && this.enabled == accuChekGuideMe.enabled && q.b(this.serialNumber, accuChekGuideMe.serialNumber) && q.b(this.lastSyncTime, accuChekGuideMe.lastSyncTime) && this.displayUnit == accuChekGuideMe.displayUnit && q.b(this.macAddress, accuChekGuideMe.macAddress) && this.lastSyncedSequenceNumber == accuChekGuideMe.lastSyncedSequenceNumber;
    }

    @Override // com.mysugr.logbook.common.device.api.trait.BluetoothTrait
    public BluetoothHandler getBluetoothHandler() {
        return this.bluetoothHandler;
    }

    @Override // com.mysugr.logbook.common.device.api.trait.BluetoothTrait
    public BluetoothType getBluetoothType() {
        return this.bluetoothType;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait
    public DisconnectBehavior getDisconnectBehaviour() {
        return this.disconnectBehaviour;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice
    public GlucoseConcentrationUnit getDisplayUnit() {
        return this.displayUnit;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public boolean getEnabled() {
        return this.enabled;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public String getFriendlyName() {
        return this.friendlyName;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait
    public ImportCommandFactory getImportCommandFactory() {
        return this.importCommandFactory;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public OffsetDateTime getLastSyncTime() {
        return this.lastSyncTime;
    }

    @Override // com.mysugr.logbook.common.device.api.trait.LastSyncedSequenceNumberTrait
    public long getLastSyncedSequenceNumber() {
        return this.lastSyncedSequenceNumber;
    }

    @Override // com.mysugr.logbook.common.device.api.trait.BluetoothTrait
    public String getMacAddress() {
        return this.macAddress;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public DeviceModel getModelIdentifier() {
        return this.modelIdentifier;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public String getSerialNumber() {
        return this.serialNumber;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait
    public SerialSanitizer getSerialSanitizer() {
        return this.serialSanitizer;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    /* JADX INFO: renamed from: getStoreId-r7sCFAQ */
    public long mo2773getStoreIdr7sCFAQ() {
        return this.storeId;
    }

    @Override // com.mysugr.logbook.common.device.api.trait.BluetoothTrait
    public /* bridge */ boolean hasValidMacAddress() {
        return BluetoothTrait.DefaultImpls.hasValidMacAddress(this);
    }

    public int hashCode() {
        int iD = x.d(u.c((DeviceId.m2957hashCodeimpl(this.storeId) + (this.createdAt.hashCode() * 31)) * 31, 31, this.friendlyName), 31, this.enabled);
        String str = this.serialNumber;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        OffsetDateTime offsetDateTime = this.lastSyncTime;
        int iHashCode2 = (iHashCode + (offsetDateTime == null ? 0 : offsetDateTime.hashCode())) * 31;
        GlucoseConcentrationUnit glucoseConcentrationUnit = this.displayUnit;
        return Long.hashCode(this.lastSyncedSequenceNumber) + u.c((iHashCode2 + (glucoseConcentrationUnit != null ? glucoseConcentrationUnit.hashCode() : 0)) * 31, 31, this.macAddress);
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice
    public void setDisplayUnit(GlucoseConcentrationUnit glucoseConcentrationUnit) {
        this.displayUnit = glucoseConcentrationUnit;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public void setEnabled(boolean z5) {
        this.enabled = z5;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public void setFriendlyName(String str) {
        q.f(str, "<set-?>");
        this.friendlyName = str;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public void setLastSyncTime(OffsetDateTime offsetDateTime) {
        this.lastSyncTime = offsetDateTime;
    }

    @Override // com.mysugr.logbook.common.device.api.trait.LastSyncedSequenceNumberTrait
    public void setLastSyncedSequenceNumber(long j) {
        this.lastSyncedSequenceNumber = j;
    }

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice, com.mysugr.logbook.common.device.api.Device
    public void setSerialNumber(String str) {
        this.serialNumber = str;
    }

    public String toString() {
        OffsetDateTime offsetDateTime = this.createdAt;
        String strM2958toStringimpl = DeviceId.m2958toStringimpl(this.storeId);
        String str = this.friendlyName;
        boolean z5 = this.enabled;
        String str2 = this.serialNumber;
        OffsetDateTime offsetDateTime2 = this.lastSyncTime;
        GlucoseConcentrationUnit glucoseConcentrationUnit = this.displayUnit;
        String str3 = this.macAddress;
        long j = this.lastSyncedSequenceNumber;
        StringBuilder sb2 = new StringBuilder("AccuChekGuideMe(createdAt=");
        sb2.append(offsetDateTime);
        sb2.append(", storeId=");
        sb2.append(strM2958toStringimpl);
        sb2.append(", friendlyName=");
        c.o(sb2, str, ", enabled=", z5, ", serialNumber=");
        a.A(sb2, str2, ", lastSyncTime=", offsetDateTime2, ", displayUnit=");
        sb2.append(glucoseConcentrationUnit);
        sb2.append(", macAddress=");
        sb2.append(str3);
        sb2.append(", lastSyncedSequenceNumber=");
        return e.m(j, ")", sb2);
    }

    private AccuChekGuideMe(OffsetDateTime createdAt, long j, String friendlyName, boolean z5, String str, OffsetDateTime offsetDateTime, GlucoseConcentrationUnit glucoseConcentrationUnit, String macAddress, long j10) {
        q.f(createdAt, "createdAt");
        q.f(friendlyName, "friendlyName");
        q.f(macAddress, "macAddress");
        this.createdAt = createdAt;
        this.storeId = j;
        this.friendlyName = friendlyName;
        this.enabled = z5;
        this.serialNumber = str;
        this.lastSyncTime = offsetDateTime;
        this.displayUnit = glucoseConcentrationUnit;
        this.macAddress = macAddress;
        this.lastSyncedSequenceNumber = j10;
        this.modelIdentifier = AccuChekGuideMeDeviceModel.INSTANCE;
        this.bluetoothType = BluetoothType.BLUETOOTH_LOW_ENERGY;
        this.bluetoothHandler = BluetoothHandler.BLUE_CANDY;
        this.disconnectBehaviour = DisconnectBehavior.AwaitRemoteDisconnect;
        this.serialSanitizer = new NoOpSerialSanitizer();
        this.importCommandFactory = new DefaultImportCommandFactory();
    }
}
