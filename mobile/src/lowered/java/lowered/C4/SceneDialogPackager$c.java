package lowered.C4;

/** SceneDialogPackager.kt (C4.g$c) */
public final class SceneDialogPackager$c {
    /** LC4/g; */
    public Object e;
    /** Ly4/q; */
    public Object i;

    /** <init>(LC4/g;Ly4/q;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.C4.SceneDialogPackager$c) self).e = arg1;
        ((api.C4.SceneDialogPackager$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.C4.SceneDialogPackager$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0, i19 = 0;
        long l2 = 0L, l4 = 0L, l7 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 1;
                    o2 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o2 = api.C4.SceneDialogPackager$g.q(o2);
                    o3 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o3 = api.C4.SceneDialogPackager$g.t(o3);
                    i2 = ((api.y4.DialogLaunchGuard) o2).c(o3);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l2 = api.java.lang.System.currentTimeMillis();
                    o4 = api.android.content.Intent.$allocate();
                    o5 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o5 = ((api.C4.SceneDialogPackager$h) o5).getActivity();
                    o6 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity.class;
                    ((api.android.content.Intent) o4).$init(o5, o6);
                    o5 = "timestamp";
                    o4 = ((api.android.content.Intent) o4).putExtra(o5, l2);
                    o5 = api.D4.Acts$b.$allocate();
                    i6 = 0;
                    o6 = null;
                    ((api.D4.Acts$b) o5).$init(o6, i1, o6);
                    o7 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o7 = ((api.C4.SceneDialogPackager$h) o7).getActPackagers();
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = 10;
                    i9 = api.f7.q.x(o7, i9);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 3:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 5; continue; }
                case 4:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.F4.ActPackager.class);
                    o10 = api.D4.Acts$a.$allocate();
                    i11 = ((api.F4.ActPackager) o9).a();
                    o9 = ((api.F4.ActPackager) o9).c();
                    ((api.D4.Acts$a) o10).$init(i11, o9);
                    ((api.java.util.Collection) o8).add(o10);
                    block = 3; continue;
                case 5:
                    ((api.java.util.AbstractCollection) o5).addAll(o8);
                    o7 = api.e7.Unit.a;
                    o7 = "scenes";
                    o4 = ((api.android.content.Intent) o4).putExtra(o7, o5);
                    o5 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o5 = ((api.C4.SceneDialogPackager$h) o5).getName();
                    o7 = "dialog_name";
                    o4 = ((api.android.content.Intent) o4).putExtra$2(o7, o5);
                    o5 = "putExtra(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o5 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o5 = api.C4.SceneDialogPackager$g.t(o5);
                    if (o5 == null) { block = 7; continue; }
                case 6:
                    o5 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o5 = api.C4.SceneDialogPackager$g.t(o5);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    o7 = "dialog_source_view_hash";
                    ((api.android.content.Intent) o4).putExtra(o7, i5);
                case 7:
                    o5 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o5 = api.C4.SceneDialogPackager$g.u(o5);
                    o7 = api.C4.SceneDialogPackager$c$a.a;
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    i5 = ((int[]) o7)[i5];
                    i7 = 2;
                    if (i5 == i7) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o5 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o5).$init();
                    o7 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o7 = ((api.C4.SceneDialogPackager$h) o7).getActivity();
                    o7 = ((api.android.content.Context) o7).getTheme();
                    i8 = api.i3.b.P;
                    ((api.android.content.res.Resources$Theme) o7).resolveAttribute(i8, o5, i1);
                    o7 = "dialog_theme";
                    i5 = ((api.android.util.TypedValue) o5).resourceId;
                    ((api.android.content.Intent) o4).putExtra(o7, i5);
                case 10:
                    o5 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o5 = ((api.C4.SceneDialogPackager$h) o5).getActivity();
                    i7 = 0x10a0000;
                    i8 = 0x10a0001;
                    o5 = api.androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(o5, i7, i8);
                    o5 = ((api.androidx.core.app.ActivityOptionsCompat) o5).toBundle();
                    o7 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o8 = api.C4.SceneDialogPackager$g.p(o7);
                    o7 = api.v3.d.a;
                    o9 = api.m3.Threading.class;
                    o9 = api.kotlin.jvm.internal.Reflection.b(o9);
                    o6 = ((api.v3.d) o7).f(o9, o6);
                    o6 = bridge.Runtime.cast(o6, api.m3.Threading.class);
                    o9 = ((api.m3.Threading) o6).getBackground();
                    o6 = api.I4.SceneDialogViewModel$i.class;
                    o6 = api.kotlin.jvm.internal.Reflection.b(o6);
                    o12 = new api.kotlin.reflect.KClass[i1];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o12)[i1] = o6;
                    o1 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o1 = ((api.C4.SceneDialogPackager$h) o1).getName();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Start creating the \'";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    o1 = "\' scene dialog";
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    o13 = ((api.java.lang.StringBuilder) o6).$toString();
                    o1 = api.C4.SceneDialogPackager$c$b.$allocate();
                    o6 = ((api.C4.SceneDialogPackager$c) o0).e;
                    ((api.C4.SceneDialogPackager$c$b) o1).$init(o6, o4, o5);
                    i18 = 224;
                    i19 = 0;
                    o19 = null;
                    l10 = 1000L;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    o17 = o1;
                    o1 = api.m3.ChannelExtensions.b(o8, o9, l10, o12, o13, i14, i15, o16, o17, i18, o19);
                    o1 = bridge.Runtime.cast(o1, api.I4.SceneDialogViewModel$i.class);
                    if (o1 == null) { block = 13; continue; }
                case 11:
                    l4 = ((api.I4.SceneDialogViewModel$i) o1).b();
                    i4 = Long.compare(l4, l2);
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.C4.SceneDialogPackager$c) o0).e;
                    ((api.C4.SceneDialogPackager$h) o2).o(o1);
                    o2 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o2 = api.C4.SceneDialogPackager$g.p(o2);
                    o3 = api.I4.SceneDialogViewModel$h.$allocate();
                    ((api.I4.SceneDialogViewModel$h) o3).$init();
                    o4 = api.I4.SceneDialogViewModel$h.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.m3.Bus$e) o2).a(o4, o3);
                    o2 = ((api.C4.SceneDialogPackager$c) o0).i;
                    o1 = ((api.I4.SceneDialogViewModel$i) o1).c();
                    ((api.y4.SceneDialog$q) o2).setProcessDismiss(o1);
                    block = 18; continue;
                case 13:
                    o4 = "Failed to start ";
                    if (o1 == null) { block = 17; continue; }
                case 14:
                    o5 = ((api.I4.SceneDialogViewModel$i) o1).c();
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    ((api.t7.Functions$a) o5).invoke();
                case 16:
                    o5 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o5 = api.C4.SceneDialogPackager$g.q(o5);
                    o6 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o6 = api.C4.SceneDialogPackager$g.t(o6);
                    ((api.y4.DialogLaunchGuard) o5).b(o6);
                    o5 = api.C4.SceneDialogPackager$g.r();
                    o6 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o6 = ((api.C4.SceneDialogPackager$h) o6).getName();
                    l7 = ((api.I4.SceneDialogViewModel$i) o1).b();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    o4 = " dialog since confirmation code is not valid. Expected: ";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(l2);
                    o2 = "; actual: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(l7);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o5).warn(o1);
                    block = 18; continue;
                case 17:
                    o1 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o1 = api.C4.SceneDialogPackager$g.q(o1);
                    o2 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o2 = api.C4.SceneDialogPackager$g.t(o2);
                    ((api.y4.DialogLaunchGuard) o1).b(o2);
                    o1 = api.C4.SceneDialogPackager$g.r();
                    o2 = ((api.C4.SceneDialogPackager$c) o0).e;
                    o2 = ((api.C4.SceneDialogPackager$h) o2).getName();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " dialog: dialog created event is null";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).warn(o2);
                case 18:
                    return;
            }
        }
    }
}
