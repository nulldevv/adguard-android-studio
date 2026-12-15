package lowered.com.adguard.android.ui.view;

/** ConstructTTS.kt (com.adguard.android.ui.view.ConstructTTS) */
public final class ConstructTTS {
    /** LH2/i; */
    public Object startTextBlockWrapper;
    /** LH2/a; */
    public Object endTextBlockWrapper;
    /** LH2/e; */
    public Object stackedBarChartWrapper;
    /** LF2/f; */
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
        ((api.com.adguard.android.ui.view.ConstructTTS) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        i2 = api.e.g.w5;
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
                    arg3 = api.e.b.e;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.android.ui.view.ConstructTTS) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** r(Lcom/adguard/android/ui/view/ConstructTTS;)LH2/a; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.view.ConstructTTS) arg1).endTextBlockWrapper;
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/view/ConstructTTS;)LH2/i; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.view.ConstructTTS) arg1).startTextBlockWrapper;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/view/ConstructTTS;LF2/f;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).x(arg2);
        return;
    }

    /** u(Lcom/adguard/android/ui/view/ConstructTTS;LH2/a;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).endTextBlockWrapper = arg2;
        return;
    }

    /** v(Lcom/adguard/android/ui/view/ConstructTTS;LH2/e;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).stackedBarChartWrapper = arg2;
        return;
    }

    /** w(Lcom/adguard/android/ui/view/ConstructTTS;LH2/i;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).startTextBlockWrapper = arg2;
        return;
    }

    /** p(Landroid/util/AttributeSet;II)V */
    public static void p(Object self, Object set, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o2 = api.e.n.x0;
        o1 = "ConstructTTS";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
        o5 = api.com.adguard.android.ui.view.ConstructTTS$a.$allocate();
        ((api.com.adguard.android.ui.view.ConstructTTS$a) o5).$init(self);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).endTextBlockWrapper;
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).endTextBlockWrapper;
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).endTextBlockWrapper;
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).endTextBlockWrapper;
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

    /** setItemSelectedQuietly(LF2/f;)V */
    public static void setItemSelectedQuietly(Object self, Object item) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).itemSelectedListener;
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.view.ConstructTTS) self).itemSelectedListener = o1;
        ((api.com.adguard.android.ui.view.ConstructTTS) self).x(item);
        ((api.com.adguard.android.ui.view.ConstructTTS) self).itemSelectedListener = o0;
        return;
    }

    /** setOnItemSelectedListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnItemSelectedListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.com.adguard.android.ui.view.ConstructTTS) self).itemSelectedListener = listener;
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).startTextBlockWrapper;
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).startTextBlockWrapper;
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).startTextBlockWrapper;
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).startTextBlockWrapper;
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

    /** x(LF2/f;)V */
    public static void x(Object self, Object item) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.view.ConstructTTS) self).selectedItemHandler = item;
                    ((api.com.adguard.android.ui.view.ConstructTTS) self).z();
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).itemSelectedListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(item);
                case 2:
                    return;
            }
        }
    }

    /** y(JJ)V */
    public static void y(Object self, long start, long end) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).stackedBarChartWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "stackedBarChartWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.StackedBarChart2Wrapper) o0).h(start, end);
                    return;
            }
        }
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).startTextBlockWrapper;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTS) self).selectedItemHandler;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (o2 == null) { block = 7; continue; }
                case 3:
                    o5 = api.F2.SelectedItem2.Start;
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).endTextBlockWrapper;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 10:
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTS) self).selectedItemHandler;
                    if (o2 == null) { block = 14; continue; }
                case 11:
                    o1 = api.F2.SelectedItem2.End;
                    if (o2 != o1) { block = 13; continue; }
                case 12:
                    i3 = i4;
                case 13:
                    o1 = api.java.lang.Boolean.valueOf(i3);
                case 14:
                    ((api.H2.TextBlockWrapper) o0).m(o1);
                    return;
            }
        }
    }
}
