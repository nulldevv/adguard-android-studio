package lowered.K3;

/** ExperimentSlotConfig.kt (K3.c) */
public final class ExperimentSlotConfig {
    /** LK3/c$a; */
    public static Object f;
    /** LK3/g; */
    public Object experiment1;
    /** LK3/g; */
    public Object experiment2;
    /** LK3/g; */
    public Object experiment3;
    public int version;
    /** Ljava/util/List; */
    public Object experiments;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K3.ExperimentSlotConfig$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K3.ExperimentSlotConfig$a) o0).$init(o1);
        api.K3.ExperimentSlotConfig.f = o0;
        return;
    }

    /** <init>(LK3/g;LK3/g;LK3/g;I)V */
    public static void initialize(Object self, Object experiment1, Object experiment2, Object experiment3, int version) throws Throwable {
        Object o0 = null, oA4 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.K3.ExperimentSlotConfig) self).experiment1 = experiment1;
                    ((api.K3.ExperimentSlotConfig) self).experiment2 = experiment2;
                    ((api.K3.ExperimentSlotConfig) self).experiment3 = experiment3;
                    ((api.K3.ExperimentSlotConfig) self).version = version;
                    version = 3;
                    oA4 = new api.K3.ProductExperiment[version];
                    i0 = 0;
                    o0 = null;
                    ((Object[]) oA4)[i0] = experiment1;
                    iA1 = 1;
                    ((Object[]) oA4)[iA1] = experiment2;
                    iA1 = 2;
                    ((Object[]) oA4)[iA1] = experiment3;
                    experiment1 = api.f7.q.r(oA4);
                    ((api.K3.ExperimentSlotConfig) self).experiments = experiment1;
                    experiment2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(experiment1, iA3);
                    ((api.java.util.ArrayList) experiment2).$init(iA3);
                    experiment1 = ((api.java.lang.Iterable) experiment1).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) experiment1).hasNext();
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    experiment3 = ((api.java.util.Iterator) experiment1).next();
                    experiment3 = bridge.Runtime.cast(experiment3, api.K3.ProductExperiment.class);
                    experiment3 = ((api.K3.ProductExperiment) experiment3).d();
                    ((api.java.util.Collection) experiment2).add(experiment3);
                    block = 1; continue;
                case 3:
                    experiment1 = ((api.K3.ExperimentSlotConfig) self).experiments;
                    experiment1 = ((api.java.lang.Iterable) experiment1).iterator();
                case 4:
                    iA3 = ((api.java.util.Iterator) experiment1).hasNext();
                    if (iA3 == 0) { block = 8; continue; }
                case 5:
                    experiment3 = ((api.java.util.Iterator) experiment1).next();
                    experiment3 = bridge.Runtime.cast(experiment3, api.K3.ProductExperiment.class);
                    oA4 = ((api.K3.ProductExperiment) experiment3).c();
                    o0 = ((api.K3.ProductExperiment) experiment3).a();
                    version = ((api.java.util.Set) oA4).contains(o0);
                    if (version == 0) { block = 7; continue; }
                case 6:
                    block = 4; continue;
                case 7:
                    experiment1 = ((api.K3.ProductExperiment) experiment3).d();
                    experiment2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) experiment2).$init();
                    experiment3 = "defaultVariant must be one of variants for ";
                    ((api.java.lang.StringBuilder) experiment2).append(experiment3);
                    ((api.java.lang.StringBuilder) experiment2).append(experiment1);
                    experiment1 = ((api.java.lang.StringBuilder) experiment2).$toString();
                    experiment2 = api.java.lang.IllegalArgumentException.$allocate();
                    experiment1 = ((api.java.lang.Object) experiment1).$toString();
                    ((api.java.lang.IllegalArgumentException) experiment2).$init(experiment1);
                    throw (Throwable) experiment2;
                case 8:
                    experiment1 = api.f7.q.c0(experiment2);
                    iA1 = ((api.java.util.List) experiment1).size();
                    iA2 = ((api.java.util.List) experiment2).size();
                    if (iA1 != iA2) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    experiment1 = api.java.lang.IllegalArgumentException.$allocate();
                    experiment2 = "Experiment names must be unique";
                    experiment2 = ((api.java.lang.Object) experiment2).$toString();
                    ((api.java.lang.IllegalArgumentException) experiment1).$init(experiment2);
                    throw (Throwable) experiment1;
            }
        }
    }

    /** a(Ljava/lang/String;)LK3/g; */
    public static Object a(Object self, Object experimentName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "experimentName";
                    api.kotlin.jvm.internal.Intrinsics.g(experimentName, o0);
                    o0 = ((api.K3.ExperimentSlotConfig) self).experiments;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.K3.ProductExperiment.class);
                    o2 = ((api.K3.ProductExperiment) o2).d();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, experimentName);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.K3.ProductExperiment.class);
                    return o1;
            }
        }
    }

    /** b(I)LK3/g; */
    public static Object b(Object self, int slot) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (slot == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (slot == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (slot == i0) { block = 4; continue; }
                case 3:
                    slot = 0;
                    oA1 = null;
                    block = 7; continue;
                case 4:
                    oA1 = ((api.K3.ExperimentSlotConfig) self).experiment3;
                    block = 7; continue;
                case 5:
                    oA1 = ((api.K3.ExperimentSlotConfig) self).experiment2;
                    block = 7; continue;
                case 6:
                    oA1 = ((api.K3.ExperimentSlotConfig) self).experiment1;
                case 7:
                    return oA1;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object getExperiments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K3.ExperimentSlotConfig) self).experiments;
        return o0;
    }

    /** d(Ljava/lang/String;)I */
    public static int d(Object self, Object experimentName) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "experimentName";
                    api.kotlin.jvm.internal.Intrinsics.g(experimentName, o0);
                    o0 = ((api.K3.ExperimentSlotConfig) self).experiment1;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K3.ProductExperiment) o0).d();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, experimentName);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 15; continue;
                case 5:
                    o0 = ((api.K3.ExperimentSlotConfig) self).experiment2;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.K3.ProductExperiment) o0).d();
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, experimentName);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 2;
                    block = 15; continue;
                case 10:
                    o0 = ((api.K3.ExperimentSlotConfig) self).experiment3;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.K3.ProductExperiment) o0).d();
                case 12:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, experimentName);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    iA1 = 3;
                    block = 15; continue;
                case 14:
                    iA1 = -1;
                case 15:
                    return iA1;
            }
        }
    }

    /** e()I */
    public static int getVersion(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.K3.ExperimentSlotConfig) self).version;
        return i0;
    }
}
