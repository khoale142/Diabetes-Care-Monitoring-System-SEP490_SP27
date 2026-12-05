package com.mysugr.logbook.feature.glucometer.accuchekguide.cards.autosend;

import android.content.Context;
import com.mysugr.logbook.common.CardRefresh;
import com.mysugr.logbook.common.DismissedCardsStore;
import com.mysugr.logbook.common.devicestore.api.DeviceStore;
import com.mysugr.logbook.common.enabledfeature.api.EnabledFeatureProvider;
import com.mysugr.logbook.common.glucometer.cards.autosend.AutoSendMessageViewFactory;
import com.mysugr.resources.tools.ResourceProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class AccuChekGuideAutoSendInstructionsCardProvider_Factory implements d {
    private final g autoSendMessageViewFactoryProvider;
    private final g cardRefreshProvider;
    private final g contextProvider;
    private final g deviceStoreProvider;
    private final g dismissedCardsStoreProvider;
    private final g enabledFeatureProvider;
    private final g resourceProvider;

    private AccuChekGuideAutoSendInstructionsCardProvider_Factory(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7) {
        this.dismissedCardsStoreProvider = gVar;
        this.deviceStoreProvider = gVar2;
        this.enabledFeatureProvider = gVar3;
        this.contextProvider = gVar4;
        this.resourceProvider = gVar5;
        this.cardRefreshProvider = gVar6;
        this.autoSendMessageViewFactoryProvider = gVar7;
    }

    public static AccuChekGuideAutoSendInstructionsCardProvider_Factory create(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7) {
        return new AccuChekGuideAutoSendInstructionsCardProvider_Factory(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7);
    }

    public static AccuChekGuideAutoSendInstructionsCardProvider newInstance(DismissedCardsStore dismissedCardsStore, DeviceStore deviceStore, EnabledFeatureProvider enabledFeatureProvider, Context context, ResourceProvider resourceProvider, CardRefresh cardRefresh, AutoSendMessageViewFactory autoSendMessageViewFactory) {
        return new AccuChekGuideAutoSendInstructionsCardProvider(dismissedCardsStore, deviceStore, enabledFeatureProvider, context, resourceProvider, cardRefresh, autoSendMessageViewFactory);
    }

    @Override // kt.a
    public AccuChekGuideAutoSendInstructionsCardProvider get() {
        return newInstance((DismissedCardsStore) this.dismissedCardsStoreProvider.get(), (DeviceStore) this.deviceStoreProvider.get(), (EnabledFeatureProvider) this.enabledFeatureProvider.get(), (Context) this.contextProvider.get(), (ResourceProvider) this.resourceProvider.get(), (CardRefresh) this.cardRefreshProvider.get(), (AutoSendMessageViewFactory) this.autoSendMessageViewFactoryProvider.get());
    }
}
