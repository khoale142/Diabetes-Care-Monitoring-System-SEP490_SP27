package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import ys.d;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class VerifyModelControllerAction_Factory implements d {

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    public static final class InstanceHolder {
        static final VerifyModelControllerAction_Factory INSTANCE = new VerifyModelControllerAction_Factory();

        private InstanceHolder() {
        }
    }

    public static VerifyModelControllerAction_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static VerifyModelControllerAction newInstance() {
        return new VerifyModelControllerAction();
    }

    @Override // kt.a
    public VerifyModelControllerAction get() {
        return newInstance();
    }
}
