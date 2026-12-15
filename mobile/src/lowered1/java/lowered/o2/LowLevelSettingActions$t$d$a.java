package lowered.o2;

/** LowLevelSettingActions.kt (o2.O$t$d$a) */
public final class LowLevelSettingActions$t$d$a {
    /** LC5/c; */
    public Object e;
    /** Lo2/O$b; */
    public Object i;
    /** Lt7/a; */
    public Object j;
    /** Landroid/app/Activity; */
    public Object k;

    /** <init>(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingActions$t$d$a) self).e = arg1;
        ((api.o2.LowLevelSettingActions$t$d$a) self).i = arg2;
        ((api.o2.LowLevelSettingActions$t$d$a) self).j = arg3;
        ((api.o2.LowLevelSettingActions$t$d$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.o2.LowLevelSettingActions$t$d$a.c(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$inputHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$spec";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    arg6 = ((api.C5.WeakHolder) arg1).a();
                    arg6 = bridge.Runtime.cast(arg6, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg6 == null) { block = 4; continue; }
                case 1:
                    arg6 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg6).getTrimmedText();
                    if (arg6 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = arg6;
                    block = 5; continue;
                case 4:
                    arg6 = "";
                    block = 3; continue;
                case 5:
                    o0 = api.o2.LowLevelSettingActions.a;
                    o2 = ((api.o2.LowLevelSettingActions$b) arg2).getStringToValue();
                    o3 = ((api.o2.LowLevelSettingActions$b) arg2).getWriteValidated();
                    o4 = arg1;
                    o5 = arg5;
                    o6 = arg3;
                    o7 = arg4;
                    api.o2.LowLevelSettingActions.c(o0, o1, o2, o3, o4, o5, o6, o7);
                    return;
            }
        }
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.Wm;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.o2.LowLevelSettingActions$t$d$a) self).e;
        o1 = ((api.o2.LowLevelSettingActions$t$d$a) self).i;
        o2 = ((api.o2.LowLevelSettingActions$t$d$a) self).j;
        o3 = ((api.o2.LowLevelSettingActions$t$d$a) self).k;
        o4 = api.o2.Q.$allocate();
        ((api.o2.Q) o4).$init(o0, o1, o2, o3);
        ((api.D4.Buttons$e) arg1).e(o4);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.o2.LowLevelSettingActions$t$d$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
