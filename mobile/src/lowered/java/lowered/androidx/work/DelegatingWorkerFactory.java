package lowered.androidx.work;

/** DelegatingWorkerFactory.java (androidx.work.DelegatingWorkerFactory) */
public final class DelegatingWorkerFactory {
    public static String TAG;
    /** Ljava/util/List; */
    public Object mFactories;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "DelegatingWkrFctry";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.DelegatingWorkerFactory.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.work.WorkerFactory) self).$init();
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.androidx.work.DelegatingWorkerFactory) self).mFactories = o0;
        return;
    }

    /** addFactory(Landroidx/work/WorkerFactory;)V */
    public static void addFactory(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.DelegatingWorkerFactory) self).mFactories;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** createWorker(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/ListenableWorker; */
    public static Object createWorker(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.DelegatingWorkerFactory) self).mFactories;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.WorkerFactory.class);
                case 3:
                    try {
                        o1 = ((api.androidx.work.WorkerFactory) o1).createWorker(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (o1 == null) { block = 1; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = caughtError;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unable to instantiate a ListenableWorker (";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ")";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg3 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.DelegatingWorkerFactory.TAG;
                    ((api.androidx.work.Logger) arg3).error(o0, arg2, arg1);
                    throw (Throwable) arg1;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getFactories()Ljava/util/List; */
    public static Object getFactories(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.DelegatingWorkerFactory) self).mFactories;
        return o0;
    }
}
