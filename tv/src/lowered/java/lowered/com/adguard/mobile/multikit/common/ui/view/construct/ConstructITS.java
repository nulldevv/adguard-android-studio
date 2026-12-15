package lowered.com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITS.kt (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) */
public final class ConstructITS {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b; */
    public Object middleTextBlockWrapper;
    /** Lp4/p; */
    public Object startImageViewWrapper;
    /** Lo4/m; */
    public Object switchWrapper;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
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
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        i2 = api.l2.f.D;
        o1 = self;
        o3 = context;
        o4 = attrs;
        i5 = defStyleAttr;
        i6 = defStyleRes;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o1).$init(i2, o3, o4, i5, i6);
        context = api.i4.g.$allocate();
        ((api.i4.g) context).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).setOnClickListener(context);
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
                    arg3 = api.l2.b.B;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** k(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/view/View;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.l(arg1, arg2);
        return;
    }

    /** l(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/view/View;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).switchWrapper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchWrapper) arg1).g();
                case 2:
                    return;
            }
        }
    }

    /** m(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).middleTextBlockWrapper;
        return arg1;
    }

    /** n(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)Lp4/p; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).startImageViewWrapper;
        return arg1;
    }

    /** a(IZ)V */
    public static void a(Object self, int drawableId, int startAnimation) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).a(drawableId, startAnimation);
                    oA1 = api.m6.Unit.a;
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (oA1 == null) { block = 6; continue; }
                case 2:
                    oA2 = ((api.p4.AnimationImageWrapper) o0).getIconView();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    oA2 = ((api.android.widget.ImageView) oA2).getDrawable();
                    block = 5; continue;
                case 4:
                    startAnimation = 0;
                    oA2 = null;
                case 5:
                    ((api.o4.SwitchTextIconSyncWrapper) oA1).t(oA2);
                case 6:
                    return;
            }
        }
    }

    /** b(Landroid/graphics/drawable/Drawable;Z)V */
    public static void b(Object self, Object icon, int startAnimation) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).b(icon, startAnimation);
                    icon = api.m6.Unit.a;
                    icon = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (icon == null) { block = 6; continue; }
                case 2:
                    oA2 = ((api.p4.AnimationImageWrapper) o0).getIconView();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    oA2 = ((api.android.widget.ImageView) oA2).getDrawable();
                    block = 5; continue;
                case 4:
                    startAnimation = 0;
                    oA2 = null;
                case 5:
                    ((api.o4.SwitchTextIconSyncWrapper) icon).t(oA2);
                case 6:
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).f();
                case 2:
                    return;
            }
        }
    }

    /** i(Landroid/util/AttributeSet;II)V */
    public static void i(Object self, Object set, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$f) o10).$init(self);
                    o1 = ((api.android.view.View) self).getContext();
                    o8 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o8);
                    o3 = api.l2.i.U;
                    o0 = "ConstructITS";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
                    i6 = api.l2.i.V;
                    i7 = api.l2.b.A;
                    o0 = self;
                    o2 = set;
                    i4 = defStyleAttr;
                    i5 = defStyleRes;
                    defStyleAttr = api.i4.ConstructExtensions.a(o0, o1, o2, o3, i4, i5, i6, i7);
                    o0 = api.p4.StartAnimationImageWrapper.x;
                    o1 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o8);
                    o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$a) o5).$init(self);
                    i3 = defStyleAttr;
                    i4 = defStyleRes;
                    o6 = o10;
                    o0 = ((api.p4.StartAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper = o0;
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper.g0;
                    o1 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o8);
                    o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$b) o5).$init(self);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper$b) o0).a(o1, o2, i3, i4, o5, o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper = o0;
                    o0 = api.o4.SwitchTextIconSyncWrapper.D;
                    o1 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o8);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o2).Z();
                    o5 = o2;
                    block = 3; continue;
                case 2:
                    o5 = o3;
                case 3:
                    o6 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$c) o6).$init(self);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.p4.AnimationImageWrapper) o2).getIcon();
                    o7 = o2;
                    block = 6; continue;
                case 5:
                    o7 = o3;
                case 6:
                    o8 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$d) o8).$init(self);
                    o9 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$e) o9).$init(self);
                    o2 = set;
                    i3 = defStyleAttr;
                    i4 = defStyleRes;
                    set = ((api.o4.SwitchTextIconSyncWrapper$a) o0).a(o1, o2, i3, i4, o5, o6, o7, o8, o9, o10);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper = set;
                    return;
            }
        }
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.o4.SwitchWrapper) o0).isChecked();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** j(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void j(Object self, Object onClickListener, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "v";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (onClickListener == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnClickListener) onClickListener).onClick(arg2);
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
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.q4.AbstractTextBlockWrapper) oA2).a(gainFocus, iA3);
                case 2:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.AnimationImageWrapper) oA2).f(gainFocus, iA3);
                case 4:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (oA2 == null) { block = 6; continue; }
                case 5:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.o4.SwitchWrapper) oA2).b(gainFocus, iA3);
                case 6:
                    return;
            }
        }
    }

    /** setActiveStartIcon(I)V */
    public static void setActiveStartIcon(Object self, int iconId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getContext();
                    oA1 = ((api.android.content.Context) o1).getDrawable(iconId);
                    ((api.o4.SwitchTextIconSyncWrapper) o0).s(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setActiveStartIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setActiveStartIcon2(Object self, Object icon) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "icon";
                    api.kotlin.jvm.internal.Intrinsics.f(icon, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchTextIconSyncWrapper) o0).s(icon);
                case 2:
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int checked) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchTextIconSyncWrapper) o0).setChecked(checked);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int checked) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchTextIconSyncWrapper) o0).h(checked);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.AbstractTextBlockWrapper) o0).i(enabled);
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.o4.SwitchWrapper) o0).i(enabled);
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 6:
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).a0(resId);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).b0(noteText);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).c0(noteText);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).d0(allCaps);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).e0(color);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).f0(color);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).g0(drawableId);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).h0(enabled);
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
                    api.kotlin.jvm.internal.Intrinsics.f(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).i0(ellipsize);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).j0(color);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).k0(colorAttr);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).l0(maxLines);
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
                    api.kotlin.jvm.internal.Intrinsics.f(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).m0(method);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).o0(summary);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).p0(summary);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).q0(allCaps);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).r0(color);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).s0(color);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).t0(enabled);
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
                    api.kotlin.jvm.internal.Intrinsics.f(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).u0(ellipsize);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).v0(color);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).w0(maxLines);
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
                    api.kotlin.jvm.internal.Intrinsics.f(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).x0(method);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).y0(state);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).z0(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitle(I)V */
    public static void setMiddleTitle(Object self, int resId) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).A0(resId);
                    oA1 = api.m6.Unit.a;
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).Z();
                    ((api.o4.SwitchTextIconSyncWrapper) oA1).u(o0);
                case 3:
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitle(title);
                    title = api.m6.Unit.a;
                    title = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (title == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).Z();
                    ((api.o4.SwitchTextIconSyncWrapper) title).u(o0);
                case 3:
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).B0(title);
                    title = api.m6.Unit.a;
                    title = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (title == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).Z();
                    ((api.o4.SwitchTextIconSyncWrapper) title).u(o0);
                case 3:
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).C0(color);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).D0(drawableId);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).E0(enabled);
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
                    api.kotlin.jvm.internal.Intrinsics.f(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).F0(ellipsize);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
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
                    api.kotlin.jvm.internal.Intrinsics.f(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).G0(method);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).H0(state);
                case 2:
                    return;
            }
        }
    }

    /** setNonActiveStartIcon(I)V */
    public static void setNonActiveStartIcon(Object self, int iconId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getContext();
                    oA1 = ((api.android.content.Context) o1).getDrawable(iconId);
                    ((api.o4.SwitchTextIconSyncWrapper) o0).v(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setNonActiveStartIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setNonActiveStartIcon2(Object self, Object icon) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "icon";
                    api.kotlin.jvm.internal.Intrinsics.f(icon, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchTextIconSyncWrapper) o0).v(icon);
                case 2:
                    return;
            }
        }
    }

    /** setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnSwitchCheckedChangeListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchWrapper) o0).k(listener);
                case 2:
                    return;
            }
        }
    }

    /** setOnSwitchClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnSwitchClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchWrapper) o0).l(listener);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).E(drawableId);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).F(iconBackground);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconClickListener(LB6/a;)V */
    public static void setStartIconClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).G(listener);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).H(enabled);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).I(size);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).J(resId);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).K(text);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTintByColorStrategy(LU3/a;)V */
    public static void setStartIconTintByColorStrategy(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.Intrinsics.f(colorStrategy, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).L(colorStrategy);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).M(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setSwitchCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchWrapper) o0).m(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchTalkback(I)V */
    public static void setSwitchTalkback(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchWrapper) o0).n(resId);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchTalkback(Ljava/lang/String;)V */
    public static void setSwitchTalkback2(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchWrapper) o0).o(text);
                case 2:
                    return;
            }
        }
    }

    /** setThumbTintListColorByAttribute(I)V */
    public static void setThumbTintListColorByAttribute(Object self, int attrId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchWrapper) o0).p(attrId);
                case 2:
                    return;
            }
        }
    }

    /** setTrackTintListColorByAttribute(I)V */
    public static void setTrackTintListColorByAttribute(Object self, int attrId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchWrapper) o0).q(attrId);
                case 2:
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o4.SwitchTextIconSyncWrapper) o0).toggle();
                case 2:
                    return;
            }
        }
    }
}
