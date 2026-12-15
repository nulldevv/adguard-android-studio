package lowered.com.skydoves.balloon.overlay;

/** BalloonAnchorOverlayView.kt (com.skydoves.balloon.overlay.BalloonAnchorOverlayView) */
public final class BalloonAnchorOverlayView {
    /** Landroid/view/View; */
    public Object _anchorView;
    public int _overlayColor;
    public float _overlayPadding;
    /** Landroid/graphics/Point; */
    public Object _overlayPosition;
    /** LK5/d; */
    public Object _balloonOverlayShape;
    /** Landroid/graphics/Bitmap; */
    public Object bitmap;
    /** Landroid/graphics/Paint; */
    public Object paint;
    public boolean invalidated;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attr, int defStyle) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.android.view.View) self).$init(context, attr, defStyle);
        context = api.K5.BalloonOverlayShape$b.a;
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._balloonOverlayShape = context;
        context = api.android.graphics.Paint.$allocate();
        iA2 = 1;
        ((api.android.graphics.Paint) context).$init(iA2);
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint = context;
        ((api.android.graphics.Paint) context).setAntiAlias(iA2);
        ((api.android.graphics.Paint) context).setFilterBitmap(iA2);
        ((api.android.graphics.Paint) context).setDither(iA2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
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
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** getStatusBarHeight()I */
    public static int getStatusBarHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = (o1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.android.app.Activity.class);
                    o1 = ((api.android.app.Activity) o1).getWindow();
                    o2 = "context.window";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = ((api.android.view.Window) o1).getDecorView();
                    ((api.android.view.View) o1).getWindowVisibleDisplayFrame(o0);
                    i0 = ((api.android.graphics.Rect) o0).top;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getWidth();
                    if (i0 == 0) { block = 28; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getHeight();
                    if (i0 == 0) { block = 28; continue; }
                case 2:
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getAnchorView();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.view.View) o0).getWidth();
                    if (i0 == 0) { block = 28; continue; }
                case 4:
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getAnchorView();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.android.view.View) o0).getHeight();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 28; continue;
                case 7:
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).bitmap;
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    i1 = ((api.android.graphics.Bitmap) o0).isRecycled();
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    ((api.android.graphics.Bitmap) o0).recycle();
                case 10:
                    i0 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    o2 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o0 = api.android.graphics.Bitmap.createBitmap(i0, i1, o2);
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).bitmap = o0;
                    o7 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o7).$init(o0);
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint;
                    o1 = api.android.graphics.PorterDuffXfermode.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_OUT;
                    ((api.android.graphics.PorterDuffXfermode) o1).$init(o2);
                    ((api.android.graphics.Paint) o0).setXfermode(o1);
                    i1 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayColor();
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    i0 = ((api.android.view.View) self).getWidth();
                    i4 = Float.floatToRawIntBits((float) i0);
                    i0 = ((api.android.view.View) self).getHeight();
                    i5 = Float.floatToRawIntBits((float) i0);
                    o6 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = o7;
                    ((api.android.graphics.Canvas) o1).drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint;
                    o1 = api.android.graphics.PorterDuffXfermode.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.CLEAR;
                    ((api.android.graphics.PorterDuffXfermode) o1).$init(o2);
                    ((api.android.graphics.Paint) o0).setXfermode(o1);
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getAnchorView();
                    if (o0 == null) { block = 27; continue; }
                case 11:
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init();
                    ((api.android.view.View) o0).getGlobalVisibleRect(o2);
                    o3 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPosition();
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    o2 = api.android.graphics.RectF.$allocate();
                    i4 = ((api.android.graphics.Point) o3).x;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPadding());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i5 = ((api.android.graphics.Point) o3).y;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i6 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPadding());
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    i6 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getStatusBarHeight();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    i6 = ((api.android.graphics.Point) o3).x;
                    i8 = ((api.android.view.View) o0).getWidth();
                    i6 = i6 + i8;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i8 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPadding());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i8));
                    i3 = ((api.android.graphics.Point) o3).y;
                    i0 = ((api.android.view.View) o0).getHeight();
                    i3 = i3 + i0;
                    i0 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPadding());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                    i3 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getStatusBarHeight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                    ((api.android.graphics.RectF) o2).$init(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i0));
                    block = 14; continue;
                case 13:
                    o0 = api.android.graphics.RectF.$allocate();
                    i3 = ((api.android.graphics.Rect) o2).left;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPadding());
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = ((api.android.graphics.Rect) o2).top;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPadding());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i5 = ((api.android.graphics.Rect) o2).right;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i6 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPadding());
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    i2 = ((api.android.graphics.Rect) o2).bottom;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i6 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getOverlayPadding());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i6));
                    ((api.android.graphics.RectF) o0).$init(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    o2 = o0;
                case 14:
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).getBalloonOverlayShape();
                    i3 = (o0 instanceof api.K5.BalloonOverlayShape$b ? 1 : 0);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint;
                    ((api.android.graphics.Canvas) o7).drawOval(o2, o0);
                    block = 27; continue;
                case 16:
                    i3 = (o0 instanceof api.K5.BalloonOverlayShape$a ? 1 : 0);
                    o4 = "context";
                    if (i3 == 0) { block = 21; continue; }
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.K5.BalloonOverlayShape$a.class);
                    o3 = ((api.K5.BalloonOverlayShape$a) o0).getRadius();
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).centerX());
                    i6 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).centerY());
                    o8 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint;
                    ((api.android.graphics.Canvas) o7).drawCircle(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i3), o8);
                case 19:
                    o0 = ((api.K5.BalloonOverlayShape$a) o0).getRadiusRes();
                    if (o0 == null) { block = 27; continue; }
                case 20:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).centerX());
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).centerY());
                    o5 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o4);
                    i0 = Float.floatToRawIntBits(api.J5.ContextExtension.a(o5, i0));
                    o4 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint;
                    ((api.android.graphics.Canvas) o7).drawCircle(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), o4);
                    block = 27; continue;
                case 21:
                    i3 = (o0 instanceof api.K5.BalloonOverlayShape$c ? 1 : 0);
                    if (i3 == 0) { block = 26; continue; }
                case 22:
                    o0 = bridge.Runtime.cast(o0, api.K5.BalloonOverlayShape$c.class);
                    o3 = ((api.K5.BalloonOverlayShape$c) o0).getRadiusPair();
                    if (o3 == null) { block = 24; continue; }
                case 23:
                    o5 = ((api.m6.Tuples$n) o3).c();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = Float.floatToRawIntBits(((api.java.lang.Number) o5).floatValue());
                    o3 = ((api.m6.Tuples$n) o3).d();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    o6 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint;
                    ((api.android.graphics.Canvas) o7).drawRoundRect(o2, Float.intBitsToFloat(i5), Float.intBitsToFloat(i3), o6);
                case 24:
                    o0 = ((api.K5.BalloonOverlayShape$c) o0).getRadiusResPair();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o3 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o5 = ((api.m6.Tuples$n) o0).c();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    i3 = Float.floatToRawIntBits(api.J5.ContextExtension.a(o3, i5));
                    o5 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o4);
                    o0 = ((api.m6.Tuples$n) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i0 = Float.floatToRawIntBits(api.J5.ContextExtension.a(o5, i0));
                    o4 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).paint;
                    ((api.android.graphics.Canvas) o7).drawRoundRect(o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i0), o4);
                    block = 27; continue;
                case 26:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 27:
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).invalidated = i1;
                case 28:
                    return;
            }
        }
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object canvas) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).invalidated;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).bitmap;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.android.graphics.Bitmap) o0).isRecycled();
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).a();
                case 5:
                    o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).bitmap;
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    i1 = ((api.android.graphics.Bitmap) o0).isRecycled();
                    if (i1 != 0) { block = 9; continue; }
                case 7:
                    if (canvas == null) { block = 9; continue; }
                case 8:
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Canvas) canvas).drawBitmap(o0, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o1);
                case 9:
                    return;
            }
        }
    }

    /** getAnchorView()Landroid/view/View; */
    public static Object getAnchorView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._anchorView;
        return o0;
    }

    /** getBalloonOverlayShape()LK5/d; */
    public static Object getBalloonOverlayShape(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._balloonOverlayShape;
        return o0;
    }

    /** getOverlayColor()I */
    public static int getOverlayColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._overlayColor;
        return i0;
    }

    /** getOverlayPadding()F */
    public static float getOverlayPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._overlayPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getOverlayPosition()Landroid/graphics/Point; */
    public static Object getOverlayPosition(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._overlayPosition;
        return o0;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int changed, int left, int top, int right, int bottom) throws Throwable {
        ((api.android.view.View) self).$parent$onLayout(changed, left, top, right, bottom);
        changed = 1;
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self).invalidated = changed;
        return;
    }

    /** setAnchorView(Landroid/view/View;)V */
    public static void setAnchorView(Object self, Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._anchorView = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setBalloonOverlayShape(LK5/d;)V */
    public static void setBalloonOverlayShape(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._balloonOverlayShape = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setOverlayColor(I)V */
    public static void setOverlayColor(Object self, int arg1) throws Throwable {
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._overlayColor = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setOverlayPadding(F)V */
    public static void setOverlayPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.content.res.Resources.getSystem();
        o1 = "Resources.getSystem()";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        i1 = 1;
        bits1 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i1, Float.intBitsToFloat(bits1), o0));
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._overlayPadding = Float.intBitsToFloat(bits1);
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setOverlayPosition(Landroid/graphics/Point;)V */
    public static void setOverlayPosition(Object self, Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) self)._overlayPosition = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }
}
