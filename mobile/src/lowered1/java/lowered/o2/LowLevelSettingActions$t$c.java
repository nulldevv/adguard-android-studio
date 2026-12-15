package lowered.o2;

/** LowLevelSettingActions.kt (o2.O$t$c) */
public final class LowLevelSettingActions$t$c {
    /** Lo2/O$a; */
    public Object e;
    /** LC5/c; */
    public Object i;
    /** Lo2/O$b; */
    public Object j;
    /** Ljava/lang/Object; */
    public Object k;
    /** Lt7/a; */
    public Object l;
    /** Landroid/app/Activity; */
    public Object m;

    /** <init>(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingActions$t$c) self).e = arg1;
        ((api.o2.LowLevelSettingActions$t$c) self).i = arg2;
        ((api.o2.LowLevelSettingActions$t$c) self).j = arg3;
        ((api.o2.LowLevelSettingActions$t$c) self).k = arg4;
        ((api.o2.LowLevelSettingActions$t$c) self).l = arg5;
        ((api.o2.LowLevelSettingActions$t$c) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;Landroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        api.o2.LowLevelSettingActions$t$c.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** c(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null;
        int i0 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg2;
                    o0 = arg7;
                    o3 = arg8;
                    o2 = "$notes";
                    o4 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o2);
                    o2 = "$inputHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o2);
                    o2 = "$spec";
                    o5 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o2);
                    o2 = "$activity";
                    o6 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o2);
                    o2 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    o2 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
                    i2 = api.e.f.F9;
                    o2 = ((api.android.view.View) o0).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    if (o2 == null) { block = 8; continue; }
                case 1:
                    o7 = ((api.o2.LowLevelSettingActions$a) arg1).d();
                    i8 = 0;
                    o8 = null;
                    o9 = "getContext(...)";
                    if (o7 == null) { block = 6; continue; }
                case 2:
                    o7 = ((api.o2.LowLevelSettingActions$a) arg1).c();
                    if (o7 == null) { block = 4; continue; }
                case 3:
                    o10 = ((api.android.view.View) arg7).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
                    o7 = ((api.kotlin.jvm.functions.Function1) o7).invoke(o10);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.CharSequence.class);
                    block = 5; continue;
                case 4:
                    i7 = 0;
                    o7 = null;
                case 5:
                    ((api.android.widget.TextView) o2).setText(o7);
                    o4 = ((api.o2.LowLevelSettingActions$a) arg1).d();
                    o4 = ((api.kotlin.jvm.functions.Function2) o4).invoke(o3, o2);
                    o4 = bridge.Runtime.cast(o4, api.android.text.method.MovementMethod.class);
                    ((api.android.widget.TextView) o2).setMovementMethod(o4);
                    ((api.android.view.View) o2).setVisibility(i8);
                    block = 8; continue;
                case 6:
                    o7 = ((api.o2.LowLevelSettingActions$a) arg1).b();
                    if (o7 == null) { block = 8; continue; }
                case 7:
                    o4 = ((api.o2.LowLevelSettingActions$a) arg1).b();
                    o7 = ((api.android.view.View) arg7).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o9);
                    o4 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o7);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.CharSequence.class);
                    ((api.android.widget.TextView) o2).setText(o4);
                    ((api.android.view.View) o2).setVisibility(i8);
                case 8:
                    i2 = api.e.f.d6;
                    o2 = ((api.android.view.View) o0).findViewById(i2);
                    o7 = o2;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o7 == null) { block = 14; continue; }
                case 9:
                    ((api.C5.WeakHolder) arg2).b(o7);
                    o2 = api.e7.Unit.a;
                    o2 = ((api.android.view.View) arg7).getContext();
                    i4 = ((api.o2.LowLevelSettingActions$b) arg3).getInputLabel();
                    o2 = ((api.android.content.Context) o2).getString(i4);
                    o4 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o7).setLabelText(o2);
                    o2 = ((api.o2.LowLevelSettingActions$b) arg3).getInputPlaceholder();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o0 = ((api.android.view.View) arg7).getContext();
                    o0 = ((api.android.content.Context) o0).getString(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o7).setHint(o0);
                case 11:
                    o0 = ((api.o2.LowLevelSettingActions$b) arg3).getValueToString();
                    o2 = arg4;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.CharSequence.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o7).setText(o0);
                    o0 = api.o2.LowLevelSettingActions.a;
                    o2 = ((api.o2.LowLevelSettingActions$b) arg3).getInputType();
                    api.o2.LowLevelSettingActions.a(o0, o7, o2);
                    o8 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o7).getEditTextView();
                    if (o8 == null) { block = 13; continue; }
                case 12:
                    i12 = 1;
                    i13 = 0;
                    o13 = null;
                    l9 = 0L;
                    i11 = 1;
                    api.W4.RequestFocusExtensions.g(o8, l9, i11, i12, o13);
                case 13:
                    o8 = api.o2.LowLevelSettingActions$t$c$a.$allocate();
                    o0 = o8;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg8;
                    o4 = arg5;
                    o5 = arg6;
                    ((api.o2.LowLevelSettingActions$t$c$a) o0).$init(o1, o2, o3, o4, o5);
                    api.W4.ConstructLEITExtensions.b(o7, o8);
                    i0 = api.e.l.q4;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o7).setEndImageTalkback(i0);
                case 14:
                    return;
            }
        }
    }

    /** b(LD4/s;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 1;
        ((api.D4.ViewConfiguration$s) arg1).c(i0);
        o2 = ((api.o2.LowLevelSettingActions$t$c) self).e;
        o3 = ((api.o2.LowLevelSettingActions$t$c) self).i;
        o4 = ((api.o2.LowLevelSettingActions$t$c) self).j;
        o5 = ((api.o2.LowLevelSettingActions$t$c) self).k;
        o6 = ((api.o2.LowLevelSettingActions$t$c) self).l;
        o7 = ((api.o2.LowLevelSettingActions$t$c) self).m;
        o0 = api.o2.P.$allocate();
        o1 = o0;
        ((api.o2.P) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.D4.ViewConfiguration$s) arg1).a(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.o2.LowLevelSettingActions$t$c) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
