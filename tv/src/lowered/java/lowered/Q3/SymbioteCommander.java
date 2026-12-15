package lowered.Q3;

/** SymbioteCommander.kt (Q3.b) */
public final class SymbioteCommander {
    /** Ljava/util/List; */
    public Object symbiotes;
    /** LQ3/f; */
    public Object configuration;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.n6.q.m();
        ((api.Q3.SymbioteCommander) self).symbiotes = o0;
        o0 = api.Q3.SymbioteCommander$a.$allocate();
        ((api.Q3.SymbioteCommander$a) o0).$init();
        ((api.Q3.SymbioteCommander) self).configuration = o0;
        return;
    }

    /** a(LQ3/d;Landroid/content/Context;)Landroid/content/Context; */
    public static Object a(Object self, Object activity, Object newBase) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = "newBase";
                    api.kotlin.jvm.internal.Intrinsics.f(newBase, o0);
                    o0 = ((api.Q3.SymbioteCommander) self).symbiotes;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.Q3.Symbiote.class);
                    newBase = ((api.Q3.Symbiote) o1).a(activity, newBase);
                    if (newBase == null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    iA1 = 0;
                    activity = null;
                    return activity;
                case 5:
                    return newBase;
            }
        }
    }

    /** b(LQ3/d;Landroid/content/Intent;)V */
    public static void b(Object self, Object activity, Object intent) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = ((api.Q3.SymbioteCommander) self).symbiotes;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.Q3.Symbiote.class);
                    ((api.Q3.Symbiote) o1).b(activity, intent);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(LQ3/d;)V */
    public static void c(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = ((api.Q3.SymbioteCommander) self).symbiotes;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.Q3.Symbiote.class);
                    ((api.Q3.Symbiote) o1).c(activity);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(LQ3/d;)Ljava/util/List; */
    public static Object d(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = ((api.Q3.SymbioteCommander) self).symbiotes;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.Q3.Symbiote.class);
                    o2 = ((api.Q3.Symbiote) o2).d(activity);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** e(LQ3/d;Landroid/os/Bundle;)Ljava/util/List; */
    public static Object e(Object self, Object activity, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = ((api.Q3.SymbioteCommander) self).symbiotes;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.Q3.Symbiote.class);
                    o2 = ((api.Q3.Symbiote) o2).e(activity, savedInstanceState);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** f(LQ3/d;Landroid/os/Bundle;)Ljava/util/List; */
    public static Object f(Object self, Object activity, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = ((api.Q3.SymbioteCommander) self).symbiotes;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.Q3.Symbiote.class);
                    o2 = ((api.Q3.Symbiote) o2).f(activity, savedInstanceState);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** g(LQ3/d;)V */
    public static void g(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = ((api.Q3.SymbioteCommander) self).symbiotes;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.Q3.Symbiote.class);
                    ((api.Q3.Symbiote) o1).g(activity);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h(LQ3/f;)V */
    public static void setConfiguration(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.Q3.SymbioteCommander) self).configuration = arg1;
        return;
    }

    /** i(Ljava/util/List;)V */
    public static void setSymbiotes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.Q3.SymbioteCommander) self).symbiotes = arg1;
        return;
    }

    /** j(LQ3/f;)LQ3/b; */
    public static Object j(Object self, Object configuration) throws Throwable {
        Object o0 = null;
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
        ((api.Q3.SymbioteCommander) self).configuration = configuration;
        return self;
    }
}
