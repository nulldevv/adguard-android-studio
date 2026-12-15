package lowered.com.adguard.android.ui.view;

/** ConstructTTTS.kt (com.adguard.android.ui.view.ConstructTTTS) */
public final class ConstructTTTS {
    /** LH2/i; */
    public Object startTextBlockWrapper;
    /** LH2/b; */
    public Object middleTextBlockWrapper;
    /** LH2/a; */
    public Object endTextBlockWrapper;
    /** LH2/g; */
    public Object stackedBarChartWrapper;
    /** LF2/g; */
    public Object selectedItemHandler;
    /** Lkotlin/jvm/functions/Function1; */
    public Object itemSelectedListener;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.android.ui.view.ConstructTTTS) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        i2 = api.e.g.x5;
        o1 = self;
        o3 = context;
        o4 = attrs;
        i5 = defStyleAttr;
        i6 = defStyleRes;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o1).$init(i2, o3, o4, i5, i6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.e.b.f;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.android.ui.view.ConstructTTTS) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).startTextBlockWrapper;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).selectedItemHandler;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (o2 == null) { block = 7; continue; }
                case 3:
                    o5 = api.F2.SelectedItem3.Start;
                    if (o2 != o5) { block = 5; continue; }
                case 4:
                    i2 = i4;
                    block = 6; continue;
                case 5:
                    i2 = i3;
                case 6:
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    block = 8; continue;
                case 7:
                    o2 = o1;
                case 8:
                    ((api.H2.TextBlockWrapper) o0).m(o2);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).middleTextBlockWrapper;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = "middleTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 10:
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).selectedItemHandler;
                    if (o2 == null) { block = 15; continue; }
                case 11:
                    o5 = api.F2.SelectedItem3.Middle;
                    if (o2 != o5) { block = 13; continue; }
                case 12:
                    i2 = i4;
                    block = 14; continue;
                case 13:
                    i2 = i3;
                case 14:
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    block = 16; continue;
                case 15:
                    o2 = o1;
                case 16:
                    ((api.H2.TextBlockWrapper) o0).m(o2);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).endTextBlockWrapper;
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 18:
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).selectedItemHandler;
                    if (o2 == null) { block = 22; continue; }
                case 19:
                    o1 = api.F2.SelectedItem3.End;
                    if (o2 != o1) { block = 21; continue; }
                case 20:
                    i3 = i4;
                case 21:
                    o1 = api.java.lang.Boolean.valueOf(i3);
                case 22:
                    ((api.H2.TextBlockWrapper) o0).m(o1);
                    return;
            }
        }
    }

    /** r(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/a; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).endTextBlockWrapper;
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/b; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).middleTextBlockWrapper;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/i; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).startTextBlockWrapper;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/view/ConstructTTTS;LF2/g;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).z(arg2);
        return;
    }

    /** v(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/a;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).endTextBlockWrapper = arg2;
        return;
    }

    /** w(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/b;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).middleTextBlockWrapper = arg2;
        return;
    }

    /** x(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/g;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).stackedBarChartWrapper = arg2;
        return;
    }

    /** y(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/i;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).startTextBlockWrapper = arg2;
        return;
    }

    /** A(JJJ)V */
    public static void A(Object self, long start, long middle, long end) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).stackedBarChartWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "stackedBarChartWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = o0;
                    l2 = start;
                    l4 = middle;
                    l6 = end;
                    ((api.H2.StackedBarChart3Wrapper) o1).j(l2, l4, l6);
                    return;
            }
        }
    }

    /** p(Landroid/util/AttributeSet;II)V */
    public static void p(Object self, Object set, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o2 = api.e.n.d1;
        o1 = "ConstructTTTS";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
        o5 = api.com.adguard.android.ui.view.ConstructTTTS$a.$allocate();
        ((api.com.adguard.android.ui.view.ConstructTTTS$a) o5).$init(self);
        o1 = set;
        i3 = defStyleAttr;
        i4 = defStyleRes;
        api.y3.ResourceExtensions.d(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** q(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void q(Object self, Object onClickListener, Object arg2) throws Throwable {
        onClickListener = "v";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, onClickListener);
        return;
    }

    /** setEndSummary(Ljava/lang/CharSequence;)V */
    public static void setEndSummary(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "summary";
                    api.kotlin.jvm.internal.Intrinsics.g(summary, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).endTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.EndTextBlockWrapper) o0).n(summary);
                    return;
            }
        }
    }

    /** setEndSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndSummaryCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).endTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.EndTextBlockWrapper) o0).o(enabled);
                    return;
            }
        }
    }

    /** setEndTitle(Ljava/lang/CharSequence;)V */
    public static void setEndTitle(Object self, Object title) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "title";
                    api.kotlin.jvm.internal.Intrinsics.g(title, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).endTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.EndTextBlockWrapper) o0).p(title);
                    return;
            }
        }
    }

    /** setEndTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndTitleCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).endTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.EndTextBlockWrapper) o0).q(enabled);
                    return;
            }
        }
    }

    /** setItemSelectedQuietly(LF2/g;)V */
    public static void setItemSelectedQuietly(Object self, Object item) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).itemSelectedListener;
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.view.ConstructTTTS) self).itemSelectedListener = o1;
        ((api.com.adguard.android.ui.view.ConstructTTTS) self).z(item);
        ((api.com.adguard.android.ui.view.ConstructTTTS) self).itemSelectedListener = o0;
        return;
    }

    /** setMiddleSummary(Ljava/lang/CharSequence;)V */
    public static void setMiddleSummary(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "summary";
                    api.kotlin.jvm.internal.Intrinsics.g(summary, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).middleTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "middleTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.MiddleTextBlockWrapper) o0).n(summary);
                    return;
            }
        }
    }

    /** setMiddleSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleSummaryCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).middleTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "middleTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.MiddleTextBlockWrapper) o0).o(enabled);
                    return;
            }
        }
    }

    /** setMiddleTitle(Ljava/lang/CharSequence;)V */
    public static void setMiddleTitle(Object self, Object title) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "title";
                    api.kotlin.jvm.internal.Intrinsics.g(title, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).middleTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "middleTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.MiddleTextBlockWrapper) o0).p(title);
                    return;
            }
        }
    }

    /** setMiddleTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleTitleCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).middleTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "middleTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.MiddleTextBlockWrapper) o0).q(enabled);
                    return;
            }
        }
    }

    /** setOnItemSelectedListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnItemSelectedListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.com.adguard.android.ui.view.ConstructTTTS) self).itemSelectedListener = listener;
        return;
    }

    /** setStartSummary(Ljava/lang/CharSequence;)V */
    public static void setStartSummary(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "summary";
                    api.kotlin.jvm.internal.Intrinsics.g(summary, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).startTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.StartTextBlockWrapper) o0).n(summary);
                    return;
            }
        }
    }

    /** setStartSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setStartSummaryCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).startTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.StartTextBlockWrapper) o0).o(enabled);
                    return;
            }
        }
    }

    /** setStartTitle(Ljava/lang/CharSequence;)V */
    public static void setStartTitle(Object self, Object title) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "title";
                    api.kotlin.jvm.internal.Intrinsics.g(title, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).startTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.StartTextBlockWrapper) o0).p(title);
                    return;
            }
        }
    }

    /** setStartTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setStartTitleCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).startTextBlockWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.StartTextBlockWrapper) o0).q(enabled);
                    return;
            }
        }
    }

    /** z(LF2/g;)V */
    public static void z(Object self, Object item) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.view.ConstructTTTS) self).selectedItemHandler = item;
                    ((api.com.adguard.android.ui.view.ConstructTTTS) self).B();
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTTS) self).itemSelectedListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(item);
                case 2:
                    return;
            }
        }
    }
}
