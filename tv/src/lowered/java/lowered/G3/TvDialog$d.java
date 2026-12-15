package lowered.G3;

/** TvDialog.kt (G3.d) */
public final class TvDialog$d {
    /** LF2/n; */
    public static Object LOG;
    /** Lm6/g; */
    public static Object serialForDialogs;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.G3.TvDialog$d.LOG = o0;
        o0 = api.G3.TvDialog$a.e;
        o0 = api.m6.h.a(o0);
        api.G3.TvDialog$d.serialForDialogs = o0;
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.G3.TvDialog$d.LOG;
        return o0;
    }

    /** b()Lp2/K; */
    public static Object getSerialForDialogs() throws Throwable {
        Object o0 = null;
        o0 = api.G3.TvDialog$d.serialForDialogs;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.SerialWorkExecutor$K.class);
        return o0;
    }

    /** c(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;)LG3/c; */
    public static Object c(Object name, Object activity, Object lifecycle, int navGraphId, int startDestinationId, Object startDestinationArgs, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i3 = 0, i4 = 0;
        o8 = lifecycle;
        o0 = "name";
        o6 = name;
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "activity";
        o2 = activity;
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        o0 = "lifecycle";
        api.kotlin.jvm.internal.Intrinsics.f(lifecycle, o0);
        o10 = api.G3.c.$allocate();
        ((api.G3.c) o10).$init();
        o9 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator) o9).$init(o10);
        o0 = api.y2.d.a;
        o1 = api.p2.Threading.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i3 = 0;
        o3 = null;
        o0 = ((api.y2.d) o0).f(o1, o3);
        o0 = bridge.Runtime.cast(o0, api.p2.Threading.class);
        o0 = ((api.p2.Threading) o0).getMain();
        o1 = api.G3.TvDialog$b.$allocate();
        ((api.G3.TvDialog$b) o1).$init(lifecycle, o9);
        api.p2.SerialWorkExecutor$L.a(o0, o1);
        o11 = api.G3.TvDialog$d.getSerialForDialogs();
        o12 = api.G3.TvDialog$c.$allocate();
        o0 = o12;
        o1 = sourceView;
        i3 = navGraphId;
        i4 = startDestinationId;
        o5 = startDestinationArgs;
        o7 = o10;
        ((api.G3.TvDialog$c) o0).$init(o1, o2, i3, i4, o5, o6, o7, o8, o9);
        ((api.p2.WorkExecutor$O) o11).a(o12);
        return o10;
    }

    /** d(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)LG3/c; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA4 = null;
        int i3 = 0, i4 = 0, iA5 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 16;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 0;
                    oA4 = null;
                case 2:
                    i4 = arg5;
                    arg5 = arg8 & 32;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    iA5 = 0;
                    arg6 = null;
                case 4:
                    o5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    i3 = arg4;
                    o6 = arg7;
                    arg1 = api.G3.TvDialog$d.c(o0, o1, o2, i3, i4, o5, o6);
                    return arg1;
            }
        }
    }
}
