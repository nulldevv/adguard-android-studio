package lowered.C4;

/** AbstractDialogPackager.kt (C4.a$c) */
public final class AbstractDialogPackager$c {
    /** LC4/a; */
    public Object e;
    /** Ly4/c; */
    public Object i;

    /** <init>(LC4/a;Ly4/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.C4.AbstractDialogPackager$c) self).e = arg1;
        ((api.C4.AbstractDialogPackager$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.C4.AbstractDialogPackager$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0;
        long l2 = 0L, l6 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 1;
                    o2 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o2 = ((api.C4.AbstractDialogPackager) o2).m();
                    o3 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o3 = api.C4.AbstractDialogPackager.g(o3);
                    i2 = ((api.y4.DialogLaunchGuard) o2).c(o3);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l2 = api.java.lang.System.currentTimeMillis();
                    o4 = api.android.content.Intent.$allocate();
                    o5 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o5 = ((api.C4.AbstractDialogPackager) o5).j();
                    o6 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity.class;
                    ((api.android.content.Intent) o4).$init(o5, o6);
                    o5 = "timestamp";
                    o4 = ((api.android.content.Intent) o4).putExtra(o5, l2);
                    o5 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o5 = api.C4.AbstractDialogPackager.b(o5);
                    o6 = "dialog_type";
                    o4 = ((api.android.content.Intent) o4).putExtra(o6, o5);
                    o5 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o5 = api.C4.AbstractDialogPackager.e(o5);
                    o6 = "dialog_name";
                    o4 = ((api.android.content.Intent) o4).putExtra$2(o6, o5);
                    o5 = "putExtra(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o5 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o5 = api.C4.AbstractDialogPackager.g(o5);
                    if (o5 == null) { block = 4; continue; }
                case 3:
                    o5 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o5 = api.C4.AbstractDialogPackager.g(o5);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    o6 = "dialog_source_view_hash";
                    ((api.android.content.Intent) o4).putExtra(o6, i5);
                case 4:
                    o5 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o5 = api.C4.AbstractDialogPackager.h(o5);
                    o6 = api.C4.AbstractDialogPackager$c$a.a;
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    i5 = ((int[]) o6)[i5];
                    i6 = 2;
                    if (i5 == i6) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o5 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o5).$init();
                    o6 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o6 = ((api.C4.AbstractDialogPackager) o6).j();
                    o6 = ((api.android.content.Context) o6).getTheme();
                    i7 = api.i3.b.P;
                    ((api.android.content.res.Resources$Theme) o6).resolveAttribute(i7, o5, i1);
                    o6 = "dialog_theme";
                    i5 = ((api.android.util.TypedValue) o5).resourceId;
                    ((api.android.content.Intent) o4).putExtra(o6, i5);
                case 7:
                    o5 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o5 = ((api.C4.AbstractDialogPackager) o5).j();
                    i6 = 0x10a0000;
                    i7 = 0x10a0001;
                    o5 = api.androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(o5, i6, i7);
                    o5 = ((api.androidx.core.app.ActivityOptionsCompat) o5).toBundle();
                    o6 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o7 = ((api.C4.AbstractDialogPackager) o6).k();
                    o6 = api.v3.d.a;
                    o8 = api.m3.Threading.class;
                    o8 = api.kotlin.jvm.internal.Reflection.b(o8);
                    i15 = 0;
                    o15 = null;
                    o6 = ((api.v3.d) o6).f(o8, o15);
                    o6 = bridge.Runtime.cast(o6, api.m3.Threading.class);
                    o8 = ((api.m3.Threading) o6).getBackground();
                    o6 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o6 = api.C4.AbstractDialogPackager.c(o6);
                    o11 = new api.kotlin.reflect.KClass[i1];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o11)[i1] = o6;
                    o1 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o1 = api.C4.AbstractDialogPackager.e(o1);
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o9 = "Start creating the \'";
                    ((api.java.lang.StringBuilder) o6).append(o9);
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    o1 = "\' dialog";
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    o12 = ((api.java.lang.StringBuilder) o6).$toString();
                    o1 = api.C4.AbstractDialogPackager$c$b.$allocate();
                    o6 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    ((api.C4.AbstractDialogPackager$c$b) o1).$init(o6, o4, o5);
                    i17 = 224;
                    i18 = 0;
                    o18 = null;
                    l9 = 5000L;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i4 = 0;
                    o4 = null;
                    o5 = o15;
                    o15 = o4;
                    o16 = o1;
                    o1 = api.m3.ChannelExtensions.b(o7, o8, l9, o11, o12, i13, i14, o15, o16, i17, o18);
                    i4 = (o1 instanceof api.I4.DialogViewModel$e ? 1 : 0);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o15 = o1;
                    o15 = bridge.Runtime.cast(o15, api.I4.DialogViewModel$e.class);
                    block = 10; continue;
                case 9:
                    o15 = o5;
                case 10:
                    if (o15 == null) { block = 15; continue; }
                case 11:
                    l6 = ((api.I4.DialogViewModel$e) o15).a();
                    i1 = Long.compare(l6, l2);
                    if (i1 != 0) { block = 15; continue; }
                case 12:
                    o1 = ((api.I4.DialogViewModel$e) o15).b();
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o2 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o2 = ((api.C4.AbstractDialogPackager) o2).i();
                    ((api.A4.DialogInflater) o1).w(o2);
                case 14:
                    o1 = ((api.C4.AbstractDialogPackager$c) o0).i;
                    o2 = ((api.I4.DialogViewModel$e) o15).c();
                    ((api.y4.Dialog$c) o1).setProcessDismiss(o2);
                    o1 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o1 = ((api.C4.AbstractDialogPackager) o1).k();
                    o2 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o2 = api.C4.AbstractDialogPackager.a(o2);
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    o3 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o3 = api.C4.AbstractDialogPackager.a(o3);
                    ((api.m3.Bus$e) o1).a(o2, o3);
                    block = 20; continue;
                case 15:
                    o1 = "Failed to start ";
                    if (o15 == null) { block = 19; continue; }
                case 16:
                    o4 = ((api.I4.DialogViewModel$e) o15).c();
                    if (o4 == null) { block = 18; continue; }
                case 17:
                    ((api.t7.Functions$a) o4).invoke();
                case 18:
                    o4 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o4 = ((api.C4.AbstractDialogPackager) o4).m();
                    o6 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o6 = api.C4.AbstractDialogPackager.g(o6);
                    ((api.y4.DialogLaunchGuard) o4).b(o6);
                    o4 = api.C4.AbstractDialogPackager.d();
                    o6 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o6 = api.C4.AbstractDialogPackager.e(o6);
                    l7 = ((api.I4.DialogViewModel$e) o15).a();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    ((api.java.lang.StringBuilder) o9).append(o6);
                    o1 = " dialog since confirmation code is not valid. Expected: ";
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    ((api.java.lang.StringBuilder) o9).append(l2);
                    o1 = "; actual: ";
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    ((api.java.lang.StringBuilder) o9).append(l7);
                    o1 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.C3.Logger) o4).warn(o1);
                    block = 20; continue;
                case 19:
                    o2 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o2 = ((api.C4.AbstractDialogPackager) o2).m();
                    o3 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o3 = api.C4.AbstractDialogPackager.g(o3);
                    ((api.y4.DialogLaunchGuard) o2).b(o3);
                    o2 = api.C4.AbstractDialogPackager.d();
                    o3 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o3 = api.C4.AbstractDialogPackager.e(o3);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o1 = " dialog: dialog created event is null";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).warn(o1);
                case 20:
                    if (o15 != null) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    ((api.I4.DialogViewModel$e) o15).d(o5);
                case 23:
                    if (o15 != null) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    ((api.I4.DialogViewModel$e) o15).e(o5);
                case 26:
                    o1 = ((api.C4.AbstractDialogPackager$c) o0).e;
                    o1 = ((api.C4.AbstractDialogPackager) o1).k();
                    o2 = api.I4.DialogViewModel$e.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o1).d(o2);
                    return;
            }
        }
    }
}
