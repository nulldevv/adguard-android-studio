package lowered.androidx.work;

/** WorkerFactory.java (androidx.work.WorkerFactory) */
public abstract class WorkerFactory {
    public static String TAG;

    /** createWorker(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/ListenableWorker; */
    public abstract Object createWorker(Object arg1, String arg2, Object arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "WorkerFactory";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.WorkerFactory.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getDefaultWorkerFactory()Landroidx/work/WorkerFactory; */
    public static Object getDefaultWorkerFactory() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.WorkerFactory$1.$allocate();
        ((api.androidx.work.WorkerFactory$1) o0).$init();
        return o0;
    }

    /** createWorkerWithDefaultFallback(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/ListenableWorker; */
    public static Object createWorkerWithDefaultFallback(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.WorkerFactory) self).createWorker(arg1, arg2, arg3);
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    try {
                        o1 = api.java.lang.Class.forName(arg2);
                        o2 = api.androidx.work.ListenableWorker.class;
                        o1 = ((api.java.lang.Class) o1).asSubclass(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.WorkerFactory.TAG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Invalid class: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(arg2);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o2).error(o3, o4, o1);
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    try {
                        o2 = api.android.content.Context.class;
                        o3 = api.androidx.work.WorkerParameters.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o1).getDeclaredConstructor(o2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg3};
                        arg1 = ((api.java.lang.reflect.Constructor) o1).newInstance(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.ListenableWorker.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    o0 = arg1;
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    arg3 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.WorkerFactory.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not instantiate ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) arg3).error(o1, o2, arg1);
                case 8:
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    iA1 = ((api.androidx.work.ListenableWorker) o0).isUsed();
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = ((api.java.lang.Object) self).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "WorkerFactory (";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ") returned an instance of a ListenableWorker (";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg1 = ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 12:
                    return o0;
            }
        }
    }
}
