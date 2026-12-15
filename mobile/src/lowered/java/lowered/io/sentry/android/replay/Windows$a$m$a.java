package lowered.io.sentry.android.replay;

/** Windows.kt (io.sentry.android.replay.m$a) */
public final class Windows$a$m$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.util.ArrayList) self).$init();
        return;
    }

    /** a(Landroid/view/View;)Z */
    public static int a(Object self, Object element) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "element";
                    api.kotlin.jvm.internal.Intrinsics.g(element, o0);
                    o0 = api.io.sentry.android.replay.Windows$m.a;
                    o0 = ((api.io.sentry.android.replay.Windows$m) o0).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.Windows$d.class);
                    i2 = 1;
                    ((api.io.sentry.android.replay.Windows$d) o1).f(element, i2);
                    block = 1; continue;
                case 3:
                    iA1 = ((api.java.util.ArrayList) self).$parent$add(element);
                    return iA1;
            }
        }
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        iA1 = ((api.io.sentry.android.replay.Windows$a$m$a) self).a(arg1);
        return iA1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object elements) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.g(elements, o0);
                    o0 = api.io.sentry.android.replay.Windows$m.a;
                    o0 = ((api.io.sentry.android.replay.Windows$m) o0).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.Windows$d.class);
                    o2 = ((api.java.lang.Iterable) elements).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    i4 = 1;
                    ((api.io.sentry.android.replay.Windows$d) o1).f(o3, i4);
                    block = 3; continue;
                case 5:
                    iA1 = ((api.java.util.ArrayList) self).$parent$addAll(elements);
                    return iA1;
            }
        }
    }

    /** b(Landroid/view/View;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$contains(arg1);
        return iA1;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.util.ArrayList) self).$parent$size();
        return i0;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    iA1 = ((api.io.sentry.android.replay.Windows$a$m$a) self).b(arg1);
                    return iA1;
            }
        }
    }

    /** d(Landroid/view/View;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$indexOf(arg1);
        return iA1;
    }

    /** e(Landroid/view/View;)I */
    public static int e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$lastIndexOf(arg1);
        return iA1;
    }

    /** g(I)Landroid/view/View; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.io.sentry.android.replay.Windows$a$m$a) self).j(arg1);
        return oA1;
    }

    /** h(Landroid/view/View;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$remove(arg1);
        return iA1;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    iA1 = ((api.io.sentry.android.replay.Windows$a$m$a) self).d(arg1);
                    return iA1;
            }
        }
    }

    /** j(I)Landroid/view/View; */
    public static Object j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.java.util.ArrayList) self).$parent$remove(arg1);
                    o0 = "super.removeAt(index)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA1, o0);
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.View.class);
                    o0 = api.io.sentry.android.replay.Windows$m.a;
                    o0 = ((api.io.sentry.android.replay.Windows$m) o0).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.Windows$d.class);
                    i2 = 0;
                    o2 = null;
                    ((api.io.sentry.android.replay.Windows$d) o1).f(oA1, i2);
                    block = 1; continue;
                case 3:
                    return oA1;
            }
        }
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    iA1 = ((api.io.sentry.android.replay.Windows$a$m$a) self).e(arg1);
                    return iA1;
            }
        }
    }

    /** remove(I)Ljava/lang/Object; */
    public static Object remove(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.io.sentry.android.replay.Windows$a$m$a) self).g(arg1);
        return oA1;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    iA1 = ((api.io.sentry.android.replay.Windows$a$m$a) self).h(arg1);
                    return iA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.Windows$a$m$a) self).c();
        return i0;
    }
}
