package lowered.com.adguard.android.ui.view;

/** com.adguard.android.ui.view.ConstructTTS */
public final class ConstructTTS {
    /** LH2/i; */
    public Object k;
    /** LH2/a; */
    public Object l;
    /** LH2/e; */
    public Object m;
    /** LF2/f; */
    public Object n;
    /** Lkotlin/jvm/functions/Function1; */
    public Object o;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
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
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i2 = api.e.g.w5;
        o1 = self;
        o3 = arg1;
        o4 = arg2;
        i5 = arg3;
        i6 = arg4;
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
        arg1 = ((api.com.adguard.android.ui.view.ConstructTTS) arg1).l;
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/view/ConstructTTS;)LH2/i; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.view.ConstructTTS) arg1).k;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/view/ConstructTTS;LF2/f;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).x(arg2);
        return;
    }

    /** u(Lcom/adguard/android/ui/view/ConstructTTS;LH2/a;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).l = arg2;
        return;
    }

    /** v(Lcom/adguard/android/ui/view/ConstructTTS;LH2/e;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).m = arg2;
        return;
    }

    /** w(Lcom/adguard/android/ui/view/ConstructTTS;LH2/i;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).k = arg2;
        return;
    }

    /** p(Landroid/util/AttributeSet;II)V */
    public static void p(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o2 = api.e.n.x0;
        o1 = "ConstructTTS";
        api.kotlin.jvm.internal.p.f(o2, o1);
        o5 = api.com.adguard.android.ui.view.ConstructTTS$a.$allocate();
        ((api.com.adguard.android.ui.view.ConstructTTS$a) o5).$init(self);
        o1 = arg1;
        i3 = arg2;
        i4 = arg3;
        api.y3.j.d(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** q(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = "v";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        return;
    }

    /** setEndSummary(Ljava/lang/CharSequence;)V */
    public static void setEndSummary(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "summary";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.a) o0).n(arg1);
                    return;
            }
        }
    }

    /** setEndSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndSummaryCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.a) o0).o(arg1);
                    return;
            }
        }
    }

    /** setEndTitle(Ljava/lang/CharSequence;)V */
    public static void setEndTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "title";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.a) o0).p(arg1);
                    return;
            }
        }
    }

    /** setEndTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndTitleCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.a) o0).q(arg1);
                    return;
            }
        }
    }

    /** setItemSelectedQuietly(LF2/f;)V */
    public static void setItemSelectedQuietly(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).o;
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.view.ConstructTTS) self).o = o1;
        ((api.com.adguard.android.ui.view.ConstructTTS) self).x(arg1);
        ((api.com.adguard.android.ui.view.ConstructTTS) self).o = o0;
        return;
    }

    /** setOnItemSelectedListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnItemSelectedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.com.adguard.android.ui.view.ConstructTTS) self).o = arg1;
        return;
    }

    /** setStartSummary(Ljava/lang/CharSequence;)V */
    public static void setStartSummary(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "summary";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.i) o0).n(arg1);
                    return;
            }
        }
    }

    /** setStartSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setStartSummaryCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.i) o0).o(arg1);
                    return;
            }
        }
    }

    /** setStartTitle(Ljava/lang/CharSequence;)V */
    public static void setStartTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "title";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.i) o0).p(arg1);
                    return;
            }
        }
    }

    /** setStartTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setStartTitleCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.i) o0).q(arg1);
                    return;
            }
        }
    }

    /** x(LF2/f;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.view.ConstructTTS) self).n = arg1;
                    ((api.com.adguard.android.ui.view.ConstructTTS) self).z();
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                case 2:
                    return;
            }
        }
    }

    /** y(JJ)V */
    public static void y(Object self, long arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "stackedBarChartWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.H2.e) o0).h(arg1, arg2);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).k;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    o0 = o1;
                case 2:
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTS) self).n;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (o2 == null) { block = 7; continue; }
                case 3:
                    o5 = api.F2.f.Start;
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
                    ((api.H2.l) o0).m(o2);
                    o0 = ((api.com.adguard.android.ui.view.ConstructTTS) self).l;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.p.x(o0);
                    o0 = o1;
                case 10:
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTS) self).n;
                    if (o2 == null) { block = 14; continue; }
                case 11:
                    o1 = api.F2.f.End;
                    if (o2 != o1) { block = 13; continue; }
                case 12:
                    i3 = i4;
                case 13:
                    o1 = api.java.lang.Boolean.valueOf(i3);
                case 14:
                    ((api.H2.l) o0).m(o1);
                    return;
            }
        }
    }
}
