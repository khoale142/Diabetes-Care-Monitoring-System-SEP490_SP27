package com.mysugr.logbook.feature.glucometer.generic.dataconnection.configuration;

import com.mysugr.async.coroutine.Timespan;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0017\u0010\u0000\u001a\u00020\u0001¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"DEFAULT_GLUCOMETER_RECONNECT_DELAY", "Lcom/mysugr/async/coroutine/Timespan;", "getDEFAULT_GLUCOMETER_RECONNECT_DELAY$annotations", "()V", "getDEFAULT_GLUCOMETER_RECONNECT_DELAY", "()Lcom/mysugr/async/coroutine/Timespan;", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DefaultGlucometerReconnectDelayKt {
    private static final Timespan DEFAULT_GLUCOMETER_RECONNECT_DELAY = new Timespan(5, TimeUnit.SECONDS);

    public static final Timespan getDEFAULT_GLUCOMETER_RECONNECT_DELAY() {
        return DEFAULT_GLUCOMETER_RECONNECT_DELAY;
    }

    public static /* synthetic */ void getDEFAULT_GLUCOMETER_RECONNECT_DELAY$annotations() {
    }
}
