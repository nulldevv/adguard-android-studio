package lowered.f2;

/** TabFragment.kt (f2.L$y$a$a$c$a) */
public final class TabFragment$y$a$a$c$a {
    public String e;
    /** Lf2/L; */
    public Object i;
    public String j;
    /** Ly4/b; */
    public Object k;
    public String l;

    /** <init>(Ljava/lang/String;Lf2/L;Ljava/lang/String;Ly4/b;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$y$a$a$c$a) self).e = arg1;
        ((api.f2.TabFragment$y$a$a$c$a) self).i = arg2;
        ((api.f2.TabFragment$y$a$a$c$a) self).j = arg3;
        ((api.f2.TabFragment$y$a$a$c$a) self).k = arg4;
        ((api.f2.TabFragment$y$a$a$c$a) self).l = arg5;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ly4/b;Lf2/L;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.f2.TabFragment$y$a$a$c$a.c(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(Ly4/b;Lf2/L;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg6 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg6);
        arg6 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg6);
        arg6 = "$url";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg6);
        arg6 = "$packageName";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg6);
        arg6 = "$appName";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg6);
        ((api.y4.DialogInterface) arg1).dismiss();
        arg1 = api.f2.TabFragment.p0(arg2);
        api.f2.TabFragment.B0(arg2, arg1, arg3, arg4, arg5);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                case 1:
                    try {
                        arg1 = ((api.android.view.View) arg2).getContext();
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        arg3 = ((api.f2.TabFragment$y$a$a$c$a) self).j;
                        i0 = 128;
                        arg3 = ((api.android.content.pm.PackageManager) arg1).getApplicationInfo(arg3, i0);
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getApplicationLabel(arg3);
                        arg1 = ((api.java.lang.Object) arg1).$toString();
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.f2.TabFragment$y$a$a$c$a) self).e;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o5 = arg1;
                    block = 7; continue;
                case 6:
                    arg1 = ((api.f2.TabFragment$y$a$a$c$a) self).e;
                    block = 5; continue;
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(o5);
                    iA1 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitleSingleLine(iA1);
                    arg1 = ((api.f2.TabFragment$y$a$a$c$a) self).i;
                    arg1 = api.f2.TabFragment.s0(arg1);
                    arg3 = ((api.f2.TabFragment$y$a$a$c$a) self).j;
                    arg1 = ((api.x5.MemCache) arg1).i(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.E5.Icon.class);
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.E5.Icon) arg1).a();
                    block = 10; continue;
                case 9:
                    arg1 = arg3;
                case 10:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    api.p5.StartImage$a.b(arg2, arg1, i0, i1, arg3);
                    o1 = ((api.f2.TabFragment$y$a$a$c$a) self).k;
                    o2 = ((api.f2.TabFragment$y$a$a$c$a) self).i;
                    o3 = ((api.f2.TabFragment$y$a$a$c$a) self).l;
                    o4 = ((api.f2.TabFragment$y$a$a$c$a) self).j;
                    arg1 = api.f2.f0.$allocate();
                    o0 = arg1;
                    ((api.f2.f0) o0).$init(o1, o2, o3, o4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.f2.TabFragment$y$a$a$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
