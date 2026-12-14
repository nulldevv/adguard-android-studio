package lowered.androidx.lifecycle;

/** androidx.lifecycle.CompositeGeneratedAdaptersObserver */
public final class CompositeGeneratedAdaptersObserver {
    /** [Landroidx/lifecycle/GeneratedAdapter; */
    public Object[] generatedAdapters;

    /** <init>([Landroidx/lifecycle/GeneratedAdapter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "generatedAdapters";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.lifecycle.CompositeGeneratedAdaptersObserver) self).generatedAdapters = arg1;
        return;
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.androidx.lifecycle.MethodCallsLogger.$allocate();
                    ((api.androidx.lifecycle.MethodCallsLogger) o0).$init();
                    o1 = ((api.androidx.lifecycle.CompositeGeneratedAdaptersObserver) self).generatedAdapters;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i2) { block = 3; continue; }
                case 2:
                    o5 = ((Object[]) o1)[i4];
                    ((api.androidx.lifecycle.GeneratedAdapter) o5).callMethods(arg1, arg2, i3, o0);
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.androidx.lifecycle.CompositeGeneratedAdaptersObserver) self).generatedAdapters;
                    i2 = java.lang.reflect.Array.getLength(o1);
                case 4:
                    if (i3 >= i2) { block = 6; continue; }
                case 5:
                    o4 = ((Object[]) o1)[i3];
                    i5 = 1;
                    ((api.androidx.lifecycle.GeneratedAdapter) o4).callMethods(arg1, arg2, i5, o0);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }
}
