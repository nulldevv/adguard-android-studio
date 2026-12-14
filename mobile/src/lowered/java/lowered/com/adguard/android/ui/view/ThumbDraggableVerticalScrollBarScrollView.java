package lowered.com.adguard.android.ui.view;

/** com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView */
public final class ThumbDraggableVerticalScrollBarScrollView {
    /** Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$a; */
    public static Object B;
    public boolean A;
    /** Landroid/graphics/drawable/Drawable; */
    public Object e;
    /** Landroid/graphics/drawable/Drawable; */
    public Object i;
    /** Landroid/graphics/drawable/Drawable; */
    public Object j;
    public int k;
    public int l;
    public int m;
    public int n;
    /** Landroid/graphics/Rect; */
    public Object o;
    /** Landroid/graphics/Rect; */
    public Object p;
    public boolean q;
    public float r;
    public float s;
    public int t;
    public float u;
    public int v;
    public int w;
    public int x;
    /** [I */
    public int[] y;
    /** [I */
    public int[] z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$a) o0).$init(o1);
        api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView.B = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.android.widget.ScrollView) self).$init(arg1, arg2, arg3);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).o = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).p = o0;
                    i0 = 2;
                    o1 = new int[i0];
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).y = o1;
                    o0 = new int[i0];
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).z = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).setVerticalScrollBarEnabled(i0);
                    i0 = 1;
                    ((api.android.view.View) self).setNestedScrollingEnabled(i0);
                    o0 = api.e.n.V4;
                    i1 = api.e.m.j;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, i1);
                    arg2 = "obtainStyledAttributes(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                case 1:
                    try {
                        iA2 = api.e.n.Y4;
                        arg2 = ((api.android.content.res.TypedArray) arg1).getDrawable(iA2);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).e = arg2;
                        arg3 = api.e.n.a5;
                        oA3 = ((api.android.content.res.TypedArray) arg1).getDrawable(arg3);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).i = oA3;
                        arg3 = api.e.n.c5;
                        o0 = ((api.android.view.View) self).getResources();
                        i1 = api.e.d.c;
                        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                        arg3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg3, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).k = arg3;
                        arg3 = api.e.n.Z4;
                        o0 = ((api.android.view.View) self).getResources();
                        i1 = api.e.d.c;
                        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                        arg3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg3, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).l = arg3;
                        arg3 = api.e.n.b5;
                        o0 = ((api.android.view.View) self).getResources();
                        i1 = api.e.d.a;
                        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                        arg3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg3, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).m = arg3;
                        arg3 = api.e.n.X4;
                        o0 = ((api.android.view.View) self).getResources();
                        i1 = api.e.d.d;
                        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                        arg3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg3, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).n = arg3;
                        arg3 = api.e.n.W4;
                        o0 = ((api.android.view.View) self).getResources();
                        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                        i0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o0).density);
                        i1 = 0x43960000;
                        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                        i0 = api.v7.a.d(Float.intBitsToFloat(i0));
                        arg3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg3, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).t = arg3;
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).j = arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    iA1 = ((api.android.view.View) self).isLaidOut();
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.android.view.View) self).isLayoutRequested();
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.android.view.View) self).getTop();
                    api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView.a(self, iA1);
                    block = 6; continue;
                case 5:
                    arg1 = api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$c.$allocate();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$c) arg1).$init(self);
                    ((api.android.view.View) self).addOnLayoutChangeListener(arg1);
                case 6:
                    return;
                case 7:
                    arg2 = caughtError;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    throw (Throwable) arg2;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.e.b.K;
                case 4:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;I)V */
    public static void a(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) arg1).v = arg2;
        return;
    }

    /** getScrollFraction()F */
    public static float getScrollFraction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollableRange();
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.android.view.View) self).getScrollY();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getScrollableRange()I */
    public static int getScrollableRange(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).computeVerticalScrollRange();
        i1 = ((api.android.view.View) self).computeVerticalScrollExtent();
        i0 = i0 - i1;
        i1 = 0;
        o1 = null;
        i0 = api.z7.l.c(i0, i1);
        return i0;
    }

    /** getUsableViewHeight()I */
    public static int getUsableViewHeight(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).getHeight();
        i1 = ((api.android.view.View) self).getPaddingTop();
        i0 = i0 - i1;
        i1 = ((api.android.view.View) self).getPaddingBottom();
        i0 = i0 - i1;
        return i0;
    }

    /** b(FI)F */
    public static float b(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).r);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
        arg2 = Float.floatToRawIntBits((float) arg2);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(arg2));
        return Float.intBitsToFloat(bits1);
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u);
                    i1 = 0;
                    o1 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i3 = 0x3f800000;
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                case 3:
                    i2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).t;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i0 = api.v7.a.d(Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    i0 = -i0;
                    block = 8; continue;
                case 5:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    return i0;
            }
        }
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u);
                    i1 = 0;
                    o1 = null;
                    i2 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).j(Float.intBitsToFloat(i0));
                    i1 = ((api.android.view.View) self).getScrollY();
                    i0 = i0 - i1;
                    i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).o();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).c();
                case 2:
                    return i0;
            }
        }
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.android.view.View) self).$parent$dispatchDraw(arg1);
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).t();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.Canvas) arg1).save();
                    i0 = ((api.android.view.View) self).getScrollY();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).j;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).o;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(o1);
                case 5:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).j;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 7:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }

    /** e()Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    block = 3; continue;
                case 2:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).k;
                case 3:
                    i1 = 1;
                    i0 = api.z7.l.c(i0, i1);
                    i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).k;
                    o2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).i;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.android.graphics.drawable.Drawable) o2).getIntrinsicWidth();
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    i1 = api.java.lang.Math.max(i1, i2);
                    o2 = api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b.$allocate();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b) o2).$init(i0, i1);
                    return o2;
            }
        }
    }

    /** f(III)F */
    public static float f(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits((float) arg3);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(arg1));
                    arg1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).n;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(api.z7.l.b(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg1)));
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** g(IF)F */
    public static float g(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(bits2));
                    bits2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).q;
                    i0 = 0;
                    o0 = null;
                    if (bits2 == 0) { block = 2; continue; }
                case 1:
                    bits2 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u);
                    i1 = 0x3f800000;
                    bits2 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    block = 3; continue;
                case 2:
                    bits2 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollFraction());
                case 3:
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i1 = Float.floatToRawIntBits((float) i1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(api.z7.l.b(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(arg1));
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getUsableViewHeight();
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.android.view.View) self).computeVerticalScrollRange();
                    i2 = ((api.android.view.View) self).computeVerticalScrollExtent();
                    i3 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollableRange();
                    if (i3 <= 0) { block = 6; continue; }
                case 3:
                    i3 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).A;
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).f(i1, i2, i0));
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).g(i0, Float.intBitsToFloat(i1)));
                    i2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).v;
                    i3 = ((api.android.view.View) self).getTop();
                    i2 = i2 - i3;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).x = i2;
                    o2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).e();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).r(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o2);
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).s(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o2);
                    return;
                case 6:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).o;
                    ((api.android.graphics.Rect) o0).setEmpty();
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).p;
                    ((api.android.graphics.Rect) o0).setEmpty();
                    return;
            }
        }
    }

    /** i(I)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).q();
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).y;
                    o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).z;
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) self).dispatchNestedPreScroll(i2, arg1, o0, o1);
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).y;
                    i1 = 1;
                    i0 = ((int[]) o0)[i1];
                    arg1 = arg1 - i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).l(arg1);
                case 2:
                    return;
            }
        }
    }

    /** j(F)I */
    public static int j(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollableRange();
        i1 = Float.floatToRawIntBits((float) i0);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
        bits1 = api.v7.a.d(Float.intBitsToFloat(bits1));
        i1 = 0;
        o1 = null;
        bits1 = api.z7.l.j(bits1, i1, i0);
        return bits1;
    }

    /** k(F)V */
    public static void k(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).x;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getUsableViewHeight();
                    if (i0 <= 0) { block = 8; continue; }
                case 1:
                    i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollableRange();
                    if (i1 >= 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).o;
                    i1 = ((api.android.graphics.Rect) o1).height();
                    i0 = i0 - i1;
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    bits1 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).b(Float.intBitsToFloat(bits1), i0));
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).s);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits1));
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u = Float.intBitsToFloat(i0);
                    bits1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).d();
                    if (bits1 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).i(bits1);
                case 7:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                case 8:
                    return;
            }
        }
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o6 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        i0 = ((api.android.view.View) self).getScrollY();
        i1 = 0;
        o1 = null;
        ((api.android.view.View) self).scrollBy(i1, arg1);
        i2 = ((api.android.view.View) self).getScrollY();
        i5 = i2 - i0;
        i7 = arg1 - i5;
        oA1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).y;
        ((int[]) oA1)[i1] = i1;
        i0 = 1;
        ((int[]) oA1)[i0] = i1;
        i6 = 0;
        o6 = null;
        o8 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).z;
        i4 = 0;
        o4 = null;
        o3 = self;
        ((api.android.view.View) o3).dispatchNestedScroll(i4, i5, i6, i7, o8);
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).q = i0;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).x = i0;
                    i1 = ((api.android.view.View) self).getTop();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).v = i1;
                    o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).e;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).j = o1;
                    ((api.android.view.View) self).stopNestedScroll();
                    o1 = ((api.android.view.View) self).getParent();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewParent) o1).requestDisallowInterceptTouchEvent(i0);
                case 2:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** n(Landroid/view/MotionEvent;)Z */
    public static int n(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).p(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u(Float.intBitsToFloat(iA1));
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u);
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 < 0) { block = 4; continue; }
                case 1:
                    i1 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ev";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).A;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.widget.ScrollView) self).$parent$onInterceptTouchEvent(arg1);
                    return iA1;
                case 2:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).n(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = ((api.android.widget.ScrollView) self).$parent$onInterceptTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.ScrollView) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    arg1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).q;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).v;
                    arg2 = ((api.android.view.View) self).getTop();
                    arg1 = arg1 - arg2;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).x = arg1;
                case 2:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                    return;
            }
        }
    }

    /** onScrollChanged(IIII)V */
    public static void onScrollChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onScrollChanged(arg1, arg2, arg3, arg4);
                    arg1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).q;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                    ((api.android.view.View) self).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.android.widget.ScrollView) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
        return;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ev";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).A;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).q;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i2 = 2;
                    if (i0 == i2) { block = 7; continue; }
                case 5:
                    i2 = 3;
                    if (i0 == i2) { block = 8; continue; }
                case 6:
                    iA1 = ((api.android.widget.ScrollView) self).$parent$onTouchEvent(arg1);
                    return iA1;
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).k(Float.intBitsToFloat(iA1));
                    return i1;
                case 8:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).m();
                    return i1;
                case 9:
                    iA1 = ((api.android.widget.ScrollView) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** p(Landroid/view/MotionEvent;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).p;
                    i0 = ((api.android.graphics.Rect) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).p;
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = (int) Float.intBitsToFloat(i1);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = ((api.android.graphics.Rect) o0).contains(i1, iA1);
                    return iA1;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).y;
        i1 = 0;
        o1 = null;
        ((int[]) o0)[i1] = i1;
        i2 = 1;
        ((int[]) o0)[i2] = i1;
        o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).z;
        ((int[]) o0)[i1] = i1;
        ((int[]) o0)[i2] = i1;
        return;
    }

    /** r(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V */
    public static void r(Object self, float arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        i0 = ((api.android.view.View) self).getWidth();
        i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b) arg3).a();
        i0 = i0 - i1;
        i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).l;
        i0 = i0 - i1;
        o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).o;
        i2 = api.v7.a.d(Float.intBitsToFloat(bits1));
        iA3 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b) arg3).a();
        iA3 = iA3 + i0;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
        bits1 = api.v7.a.d(Float.intBitsToFloat(bits1));
        ((api.android.graphics.Rect) o1).set(i0, i2, iA3, bits1);
        return;
    }

    /** s(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V */
    public static void s(Object self, float arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        i0 = ((api.android.view.View) self).getWidth();
        i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).m;
        iA3 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b) arg3).b();
        iA3 = api.java.lang.Math.max(i1, iA3);
        i0 = i0 - iA3;
        arg3 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).p;
        i1 = api.v7.a.d(Float.intBitsToFloat(bits1));
        i2 = ((api.android.view.View) self).getWidth();
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
        bits1 = api.v7.a.d(Float.intBitsToFloat(bits1));
        ((api.android.graphics.Rect) arg3).set(i0, i1, i2, bits1);
        return;
    }

    /** setFastScrollEnabled(Z)V */
    public static void setFastScrollEnabled(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).A = arg1;
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** t()Z */
    public static int t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).A;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollableRange();
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).o;
                    i0 = ((api.android.graphics.Rect) o0).height();
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** u(F)V */
    public static void u(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).i;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).j = o0;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                    ((api.android.view.View) self).invalidate();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).r = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollFraction());
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).s = Float.intBitsToFloat(bits1);
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u = Float.intBitsToFloat(bits1);
                    bits1 = 1;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).q = bits1;
                    i0 = ((api.android.view.View) self).getTop();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).v = i0;
                    i0 = ((api.android.view.View) self).getScrollY();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).w = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).x = i0;
                    i0 = 2;
                    ((api.android.view.View) self).startNestedScroll(i0);
                    o0 = ((api.android.view.View) self).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(bits1);
                case 2:
                    return;
            }
        }
    }
}
