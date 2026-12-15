package lowered.o2;

/** GenericRows.kt (o2.I) */
public final class GenericRows$I {

    /** a(Landroid/view/View;Lo2/z0;Lo2/y0;Lo2/s0;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.o2.GenericRows$I.h(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lp5/d;Lo2/q0;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.o2.GenericRows$I.m(arg1, arg2);
        return;
    }

    /** c(Landroid/view/View;Lo2/z0;Lo2/A0;Lo2/t0$f;Lo2/s0;LC5/a;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.o2.GenericRows$I.o(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** d(Landroid/view/View;Lo2/F0;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.o2.GenericRows$I.p(arg1, arg2);
        return;
    }

    /** e(Lo2/s0;)Lkotlin/jvm/functions/Function1; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = api.o2.GenericRows$I.s(arg1);
        return arg1;
    }

    /** f(Lo2/A0;)Lkotlin/jvm/functions/Function1; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = api.o2.GenericRows$I.t(arg1);
        return arg1;
    }

    /** g(Lo2/z0;Lo2/A0;LC5/a;LC5/a;Lo2/s0;)Z */
    public static int g(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = api.o2.GenericRows$I.u(arg1, arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** h(Landroid/view/View;Lo2/z0;Lo2/y0;Lo2/s0;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        api.o2.GenericRows$I.q(arg1, arg2, arg3, arg4);
        o0 = ((api.o2.RowSnapshot) arg4).getCustomContent();
        api.o2.GenericRows$I.l(arg1, arg2, o0);
        api.o2.GenericRows$I.n(arg1, arg3, arg4);
        arg2 = ((api.o2.RowSnapshot) arg4).getColorStrategy();
        api.o2.GenericRows$I.k(arg1, arg2);
        return;
    }

    /** i(Landroid/view/View;Lo2/F0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;I)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg1 = ((api.o2.SettingText) arg2).c(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    iA0 = (arg2 instanceof api.o2.SettingText$a ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.o2.SettingText$a.class);
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    arg5 = ((api.o2.SettingText$a) o0).e();
                case 7:
                    arg1 = api.java.lang.Integer.valueOf(arg5);
                    ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    return;
            }
        }
    }

    /** j(Landroid/view/View;Lo2/z0;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = api.e.b.E;
                    i0 = api.y3.ColorExtensions.a(o0, i2);
                    i2 = 0;
                    o2 = null;
                    o0 = api.y3.ColorExtensions.c(i0, i2);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.p5.MiddleTextBlock.class);
                    o3 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    i1 = api.e.l.Z3;
                    o4 = "showPromoActivity";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o4};
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i5 = 2;
                    o0 = api.java.util.Arrays.copyOf(o0, i5);
                    o0 = ((api.android.content.Context) o3).getString(i1, o0);
                    i1 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i1);
                case 3:
                    ((api.p5.MiddleTextBlock) o2).setMiddleNote(o0);
                    o0 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o1 = api.o2.GenericRows$a$I$a.$allocate();
                    ((api.o2.GenericRows$a$I$a) o1).$init(arg2);
                    arg2 = api.e7.Tuples$t.a(o4, o1);
                    arg2 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) arg2};
                    ((api.j5.CustomizableLinkMovementMethod) o0).$init(arg1, arg2);
                    ((api.p5.MiddleTextBlock) o2).setMiddleNoteMovementMethod(o0);
                    return;
            }
        }
    }

    /** k(Landroid/view/View;LX4/a;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.X4.ColorStrategy.Normal;
                case 2:
                    i0 = (arg1 instanceof api.p5.Switch ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.p5.Switch.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    api.X4.ViewColorStrategyExtensions.h(o0, arg2);
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.p5.StartImage.class);
                    ((api.p5.StartImage) arg1).setStartIconTintByColorStrategy(arg2);
                    return;
            }
        }
    }

    /** l(Landroid/view/View;Lo2/z0;Lo2/n0;)V */
    public static void l(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.J6;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i1 = i1 + -1;
                case 3:
                    i2 = -1;
                    if (i2 >= i1) { block = 9; continue; }
                case 4:
                    o2 = ((api.android.view.ViewGroup) o0).getChildAt(i1);
                    i3 = ((api.android.view.View) o2).getId();
                    i4 = api.e.f.K6;
                    if (i3 == i4) { block = 8; continue; }
                case 5:
                    i3 = ((api.android.view.View) o2).getId();
                    i4 = api.e.f.I6;
                    if (i3 == i4) { block = 8; continue; }
                case 6:
                    i2 = ((api.android.view.View) o2).getId();
                    i3 = api.e.f.H6;
                    if (i2 == i3) { block = 8; continue; }
                case 7:
                    ((api.android.view.ViewGroup) o0).removeViewAt(i1);
                case 8:
                    i1 = i1 + -1;
                    block = 3; continue;
                case 9:
                    api.o2.GenericRows$I.r(arg1);
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    ((api.o2.RowCustomContent) arg3).a(o0, arg2, arg1);
                case 11:
                    return;
            }
        }
    }

