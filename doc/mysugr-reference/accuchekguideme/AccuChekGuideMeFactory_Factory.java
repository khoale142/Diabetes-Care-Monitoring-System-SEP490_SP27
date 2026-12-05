package com.mysugr.logbook.feature.glucometer.accuchekguideme;

import com.mysugr.time.core.CurrentTimeProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class AccuChekGuideMeFactory_Factory implements d {
    private final g currentTimeProvider;

    private AccuChekGuideMeFactory_Factory(g gVar) {
        this.currentTimeProvider = gVar;
    }

    public static AccuChekGuideMeFactory_Factory create(g gVar) {
        return new AccuChekGuideMeFactory_Factory(gVar);
    }

    public static AccuChekGuideMeFactory newInstance(CurrentTimeProvider currentTimeProvider) {
        return new AccuChekGuideMeFactory(currentTimeProvider);
    }

    @Override // kt.a
    public AccuChekGuideMeFactory get() {
        return newInstance((CurrentTimeProvider) this.currentTimeProvider.get());
    }
}
