package lowered.D7;

/** moduleByClassLoader.kt (D7.G) */
public final class G {
    /** Ljava/util/concurrent/ConcurrentMap; */
    public static Object moduleByClassLoader;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.D7.G.moduleByClassLoader = o0;
        return;
    }

    /** a(Ljava/lang/Class;)LO7/k; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = api.P7.d.e(arg1);
                    o0 = api.D7.O.$allocate();
                    ((api.D7.O) o0).$init(arg1);
                    o1 = api.D7.G.moduleByClassLoader;
                    o2 = ((api.java.util.Map) o1).get(o0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                    if (o2 == null) { block = 4; continue; }
                case 1:
                    o3 = ((api.java.lang.ref.Reference) o2).get();
                    o3 = bridge.Runtime.cast(o3, api.O7.RuntimeModuleData.class);
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    return o3;
                case 3:
                    ((api.java.util.concurrent.ConcurrentMap) o1).remove(o0, o2);
                case 4:
                    o1 = api.O7.RuntimeModuleData.c;
                    arg1 = ((api.O7.RuntimeModuleData$a) o1).a(arg1);
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    try {
                        o2 = api.D7.G.moduleByClassLoader;
                        o3 = api.java.lang.ref.WeakReference.$allocate();
                        ((api.java.lang.ref.WeakReference) o3).$init(arg1);
                        o3 = ((api.java.util.concurrent.ConcurrentMap) o2).putIfAbsent(o0, o3);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.ref.WeakReference.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 7:
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    ((api.D7.O) o0).a(o1);
                    return arg1;
                case 9:
                    try {
                        o4 = ((api.java.lang.ref.Reference) o3).get();
                        o4 = bridge.Runtime.cast(o4, api.O7.RuntimeModuleData.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    ((api.D7.O) o0).a(o1);
                    return o4;
                case 12:
                    try {
                        ((api.java.util.concurrent.ConcurrentMap) o2).remove(o0, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 5; continue;
                case 14:
                    arg1 = caughtError;
                    ((api.D7.O) o0).a(o1);
                    throw (Throwable) arg1;
            }
        }
    }
}