    /** m(Lp5/d;Lo2/q0;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.o2.RowCustomization$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 8;
                    ((api.p5.EndImage) arg1).setEndIconVisibility(iA1);
                    block = 4; continue;
                case 2:
                    i0 = (arg2 instanceof api.o2.RowCustomization$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.o2.RowCustomization$a.class);
                    iA1 = ((api.o2.RowCustomization$a) arg2).a();
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    api.p5.EndImage$a.a(arg1, iA1, i2, i0, o1);
                    ((api.p5.EndImage) arg1).setEndIconVisibility(i2);
                case 4:
                    return;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(Landroid/view/View;Lo2/y0;Lo2/s0;)V */
    public static void n(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.SettingDescriptor) arg2).getNonActiveIcon();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    arg3 = ((api.o2.RowSnapshot) arg3).getState();
                    o2 = api.java.lang.Boolean.TRUE;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg3, o2);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.o2.SettingDescriptor) arg2).getIcon();
                    block = 4; continue;
                case 3:
                    arg3 = o0;
                case 4:
                    if (arg3 == null) { block = 8; continue; }
                case 5:
                    iA2 = ((api.java.lang.Number) arg3).intValue();
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.p5.StartImage.class);
                    ((api.p5.StartImage) o2).b(iA2, i1);
                    block = 8; continue;
                case 6:
                    arg3 = ((api.o2.SettingDescriptor) arg2).getIcon();
                    if (arg3 == null) { block = 8; continue; }
                case 7:
                    iA2 = ((api.java.lang.Number) arg3).intValue();
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.p5.StartImage.class);
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.p5.StartImage$a.a(o2, iA2, i1, i3, o4);
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.p5.StartImage.class);
                    arg2 = ((api.o2.SettingDescriptor) arg2).getIcon();
                    if (arg2 != null) { block = 11; continue; }
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    i1 = 8;
                case 11:
                    ((api.p5.StartImage) arg1).setStartIconVisibility(i1);
                    return;
            }
        }
    }

    /** o(Landroid/view/View;Lo2/z0;Lo2/A0;Lo2/t0$f;Lo2/s0;LC5/a;)V */
    public static void o(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.SettingHost) arg2).j();
                    o0 = ((api.o2.CatalogStore) o0).a();
                    o0 = ((api.o2.CatalogChoices) o0).c(arg3);
                    l1 = ((api.o2.RowSnapshot) arg5).getVersion();
                    o3 = ((api.o2.SettingHost) arg2).j();
                    o3 = ((api.o2.CatalogStore) o3).b();
                    l3 = ((api.o2.CatalogGenerations) o3).d(arg3);
                    i1 = Long.compare(l1, l3);
                    if (i1 < 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 8; continue;
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.o2.RowSnapshot) arg5).getState();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    block = 8; continue;
                case 7:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.p5.Switch.class);
                    i0 = ((api.android.widget.Checkable) o0).isChecked();
                case 8:
                    o1 = api.java.lang.Boolean.valueOf(i0);
                    ((api.C5.Holder) arg6).b(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.p5.Switch.class);
                    i1 = ((api.android.widget.Checkable) arg1).isChecked();
                    if (i1 == i0) { block = 10; continue; }
                case 9:
                    ((api.p5.Switch) arg1).setCheckedQuietly(i0);
                case 10:
                    o0 = api.o2.GenericRows$b$I$b.$allocate();
                    o2 = o0;
                    o3 = arg6;
                    o4 = arg5;
                    o5 = arg2;
                    o6 = arg4;
                    o7 = arg3;
                    ((api.o2.GenericRows$b$I$b) o2).$init(o3, o4, o5, o6, o7);
                    ((api.p5.Switch) arg1).setOnSwitchCheckedChangeListener(o0);
                    return;
            }
        }
    }

    /** p(Landroid/view/View;Lo2/F0;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.o2.SettingText$g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.p5.Switch.class);
                    arg2 = bridge.Runtime.cast(arg2, api.o2.SettingText$g.class);
                    iA1 = ((api.o2.SettingText$g) arg2).getResId();
                    ((api.p5.Switch) arg1).setSwitchTalkback(iA1);
                    block = 5; continue;
                case 2:
                    i0 = (arg2 instanceof api.o2.SettingText$f ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.p5.Switch.class);
                    arg2 = bridge.Runtime.cast(arg2, api.o2.SettingText$f.class);
                    arg2 = ((api.o2.SettingText$f) arg2).f();
                    ((api.p5.Switch) arg1).setSwitchTalkback(arg2);
                    block = 5; continue;
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.p5.Switch.class);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg1 = ((api.o2.SettingText) arg2).c(arg1);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.p5.Switch) o0).setSwitchTalkback(arg1);
                case 5:
                    return;
            }
        }
    }

    /** q(Landroid/view/View;Lo2/z0;Lo2/y0;Lo2/s0;)V */
    public static void q(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.SettingDescriptor) arg3).getTitle();
                    i1 = (o0 instanceof api.o2.SettingText$g ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.p5.MiddleTextBlock.class);
                    o0 = bridge.Runtime.cast(o0, api.o2.SettingText$g.class);
                    i0 = ((api.o2.SettingText$g) o0).getResId();
                    ((api.p5.MiddleTextBlock) o1).setMiddleTitle(i0);
                    block = 5; continue;
                case 2:
                    i1 = (o0 instanceof api.o2.SettingText$f ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.p5.MiddleTextBlock.class);
                    o0 = bridge.Runtime.cast(o0, api.o2.SettingText$f.class);
                    o0 = ((api.o2.SettingText$f) o0).f();
                    ((api.p5.MiddleTextBlock) o1).setMiddleTitle$2(o0);
                    block = 5; continue;
                case 4:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.p5.MiddleTextBlock.class);
                    o2 = ((api.android.view.View) arg1).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o0 = ((api.o2.SettingText) o0).c(o2);
                    ((api.p5.MiddleTextBlock) o1).setMiddleTitle(o0);
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.p5.MiddleTextBlock.class);
                    i1 = api.o2.RowCustomization$o0.c(arg3);
                    ((api.p5.MiddleTextBlock) o0).setMiddleTitleMaxLines(i1);
                    o1 = ((api.o2.RowSnapshot) arg4).getSummary();
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = ((api.o2.SettingDescriptor) arg3).getSummary();
                case 7:
                    o2 = api.o2.GenericRows$c.$allocate();
                    ((api.o2.GenericRows$c) o2).$init(arg1);
                    o3 = api.o2.GenericRows$d.$allocate();
                    ((api.o2.GenericRows$d) o3).$init(arg1);
                    i4 = api.e.b.t;
                    api.o2.GenericRows$I.i(arg1, o1, o2, o3, i4);
                    i1 = api.o2.RowCustomization$o0.b(arg3);
                    ((api.p5.MiddleTextBlock) o0).setMiddleSummaryMaxLines(i1);
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.End;
                    ((api.p5.MiddleTextBlock) o0).setMiddleSummaryEllipsize(o1);
                    arg4 = ((api.o2.RowSnapshot) arg4).getNote();
                    if (arg4 != null) { block = 9; continue; }
                case 8:
                    arg4 = ((api.o2.SettingDescriptor) arg3).getNote();
                case 9:
                    iA2 = (arg4 instanceof api.o2.SettingText$e ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    api.o2.GenericRows$I.j(arg1, arg2);
                    block = 12; continue;
                case 11:
                    arg2 = api.o2.GenericRows$e.$allocate();
                    ((api.o2.GenericRows$e) arg2).$init(arg1);
                    arg3 = api.o2.GenericRows$f.$allocate();
                    ((api.o2.GenericRows$f) arg3).$init(arg1);
                    i0 = api.e.b.s;
                    api.o2.GenericRows$I.i(arg1, arg4, arg2, arg3, i0);
                case 12:
                    return;
            }
        }
    }

    /** r(Landroid/view/View;)V */
    public static void r(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.android.view.View) arg1).setEnabled(i0);
        return;
    }

    /** s(Lo2/s0;)Lkotlin/jvm/functions/Function1; */
    public static Object s(Object snapshot) throws Throwable {
        Object o0 = null;
        o0 = api.o2.GenericRows$g.$allocate();
        ((api.o2.GenericRows$g) o0).$init(snapshot);
        return o0;
    }

    /** t(Lo2/A0;)Lkotlin/jvm/functions/Function1; */
    public static Object t(Object key) throws Throwable {
        Object o0 = null;
        o0 = api.o2.GenericRows$h.$allocate();
        ((api.o2.GenericRows$h) o0).$init(key);
        return o0;
    }

    /** u(Lo2/z0;Lo2/A0;LC5/a;LC5/a;Lo2/s0;)Z */
    public static int u(Object host, Object key, Object holder, Object otherHolder, Object otherSnapshot) throws Throwable {
        int iA0 = 0, iA1 = 0;
        long l0 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.o2.RowSnapshot) otherSnapshot).getVersion();
                    host = ((api.o2.SettingHost) host).j();
                    host = ((api.o2.CatalogStore) host).b();
                    lA0 = ((api.o2.CatalogGenerations) host).d(key);
                    iA0 = Long.compare(l0, lA0);
                    if (iA0 < 0) { block = 4; continue; }
                case 1:
                    host = ((api.C5.Holder) otherHolder).a();
                    host = bridge.Runtime.cast(host, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) host).booleanValue();
                    key = ((api.C5.Holder) holder).a();
                    key = bridge.Runtime.cast(key, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) key).booleanValue();
                    if (iA0 != iA1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    host = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }
}
