package lowered.androidx.activity.contextaware;

/** androidx.activity.contextaware.ContextAwareHelper */
public final class ContextAwareHelper {
    /** Landroid/content/Context; */
    public volatile Object context;
    /** Ljava/util/Set; */
    public Object listeners;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).$init();
        ((api.androidx.activity.contextaware.ContextAwareHelper) self).listeners = o0;
        return;
    }

    /** addOnContextAvailableListener(Landroidx/activity/contextaware/OnContextAvailableListener;)V */
    public static void addOnContextAvailableListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.activity.contextaware.ContextAwareHelper) self).context;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.activity.contextaware.OnContextAvailableListener) arg1).onContextAvailable(o0);
                case 2:
                    o0 = ((api.androidx.activity.contextaware.ContextAwareHelper) self).listeners;
                    ((api.java.util.Set) o0).add(arg1);
                    return;
            }
        }
    }

    /** clearAvailableContext()V */
    public static void clearAvailableContext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.activity.contextaware.ContextAwareHelper) self).context = o0;
        return;
    }

    /** dispatchOnContextAvailable(Landroid/content/Context;)V */
    public static void dispatchOnContextAvailable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.activity.contextaware.ContextAwareHelper) self).context = arg1;
                    o0 = ((api.androidx.activity.contextaware.ContextAwareHelper) self).listeners;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.activity.contextaware.OnContextAvailableListener.class);
                    ((api.androidx.activity.contextaware.OnContextAvailableListener) o1).onContextAvailable(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** peekAvailableContext()Landroid/content/Context; */
    public static Object peekAvailableContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.contextaware.ContextAwareHelper) self).context;
        return o0;
    }

    /** removeOnContextAvailableListener(Landroidx/activity/contextaware/OnContextAvailableListener;)V */
    public static void removeOnContextAvailableListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.activity.contextaware.ContextAwareHelper) self).listeners;
        ((api.java.util.Set) o0).remove(arg1);
        return;
    }
}
