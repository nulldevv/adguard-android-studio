package lowered.com.adguard.android.ui.view;

/** ThumbDraggableVerticalScrollBarScrollView.kt (com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) */
public final class ThumbDraggableVerticalScrollBarScrollView {
    /** Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$a; */
    public static Object B;
    public boolean isFastScrollEnabled;
    /** Landroid/graphics/drawable/Drawable; */
    public Object thumbNormal;
    /** Landroid/graphics/drawable/Drawable; */
    public Object thumbPressed;
    /** Landroid/graphics/drawable/Drawable; */
    public Object currentThumbDrawable;
    public int thumbWidth;
    public int thumbPadding;
    public int touchThumbWidth;
    public int thumbMinHeight;
    /** Landroid/graphics/Rect; */
    public Object thumbBounds;
    /** Landroid/graphics/Rect; */
    public Object touchBounds;
    public boolean isDraggingThumb;
    public float dragStartY;
    public float dragStartFraction;
    public int maxOverscroll;
    public float currentFraction;
    public int dragStartTop;
    public int dragStartScrollY;
    public int topOffset;
    /** [I */
    public int[] consumed;
    /** [I */
    public int[] offsetInWindow;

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
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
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
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    ((api.android.widget.ScrollView) self).$init(context, attrs, defStyleAttr);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbBounds = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).touchBounds = o0;
                    i0 = 2;
                    o1 = new int[i0];
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).consumed = o1;
                    o0 = new int[i0];
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).offsetInWindow = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).setVerticalScrollBarEnabled(i0);
                    i0 = 1;
                    ((api.android.view.View) self).setNestedScrollingEnabled(i0);
                    o0 = api.e.n.V4;
                    i1 = api.e.m.j;
                    context = ((api.android.content.Context) context).obtainStyledAttributes(attrs, o0, defStyleAttr, i1);
                    attrs = "obtainStyledAttributes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(context, attrs);
                case 1:
                    try {
                        iA2 = api.e.n.Y4;
                        attrs = ((api.android.content.res.TypedArray) context).getDrawable(iA2);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbNormal = attrs;
                        defStyleAttr = api.e.n.a5;
                        oA3 = ((api.android.content.res.TypedArray) context).getDrawable(defStyleAttr);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbPressed = oA3;
                        defStyleAttr = api.e.n.c5;
                        o0 = ((api.android.view.View) self).getResources();
                        i1 = api.e.d.c;
                        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                        defStyleAttr = ((api.android.content.res.TypedArray) context).getDimensionPixelSize(defStyleAttr, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbWidth = defStyleAttr;
                        defStyleAttr = api.e.n.Z4;
                        o0 = ((api.android.view.View) self).getResources();
                        i1 = api.e.d.c;
                        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                        defStyleAttr = ((api.android.content.res.TypedArray) context).getDimensionPixelSize(defStyleAttr, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbPadding = defStyleAttr;
                        defStyleAttr = api.e.n.b5;
                        o0 = ((api.android.view.View) self).getResources();
                        i1 = api.e.d.a;
                        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                        defStyleAttr = ((api.android.content.res.TypedArray) context).getDimensionPixelSize(defStyleAttr, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).touchThumbWidth = defStyleAttr;
                        defStyleAttr = api.e.n.X4;
                        o0 = ((api.android.view.View) self).getResources();
                        i1 = api.e.d.d;
                        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                        defStyleAttr = ((api.android.content.res.TypedArray) context).getDimensionPixelSize(defStyleAttr, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbMinHeight = defStyleAttr;
                        defStyleAttr = api.e.n.W4;
                        o0 = ((api.android.view.View) self).getResources();
                        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                        i0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o0).density);
                        i1 = 0x43960000;
                        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                        i0 = api.v7.a.d(Float.intBitsToFloat(i0));
                        defStyleAttr = ((api.android.content.res.TypedArray) context).getDimensionPixelSize(defStyleAttr, i0);
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).maxOverscroll = defStyleAttr;
                        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentThumbDrawable = attrs;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    ((api.android.content.res.TypedArray) context).recycle();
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
                    context = api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$c.$allocate();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$c) context).$init(self);
                    ((api.android.view.View) self).addOnLayoutChangeListener(context);
                case 6:
                    return;
                case 7:
                    attrs = caughtError;
                    ((api.android.content.res.TypedArray) context).recycle();
                    throw (Throwable) attrs;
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
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) arg1).dragStartTop = arg2;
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
    public static float b(Object self, float adjustedCurrentY, int trackHeight) throws Throwable {
        int bits1 = Float.floatToRawIntBits(adjustedCurrentY);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartY);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
        trackHeight = Float.floatToRawIntBits((float) trackHeight);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(trackHeight));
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
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentFraction);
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
                    i2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).maxOverscroll;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i0 = api.v7.a.d(Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentFraction);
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
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentFraction);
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
    public static void dispatchDraw(Object self, Object canvas) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    ((api.android.view.View) self).$parent$dispatchDraw(canvas);
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).t();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.Canvas) canvas).save();
                    i0 = ((api.android.view.View) self).getScrollY();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.Canvas) canvas).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentThumbDrawable;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbBounds;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(o1);
                case 5:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentThumbDrawable;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.drawable.Drawable) o0).draw(canvas);
                case 7:
                    ((api.android.graphics.Canvas) canvas).restore();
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
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentThumbDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    block = 3; continue;
                case 2:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbWidth;
                case 3:
                    i1 = 1;
                    i0 = api.z7.l.c(i0, i1);
                    i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbWidth;
                    o2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbPressed;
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
    public static float f(Object self, int range, int extent, int viewHeight) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (range <= 0) { block = 2; continue; }
                case 1:
                    extent = Float.floatToRawIntBits((float) extent);
                    range = Float.floatToRawIntBits((float) range);
                    extent = Float.floatToRawIntBits(Float.intBitsToFloat(extent) / Float.intBitsToFloat(range));
                    range = Float.floatToRawIntBits((float) viewHeight);
                    extent = Float.floatToRawIntBits(Float.intBitsToFloat(extent) * Float.intBitsToFloat(range));
                    range = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbMinHeight;
                    range = Float.floatToRawIntBits((float) range);
                    range = Float.floatToRawIntBits(api.z7.l.b(Float.intBitsToFloat(extent), Float.intBitsToFloat(range)));
                    block = 3; continue;
                case 2:
                    range = 0;
                    oA1 = null;
                case 3:
                    return Float.intBitsToFloat(range);
            }
        }
    }

    /** g(IF)F */
    public static float g(Object self, int viewHeight, float thumbHeight) throws Throwable {
        int bits2 = Float.floatToRawIntBits(thumbHeight);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    viewHeight = Float.floatToRawIntBits((float) viewHeight);
                    viewHeight = Float.floatToRawIntBits(Float.intBitsToFloat(viewHeight) - Float.intBitsToFloat(bits2));
                    bits2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isDraggingThumb;
                    i0 = 0;
                    o0 = null;
                    if (bits2 == 0) { block = 2; continue; }
                case 1:
                    bits2 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentFraction);
                    i1 = 0x3f800000;
                    bits2 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    block = 3; continue;
                case 2:
                    bits2 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollFraction());
                case 3:
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i1 = Float.floatToRawIntBits((float) i1);
                    viewHeight = Float.floatToRawIntBits(Float.intBitsToFloat(viewHeight) * Float.intBitsToFloat(bits2));
                    viewHeight = Float.floatToRawIntBits(api.z7.l.b(Float.intBitsToFloat(viewHeight), Float.intBitsToFloat(i0)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(viewHeight));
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
                    i3 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isFastScrollEnabled;
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).f(i1, i2, i0));
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).g(i0, Float.intBitsToFloat(i1)));
                    i2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartTop;
                    i3 = ((api.android.view.View) self).getTop();
                    i2 = i2 - i3;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).topOffset = i2;
                    o2 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).e();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).r(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o2);
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).s(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o2);
                    return;
                case 6:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbBounds;
                    ((api.android.graphics.Rect) o0).setEmpty();
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).touchBounds;
                    ((api.android.graphics.Rect) o0).setEmpty();
                    return;
            }
        }
    }

    /** i(I)V */
    public static void i(Object self, int delta) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).q();
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).consumed;
                    o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).offsetInWindow;
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) self).dispatchNestedPreScroll(i2, delta, o0, o1);
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).consumed;
                    i1 = 1;
                    i0 = ((int[]) o0)[i1];
                    delta = delta - i0;
                    if (delta == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).l(delta);
                case 2:
                    return;
            }
        }
    }

    /** j(F)I */
    public static int j(Object self, float fraction) throws Throwable {
        int bits1 = Float.floatToRawIntBits(fraction);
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
    public static void k(Object self, float currentY) throws Throwable {
        int bits1 = Float.floatToRawIntBits(currentY);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).topOffset;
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
                    o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbBounds;
                    i1 = ((api.android.graphics.Rect) o1).height();
                    i0 = i0 - i1;
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    bits1 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).b(Float.intBitsToFloat(bits1), i0));
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartFraction);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits1));
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentFraction = Float.intBitsToFloat(i0);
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
    public static void l(Object self, int unconsumedY) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o6 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        i0 = ((api.android.view.View) self).getScrollY();
        i1 = 0;
        o1 = null;
        ((api.android.view.View) self).scrollBy(i1, unconsumedY);
        i2 = ((api.android.view.View) self).getScrollY();
        i5 = i2 - i0;
        i7 = unconsumedY - i5;
        oA1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).consumed;
        ((int[]) oA1)[i1] = i1;
        i0 = 1;
        ((int[]) oA1)[i0] = i1;
        i6 = 0;
        o6 = null;
        o8 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).offsetInWindow;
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
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isDraggingThumb = i0;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).topOffset = i0;
                    i1 = ((api.android.view.View) self).getTop();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartTop = i1;
                    o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbNormal;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentThumbDrawable = o1;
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
    public static int n(Object self, Object ev) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).p(ev);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY());
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).u(Float.intBitsToFloat(iA1));
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    ev = null;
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
                    i0 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentFraction);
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
    public static int onInterceptTouchEvent(Object self, Object ev) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ev";
                    api.kotlin.jvm.internal.Intrinsics.g(ev, o0);
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isFastScrollEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.widget.ScrollView) self).$parent$onInterceptTouchEvent(ev);
                    return iA1;
                case 2:
                    i0 = ((api.android.view.MotionEvent) ev).getActionMasked();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).n(ev);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = ((api.android.widget.ScrollView) self).$parent$onInterceptTouchEvent(ev);
                    return iA1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int changed, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.ScrollView) self).$parent$onLayout(changed, arg2, arg3, arg4, arg5);
                    changed = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isDraggingThumb;
                    if (changed == 0) { block = 2; continue; }
                case 1:
                    changed = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartTop;
                    arg2 = ((api.android.view.View) self).getTop();
                    changed = changed - arg2;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).topOffset = changed;
                case 2:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                    return;
            }
        }
    }

    /** onScrollChanged(IIII)V */
    public static void onScrollChanged(Object self, int arg1, int arg2, int oldl, int oldt) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onScrollChanged(arg1, arg2, oldl, oldt);
                    arg1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isDraggingThumb;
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
    public static void onSizeChanged(Object self, int arg1, int arg2, int oldw, int oldh) throws Throwable {
        ((api.android.widget.ScrollView) self).$parent$onSizeChanged(arg1, arg2, oldw, oldh);
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
        return;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object ev) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ev";
                    api.kotlin.jvm.internal.Intrinsics.g(ev, o0);
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isFastScrollEnabled;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isDraggingThumb;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i0 = ((api.android.view.MotionEvent) ev).getActionMasked();
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i2 = 2;
                    if (i0 == i2) { block = 7; continue; }
                case 5:
                    i2 = 3;
                    if (i0 == i2) { block = 8; continue; }
                case 6:
                    iA1 = ((api.android.widget.ScrollView) self).$parent$onTouchEvent(ev);
                    return iA1;
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY());
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).k(Float.intBitsToFloat(iA1));
                    return i1;
                case 8:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).m();
                    return i1;
                case 9:
                    iA1 = ((api.android.widget.ScrollView) self).$parent$onTouchEvent(ev);
                    return iA1;
            }
        }
    }

    /** p(Landroid/view/MotionEvent;)Z */
    public static int p(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).touchBounds;
                    i0 = ((api.android.graphics.Rect) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    event = null;
                    return iA1;
                case 2:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).touchBounds;
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    i1 = (int) Float.intBitsToFloat(i1);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getY());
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
        o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).consumed;
        i1 = 0;
        o1 = null;
        ((int[]) o0)[i1] = i1;
        i2 = 1;
        ((int[]) o0)[i2] = i1;
        o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).offsetInWindow;
        ((int[]) o0)[i1] = i1;
        ((int[]) o0)[i2] = i1;
        return;
    }

    /** r(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V */
    public static void r(Object self, float thumbY, float thumbHeight, Object dimensions) throws Throwable {
        int bits1 = Float.floatToRawIntBits(thumbY);
        int bits2 = Float.floatToRawIntBits(thumbHeight);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        i0 = ((api.android.view.View) self).getWidth();
        i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b) dimensions).a();
        i0 = i0 - i1;
        i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbPadding;
        i0 = i0 - i1;
        o1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbBounds;
        i2 = api.v7.a.d(Float.intBitsToFloat(bits1));
        iA3 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b) dimensions).a();
        iA3 = iA3 + i0;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
        bits1 = api.v7.a.d(Float.intBitsToFloat(bits1));
        ((api.android.graphics.Rect) o1).set(i0, i2, iA3, bits1);
        return;
    }

    /** s(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V */
    public static void s(Object self, float thumbY, float thumbHeight, Object dimensions) throws Throwable {
        int bits1 = Float.floatToRawIntBits(thumbY);
        int bits2 = Float.floatToRawIntBits(thumbHeight);
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        i0 = ((api.android.view.View) self).getWidth();
        i1 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).touchThumbWidth;
        iA3 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b) dimensions).b();
        iA3 = api.java.lang.Math.max(i1, iA3);
        i0 = i0 - iA3;
        dimensions = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).touchBounds;
        i1 = api.v7.a.d(Float.intBitsToFloat(bits1));
        i2 = ((api.android.view.View) self).getWidth();
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
        bits1 = api.v7.a.d(Float.intBitsToFloat(bits1));
        ((api.android.graphics.Rect) dimensions).set(i0, i1, i2, bits1);
        return;
    }

    /** setFastScrollEnabled(Z)V */
    public static void setIsFastScrollEnabled(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isFastScrollEnabled = arg1;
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
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isFastScrollEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollableRange();
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbBounds;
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
    public static void u(Object self, float touchY) throws Throwable {
        int bits1 = Float.floatToRawIntBits(touchY);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).thumbPressed;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentThumbDrawable = o0;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).h();
                    ((api.android.view.View) self).invalidate();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartY = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).getScrollFraction());
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartFraction = Float.intBitsToFloat(bits1);
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).currentFraction = Float.intBitsToFloat(bits1);
                    bits1 = 1;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).isDraggingThumb = bits1;
                    i0 = ((api.android.view.View) self).getTop();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartTop = i0;
                    i0 = ((api.android.view.View) self).getScrollY();
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).dragStartScrollY = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) self).topOffset = i0;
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
