package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "", "serialNumber", "", "modelVerified", "", "<init>", "(Ljava/lang/String;Z)V", "getSerialNumber", "()Ljava/lang/String;", "setSerialNumber", "(Ljava/lang/String;)V", "getModelVerified", "()Z", "setModelVerified", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GlucometerControllerActionData {
    private boolean modelVerified;
    private String serialNumber;

    /* JADX WARN: Multi-variable type inference failed */
    public GlucometerControllerActionData() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GlucometerControllerActionData copy$default(GlucometerControllerActionData glucometerControllerActionData, String str, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = glucometerControllerActionData.serialNumber;
        }
        if ((i5 & 2) != 0) {
            z5 = glucometerControllerActionData.modelVerified;
        }
        return glucometerControllerActionData.copy(str, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getModelVerified() {
        return this.modelVerified;
    }

    public final GlucometerControllerActionData copy(String serialNumber, boolean modelVerified) {
        q.f(serialNumber, "serialNumber");
        return new GlucometerControllerActionData(serialNumber, modelVerified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlucometerControllerActionData)) {
            return false;
        }
        GlucometerControllerActionData glucometerControllerActionData = (GlucometerControllerActionData) other;
        return q.b(this.serialNumber, glucometerControllerActionData.serialNumber) && this.modelVerified == glucometerControllerActionData.modelVerified;
    }

    public final boolean getModelVerified() {
        return this.modelVerified;
    }

    public final String getSerialNumber() {
        return this.serialNumber;
    }

    public int hashCode() {
        return Boolean.hashCode(this.modelVerified) + (this.serialNumber.hashCode() * 31);
    }

    public final void setModelVerified(boolean z5) {
        this.modelVerified = z5;
    }

    public final void setSerialNumber(String str) {
        q.f(str, "<set-?>");
        this.serialNumber = str;
    }

    public String toString() {
        return "GlucometerControllerActionData(serialNumber=" + this.serialNumber + ", modelVerified=" + this.modelVerified + ")";
    }

    public GlucometerControllerActionData(String serialNumber, boolean z5) {
        q.f(serialNumber, "serialNumber");
        this.serialNumber = serialNumber;
        this.modelVerified = z5;
    }

    public /* synthetic */ GlucometerControllerActionData(String str, boolean z5, int i5, k kVar) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? false : z5);
    }
}
