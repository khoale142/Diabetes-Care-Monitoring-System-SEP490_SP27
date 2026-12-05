package com.mysugr.logbook.feature.glucometer.accuchekinstant;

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
import com.mysugr.logbook.common.device.api.trait.RpcTrait;
import com.mysugr.logbook.common.glucometer.api.dataconnection.ImportCommandFactory;
import com.mysugr.logbook.common.glucometer.api.dataconnection.SerialSanitizer;
import com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice;
import com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseTargetRangeTrait;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import com.mysugr.logbook.common.glucometer.generic.dataconnection.DefaultImportCommandFactory;
import com.mysugr.logbook.common.glucometer.generic.dataconnection.NoOpSerialSanitizer;
import com.mysugr.measurement.MeasurementRange;
import com.mysugr.measurement.glucose.GlucoseConcentration;
import com.mysugr.measurement.glucose.GlucoseConcentrationUnit;
import e4.c;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.q;
import y.x;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006Bq\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u000b\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b'\u0010(J$\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b+\u0010\"J\u0010\u0010,\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b,\u0010\u001fJ\u008e\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u0018HÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b0\u0010\"J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u001a\u00106\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b6\u00107R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b;\u0010\u001fR\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010\"\"\u0004\b>\u0010?R\"\u0010\u000e\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010@\u001a\u0004\bA\u0010$\"\u0004\bB\u0010CR$\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010<\u001a\u0004\bD\u0010\"\"\u0004\bE\u0010?R$\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u00108\u001a\u0004\bF\u0010\u001d\"\u0004\bG\u0010HR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010I\u001a\u0004\bJ\u0010(\"\u0004\bK\u0010LR6\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010M\u001a\u0004\bN\u0010*\"\u0004\bO\u0010PR\u001a\u0010\u0017\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010<\u001a\u0004\bQ\u0010\"R\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010:\u001a\u0004\bR\u0010\u001f\"\u0004\bS\u0010TR\u001a\u0010V\u001a\u00020U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010[\u001a\u00020Z8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010`\u001a\u00020_8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010e\u001a\u00020d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001a\u0010j\u001a\u00020i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001a\u0010o\u001a\u00020n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r¨\u0006s"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/accuchekinstant/AccuChekInstant;", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseMeterDevice;", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothTrait;", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "Lcom/mysugr/logbook/common/device/api/trait/LastSyncedSequenceNumberTrait;", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseTargetRangeTrait;", "Lcom/mysugr/logbook/common/device/api/trait/RpcTrait;", "Ljava/time/OffsetDateTime;", RealmPump.CREATED_AT, "Lcom/mysugr/logbook/common/device/api/DeviceId;", "storeId", "", "friendlyName", "", "enabled", "serialNumber", "lastSyncTime", "Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;", "displayUnit", "Lcom/mysugr/measurement/MeasurementRange;", "Lcom/mysugr/measurement/glucose/GlucoseConcentration;", "Lcom/mysugr/measurement/glucose/GlucoseConcentrationRange;", "targetRange", "macAddress", "", RealmBluetoothDevice.LAST_SYNCED_SEQUENCE_NUMBER, "<init>", "(Ljava/time/OffsetDateTime;JLjava/lang/String;ZLjava/lang/String;Ljava/time/OffsetDateTime;Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;Lcom/mysugr/measurement/MeasurementRange;Ljava/lang/String;JLkotlin/jvm/internal/k;)V", "component1", "()Ljava/time/OffsetDateTime;", "component2-r7sCFAQ", "()J", "component2", "component3", "()Ljava/lang/String;", "component4", "()Z", "component5", "component6", "component7", "()Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;", "component8", "()Lcom/mysugr/measurement/MeasurementRange;", "component9", "component10", "copy-3Gm2uHI", "(Ljava/time/OffsetDateTime;JLjava/lang/String;ZLjava/lang/String;Ljava/time/OffsetDateTime;Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;Lcom/mysugr/measurement/MeasurementRange;Ljava/lang/String;J)Lcom/mysugr/logbook/feature/glucometer/accuchekinstant/AccuChekInstant;", "copy", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/OffsetDateTime;", "getCreatedAt", "J", "getStoreId-r7sCFAQ", "Ljava/lang/String;", "getFriendlyName", "setFriendlyName", "(Ljava/lang/String;)V", "Z", "getEnabled", "setEnabled", "(Z)V", "getSerialNumber", "setSerialNumber", "getLastSyncTime", "setLastSyncTime", "(Ljava/time/OffsetDateTime;)V", "Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;", "getDisplayUnit", "setDisplayUnit", "(Lcom/mysugr/measurement/glucose/GlucoseConcentrationUnit;)V", "Lcom/mysugr/measurement/MeasurementRange;", "getTargetRange", "setTargetRange", "(Lcom/mysugr/measurement/MeasurementRange;)V", "getMacAddress", "getLastSyncedSequenceNumber", "setLastSyncedSequenceNumber", "(J)V", "Lcom/mysugr/logbook/common/device/api/DeviceModel;", "modelIdentifier", "Lcom/mysugr/logbook/common/device/api/DeviceModel;", "getModelIdentifier", "()Lcom/mysugr/logbook/common/device/api/DeviceModel;", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothType;", "bluetoothType", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothType;", "getBluetoothType", "()Lcom/mysugr/logbook/common/device/api/trait/BluetoothType;", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothHandler;", "bluetoothHandler", "Lcom/mysugr/logbook/common/device/api/trait/BluetoothHandler;", "getBluetoothHandler", "()Lcom/mysugr/logbook/common/device/api/trait/BluetoothHandler;", "Lcom/mysugr/logbook/common/device/api/DisconnectBehavior;", "disconnectBehaviour", "Lcom/mysugr/logbook/common/device/api/DisconnectBehavior;", "getDisconnectBehaviour", "()Lcom/mysugr/logbook/common/device/api/DisconnectBehavior;", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/SerialSanitizer;", "serialSanitizer", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/SerialSanitizer;", "getSerialSanitizer", "()Lcom/mysugr/logbook/common/glucometer/api/dataconnection/SerialSanitizer;", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/ImportCommandFactory;", "importCommandFactory", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/ImportCommandFactory;", "getImportCommandFactory", "()Lcom/mysugr/logbook/common/glucometer/api/dataconnection/ImportCommandFactory;", "logbook-android.feature.glucometer.glucometer-accuchek-instant_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AccuChekInstant implements BloodGlucoseMeterDevice, BluetoothTrait, BlueCandyManagedGlucometerTrait, LastSyncedSequenceNumberTrait, BloodGlucoseTargetRangeTrait, RpcTrait {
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
    private MeasurementRange<GlucoseConcentrationUnit, GlucoseConcentration> targetRange;

    public /* synthetic */ AccuChekInstant(OffsetDateTime offsetDateTime, long j, String str, boolean z5, String str2, OffsetDateTime offsetDateTime2, GlucoseConcentrationUnit glucoseConcentrationUnit, MeasurementRange measurementRange, String str3, long j10, k kVar) {
        this(offsetDateTime, j, str, z5, str2, offsetDateTime2, glucoseConcentrationUnit, measurementRange, str3, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-3Gm2uHI$default, reason: not valid java name */
    public static /* synthetic */ AccuChekInstant m3693copy3Gm2uHI$default(AccuChekInstant accuChekInstant, OffsetDateTime offsetDateTime, long j, String str, boolean z5, String str2, OffsetDateTime offsetDateTime2, GlucoseConcentrationUnit glucoseConcentrationUnit, MeasurementRange measurementRange, String str3, long j10, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            offsetDateTime = accuChekInstant.createdAt;
        }
        if ((i5 & 2) != 0) {
            j = accuChekInstant.storeId;
        }
        if ((i5 & 4) != 0) {
            str = accuChekInstant.friendlyName;
        }
        if ((i5 & 8) != 0) {
            z5 = accuChekInstant.enabled;
        }
        if ((i5 & 16) != 0) {
            str2 = accuChekInstant.serialNumber;
        }
        if ((i5 & 32) != 0) {
            offsetDateTime2 = accuChekInstant.lastSyncTime;
        }
        if ((i5 & 64) != 0) {
            glucoseConcentrationUnit = accuChekInstant.displayUnit;
        }
        if ((i5 & 128) != 0) {
            measurementRange = accuChekInstant.targetRange;
        }
        if ((i5 & 256) != 0) {
            str3 = accuChekInstant.macAddress;
        }
        if ((i5 & 512) != 0) {
            j10 = accuChekInstant.lastSyncedSequenceNumber;
        }
        long j11 = j10;
        MeasurementRange measurementRange2 = measurementRange;
        String str4 = str3;
        GlucoseConcentrationUnit glucoseConcentrationUnit2 = glucoseConcentrationUnit;
        String str5 = str2;
        String str6 = str;
        return accuChekInstant.m3695copy3Gm2uHI(offsetDateTime, j, str6, z5, str5, offsetDateTime2, glucoseConcentrationUnit2, measurementRange2, str4, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getLastSyncedSequenceNumber() {
        return this.lastSyncedSequenceNumber;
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

    public final MeasurementRange<GlucoseConcentrationUnit, GlucoseConcentration> component8() {
        return this.targetRange;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    /* JADX INFO: renamed from: copy-3Gm2uHI, reason: not valid java name */
    public final AccuChekInstant m3695copy3Gm2uHI(OffsetDateTime createdAt, long storeId, String friendlyName, boolean enabled, String serialNumber, OffsetDateTime lastSyncTime, GlucoseConcentrationUnit displayUnit, MeasurementRange<GlucoseConcentrationUnit, GlucoseConcentration> targetRange, String macAddress, long lastSyncedSequenceNumber) {
        q.f(createdAt, "createdAt");
        q.f(friendlyName, "friendlyName");
        q.f(macAddress, "macAddress");
        return new AccuChekInstant(createdAt, storeId, friendlyName, enabled, serialNumber, lastSyncTime, displayUnit, targetRange, macAddress, lastSyncedSequenceNumber, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccuChekInstant)) {
            return false;
        }
        AccuChekInstant accuChekInstant = (AccuChekInstant) other;
        return q.b(this.createdAt, accuChekInstant.createdAt) && DeviceId.m2955equalsimpl0(this.storeId, accuChekInstant.storeId) && q.b(this.friendlyName, accuChekInstant.friendlyName) && this.enabled == accuChekInstant.enabled && q.b(this.serialNumber, accuChekInstant.serialNumber) && q.b(this.lastSyncTime, accuChekInstant.lastSyncTime) && this.displayUnit == accuChekInstant.displayUnit && q.b(this.targetRange, accuChekInstant.targetRange) && q.b(this.macAddress, accuChekInstant.macAddress) && this.lastSyncedSequenceNumber == accuChekInstant.lastSyncedSequenceNumber;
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

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseTargetRangeTrait
    public MeasurementRange<GlucoseConcentrationUnit, GlucoseConcentration> getTargetRange() {
        return this.targetRange;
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
        int iHashCode3 = (iHashCode2 + (glucoseConcentrationUnit == null ? 0 : glucoseConcentrationUnit.hashCode())) * 31;
        MeasurementRange<GlucoseConcentrationUnit, GlucoseConcentration> measurementRange = this.targetRange;
        return Long.hashCode(this.lastSyncedSequenceNumber) + u.c((iHashCode3 + (measurementRange != null ? measurementRange.hashCode() : 0)) * 31, 31, this.macAddress);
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

    @Override // com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseTargetRangeTrait
    public void setTargetRange(MeasurementRange<GlucoseConcentrationUnit, GlucoseConcentration> measurementRange) {
        this.targetRange = measurementRange;
    }

    public String toString() {
        OffsetDateTime offsetDateTime = this.createdAt;
        String strM2958toStringimpl = DeviceId.m2958toStringimpl(this.storeId);
        String str = this.friendlyName;
        boolean z5 = this.enabled;
        String str2 = this.serialNumber;
        OffsetDateTime offsetDateTime2 = this.lastSyncTime;
        GlucoseConcentrationUnit glucoseConcentrationUnit = this.displayUnit;
        MeasurementRange<GlucoseConcentrationUnit, GlucoseConcentration> measurementRange = this.targetRange;
        String str3 = this.macAddress;
        long j = this.lastSyncedSequenceNumber;
        StringBuilder sb2 = new StringBuilder("AccuChekInstant(createdAt=");
        sb2.append(offsetDateTime);
        sb2.append(", storeId=");
        sb2.append(strM2958toStringimpl);
        sb2.append(", friendlyName=");
        c.o(sb2, str, ", enabled=", z5, ", serialNumber=");
        a.A(sb2, str2, ", lastSyncTime=", offsetDateTime2, ", displayUnit=");
        sb2.append(glucoseConcentrationUnit);
        sb2.append(", targetRange=");
        sb2.append(measurementRange);
        sb2.append(", macAddress=");
        sb2.append(str3);
        sb2.append(", lastSyncedSequenceNumber=");
        sb2.append(j);
        sb2.append(")");
        return sb2.toString();
    }

    private AccuChekInstant(OffsetDateTime createdAt, long j, String friendlyName, boolean z5, String str, OffsetDateTime offsetDateTime, GlucoseConcentrationUnit glucoseConcentrationUnit, MeasurementRange<GlucoseConcentrationUnit, GlucoseConcentration> measurementRange, String macAddress, long j10) {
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
        this.targetRange = measurementRange;
        this.macAddress = macAddress;
        this.lastSyncedSequenceNumber = j10;
        this.modelIdentifier = AccuChekInstantDeviceModel.INSTANCE;
        this.bluetoothType = BluetoothType.BLUETOOTH_LOW_ENERGY;
        this.bluetoothHandler = BluetoothHandler.BLUE_CANDY;
        this.disconnectBehaviour = DisconnectBehavior.AwaitRemoteDisconnect;
        this.serialSanitizer = new NoOpSerialSanitizer();
        this.importCommandFactory = new DefaultImportCommandFactory();
    }
}
