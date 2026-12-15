package lowered.G3;

/** TvDialog.kt (G3.d$c) */
public final class TvDialog$c {
    /** Landroid/view/View; */
    public Object e;
    /** Landroid/app/Activity; */
    public Object i;
    public int j;
    public int k;
    /** Landroid/os/Bundle; */
    public Object l;
    public String m;
    /** LG3/c; */
    public Object n;
    /** Landroidx/lifecycle/Lifecycle; */
    public Object o;
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator; */
    public Object p;

    /** <init>(Landroid/view/View;Landroid/app/Activity;IILandroid/os/Bundle;Ljava/lang/String;LG3/c;Landroidx/lifecycle/Lifecycle;Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        int iA1 = 0;
        ((api.G3.TvDialog$c) self).e = arg1;
        ((api.G3.TvDialog$c) self).i = arg2;
        ((api.G3.TvDialog$c) self).j = arg3;
        ((api.G3.TvDialog$c) self).k = arg4;
        ((api.G3.TvDialog$c) self).l = arg5;
        ((api.G3.TvDialog$c) self).m = arg6;
        ((api.G3.TvDialog$c) self).n = arg7;
        ((api.G3.TvDialog$c) self).o = arg8;
        ((api.G3.TvDialog$c) self).p = arg9;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G3.TvDialog$c) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o15 = null, o16 = null, o17 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null, o27 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i21 = 0, i22 = 0, i23 = 0, i25 = 0, i26 = 0;
        long l6 = 0L, l7 = 0L, l10 = 0L, l13 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.y2.d.a;
                    o2 = api.z3.DialogLaunchGuard.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.y2.d) o1).f(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.z3.DialogLaunchGuard.class);
                    o4 = ((api.G3.TvDialog$c) o0).e;
                    if (o4 == null) { block = 2; continue; }
                case 1:
                    i4 = api.java.lang.System.identityHashCode(o4);
                    o4 = api.java.lang.Integer.valueOf(i4);
                    block = 3; continue;
                case 2:
                    o4 = o3;
                case 3:
                    i5 = ((api.z3.DialogLaunchGuard) o2).c(o4);
                    if (i5 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    l13 = api.java.lang.System.currentTimeMillis();
                    o5 = api.android.content.Intent.$allocate();
                    o6 = ((api.G3.TvDialog$c) o0).i;
                    o7 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.class;
                    ((api.android.content.Intent) o5).$init(o6, o7);
                    o6 = "timestamp";
                    o5 = ((api.android.content.Intent) o5).putExtra(o6, l13);
                    o7 = "putExtra(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o7);
                    o8 = ((api.G3.TvDialog$c) o0).i;
                    ((api.android.app.Activity) o8).startActivity(o5, o3);
                    o5 = api.android.content.Intent.$allocate();
                    o8 = ((api.G3.TvDialog$c) o0).i;
                    o9 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.class;
                    ((api.android.content.Intent) o5).$init(o8, o9);
                    o5 = ((api.android.content.Intent) o5).putExtra(o6, l13);
                    o6 = "graph";
                    i8 = ((api.G3.TvDialog$c) o0).j;
                    o5 = ((api.android.content.Intent) o5).putExtra$2(o6, i8);
                    o6 = "start_destination_id";
                    i8 = ((api.G3.TvDialog$c) o0).k;
                    o5 = ((api.android.content.Intent) o5).putExtra$2(o6, i8);
                    o6 = "start_destination_args";
                    o8 = ((api.G3.TvDialog$c) o0).l;
                    o5 = ((api.android.content.Intent) o5).putExtra$2(o6, o8);
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o7);
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    o6 = "dialog_source_view_hash";
                    i7 = ((api.java.lang.Integer) o4).intValue();
                    ((api.android.content.Intent) o5).putExtra$2(o6, i7);
                case 7:
                    o6 = api.p2.Bus.class;
                    o6 = api.kotlin.jvm.internal.Reflection.b(o6);
                    o6 = ((api.y2.d) o1).f(o6, o3);
                    o15 = o6;
                    o15 = bridge.Runtime.cast(o15, api.p2.Bus.class);
                    o12 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o12).$init();
                    o16 = api.G3.TvDialog$c$a.$allocate();
                    o11 = ((api.G3.TvDialog$c) o0).o;
                    o10 = ((api.G3.TvDialog$c) o0).p;
                    o6 = o16;
                    l7 = l13;
                    o9 = o15;
                    o17 = o10;
                    o10 = o12;
                    o3 = o12;
                    o12 = o17;
                    ((api.G3.TvDialog$c$a) o6).$init(l7, o9, o10, o11, o12);
                    i11 = 1;
                    o27 = api.H3.TvDialogCloseEvent.class;
                    o8 = api.kotlin.jvm.internal.Reflection.b(o27);
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o7 = o15;
                    o12 = o16;
                    o6 = ((api.p2.Bus) o7).c(o8, i9, i10, i11, o12);
                    ((api.kotlin.jvm.internal.Ref$F) o3).e = o6;
                    o3 = api.p2.Threading.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    i12 = 0;
                    o12 = null;
                    o1 = ((api.y2.d) o1).f(o3, o12);
                    o1 = bridge.Runtime.cast(o1, api.p2.Threading.class);
                    o16 = ((api.p2.Threading) o1).getBackground();
                    o1 = api.H3.TvDialogCreatedEvent.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i3 = 1;
                    o3 = new api.kotlin.reflect.KClass[i3];
                    i6 = 0;
                    o6 = null;
                    ((Object[]) o3)[i6] = o1;
                    o1 = ((api.G3.TvDialog$c) o0).m;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Start creating the \'";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    o1 = "\' tvDialog";
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    o20 = ((api.java.lang.StringBuilder) o6).$toString();
                    o24 = api.G3.TvDialog$c$b.$allocate();
                    o7 = ((api.G3.TvDialog$c) o0).i;
                    o6 = o24;
                    o8 = o5;
                    o9 = o15;
                    l10 = l13;
                    ((api.G3.TvDialog$c$b) o6).$init(o7, o8, o9, l10);
                    i25 = 224;
                    i26 = 0;
                    o26 = null;
                    l17 = 200L;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    o6 = o15;
                    o19 = o3;
                    o1 = api.p2.ChannelExtensions.b(o15, o16, l17, o19, o20, i21, i22, o23, o24, i25, o26);
                    o1 = bridge.Runtime.cast(o1, api.H3.TvDialogCreatedEvent.class);
                    if (o1 == null) { block = 10; continue; }
                case 8:
                    l7 = ((api.H3.TvDialogCreatedEvent) o1).a();
                    i3 = Long.compare(l7, l13);
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.G3.TvDialog$c) o0).n;
                    o1 = ((api.H3.TvDialogCreatedEvent) o1).b();
                    ((api.G3.c) o2).c(o1);
                    block = 18; continue;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    l7 = ((api.H3.TvDialogCreatedEvent) o1).a();
                    o3 = api.java.lang.Long.valueOf(l7);
                    block = 13; continue;
                case 12:
                    o3 = o12;
                case 13:
                    o5 = "Failed to start ";
                    if (o3 == null) { block = 17; continue; }
                case 14:
                    o3 = ((api.H3.TvDialogCreatedEvent) o1).b();
                    if (o3 == null) { block = 16; continue; }
                case 15:
                    ((api.B6.Functions$a) o3).invoke();
                case 16:
                    ((api.z3.DialogLaunchGuard) o2).b(o4);
                    o2 = api.H3.TvDialogCloseEvent.$allocate();
                    ((api.H3.TvDialogCloseEvent) o2).$init(l13);
                    o3 = api.kotlin.jvm.internal.Reflection.b(o27);
                    ((api.p2.Bus) o6).b(o3, o2);
                    o2 = api.G3.TvDialog$d.a();
                    o3 = ((api.G3.TvDialog$c) o0).m;
                    l6 = ((api.H3.TvDialogCreatedEvent) o1).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = " tvDialog since confirmation code is not valid. Expected: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(l13);
                    o3 = ", actual: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(l6);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o2).error(o1);
                    block = 18; continue;
                case 17:
                    ((api.z3.DialogLaunchGuard) o2).b(o4);
                    o1 = api.H3.TvDialogCloseEvent.$allocate();
                    ((api.H3.TvDialogCloseEvent) o1).$init(l13);
                    o2 = api.kotlin.jvm.internal.Reflection.b(o27);
                    ((api.p2.Bus) o6).b(o2, o1);
                    o1 = api.G3.TvDialog$d.a();
                    o2 = ((api.G3.TvDialog$c) o0).m;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " tvDialog: dialog created event is null";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).warn(o2);
                case 18:
                    return;
            }
        }
    }
}
