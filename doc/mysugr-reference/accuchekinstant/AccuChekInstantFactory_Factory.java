package com.mysugr.logbook.feature.glucometer.accuchekinstant;

import com.mysugr.time.core.CurrentTimeProvider;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class AccuChekInstantFactory_Factory implements d {
    private final g currentTimeProvider;

    private AccuChekInstantFactory_Factory(g gVar) {
        this.currentTimeProvider = gVar;
    }

    public static AccuChekInstantFactory_Factory create(g gVar) {
        return new AccuChekInstantFactory_Factory(gVar);
    }

    public static AccuChekInstantFactory newInstance(CurrentTimeProvider currentTimeProvider) {
        return new AccuChekInstantFactory(currentTimeProvider);
    }

    @Override // kt.a
    public AccuChekInstantFactory get() {
        return newInstance((CurrentTimeProvider) this.currentTimeProvider.get());
    }
}
