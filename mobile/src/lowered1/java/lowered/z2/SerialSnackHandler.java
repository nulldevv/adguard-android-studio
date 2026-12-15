package lowered.z2;

/** SerialSnackHandler.kt (z2.b) */
public final class SerialSnackHandler {
    /** Landroid/view/View; */
    public Object rootView;
    /** Ljava/util/List; */
    public Object snacks;
    /** Lb5/a; */
    public Object snackBar;
    /** Lz2/a; */
    public Object currentSnackBundle;

    /** <init>(Landroid/view/View;Ljava/util/List;)V */
    public static void initialize(Object self, Object rootView, Object snacks) throws Throwable {
        Object o0 = null;
        o0 = "rootView";
        api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
        o0 = "snacks";
        api.kotlin.jvm.internal.Intrinsics.g(snacks, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z2.SerialSnackHandler) self).rootView = rootView;
        ((api.z2.SerialSnackHandler) self).snacks = snacks;
        return;
    }

    /** a(Lz2/b;)Lz2/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.z2.SerialSnackHandler) arg1).currentSnackBundle;
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.SerialSnackHandler) self).currentSnackBundle;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.z2.SerialSnackBundle) o0).getOnDismiss();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.t7.Functions$a) o0).invoke();
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.z2.SerialSnackHandler) self).currentSnackBundle = o0;
                    o0 = ((api.z2.SerialSnackHandler) self).snackBar;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.b5.SnackbarWrapper) o0).c(i1);
                case 5:
                    return;
            }
        }
    }

    /** c(Lb5/a;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.b5.SnackbarWrapper) arg1).b();
        o0 = api.z2.SerialSnackHandler$a.$allocate();
        ((api.z2.SerialSnackHandler$a) o0).$init(self);
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).addCallback(o0);
        return;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.SerialSnackHandler) self).snacks;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.z2.SerialSnackBundle.class);
                    o2 = ((api.z2.SerialSnackBundle) o2).getShouldShowSnack();
                    o2 = ((api.t7.Functions$a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.z2.SerialSnackBundle.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 7:
                    o0 = ((api.z2.SerialSnackHandler) self).currentSnackBundle;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i2 = 1;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    o0 = api.a5.Snack$h.$allocate();
                    o3 = ((api.z2.SerialSnackHandler) self).rootView;
                    ((api.a5.Snack$h) o0).$init(o3);
                    o3 = ((api.z2.SerialSnackBundle) o1).getSnackMessage();
                    o4 = api.z2.SerialSnackHandler$b.$allocate();
                    ((api.z2.SerialSnackHandler$b) o4).$init(o1, self);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).u(o3, o4);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    o3 = ((api.z2.SerialSnackBundle) o1).getSnackActionText();
                    o4 = api.z2.SerialSnackHandler$c.$allocate();
                    ((api.z2.SerialSnackHandler$c) o4).$init(o1);
                    o0 = ((api.a5.DefaultSnackBuilder) o0).E(o3, o4);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    o3 = api.z2.SerialSnackHandler$d.$allocate();
                    ((api.z2.SerialSnackHandler$d) o3).$init(self);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).w(o3);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i3 = -2;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).k(i3);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.b5.DefaultSnackbarWrapper.class);
                    ((api.z2.SerialSnackHandler) self).snackBar = o0;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.z2.SerialSnackHandler) self).c(o0);
                case 11:
                    ((api.z2.SerialSnackHandler) self).currentSnackBundle = o1;
                    o0 = ((api.z2.SerialSnackBundle) o1).getOnShow();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.t7.Functions$a) o0).invoke();
                case 13:
                    o0 = ((api.z2.SerialSnackHandler) self).snackBar;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.b5.SnackbarWrapper) o0).c(i2);
                case 15:
                    return i2;
            }
        }
    }
}
