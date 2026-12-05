package com.mysugr.logbook.feature.glucometer.accuchekguide.cards.autosend;

import android.content.Context;
import com.mysugr.logbook.common.CardDefinition;
import com.mysugr.logbook.common.CardRefresh;
import com.mysugr.logbook.common.DismissedCardsStore;
import com.mysugr.logbook.common.device.api.DeviceModel;
import com.mysugr.logbook.common.devicestore.api.DeviceStore;
import com.mysugr.logbook.common.enabledfeature.api.EnabledFeature;
import com.mysugr.logbook.common.enabledfeature.api.EnabledFeatureProvider;
import com.mysugr.logbook.common.glucometer.cards.autosend.AccuChekAutoSendInstructionsCardProvider;
import com.mysugr.logbook.common.glucometer.cards.autosend.AutoSendMessageViewFactory;
import com.mysugr.logbook.common.strings.R;
import com.mysugr.logbook.feature.glucometer.accuchekguide.AccuChekGuideDeviceModel;
import com.mysugr.resources.tools.ResourceProvider;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import qt.d;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010)\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/accuchekguide/cards/autosend/AccuChekGuideAutoSendInstructionsCardProvider;", "Lcom/mysugr/logbook/common/glucometer/cards/autosend/AccuChekAutoSendInstructionsCardProvider;", "Lcom/mysugr/logbook/common/DismissedCardsStore;", "dismissedCardsStore", "Lcom/mysugr/logbook/common/devicestore/api/DeviceStore;", "deviceStore", "Lcom/mysugr/logbook/common/enabledfeature/api/EnabledFeatureProvider;", "enabledFeatureProvider", "Landroid/content/Context;", "context", "Lcom/mysugr/resources/tools/ResourceProvider;", "resourceProvider", "Lcom/mysugr/logbook/common/CardRefresh;", "cardRefresh", "Lcom/mysugr/logbook/common/glucometer/cards/autosend/AutoSendMessageViewFactory;", "autoSendMessageViewFactory", "<init>", "(Lcom/mysugr/logbook/common/DismissedCardsStore;Lcom/mysugr/logbook/common/devicestore/api/DeviceStore;Lcom/mysugr/logbook/common/enabledfeature/api/EnabledFeatureProvider;Landroid/content/Context;Lcom/mysugr/resources/tools/ResourceProvider;Lcom/mysugr/logbook/common/CardRefresh;Lcom/mysugr/logbook/common/glucometer/cards/autosend/AutoSendMessageViewFactory;)V", "", "shouldBeShown", "(Lqt/d;)Ljava/lang/Object;", "Lcom/mysugr/logbook/common/enabledfeature/api/EnabledFeatureProvider;", "", "rawDeviceName", "I", "", "deviceName", "Ljava/lang/String;", "getDeviceName", "()Ljava/lang/String;", "Lcom/mysugr/logbook/common/device/api/DeviceModel;", "deviceModel", "Lcom/mysugr/logbook/common/device/api/DeviceModel;", "getDeviceModel", "()Lcom/mysugr/logbook/common/device/api/DeviceModel;", "Lcom/mysugr/logbook/common/CardDefinition;", "cardDefinition", "Lcom/mysugr/logbook/common/CardDefinition;", "getCardDefinition", "()Lcom/mysugr/logbook/common/CardDefinition;", "Ljava/util/UUID;", "id", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", "logbook-android.feature.glucometer.glucometer-accuchek-guide_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccuChekGuideAutoSendInstructionsCardProvider extends AccuChekAutoSendInstructionsCardProvider {
    private final CardDefinition cardDefinition;
    private final DeviceModel deviceModel;
    private final String deviceName;
    private final EnabledFeatureProvider enabledFeatureProvider;
    private final UUID id;
    private final int rawDeviceName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccuChekGuideAutoSendInstructionsCardProvider(DismissedCardsStore dismissedCardsStore, DeviceStore deviceStore, EnabledFeatureProvider enabledFeatureProvider, Context context, ResourceProvider resourceProvider, CardRefresh cardRefresh, AutoSendMessageViewFactory autoSendMessageViewFactory) {
        super(dismissedCardsStore, deviceStore, context, autoSendMessageViewFactory, enabledFeatureProvider, cardRefresh);
        q.f(dismissedCardsStore, "dismissedCardsStore");
        q.f(deviceStore, "deviceStore");
        q.f(enabledFeatureProvider, "enabledFeatureProvider");
        q.f(context, "context");
        q.f(resourceProvider, "resourceProvider");
        q.f(cardRefresh, "cardRefresh");
        q.f(autoSendMessageViewFactory, "autoSendMessageViewFactory");
        this.enabledFeatureProvider = enabledFeatureProvider;
        int i5 = R.string.hardwareMeterAccuChekDetailModelNameGuideMeter;
        this.rawDeviceName = i5;
        this.deviceName = resourceProvider.getString(i5);
        this.deviceModel = AccuChekGuideDeviceModel.INSTANCE;
        this.cardDefinition = CardDefinition.AccuChekGuideAutoSendInstructionsCard;
        UUID uuidFromString = UUID.fromString("82f3da92-a383-4790-9ac5-952a449e156a");
        q.e(uuidFromString, "fromString(...)");
        this.id = uuidFromString;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.autosend.AccuChekAutoSendInstructionsCardProvider
    public CardDefinition getCardDefinition() {
        return this.cardDefinition;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.autosend.AccuChekAutoSendInstructionsCardProvider
    public DeviceModel getDeviceModel() {
        return this.deviceModel;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.autosend.AccuChekAutoSendInstructionsCardProvider
    public String getDeviceName() {
        return this.deviceName;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.autosend.AccuChekAutoSendInstructionsCardProvider, com.mysugr.ui.components.cards.provider.CardProvider
    public UUID getId() {
        return this.id;
    }

    @Override // com.mysugr.logbook.common.glucometer.cards.autosend.AccuChekAutoSendInstructionsCardProvider
    public Object shouldBeShown(d<? super Boolean> dVar) {
        return (isNotDismissed() && this.enabledFeatureProvider.isFeatureEnabled(EnabledFeature.ACCUCHEK_AUTOSEND_CARD)) ? isDevicePaired(dVar) : Boolean.FALSE;
    }
}
