package com.mysugr.bluecandy.service.glucose;

import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue;
import com.mysugr.monitoring.log.Log;
import cu.p;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import lt.c0;
import qt.d;
import qx.a;
import st.c;
import st.e;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012R0\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R0\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R0\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/GlucoseMeasurementCache;", "", "Lkotlin/Function2;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurement;", "Lqt/d;", "", "onGlucoseMeasurement", "<init>", "(Lcu/p;)V", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;", "value", "onMeasurementValue", "(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementValue;Lqt/d;)Ljava/lang/Object;", "Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;", "context", "onMeasurementContext", "(Lcom/mysugr/bluecandy/service/glucose/glucosemeassurement/GlucoseMeasurementContext;Lqt/d;)Ljava/lang/Object;", "finish", "()V", "Lcu/p;", "Ljava/util/HashMap;", "Llt/c0;", "Lkotlin/collections/HashMap;", "contextCache", "Ljava/util/HashMap;", "valueCache", "Lqx/a;", "cacheMutex", "Lqx/a;", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlucoseMeasurementCache {
    private final a cacheMutex;
    private final HashMap<c0, GlucoseMeasurementContext> contextCache;
    private final p onGlucoseMeasurement;
    private final HashMap<c0, GlucoseMeasurementValue> valueCache;

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache$onMeasurementContext$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache", f = "GlucoseMeasurementCache.kt", l = {76, 50}, m = "onMeasurementContext", v = 1)
    public static final class AnonymousClass1 extends c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GlucoseMeasurementCache.this.onMeasurementContext(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache$onMeasurementValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache", f = "GlucoseMeasurementCache.kt", l = {22, 76, 36}, m = "onMeasurementValue", v = 1)
    public static final class C02191 extends c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C02191(d<? super C02191> dVar) {
            super(dVar);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GlucoseMeasurementCache.this.onMeasurementValue(null, this);
        }
    }

    public GlucoseMeasurementCache(p onGlucoseMeasurement) {
        q.f(onGlucoseMeasurement, "onGlucoseMeasurement");
        this.onGlucoseMeasurement = onGlucoseMeasurement;
        this.contextCache = new HashMap<>();
        this.valueCache = new HashMap<>();
        this.cacheMutex = qx.e.a();
    }

    public final void finish() {
        if (!this.valueCache.isEmpty()) {
            Log.INSTANCE.logNonFatalCrash("A glucose measurement value was not imported, as it was supposed to be matched with a context that was never imported.");
        }
        if (!this.contextCache.isEmpty()) {
            Log.INSTANCE.logNonFatalCrash("A glucose measurement context was not imported, as it was supposed to be matched with a value that was never imported.");
        }
        this.contextCache.clear();
        this.valueCache.clear();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        if (r9.invoke(r11, r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onMeasurementContext(com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext r10, qt.d<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache$onMeasurementContext$1 r0 = (com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache$onMeasurementContext$1 r0 = new com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache$onMeasurementContext$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            rt.a r1 = rt.a.f27981a
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L40
            if (r2 != r4) goto L38
            java.lang.Object r9 = r0.L$2
            com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue r9 = (com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue) r9
            java.lang.Object r9 = r0.L$1
            com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue r9 = (com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue) r9
            java.lang.Object r9 = r0.L$0
            com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext r9 = (com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext) r9
            kh.v1.z0(r11)
            goto La3
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            java.lang.Object r10 = r0.L$1
            qx.a r10 = (qx.a) r10
            java.lang.Object r2 = r0.L$0
            com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext r2 = (com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext) r2
            kh.v1.z0(r11)
            r11 = r10
            r10 = r2
            goto L62
        L4e:
            kh.v1.z0(r11)
            qx.a r11 = r9.cacheMutex
            r0.L$0 = r10
            r0.L$1 = r11
            r0.I$0 = r3
            r0.label = r5
            java.lang.Object r2 = r11.a(r6, r0)
            if (r2 != r1) goto L62
            goto La2
        L62:
            java.util.HashMap<lt.c0, com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue> r2 = r9.valueCache     // Catch: java.lang.Throwable -> L84
            short r5 = r10.m939getSequenceNumberMh2AYeg()     // Catch: java.lang.Throwable -> L84
            lt.c0 r7 = new lt.c0     // Catch: java.lang.Throwable -> L84
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L84
            java.lang.Object r2 = r2.remove(r7)     // Catch: java.lang.Throwable -> L84
            com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue r2 = (com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue) r2     // Catch: java.lang.Throwable -> L84
            if (r2 != 0) goto L86
            java.util.HashMap<lt.c0, com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext> r5 = r9.contextCache     // Catch: java.lang.Throwable -> L84
            short r7 = r10.m939getSequenceNumberMh2AYeg()     // Catch: java.lang.Throwable -> L84
            lt.c0 r8 = new lt.c0     // Catch: java.lang.Throwable -> L84
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L84
            r5.put(r8, r10)     // Catch: java.lang.Throwable -> L84
            goto L86
        L84:
            r9 = move-exception
            goto La6
        L86:
            r11.f(r6)
            if (r2 == 0) goto La3
            cu.p r9 = r9.onGlucoseMeasurement
            com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurement r11 = new com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurement
            r11.<init>(r2, r10)
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.I$0 = r3
            r0.label = r4
            java.lang.Object r9 = r9.invoke(r11, r0)
            if (r9 != r1) goto La3
        La2:
            return r1
        La3:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        La6:
            r11.f(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache.onMeasurementContext(com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext, qt.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #0 {all -> 0x00ab, blocks: (B:28:0x0089, B:30:0x009c), top: B:43:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if (r9.invoke(r11, r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c7, code lost:
    
        if (r9.invoke(r11, r0) == r1) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onMeasurementValue(com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue r10, qt.d<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysugr.bluecandy.service.glucose.GlucoseMeasurementCache.onMeasurementValue(com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue, qt.d):java.lang.Object");
    }
}
