package lowered.com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITT.kt (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) */
public final class ConstructITT {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b; */
    public Object middleTextBlockWrapper;
    /** Lu5/p; */
    public Object startImageViewWrapper;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a; */
    public Object endTextBlockWrapper;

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
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        i2 = api.i3.g.X;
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
                    arg3 = api.i3.b.I;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(IZ)V */
    public static void b(Object self, int drawableId, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).b(drawableId, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)V */
    public static void d(Object self, Object title, Object summary) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).d(title, summary);
                case 2:
                    return;
            }
        }
    }

    /** g(Landroid/graphics/drawable/Drawable;Z)V */
    public static void g(Object self, Object icon, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).g(icon, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).l();
                case 2:
                    return;
            }
        }
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int gainFocus, int direction, Object previouslyFocusedRect) throws Throwable {
        Object oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFocusChanged(gainFocus, direction, previouslyFocusedRect);
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.v5.AbstractTextBlockWrapper) oA2).a(gainFocus, iA3);
                case 2:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.u5.AnimationImageWrapper) oA2).k(gainFocus, iA3);
                case 4:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (oA2 == null) { block = 6; continue; }
                case 5:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.v5.AbstractTextBlockWrapper) oA2).a(gainFocus, iA3);
                case 6:
                    return;
            }
        }
    }

    /** p(Landroid/util/AttributeSet;II)V */
    public static void p(Object self, Object set, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$d) o8).$init(self);
        o1 = ((api.android.view.View) self).getContext();
        o9 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o3 = api.i3.j.t0;
        o0 = "ConstructITT";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
        i6 = api.i3.j.u0;
        i7 = api.i3.b.H;
        o0 = self;
        o2 = set;
        i4 = defStyleAttr;
        i5 = defStyleRes;
        i7 = api.o5.ConstructExtensions.a(o0, o1, o2, o3, i4, i5, i6, i7);
        o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper.g0;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$a) o5).$init(self);
        i3 = i7;
        i4 = defStyleRes;
        o6 = o8;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper$b) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper = o0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper.g0;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$b) o5).$init(self);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper$b) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper = o0;
        o0 = api.u5.StartAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$c) o5).$init(self);
        o0 = ((api.u5.StartAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper = o0;
        return;
    }

    /** q(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void q(Object self, Object onClickListener, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "v";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    if (onClickListener == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnClickListener) onClickListener).onClick(arg2);
                case 2:
                    return;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).setEnabled(enabled);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.AbstractTextBlockWrapper) o0).i(enabled);
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.v5.AbstractTextBlockWrapper) o0).i(enabled);
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.u5.AnimationImageWrapper) o0).w(enabled);
                case 6:
                    return;
            }
        }
    }

    /** setEndNote(I)V */
    public static void setEndNote(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).c0(resId);
                case 2:
                    return;
            }
        }
    }

    /** setEndNote(Ljava/lang/String;)V */
    public static void setEndNote2(Object self, Object noteText) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).d0(noteText);
                case 2:
                    return;
            }
        }
    }

    /** setEndNoteCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndNoteCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).e0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setEndNoteEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setEndNoteEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).f0(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setEndNoteMaxLines(I)V */
    public static void setEndNoteMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).g0(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummary(I)V */
    public static void setEndSummary(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).h0(resId);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummary(Ljava/lang/CharSequence;)V */
    public static void setEndSummary2(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).i0(summary);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummary(Ljava/lang/String;)V */
    public static void setEndSummary3(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).j0(summary);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummaryColor(I)V */
    public static void setEndSummaryColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).k0(color);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummaryColorByAttr(I)V */
    public static void setEndSummaryColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).l0(color);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndSummaryCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).m0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummaryEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setEndSummaryEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).n0(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummaryMaxLines(I)V */
    public static void setEndSummaryMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).o0(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummaryMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setEndSummaryMovementMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).p0(method);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummarySingleLine(Z)V */
    public static void setEndSummarySingleLine(Object self, int state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).q0(state);
                case 2:
                    return;
            }
        }
    }

    /** setEndSummaryVisibility(I)V */
    public static void setEndSummaryVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).r0(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitle(I)V */
    public static void setEndTitle(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).s0(resId);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitle(Ljava/lang/CharSequence;)V */
    public static void setEndTitle2(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).t0(title);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitle(Ljava/lang/String;)V */
    public static void setEndTitle3(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).u0(title);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleColor(I)V */
    public static void setEndTitleColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).v0(color);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleColorByAttr(I)V */
    public static void setEndTitleColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).w0(color);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleCompoundEndIcon(I)V */
    public static void setEndTitleCompoundEndIcon(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).x0(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndTitleCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).y0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setEndTitleEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).z0(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleMaxLines(I)V */
    public static void setEndTitleMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).A0(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setEndTitleMovementMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).B0(method);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleSingleLine(Z)V */
    public static void setEndTitleSingleLine(Object self, int state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).C0(state);
                case 2:
                    return;
            }
        }
    }

    /** setEndTitleVisibility(I)V */
    public static void setEndTitleVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).endTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.EndTextBlockWrapper) o0).D0(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNote(I)V */
    public static void setMiddleNote(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).d0(resId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNote(Ljava/lang/CharSequence;)V */
    public static void setMiddleNote2(Object self, Object noteText) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleNote(noteText);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNote(Ljava/lang/String;)V */
    public static void setMiddleNote3(Object self, Object noteText) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).e0(noteText);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteAllCaps(Z)V */
    public static void setMiddleNoteAllCaps(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).f0(allCaps);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteColor(I)V */
    public static void setMiddleNoteColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).g0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteColorByAttr(I)V */
    public static void setMiddleNoteColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleNoteColorByAttr(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteCompoundStartIcon(I)V */
    public static void setMiddleNoteCompoundStartIcon(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).h0(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleNoteCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).i0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleNoteEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).j0(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteLinkColor(I)V */
    public static void setMiddleNoteLinkColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).k0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteLinkColorByAttr(I)V */
    public static void setMiddleNoteLinkColorByAttr(Object self, int colorAttr) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).l0(colorAttr);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteMaxLines(I)V */
    public static void setMiddleNoteMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).m0(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleNoteMovementMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleNoteMovementMethod(method);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(I)V */
    public static void setMiddleSummary(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).n0(resId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(Ljava/lang/CharSequence;)V */
    public static void setMiddleSummary2(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleSummary(summary);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(Ljava/lang/String;)V */
    public static void setMiddleSummary3(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).o0(summary);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryAllCaps(Z)V */
    public static void setMiddleSummaryAllCaps(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).p0(allCaps);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryColor(I)V */
    public static void setMiddleSummaryColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).q0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryColorByAttr(I)V */
    public static void setMiddleSummaryColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleSummaryColorByAttr(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleSummaryCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).r0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleSummaryEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleSummaryEllipsize(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryLinkColorByAttr(I)V */
    public static void setMiddleSummaryLinkColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).s0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryMaxLines(I)V */
    public static void setMiddleSummaryMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleSummaryMaxLines(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleSummaryMovementMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).t0(method);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummarySingleLine(Z)V */
    public static void setMiddleSummarySingleLine(Object self, int state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).u0(state);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryVisibility(I)V */
    public static void setMiddleSummaryVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).v0(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitle(I)V */
    public static void setMiddleTitle(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitle(resId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitle(Ljava/lang/CharSequence;)V */
    public static void setMiddleTitle2(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitle(title);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitle(Ljava/lang/String;)V */
    public static void setMiddleTitle3(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitle2(title);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleAllCaps(Z)V */
    public static void setMiddleTitleAllCaps(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitleAllCaps(allCaps);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleColor(I)V */
    public static void setMiddleTitleColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitleColor(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleColorByAttr(I)V */
    public static void setMiddleTitleColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).y0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleCompoundEndIcon(I)V */
    public static void setMiddleTitleCompoundEndIcon(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).z0(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleTitleCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).A0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleTitleEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).B0(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleMaxLines(I)V */
    public static void setMiddleTitleMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitleMaxLines(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleTitleMovementMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).C0(method);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleSingleLine(Z)V */
    public static void setMiddleTitleSingleLine(Object self, int state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).D0(state);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconBackground(I)V */
    public static void setStartIconBackground(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).K(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setStartIconBackground2(Object self, Object iconBackground) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).L(iconBackground);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconClickListener(Lt7/a;)V */
    public static void setStartIconClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).M(listener);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setStartIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).N(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconSize(I)V */
    public static void setStartIconSize(Object self, int size) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).O(size);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTalkback(I)V */
    public static void setStartIconTalkback(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).P(resId);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTalkback(Ljava/lang/String;)V */
    public static void setStartIconTalkback2(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).Q(text);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTintByColorStrategy(LX4/a;)V */
    public static void setStartIconTintByColorStrategy(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.Intrinsics.g(colorStrategy, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).setStartIconTintByColorStrategy(colorStrategy);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconVisibility(I)V */
    public static void setStartIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).setStartIconVisibility(visibility);
                case 2:
                    return;
            }
        }
    }
}
