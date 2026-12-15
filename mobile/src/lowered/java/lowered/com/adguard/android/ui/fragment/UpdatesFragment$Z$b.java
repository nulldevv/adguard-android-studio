package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$Z$b) */
public final class UpdatesFragment$Z$b {
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object e;
    public String i;

    /** <init>(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$Z$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$Z$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Landroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.UpdatesFragment$Z$b.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$releaseNotes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    iA3 = api.e.f.o7;
                    arg3 = ((api.android.view.View) arg3).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg4 = api.android.text.method.LinkMovementMethod.getInstance();
                    ((api.android.widget.TextView) arg3).setMovementMethod(arg4);
                    arg1 = api.F6.Markwon.a(arg1);
                    arg4 = api.com.adguard.android.ui.fragment.UpdatesFragment$Z$b$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$Z$b$a) arg4).$init();
                    arg1 = ((api.F6.Markwon$a) arg1).a(arg4);
                    arg1 = ((api.F6.Markwon$a) arg1).build();
                    arg2 = ((api.F6.Markwon) arg1).b(arg2);
                    arg1 = ((api.F6.Markwon) arg1).c(arg2);
                    ((api.android.widget.TextView) arg3).setText(arg1);
                    return;
            }
        }
    }

    /** b(LD4/s;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$Z$b) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$Z$b) self).i;
        o2 = api.P1.e1.$allocate();
        ((api.P1.e1) o2).$init(o0, o1);
        ((api.D4.ViewConfiguration$s) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$Z$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
