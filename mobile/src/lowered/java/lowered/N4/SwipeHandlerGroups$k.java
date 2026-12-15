package lowered.N4;

/** SwipeHandlerGroups.kt (N4.k) */
public final class SwipeHandlerGroups$k {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.N4.SwipeHandlerGroups$b0) self).$init(context);
        return;
    }

    /** d(Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object self, Object action) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.g(action, o0);
                    o0 = ((api.N4.SwipeHandlerGroups$b0) self).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    ((api.kotlin.jvm.functions.Function1) action).invoke(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
