package lowered.com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingView.kt (com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) */
public final class CollapsingView {
    /** Ljava/util/HashMap; */
    public Object views;
    /** Lcom/google/android/material/appbar/CollapsingToolbarLayout; */
    public Object collapsingToolbarLayout;
    /** Landroidx/appcompat/widget/Toolbar; */
    public Object toolbar;
    public int toolbarVerticalAlign;
    public float parallaxMultiplier;
    /** Landroid/widget/FrameLayout; */
    public Object expandedStateWrapper;
    /** Landroid/widget/FrameLayout; */
    public Object collapsedStateWrapper;
    /** Ljava/lang/Integer; */
    public Object scrollFlags;
    /** Ljava/lang/Integer; */
    public Object defaultScrollFlags;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy; */
    public Object fadeAnimationStrategy;
    public int expandedStateLayoutId;
    public int collapsedStateLayoutId;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b; */
    public Object offsetListener;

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
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.com.google.android.material.appbar.AppBarLayout) self).$init(context, attrs, defStyleAttr);
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).views = o0;
        i0 = 48;
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).toolbarVerticalAlign = i0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).fadeAnimationStrategy = o0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) o0).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener = o0;
        o0 = api.android.view.LayoutInflater.from(context);
        i1 = api.i3.g.I;
        ((api.android.view.LayoutInflater) o0).inflate(i1, self);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).p();
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).k(context, attrs, defStyleAttr, defStyleRes);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).n(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).q();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA6 = 0;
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
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = i0;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = i0;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V */
    public static void c(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg1).collapsedStateLayoutId = arg2;
        return;
    }

    /** d(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V */
    public static void d(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg1).expandedStateLayoutId = arg2;
        return;
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg1).fadeAnimationStrategy = arg2;
        return;
    }

    /** f(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;F)V */
    public static void f(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg1).parallaxMultiplier = Float.intBitsToFloat(bits1);
        return;
    }

    /** g(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Ljava/lang/Integer;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg1).scrollFlags = arg2;
        return;
    }

    /** h(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg1).toolbarVerticalAlign = arg2;
        return;
    }

    /** getOffset()I */
    public static int getOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).expandedStateWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getY());
                    i0 = (int) Float.intBitsToFloat(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** i(Ljava/util/Map;Ljava/util/Map;)V */
    public static void i(Object self, Object collapsingViewsStrategies, Object expandedViewsStrategies) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "collapsingViewsStrategies";
                    api.kotlin.jvm.internal.Intrinsics.g(collapsingViewsStrategies, o0);
                    o0 = "expandedViewsStrategies";
                    api.kotlin.jvm.internal.Intrinsics.g(expandedViewsStrategies, o0);
                    collapsingViewsStrategies = ((api.java.util.Map) collapsingViewsStrategies).entrySet();
                    collapsingViewsStrategies = ((api.java.util.Set) collapsingViewsStrategies).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) collapsingViewsStrategies).hasNext();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    i4 = 2;
                    i5 = 10;
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) collapsingViewsStrategies).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o0).getKey();
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o7 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$c.a;
                    i6 = ((api.java.lang.Enum) o6).ordinal();
                    i6 = ((int[]) o7)[i6];
                    if (i6 == i4) { block = 9; continue; }
                case 3:
                    if (i6 == i3) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener;
                    o3 = api.f7.q.m();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o0, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o5 = ((api.android.view.View) self).findViewById(i5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 6; continue;
                case 8:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) o0).$init(o3, o4, i2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) o1).a(o0);
                    block = 1; continue;
                case 9:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener;
                    o3 = api.f7.q.m();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o0, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o5 = ((api.android.view.View) self).findViewById(i5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 10; continue;
                case 12:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) o0).$init(o3, o4, i1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) o2).a(o0);
                    block = 1; continue;
                case 13:
                    collapsingViewsStrategies = ((api.java.util.Map) expandedViewsStrategies).entrySet();
                    collapsingViewsStrategies = ((api.java.util.Set) collapsingViewsStrategies).iterator();
                case 14:
                    iA2 = ((api.java.util.Iterator) collapsingViewsStrategies).hasNext();
                    if (iA2 == 0) { block = 26; continue; }
                case 15:
                    expandedViewsStrategies = ((api.java.util.Iterator) collapsingViewsStrategies).next();
                    expandedViewsStrategies = bridge.Runtime.cast(expandedViewsStrategies, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) expandedViewsStrategies).getKey();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.class);
                    expandedViewsStrategies = ((api.java.util.Map$Entry) expandedViewsStrategies).getValue();
                    expandedViewsStrategies = bridge.Runtime.cast(expandedViewsStrategies, api.java.util.List.class);
                    o6 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$c.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o6)[i0];
                    if (i0 == i4) { block = 22; continue; }
                case 16:
                    if (i0 == i3) { block = 18; continue; }
                case 17:
                    block = 14; continue;
                case 18:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener;
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(expandedViewsStrategies, i5);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    expandedViewsStrategies = ((api.java.lang.Iterable) expandedViewsStrategies).iterator();
                case 19:
                    i7 = ((api.java.util.Iterator) expandedViewsStrategies).hasNext();
                    if (i7 == 0) { block = 21; continue; }
                case 20:
                    o7 = ((api.java.util.Iterator) expandedViewsStrategies).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                    i7 = ((api.java.lang.Number) o7).intValue();
                    o7 = ((api.android.view.View) self).findViewById(i7);
                    ((api.java.util.Collection) o6).add(o7);
                    block = 19; continue;
                case 21:
                    expandedViewsStrategies = api.f7.q.m();
                    o7 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) o7).$init(o6, expandedViewsStrategies, i2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) o0).a(o7);
                    block = 14; continue;
                case 22:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener;
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(expandedViewsStrategies, i5);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    expandedViewsStrategies = ((api.java.lang.Iterable) expandedViewsStrategies).iterator();
                case 23:
                    i7 = ((api.java.util.Iterator) expandedViewsStrategies).hasNext();
                    if (i7 == 0) { block = 25; continue; }
                case 24:
                    o7 = ((api.java.util.Iterator) expandedViewsStrategies).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                    i7 = ((api.java.lang.Number) o7).intValue();
                    o7 = ((api.android.view.View) self).findViewById(i7);
                    ((api.java.util.Collection) o6).add(o7);
                    block = 23; continue;
                case 25:
                    expandedViewsStrategies = api.f7.q.m();
                    o7 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) o7).$init(o6, expandedViewsStrategies, i1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) o0).a(o7);
                    block = 14; continue;
                case 26:
                    return;
            }
        }
    }

    /** j(Lkotlin/jvm/functions/Function2;)V */
    public static void j(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener;
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) o0).a(listener);
        return;
    }

    /** k(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void k(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o2 = api.i3.j.J;
        o0 = "CollapsingView";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$d) o5).$init(self);
        o0 = context;
        o1 = attrs;
        i3 = defStyleAttr;
        i4 = defStyleRes;
        api.y3.ResourceExtensions.d(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** l(Landroid/view/LayoutInflater;I)V */
    public static void l(Object self, Object inflater, int layoutId) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    inflater = ((api.android.view.LayoutInflater) inflater).inflate(layoutId, o0);
                    oA2 = api.com.google.android.material.appbar.AppBarLayout$LayoutParams.$allocate();
                    i0 = -1;
                    i1 = -2;
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) oA2).$init(i0, i1);
                    ((api.android.view.View) inflater).setLayoutParams(oA2);
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsedStateWrapper;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) oA2).addView(inflater);
                case 2:
                    inflater = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).toolbar;
                    if (inflater == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) inflater).requestLayout();
                case 4:
                    return;
            }
        }
    }

    /** m(Landroid/view/LayoutInflater;I)V */
    public static void m(Object self, Object inflater, int layoutId) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    inflater = ((api.android.view.LayoutInflater) inflater).inflate(layoutId, o0);
                    oA2 = api.com.google.android.material.appbar.AppBarLayout$LayoutParams.$allocate();
                    i1 = -1;
                    i2 = -2;
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) oA2).$init(i1, i2);
                    ((api.android.view.View) inflater).setLayoutParams(oA2);
                    layoutId = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).parallaxMultiplier);
                    i1 = 0;
                    o1 = null;
                    layoutId = bridge.Runtime.cmpg(Float.intBitsToFloat(layoutId), Float.intBitsToFloat(i1));
                    if (layoutId != 0) { block = 2; continue; }
                case 1:
                    block = 10; continue;
                case 2:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).expandedStateWrapper;
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    oA2 = ((api.android.view.View) oA2).getLayoutParams();
                    block = 5; continue;
                case 4:
                    oA2 = o0;
                case 5:
                    i1 = (oA2 instanceof api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = oA2;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.class);
                case 7:
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    layoutId = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).parallaxMultiplier);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams) o0).setParallaxMultiplier(Float.intBitsToFloat(layoutId));
                case 10:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).expandedStateWrapper;
                    if (oA2 == null) { block = 12; continue; }
                case 11:
                    ((api.android.view.ViewGroup) oA2).addView(inflater);
                case 12:
                    return;
            }
        }
    }

    /** n(Landroid/view/LayoutInflater;)V */
    public static void n(Object self, Object inflater) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.i3.f.g;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.CollapsingToolbarLayout.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsingToolbarLayout = o0;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.com.google.android.material.appbar.AppBarLayout$LayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).getScrollFlags();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 9; continue;
                case 8:
                    o0 = o1;
                case 9:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).defaultScrollFlags = o0;
                    i0 = api.i3.f.p;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).expandedStateWrapper = o0;
                    i0 = api.i3.f.f;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsedStateWrapper = o0;
                    i0 = api.i3.f.d0;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar.class);
                    if (o0 == null) { block = 16; continue; }
                case 10:
                    o2 = ((api.android.view.View) self).getLayoutParams();
                    i3 = (o2 instanceof api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams ? 1 : 0);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o1 = o2;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.class);
                case 12:
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).toolbarVerticalAlign;
                    ((api.android.widget.FrameLayout$LayoutParams) o1).gravity = i2;
                case 15:
                    o1 = o0;
                case 16:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).toolbar = o1;
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).expandedStateLayoutId;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).m(inflater, i0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsedStateLayoutId;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).l(inflater, i0);
                    inflater = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsedStateWrapper;
                    if (inflater == null) { block = 21; continue; }
                case 17:
                    i0 = ((api.android.view.View) inflater).isLaidOut();
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    i0 = ((api.android.view.View) inflater).isLayoutRequested();
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.android.view.View) inflater).getMeasuredHeight();
                    ((api.android.view.View) inflater).setMinimumHeight(i0);
                    block = 21; continue;
                case 20:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$e) o0).$init();
                    ((api.android.view.View) inflater).addOnLayoutChangeListener(o0);
                case 21:
                    return;
            }
        }
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) o0).c();
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).scrollFlags;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsingToolbarLayout;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    block = 4; continue;
                case 3:
                    o1 = o2;
                case 4:
                    i3 = (o1 instanceof api.com.google.android.material.appbar.AppBarLayout$LayoutParams ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                case 6:
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o2).setScrollFlags(i0);
                case 9:
                    return;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.android.view.View) self).getContext();
        i1 = api.i3.c.a;
        i0 = ((api.android.content.Context) o0).getColor(i1);
        ((api.android.view.View) self).setBackgroundColor(i0);
        i0 = 0;
        o0 = null;
        ((api.android.view.View) self).setStateListAnimator(o0);
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).fadeAnimationStrategy;
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$c.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a.$allocate();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).expandedStateWrapper;
                    o1 = api.f7.q.e(o1);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsedStateWrapper;
                    o2 = api.f7.q.e(o2);
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) o0).$init(o1, o2, i3);
                    block = 7; continue;
                case 4:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a.$allocate();
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).expandedStateWrapper;
                    o2 = api.f7.q.e(o2);
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsedStateWrapper;
                    o3 = api.f7.q.e(o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) o0).$init(o2, o3, i1);
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) o1).a(o0);
                case 9:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).offsetListener;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).addOnOffsetChangedListener(o0);
                    return;
            }
        }
    }

    /** setCollapsible(Z)V */
    public static void setCollapsible(Object self, int collapsible) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).collapsingToolbarLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.com.google.android.material.appbar.AppBarLayout$LayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).scrollFlags;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 11; continue;
                case 9:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) self).defaultScrollFlags;
                    if (o0 == null) { block = 16; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o1).getScrollFlags();
                    if (collapsible == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = 0;
                    o0 = null;
                case 14:
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o1).setScrollFlags(i0);
                    collapsible = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o1).getScrollFlags();
                    if (i2 == collapsible) { block = 16; continue; }
                case 15:
                    ((api.android.view.View) self).requestLayout();
                case 16:
                    return;
            }
        }
    }

    /** setExpanded(ZZ)V */
    public static void setExpanded(Object self, int expanded, int animate) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (animate == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).$parent$setExpanded(expanded, animate);
                    return;
            }
        }
    }
}
