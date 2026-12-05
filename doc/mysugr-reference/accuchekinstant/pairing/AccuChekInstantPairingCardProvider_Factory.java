package com.mysugr.logbook.feature.glucometer.accuchekinstant.cards.pairing;

import android.content.Context;
import com.mysugr.logbook.common.CardRefresh;
import com.mysugr.logbook.common.DismissedCardsStore;
import com.mysugr.logbook.common.devicestore.api.DeviceStore;
import com.mysugr.logbook.common.enabledfeature.api.EnabledFeatureProvider;
import com.mysugr.logbook.common.glucometer.ordering.RocheOrderState;
import com.mysugr.logbook.common.legacy.userpreferences.UserPreferences;
import com.mysugr.logbook.common.user.usertherapy.UserTherapyDeviceStore;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class AccuChekInstantPairingCardProvider_Factory implements d {
    private final g cardRefreshProvider;
    private final g contextProvider;
    private final g deviceStoreProvider;
    private final g dismissedCardsStoreProvider;
    private final g enabledFeatureProvider;
    private final g rocheOrderStateProvider;
    private final g userPreferencesProvider;
    private final g userTherapyDeviceStoreProvider;

    private AccuChekInstantPairingCardProvider_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8) {
        this.dismissedCardsStoreProvider = gVar;
        this.userPreferencesProvider = gVar2;
        this.userTherapyDeviceStoreProvider = gVar3;
        this.deviceStoreProvider = gVar4;
        this.contextProvider = gVar5;
        this.cardRefreshProvider = gVar6;
        this.enabledFeatureProvider = gVar7;
        this.rocheOrderStateProvider = gVar8;
    }

    public static AccuChekInstantPairingCardProvider_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8) {
        return new AccuChekInstantPairingCardProvider_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8);
    }

    public static AccuChekInstantPairingCardProvider newInstance(DismissedCardsStore dismissedCardsStore, UserPreferences userPreferences, UserTherapyDeviceStore userTherapyDeviceStore, DeviceStore deviceStore, Context context, CardRefresh cardRefresh, EnabledFeatureProvider enabledFeatureProvider, RocheOrderState rocheOrderState) {
        return new AccuChekInstantPairingCardProvider(dismissedCardsStore, userPreferences, userTherapyDeviceStore, deviceStore, context, cardRefresh, enabledFeatureProvider, rocheOrderState);
    }

    @Override // kt.a
    public AccuChekInstantPairingCardProvider get() {
        return newInstance((DismissedCardsStore) this.dismissedCardsStoreProvider.get(), (UserPreferences) this.userPreferencesProvider.get(), (UserTherapyDeviceStore) this.userTherapyDeviceStoreProvider.get(), (DeviceStore) this.deviceStoreProvider.get(), (Context) this.contextProvider.get(), (CardRefresh) this.cardRefreshProvider.get(), (EnabledFeatureProvider) this.enabledFeatureProvider.get(), (RocheOrderState) this.rocheOrderStateProvider.get());
    }
}
