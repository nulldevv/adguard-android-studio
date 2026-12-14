package lowered.androidx.work;

/** androidx.work.OneTimeWorkRequest$Companion */
public final class OneTimeWorkRequest$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.OneTimeWorkRequest$Companion) self).$init();
        return;
    }

    /** from(Ljava/lang/Class;)Landroidx/work/OneTimeWorkRequest; */
    public static Object from(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "workerClass";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.androidx.work.OneTimeWorkRequest$Builder.$allocate();
        ((api.androidx.work.OneTimeWorkRequest$Builder) o0).$init(arg1);
        arg1 = ((api.androidx.work.WorkRequest$Builder) o0).build();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.OneTimeWorkRequest.class);
        return arg1;
    }

    /** from(Ljava/util/List;)Ljava/util/List; */
    public static Object from$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "workerClasses";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    o2 = api.androidx.work.OneTimeWorkRequest$Builder.$allocate();
                    ((api.androidx.work.OneTimeWorkRequest$Builder) o2).$init(o1);
                    o1 = ((api.androidx.work.WorkRequest$Builder) o2).build();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.OneTimeWorkRequest.class);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
