package lowered.com.adguard.mobile.multikit.common.ui.view.tv;

/** TvProgressButton.kt (com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) */
public final class TvProgressButton {
    /** Landroid/widget/FrameLayout; */
    public Object progressButton;
    /** Landroid/widget/TextView; */
    public Object textView;
    /** Landroid/widget/ProgressBar; */
    public Object progressBar;
    /** Landroid/content/res/ColorStateList; */
    public Object textColor;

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
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.android.widget.FrameLayout) self).$init(context, attrs, defStyleAttr);
        context = api.android.view.LayoutInflater.from(context);
        i0 = api.l2.f.o;
        i1 = 1;
        ((api.android.view.LayoutInflater) context).inflate(i0, self, i1);
        context = ((api.android.view.View) self).getRootView();
        i0 = api.l2.e.P;
        context = ((api.android.view.View) context).findViewById(i0);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.e(context, o0);
        context = bridge.Runtime.cast(context, api.android.widget.FrameLayout.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).progressButton = context;
        context = ((api.android.view.View) self).getRootView();
        i1 = api.l2.e.f;
        context = ((api.android.view.View) context).findViewById(i1);
        api.kotlin.jvm.internal.Intrinsics.e(context, o0);
        context = bridge.Runtime.cast(context, api.android.widget.TextView.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).textView = context;
        context = ((api.android.view.View) self).getRootView();
        i1 = api.l2.e.N;
        context = ((api.android.view.View) context).findViewById(i1);
        api.kotlin.jvm.internal.Intrinsics.e(context, o0);
        context = bridge.Runtime.cast(context, api.android.widget.ProgressBar.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).progressBar = context;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).i(attrs, defStyleAttr, defStyleRes);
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
                    arg3 = api.l2.b.a0;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.l(arg1);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)V */
    public static void b(Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.n(arg1);
        return;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/ProgressBar; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).progressBar;
        return arg1;
    }

    /** d(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/FrameLayout; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).progressButton;
        return arg1;
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/content/res/ColorStateList; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).textColor;
        return arg1;
    }

    /** f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/TextView; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).textView;
        return arg1;
    }

    /** g(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;Landroid/content/res/ColorStateList;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).textColor = arg2;
        return;
    }

    /** l(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)V */
    public static void l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l4 = 0L, l6 = 0L;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).setEnabled(i0);
        ((api.android.view.View) arg1).setClickable(i0);
        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).progressBar;
        i2 = 0;
        o2 = null;
        ((api.android.view.View) o1).setAlpha(Float.intBitsToFloat(i2));
        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).progressBar;
        ((api.android.view.View) o1).setVisibility(i0);
        o2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).progressBar;
        i9 = 30;
        i10 = 0;
        o10 = null;
        i3 = 0;
        o3 = null;
        l4 = 0L;
        l6 = 0L;
        i8 = 0;
        o8 = null;
        api.d4.Animation.g(o2, i3, l4, l6, o8, i9, o10);
        return;
    }

    /** n(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)V */
    public static void n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l3 = 0L, l5 = 0L;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).setEnabled(i0);
        ((api.android.view.View) arg1).setClickable(i0);
        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).progressBar;
        i8 = 30;
        i9 = 0;
        o9 = null;
        i2 = 0;
        o2 = null;
        l3 = 0L;
        l5 = 0L;
        i7 = 0;
        o7 = null;
        api.d4.Animation.k(o1, i2, l3, l5, o7, i8, o9);
        return;
    }

    /** h(ZZ)V */
    public static void h(Object self, int gainFocus, int isEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x101009c;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = 0x101009e;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    o1 = api.n6.q.p(o1);
                    o1 = api.n6.q.Y0(o1);
                    i2 = -16842910;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o2};
                    o0 = api.n6.q.p(o0);
                    o0 = api.n6.q.Y0(o0);
                    if (gainFocus == 0) { block = 3; continue; }
                case 1:
                    if (isEnabled == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).textView;
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).textColor;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).j(oA1, oA2, o1);
                    block = 6; continue;
                case 3:
                    if (gainFocus == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).textView;
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).textColor;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).j(oA1, oA2, o0);
                    block = 6; continue;
                case 5:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).textView;
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).textColor;
                    ((api.android.widget.TextView) oA1).setTextColor(oA2);
                case 6:
                    return;
            }
        }
    }

    /** i(Landroid/util/AttributeSet;II)V */
    public static void i(Object self, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o2 = api.l2.i.O6;
        o1 = "TvProgressButton";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o1);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton$a) o5).$init(self);
        o1 = attrs;
        i3 = defStyleAttr;
        i4 = defStyleRes;
        api.B2.ResourceExtensions.c(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** j(Landroid/widget/TextView;Landroid/content/res/ColorStateList;[I)V */
    public static void j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    iA2 = ((api.android.content.res.ColorStateList) arg2).getColorForState(arg3, i1);
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    block = 3; continue;
                case 2:
                    arg2 = o0;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA3 = ((api.java.lang.Integer) arg2).intValue();
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    o0 = arg2;
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    iA2 = ((api.java.lang.Number) o0).intValue();
                    ((api.android.widget.TextView) arg1).setTextColor(iA2);
                case 9:
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.view.View) self).getRootView();
        o1 = api.s4.h.$allocate();
        ((api.s4.h) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.view.View) self).getRootView();
        o1 = api.s4.g.$allocate();
        ((api.s4.g) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int gainFocus, int direction, Object previouslyFocusedRect) throws Throwable {
        ((api.android.view.View) self).$parent$onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        direction = ((api.android.view.View) self).isEnabled();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).h(gainFocus, direction);
        return;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$setEnabled(enabled);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).progressBar;
        ((api.android.view.View) o0).setEnabled(enabled);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) self).textView;
        ((api.android.widget.TextView) o0).setEnabled(enabled);
        return;
    }
}
