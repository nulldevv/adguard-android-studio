package lowered.N2;

/** ExperimentManager.kt (N2.b) */
public final class ExperimentManager {
    /** LN2/b$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** LN2/c; */
    public Object config;
    /** LN2/e; */
    public Object storage;
    /** Ljava/util/Map; */
    public volatile Object c;
    /** Ljava/util/Set; */
    public Object forcePinned;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N2.ExperimentManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N2.ExperimentManager$a) o0).$init(o1);
        api.N2.ExperimentManager.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.N2.ExperimentManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.N2.ExperimentManager.f = o0;
        return;
    }

    /** <init>(LN2/c;LN2/e;)V */
    public static void initialize(Object self, Object arg1, Object storage) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "config";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "storage";
                    api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.N2.ExperimentManager) self).config = arg1;
                    ((api.N2.ExperimentManager) self).storage = storage;
                    o0 = api.n6.L.h();
                    ((api.N2.ExperimentManager) self).assignments = o0;
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    ((api.N2.ExperimentManager) self).forcePinned = o0;
                    i0 = ((api.N2.ExperimentStorage) storage).a();
                    i1 = ((api.N2.ExperimentSlotConfig) arg1).getVersion();
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o1 = api.N2.ExperimentManager.f;
                    i2 = ((api.N2.ExperimentSlotConfig) arg1).getVersion();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Slot config version changed (";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = " -> ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o0 = "), clearing assignments";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).info(o0);
                    ((api.N2.ExperimentStorage) storage).e();
                    iA1 = ((api.N2.ExperimentSlotConfig) arg1).getVersion();
                    ((api.N2.ExperimentStorage) storage).b(iA1);
                    block = 3; continue;
                case 2:
                    ((api.N2.ExperimentManager) self).e();
                case 3:
                    return;
            }
        }
    }

    /** a(I)Ljava/lang/String; */
    public static Object a(Object self, int slot) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.ExperimentManager) self).config;
                    oA1 = ((api.N2.ExperimentSlotConfig) o0).a(slot);
                    i0 = 0;
                    o0 = null;
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.N2.ExperimentManager) self).assignments;
                    oA1 = ((api.N2.ProductExperiment) oA1).d();
                    oA1 = ((api.java.util.Map) o1).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.N2.ExperimentAssignment.class);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.N2.ExperimentAssignment) oA1).c();
                case 4:
                    return o0;
            }
        }
    }

    /** b(LN2/i;)V */
    public static void b(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "response";
                    api.kotlin.jvm.internal.Intrinsics.f(response, o0);
                    o0 = ((api.N2.ExperimentManager) self).assignments;
                    o1 = ((api.N2.ExperimentManager) self).config;
                    o1 = ((api.N2.ExperimentSlotConfig) o1).getExperiments();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.N2.ProductExperiment.class);
                    o5 = ((api.N2.ProductExperiment) o4).d();
                    i5 = ((api.java.util.Map) o0).containsKey(o5);
                    if (i5 != 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.N2.ExperimentManager) self).forcePinned;
                    o4 = ((api.N2.ProductExperiment) o4).d();
                    i4 = ((api.java.util.Set) o5).contains(o4);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 5:
                    o0 = api.n6.L.w(o0);
                    o1 = ((api.java.util.List) o2).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.N2.ProductExperiment.class);
                    o3 = ((api.N2.ExperimentManager) self).config;
                    o4 = ((api.N2.ProductExperiment) o2).d();
                    i3 = ((api.N2.ExperimentSlotConfig) o3).c(o4);
                    o4 = api.N2.ExperimentSlotConfig.f;
                    o4 = ((api.N2.ExperimentSlotConfig$a) o4).a(i3);
                    o5 = ((api.N2.SessionStartResponse$i) response).a();
                    o5 = ((api.java.util.Map) o5).get(o4);
                    o5 = bridge.Runtime.cast(o5, api.N2.SessionStartResponse$j.class);
                    o6 = " (slot ";
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    o3 = api.N2.ExperimentManager.f;
                    o2 = ((api.N2.ProductExperiment) o2).d();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o7 = "No assignment for ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o2 = "), using default";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o3).debug(o2);
                    block = 6; continue;
                case 9:
                    o7 = ((api.N2.SessionStartResponse$j) o5).a();
                    o8 = ((api.N2.ProductExperiment) o2).d();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o7, o8);
                    if (i7 != 0) { block = 11; continue; }
                case 10:
                    o3 = api.N2.ExperimentManager.f;
                    o2 = ((api.N2.ProductExperiment) o2).d();
                    o5 = ((api.N2.SessionStartResponse$j) o5).a();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Experiment name mismatch for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ": expected ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    o2 = ", got ";
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o3).warn(o2);
                    block = 6; continue;
                case 11:
                    o7 = ((api.N2.SessionStartResponse$j) o5).b();
                    o8 = ((api.N2.ProductExperiment) o2).d();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = "-";
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = ((api.java.lang.StringBuilder) o9).$toString();
                    o7 = api.V7.o.s0(o7, o8);
                    o8 = ((api.N2.ProductExperiment) o2).b(o7);
                    if (o8 != null) { block = 13; continue; }
                case 12:
                    o3 = api.N2.ExperimentManager.f;
                    o4 = ((api.N2.SessionStartResponse$j) o5).b();
                    o2 = ((api.N2.ProductExperiment) o2).d();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Unknown variant \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    o6 = "\' (version_name=\'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "\') for ";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ", not pinning";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o3).warn(o2);
                    block = 6; continue;
                case 13:
                    o7 = api.N2.ExperimentAssignment.$allocate();
                    o8 = ((api.N2.ProductExperiment) o2).d();
                    o9 = ((api.N2.SessionStartResponse$j) o5).b();
                    ((api.N2.ExperimentAssignment) o7).$init(o8, o9, i3);
                    o3 = ((api.N2.ProductExperiment) o2).d();
                    ((api.java.util.Map) o0).put(o3, o7);
                    o3 = ((api.N2.ExperimentManager) self).storage;
                    ((api.N2.ExperimentStorage) o3).c(o7);
                    o3 = api.N2.ExperimentManager.f;
                    o2 = ((api.N2.ProductExperiment) o2).d();
                    o5 = ((api.N2.SessionStartResponse$j) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Pinned ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    o2 = " -> ";
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.Logger) o3).info(o2);
                    block = 6; continue;
                case 14:
                    ((api.N2.ExperimentManager) self).assignments = o0;
                    return;
            }
        }
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.ExperimentManager) self).config;
                    o0 = ((api.N2.ExperimentSlotConfig) o0).getExperiments();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.N2.ProductExperiment.class);
                    o4 = ((api.N2.ExperimentManager) self).assignments;
                    o3 = ((api.N2.ProductExperiment) o3).d();
                    i3 = ((api.java.util.Map) o4).containsKey(o3);
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    i0 = ((api.java.util.List) o1).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.n6.L.h();
                    return o0;
                case 6:
                    i0 = 10;
                    i0 = api.n6.q.x(o1, i0);
                    i0 = api.n6.L.d(i0);
                    i2 = 16;
                    i0 = api.H6.l.c(i0, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.N2.ProductExperiment.class);
                    o3 = api.N2.ExperimentSlotConfig.f;
                    o4 = ((api.N2.ExperimentManager) self).config;
                    o5 = ((api.N2.ProductExperiment) o1).d();
                    i4 = ((api.N2.ExperimentSlotConfig) o4).c(o5);
                    o3 = ((api.N2.ExperimentSlotConfig$a) o3).a(i4);
                    o1 = ((api.N2.ProductExperiment) o1).d();
                    o1 = api.m6.Tuples$t.a(o3, o1);
                    o3 = ((api.m6.Tuples$n) o1).c();
                    o1 = ((api.m6.Tuples$n) o1).d();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 7; continue;
                case 9:
                    return o2;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int d(Object self, Object experimentName, Object variantName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "experimentName";
                    api.kotlin.jvm.internal.Intrinsics.f(experimentName, o0);
                    o0 = "variantName";
                    api.kotlin.jvm.internal.Intrinsics.f(variantName, o0);
                    o0 = ((api.N2.ExperimentManager) self).config;
                    i0 = ((api.N2.ExperimentSlotConfig) o0).c(experimentName);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    variantName = api.N2.ExperimentManager.f;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot force-pin: experiment \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(experimentName);
                    experimentName = "\' not found in slot config";
                    ((api.java.lang.StringBuilder) o0).append(experimentName);
                    experimentName = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) variantName).warn(experimentName);
                    iA1 = 0;
                    experimentName = null;
                    return iA1;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(experimentName);
                    o2 = "-";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(variantName);
                    variantName = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.N2.ExperimentAssignment.$allocate();
                    ((api.N2.ExperimentAssignment) o1).$init(experimentName, variantName, i0);
                    o2 = ((api.N2.ExperimentManager) self).storage;
                    ((api.N2.ExperimentStorage) o2).c(o1);
                    o2 = ((api.N2.ExperimentManager) self).forcePinned;
                    ((api.java.util.Set) o2).add(experimentName);
                    o2 = ((api.N2.ExperimentManager) self).assignments;
                    o1 = api.m6.Tuples$t.a(experimentName, o1);
                    o1 = api.n6.L.p(o2, o1);
                    ((api.N2.ExperimentManager) self).assignments = o1;
                    o1 = api.N2.ExperimentManager.f;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Force-pinned ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(experimentName);
                    experimentName = " -> ";
                    ((api.java.lang.StringBuilder) o2).append(experimentName);
                    ((api.java.lang.StringBuilder) o2).append(variantName);
                    experimentName = " (slot ";
                    ((api.java.lang.StringBuilder) o2).append(experimentName);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    experimentName = ")";
                    ((api.java.lang.StringBuilder) o2).append(experimentName);
                    experimentName = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).info(experimentName);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.N2.ExperimentManager) self).config;
                    o1 = ((api.N2.ExperimentSlotConfig) o1).getExperiments();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.N2.ProductExperiment.class);
                    o3 = ((api.N2.ExperimentManager) self).config;
                    o4 = ((api.N2.ProductExperiment) o2).d();
                    i3 = ((api.N2.ExperimentSlotConfig) o3).c(o4);
                    o4 = ((api.N2.ExperimentManager) self).storage;
                    o3 = ((api.N2.ExperimentStorage) o4).d(i3);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    o4 = ((api.N2.ExperimentAssignment) o3).a();
                    o2 = ((api.N2.ProductExperiment) o2).d();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o4, o2);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o2 = ((api.N2.ExperimentAssignment) o3).a();
                    ((api.java.util.Map) o0).put(o2, o3);
                    o2 = api.N2.ExperimentManager.f;
                    o4 = ((api.N2.ExperimentAssignment) o3).a();
                    o3 = ((api.N2.ExperimentAssignment) o3).c();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Loaded pinned assignment: ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " -> ";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o2).debug(o3);
                    block = 1; continue;
                case 5:
                    ((api.N2.ExperimentManager) self).assignments = o0;
                    return;
            }
        }
    }
}
