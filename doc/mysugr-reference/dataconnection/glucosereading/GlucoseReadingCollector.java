package com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading;

import com.mysugr.logbook.common.glucometer.api.dataconnection.GlucoseReading;
import com.mysugr.logbook.common.glucometer.api.dataconnection.GlucoseReadingImporterFactory;
import com.mysugr.logbook.common.glucometer.api.devicestore.BloodGlucoseMeterDevice;
import com.mysugr.monitoring.log.Log;
import cu.p;
import ea.d;
import gx.d0;
import gx.f0;
import java.util.Collection;
import java.util.LinkedHashSet;
import kh.v1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.q;
import qt.j;
import st.e;
import st.i;
import tt.a;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R&\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0017j\b\u0012\u0004\u0012\u00020\t`\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingCollector;", "", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseMeterDevice;", "bloodGlucoseMeterDevice", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReadingImporterFactory;", "glucoseReadingImporterFactory", "<init>", "(Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseMeterDevice;Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReadingImporterFactory;)V", "", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReading;", "getGlucoseReadingsAndClear", "()Ljava/util/Collection;", "", "onImportCompleted", "(Lqt/d;)Ljava/lang/Object;", "startImport", "()V", "endImport", "glucoseObject", "addGlucoseReading", "(Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReading;)V", "Lcom/mysugr/logbook/common/glucometer/api/devicestore/BloodGlucoseMeterDevice;", "Lcom/mysugr/logbook/common/glucometer/api/dataconnection/GlucoseReadingImporterFactory;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "glucoseReadings", "Ljava/util/LinkedHashSet;", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingCollector$State;", "state", "Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingCollector$State;", "Companion", "State", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlucoseReadingCollector {
    public static final String TAG = "LogbookGlucoseReadingCollector";
    private final BloodGlucoseMeterDevice bloodGlucoseMeterDevice;
    private final GlucoseReadingImporterFactory glucoseReadingImporterFactory;
    private LinkedHashSet<GlucoseReading> glucoseReadings;
    private State state;

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mysugr/logbook/feature/glucometer/generic/dataconnection/glucosereading/GlucoseReadingCollector$State;", "", "<init>", "(Ljava/lang/String;I)V", "Idle", "Importing", "logbook-android.feature.glucometer.glucometer-generic.glucometer-generic-dataconnection"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum State {
        Idle,
        Importing;

        private static final /* synthetic */ a $ENTRIES = d.f0(values());

        public static a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.Importing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading.GlucoseReadingCollector$addGlucoseReading$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgx/d0;", "", "<anonymous>", "(Lgx/d0;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading.GlucoseReadingCollector$addGlucoseReading$2", f = "GlucoseReadingCollector.kt", l = {56}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass2 extends i implements p {
        int label;

        public AnonymousClass2(qt.d<? super AnonymousClass2> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final qt.d<Unit> create(Object obj, qt.d<?> dVar) {
            return GlucoseReadingCollector.this.new AnonymousClass2(dVar);
        }

        @Override // cu.p
        public final Object invoke(d0 d0Var, qt.d<? super Unit> dVar) {
            return ((AnonymousClass2) create(d0Var, dVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            rt.a aVar = rt.a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseReadingCollector glucoseReadingCollector = GlucoseReadingCollector.this;
                this.label = 1;
                if (glucoseReadingCollector.onImportCompleted(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading.GlucoseReadingCollector$endImport$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgx/d0;", "", "<anonymous>", "(Lgx/d0;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading.GlucoseReadingCollector$endImport$2", f = "GlucoseReadingCollector.kt", l = {34}, m = "invokeSuspend", v = 1)
    public static final class C07082 extends i implements p {
        int label;

        public C07082(qt.d<? super C07082> dVar) {
            super(2, dVar);
        }

        @Override // st.a
        public final qt.d<Unit> create(Object obj, qt.d<?> dVar) {
            return GlucoseReadingCollector.this.new C07082(dVar);
        }

        @Override // cu.p
        public final Object invoke(d0 d0Var, qt.d<? super Unit> dVar) {
            return ((C07082) create(d0Var, dVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // st.a
        public final Object invokeSuspend(Object obj) {
            rt.a aVar = rt.a.f27981a;
            int i5 = this.label;
            if (i5 == 0) {
                v1.z0(obj);
                GlucoseReadingCollector glucoseReadingCollector = GlucoseReadingCollector.this;
                this.label = 1;
                if (glucoseReadingCollector.onImportCompleted(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v1.z0(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public GlucoseReadingCollector(BloodGlucoseMeterDevice bloodGlucoseMeterDevice, GlucoseReadingImporterFactory glucoseReadingImporterFactory) {
        q.f(bloodGlucoseMeterDevice, "bloodGlucoseMeterDevice");
        q.f(glucoseReadingImporterFactory, "glucoseReadingImporterFactory");
        this.bloodGlucoseMeterDevice = bloodGlucoseMeterDevice;
        this.glucoseReadingImporterFactory = glucoseReadingImporterFactory;
        this.glucoseReadings = new LinkedHashSet<>();
        this.state = State.Idle;
    }

    private final synchronized Collection<GlucoseReading> getGlucoseReadingsAndClear() {
        LinkedHashSet<GlucoseReading> linkedHashSet;
        linkedHashSet = this.glucoseReadings;
        this.glucoseReadings = new LinkedHashSet<>();
        return linkedHashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onImportCompleted(qt.d<? super Unit> dVar) {
        Object objImportGlucoseReadings = this.glucoseReadingImporterFactory.get().importGlucoseReadings(this.bloodGlucoseMeterDevice, getGlucoseReadingsAndClear(), dVar);
        return objImportGlucoseReadings == rt.a.f27981a ? objImportGlucoseReadings : Unit.INSTANCE;
    }

    public final void addGlucoseReading(GlucoseReading glucoseObject) {
        boolean z5;
        q.f(glucoseObject, "glucoseObject");
        synchronized (this) {
            try {
                int i5 = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
                z5 = true;
                if (i5 == 1) {
                    Log.INSTANCE.d(TAG, "connection state is idle -> import immediately");
                } else {
                    if (i5 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z5 = false;
                }
                this.glucoseReadings.add(glucoseObject);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z5) {
            f0.D(j.f27021a, new AnonymousClass2(null));
        }
    }

    public final void endImport() throws Throwable {
        Log.INSTANCE.d(TAG, "end import");
        synchronized (this) {
            this.state = State.Idle;
            Unit unit = Unit.INSTANCE;
        }
        f0.D(j.f27021a, new C07082(null));
    }

    public final synchronized void startImport() {
        Log.INSTANCE.d(TAG, "start import");
        this.state = State.Importing;
    }
}
