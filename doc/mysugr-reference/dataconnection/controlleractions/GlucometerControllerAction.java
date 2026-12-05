package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import com.mysugr.bluecandy.api.gatt.protocol.Protocol;
import com.mysugr.logbook.common.glucometer.api.devicestore.BlueCandyManagedGlucometerTrait;
import gx.d0;
import kotlin.Metadata;
import qt.d;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JF\u0010\f\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002\"\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerAction;", "", "TDefinition", "Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;", "TProtocol", "protocol", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;", "blueCandyBgmDevice", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;", "actionData", "Lgx/d0;", "scope", "run", "(Lcom/mysugr/bluecandy/api/gatt/protocol/Protocol;Lcom/mysugr/logbook/common/glucometer/api/devicestore/BlueCandyManagedGlucometerTrait;Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/controlleractions/GlucometerControllerActionData;Lgx/d0;Lqt/d;)Ljava/lang/Object;", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GlucometerControllerAction {
    <TDefinition, TProtocol extends Protocol<TDefinition>> Object run(TProtocol tprotocol, BlueCandyManagedGlucometerTrait blueCandyManagedGlucometerTrait, GlucometerControllerActionData glucometerControllerActionData, d0 d0Var, d<? super GlucometerControllerActionData> dVar);
}
