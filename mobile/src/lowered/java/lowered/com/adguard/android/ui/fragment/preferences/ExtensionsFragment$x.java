package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) */
public final class ExtensionsFragment$x {
    /** Ljava/util/List; */
    public Object e;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object i;
    /** Landroid/content/Context; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment; */
    public Object k;

    /** <init>(Ljava/util/List;Landroidx/fragment/app/FragmentActivity;Landroid/content/Context;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$defaultDialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.C4.AbstractDialogPackager) arg1).v();
                    i1 = api.e.l.ki;
                    ((api.i5.TextLambdaHolder) o0).h(i1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).e;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.C4.AbstractDialogPackager) arg1).o();
                    i1 = api.e.l.ii;
                    ((api.C4.MessageViewPackager$f) o0).g(i1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).i;
                    i1 = api.e.l.ji;
                    i2 = api.e.b.G;
                    i2 = api.y3.ColorExtensions.a(o0, i2);
                    i3 = 0;
                    o3 = null;
                    o2 = api.y3.ColorExtensions.c(i2, i3);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).e;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).j;
                    i5 = api.e.l.Mf;
                    o4 = ((api.android.content.Context) o4).getString(i5);
                    o5 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o3 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o0 = api.y3.StringExtensions.a(o0, i1, o2);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.C4.AbstractDialogPackager) arg1).o();
                    ((api.C4.MessageViewPackager$f) o1).h(o0);
                case 4:
                    o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x$a.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).k;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x$a) o0).$init(o1);
                    ((api.C4.DefaultDialogPackager$b) arg1).A(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
