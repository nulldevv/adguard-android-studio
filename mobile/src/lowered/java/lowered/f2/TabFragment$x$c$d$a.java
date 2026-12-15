package lowered.f2;

/** TabFragment.kt (f2.L$x$c$d$a) */
public final class TabFragment$x$c$d$a {
    /** Lf2/L; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    public String j;
    /** Lkotlin/jvm/internal/G; */
    public Object k;
    /** Landroid/graphics/drawable/Drawable; */
    public Object l;
    /** Ls1/d; */
    public Object m;

    /** <init>(Lf2/L;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Ls1/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$x$c$d$a) self).e = arg1;
        ((api.f2.TabFragment$x$c$d$a) self).i = arg2;
        ((api.f2.TabFragment$x$c$d$a) self).j = arg3;
        ((api.f2.TabFragment$x$c$d$a) self).k = arg4;
        ((api.f2.TabFragment$x$c$d$a) self).l = arg5;
        ((api.f2.TabFragment$x$c$d$a) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lf2/L;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Ls1/d;Ly4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        api.f2.TabFragment$x$c$d$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** c(Lf2/L;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Ls1/d;Ly4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$domain";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$iconView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "$tab";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg8, o0);
                    arg2 = ((api.kotlin.jvm.internal.Ref$G) arg2).e;
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).getText();
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = arg2;
                case 5:
                    arg2 = ((api.kotlin.jvm.internal.Ref$G) arg4).e;
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    if (arg2 == null) { block = 9; continue; }
                case 6:
                    arg2 = ((api.android.widget.ImageView) arg2).getDrawable();
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg5 = arg2;
                case 9:
                    api.f2.TabFragment.g0(arg1, arg3, arg5, arg6);
                    ((api.y4.DialogInterface) arg7).dismiss();
                    return;
            }
        }
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.Gz;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.f2.TabFragment$x$c$d$a) self).e;
        o4 = ((api.f2.TabFragment$x$c$d$a) self).i;
        o5 = ((api.f2.TabFragment$x$c$d$a) self).j;
        o6 = ((api.f2.TabFragment$x$c$d$a) self).k;
        o7 = ((api.f2.TabFragment$x$c$d$a) self).l;
        o8 = ((api.f2.TabFragment$x$c$d$a) self).m;
        o0 = api.f2.d0.$allocate();
        o2 = o0;
        ((api.f2.d0) o2).$init(o3, o4, o5, o6, o7, o8);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.f2.TabFragment$x$c$d$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
