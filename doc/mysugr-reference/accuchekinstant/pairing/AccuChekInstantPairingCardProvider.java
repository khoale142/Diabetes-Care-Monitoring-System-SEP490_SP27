package com.mysugr.logbook.feature.glucometer.accuchekinstant.cards.pairing;

import android.content.Context;
import com.mysugr.logbook.common.CardDefinition;
import com.mysugr.logbook.common.CardRefresh;
import com.mysugr.logbook.common.DismissedCardsStore;
import com.mysugr.logbook.common.deeplink.ConnectedDevicesDeepLink;
import com.mysugr.logbook.common.deeplink.DeepLink;
import com.mysugr.logbook.common.device.api.DeviceModel;
import com.mysugr.logbook.common.devicestore.api.DeviceStore;
import com.mysugr.logbook.common.enabledfeature.api.EnabledFeatureProvider;
import com.mysugr.logbook.common.glucometer.cards.accuchekpairing.AccuChekPairingCardProvider;
import com.mysugr.logbook.common.glucometer.ordering.RocheOrderState;
import com.mysugr.logbook.common.legacy.userpreferences.UserPreferences;
import com.mysugr.logbook.common.user.usertherapy.UserTherapyDeviceStore;
import com.mysugr.logbook.feature.glucometer.accuchekinstant.AccuChekInstantDeviceModel;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/accuchekinstant/cards/pairing/AccuChekInstantPairingCardProvider;", "Lcom/mysugr/logbook/common/glucometer/cards/accuchekpairing/AccuChekPairingCardProvider;", "dismissedCardsStore", "Lcom/mysugr/logbook/common/DismissedCardsStore;", "userPreferences", "Lcom/mysugr/logbook/common/legacy/userpreferences/UserPreferences;", "userTherapyDeviceStore", "Lcom/mysugr/logbook/common/user/usertherapy/UserTherapyDeviceStore;", "deviceStore", "Lcom/mysugr/logbook/common/devicestore/api/DeviceStore;", "context", "Landroid/content/Context;", "cardRefresh", "Lcom/mysugr/logbook/common/CardRefresh;", "enabledFeatureProvider", "Lcom/mysugr/logbook/common/enabledfeature/api/EnabledFeatureProvider;", "rocheOrderState", "Lcom/mysugr/logbook/common/glucometer/ordering/RocheOrderState;", "<init>", "(Lcom/mysugr/logbook/common/DismissedCardsStore;Lcom/mysugr/logbook/common/legacy/userpreferences/UserPreferences;Lcom/mysugr/logbook/common/user/usertherapy/UserTherapyDeviceStore;Lcom/mysugr/logbook/common/devicestore/api/DeviceStore;Landroid/content/Context;Lcom/mysugr/logbook/common/CardRefresh;Lcom/mysugr/logbook/common/enabledfeature/api/EnabledFeatureProvider;Lcom/mysugr/logbook/common/glucometer/ordering/RocheOrderState;)V", "deviceModel", "Lcom/mysugr/logbook/common/device/api/DeviceModel;", "getDeviceModel", "()Lcom/mysugr/logbook/common/device/api/DeviceModel;", "cardDefinition", "Lcom/mysugr/logbook/common/CardDefinition;", "getCardDefinition", "()Lcom/mysugr/logbook/common/CardDefinition;", "id", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", "deepLink", "Lcom/mysugr/logbook/common/deeplink/DeepLink;", "getDeepLink", "()Lcom/mysugr/logbook/common/deeplink/DeepLink;", "body", "", "getBody", "()I", "logbook-android.feature.glucometer.glucometer-accuchek-instant_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccuChekInstantPairingCardProvider extends AccuChekPairingCardProvider {
    private final int body;
    private final CardDefinition cardDefinition;
    private final DeepLink deepLink;
    private final DeviceModel deviceModel;
    private final UUID id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccuChekInstantPairingCardProvider(DismissedCardsStore dismissedCardsStore, UserPreferences userPreferences, UserTherapyDeviceStore userTherapyDeviceStore, DeviceStore deviceStore, Context context, CardRefresh cardRefresh, EnabledFeatureProvider enabledFeatureProvider, RocheOrderState rocheOrderState) {
        super(dismissedCardsStore, userPreferences, userTherapyDeviceStore, deviceStore, context, cardRefresh, enabledFeatureProvider, rocheOrderState);
        q.f(dismissedCardsStore, "dismissedCardsStore");
        q.f(userPreferences, "userPreferences");
        q.f(userTherapyDeviceStore, "userTherapyDeviceStore");
        q.f(deviceStore, "deviceStore");
        q.f(context, "context");
        q.f(cardRefresh, "cardRefresh");
        q.f(enabledFeatureProvider, "enabledFeatureProvider");
        q.f(rocheOrderState, "rocheOrderState");
        this.deviceModel = AccuChekInstantDeviceModel.INSTANCE;
        this.cardDefinition = CardDefinition.AccuChekInstantPairingCard;
        UUID uuidFromString = UUID.fromString("b7e1caf7-3b36-4544-91ce-5d9637eb4ece");
        q.e(uuidFromString, "fromString(...)");
        this.id = uuidFromString;
        this.deepLink = new ConnectedDevicesDeepLink.Specific(ConnectedDevicesDeepLink.Specific.Device.AccuChekInstant);
        this.body = -1;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.accuchekpairing.AccuChekPairingCardProvider
    public int getBody() {
        return this.body;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.accuchekpairing.AccuChekPairingCardProvider
    public CardDefinition getCardDefinition() {
        return this.cardDefinition;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.accuchekpairing.AccuChekPairingCardProvider
    public DeepLink getDeepLink() {
        return this.deepLink;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.accuchekpairing.AccuChekPairingCardProvider
    public DeviceModel getDeviceModel() {
        return this.deviceModel;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.accuchekpairing.AccuChekPairingCardProvider, com.mysugr.ui.components.cards.provider.CardProvider
    public UUID getId() {
        return this.id;
    }
}
