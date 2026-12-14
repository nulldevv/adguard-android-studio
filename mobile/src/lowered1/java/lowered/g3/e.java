package lowered.g3;

/** g3.e */
public final class e {
    /** Landroid/app/Activity; */
    public Object a;
    /** [Landroid/view/View; */
    public Object[] b;
    public int c;

    /** <init>(Landroid/app/Activity;[Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "views";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.g3.e) self).a = arg1;
        arg1 = api.f7.i.y0(arg2);
        iA2 = 0;
        arg2 = null;
        arg2 = new api.android.view.View[iA2];
        arg1 = ((api.java.util.Collection) arg1).toArray(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View[].class);
        ((api.g3.e) self).b = arg1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.e) self).a;
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o1 = "getDecorView(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.g3.e) self).c(o0);
                    o0 = ((api.g3.e) self).b;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    api.W4.r.b(o4, i2, i6, o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.e) self).a;
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o1 = "getDecorView(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.g3.e) self).d(o0);
                    o0 = ((api.g3.e) self).b;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    api.W4.r.c(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(Landroid/view/View;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) arg1).getSystemUiVisibility();
        ((api.g3.e) self).c = i0;
        i0 = 5894;
        ((api.android.view.View) arg1).setSystemUiVisibility(i0);
        return;
    }

    /** d(Landroid/view/View;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.g3.e) self).c;
        ((api.android.view.View) arg1).setSystemUiVisibility(i0);
        return;
    }
}
