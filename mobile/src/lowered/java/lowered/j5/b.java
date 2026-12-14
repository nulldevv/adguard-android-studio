package lowered.j5;

/** j5.b */
public final class b {
    /** Ljava/lang/ref/WeakReference; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;

    /** <init>(Landroid/view/View;[Le7/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "linksWithActions";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        iA1 = java.lang.reflect.Array.getLength(arg2);
        arg1 = api.java.util.Arrays.copyOf(arg2, iA1);
        arg1 = bridge.Runtime.cast(arg1, api.e7.n[].class);
        arg1 = api.f7.L.k(arg1);
        ((api.j5.b) self).$init$2(o0, arg1);
        return;
    }

    /** <init>(Ljava/lang/ref/WeakReference;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "viewToClickRef";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "linksWithActions";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.android.text.method.LinkMovementMethod) self).$init();
        ((api.j5.b) self).a = arg1;
        ((api.j5.b) self).b = arg2;
        return;
    }

    /** a([Landroid/text/style/ClickableSpan;Ljava/util/Map;)Le7/n; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 0;
                    o2 = null;
                    if (i1 >= i0) { block = 12; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i1];
                    i4 = (o3 instanceof api.android.text.style.URLSpan ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.android.text.style.URLSpan.class);
                    block = 5; continue;
                case 4:
                    o3 = o2;
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.android.text.style.URLSpan) o3).getURL();
                case 7:
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    api.kotlin.jvm.internal.p.d(o2);
                    o3 = ((api.java.util.Map) arg2).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.t7.a.class);
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    arg1 = api.e7.t.a(o2, o3);
                    return arg1;
                case 11:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 12:
                    return o2;
            }
        }
    }

    /** b(Landroid/widget/TextView;Landroid/text/Spannable;Landroid/view/MotionEvent;)[Landroid/text/style/ClickableSpan; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getX());
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    i3 = ((api.android.widget.TextView) arg1).getTotalPaddingLeft();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    i3 = ((api.android.widget.TextView) arg1).getTotalPaddingTop();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i3 = ((api.android.view.View) arg1).getScrollX();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    i3 = ((api.android.view.View) arg1).getScrollY();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    o3 = ((api.android.widget.TextView) arg1).getLayout();
                    i10 = 0;
                    o10 = null;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    o0 = new api.android.text.style.ClickableSpan[i10];
                    return o0;
                case 2:
                    i4 = (int) Float.intBitsToFloat(i2);
                    i4 = ((api.android.text.Layout) o3).getLineForVertical(i4);
                    i11 = ((api.android.text.Layout) o3).getOffsetForHorizontal(i4, Float.intBitsToFloat(i1));
                    o4 = api.android.text.style.ClickableSpan.class;
                    o12 = ((api.android.text.Spanned) o0).getSpans(i11, i11, o4);
                    o4 = "getSpans(...)";
                    api.kotlin.jvm.internal.p.f(o12, o4);
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                    i14 = java.lang.reflect.Array.getLength(o12);
                    i15 = i10;
                case 3:
                    if (i15 >= i14) { block = 9; continue; }
                case 4:
                    o9 = ((Object[]) o12)[i15];
                    o4 = o9;
                    o4 = bridge.Runtime.cast(o4, api.android.text.style.ClickableSpan.class);
                    i8 = ((api.android.text.Spanned) o0).getSpanStart(o4);
                    i7 = ((api.android.text.Spanned) o0).getSpanEnd(o4);
                    if (i8 > i11) { block = 8; continue; }
                case 5:
                    if (i11 >= i7) { block = 8; continue; }
                case 6:
                    o4 = self;
                    o5 = o3;
                    i6 = i1;
                    i16 = i7;
                    i7 = i2;
                    o10 = o9;
                    i9 = i16;
                    i4 = ((api.j5.b) o4).d(o5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8, i9);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    ((api.java.util.Collection) o13).add(o10);
                case 8:
                    i15 = i15 + 1;
                    i10 = 0;
                    o10 = null;
                    block = 3; continue;
                case 9:
                    i4 = i10;
                    o0 = new api.android.text.style.ClickableSpan[i4];
                    o0 = ((api.java.util.Collection) o13).toArray(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.text.style.ClickableSpan[].class);
                    return o0;
            }
        }
    }

    /** c(III)Z */
    public static int c(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 > arg1) { block = 3; continue; }
                case 1:
                    if (arg1 > arg3) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** d(Landroid/text/Layout;FFII)Z */
    public static int d(Object self, Object arg1, float arg2, float arg3, int arg4, int arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits3 = (int) Float.intBitsToFloat(bits3);
                    bits3 = ((api.android.text.Layout) arg1).getLineForVertical(bits3);
                    i0 = ((api.android.text.Layout) arg1).getLineForOffset(arg4);
                    i1 = arg5 + -1;
                    i1 = api.java.lang.Math.max(arg4, i1);
                    i1 = ((api.android.text.Layout) arg1).getLineForOffset(i1);
                    i0 = ((api.j5.b) self).c(bits3, i0, i1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.text.Layout) arg1).getLineStart(bits3);
                    arg4 = api.java.lang.Math.max(arg4, i0);
                    bits3 = ((api.android.text.Layout) arg1).getLineVisibleEnd(bits3);
                    bits3 = api.java.lang.Math.min(arg5, bits3);
                    if (arg4 < bits3) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg4 = Float.floatToRawIntBits(((api.android.text.Layout) arg1).getPrimaryHorizontal(arg4));
                    iA1 = Float.floatToRawIntBits(((api.android.text.Layout) arg1).getPrimaryHorizontal(bits3));
                    iA1 = ((api.j5.b) self).e(Float.intBitsToFloat(bits2), Float.intBitsToFloat(arg4), Float.intBitsToFloat(iA1));
                    return iA1;
            }
        }
    }

    /** e(FFF)Z */
    public static int e(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3)));
                    bits2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3)));
                    bits3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    i0 = 0;
                    o0 = null;
                    if (bits3 > 0) { block = 3; continue; }
                case 1:
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 > 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** onTouchEvent(Landroid/widget/TextView;Landroid/text/Spannable;Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "widget";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = ((api.j5.b) self).b(arg1, arg2, arg3);
                    o1 = ((api.j5.b) self).b;
                    o1 = ((api.j5.b) self).a(o0, o1);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = i3;
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    i0 = i0 ^ i3;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.android.text.method.LinkMovementMethod) self).$parent$onTouchEvent(arg1, arg2, arg3);
                    return iA1;
                case 6:
                    iA1 = ((api.android.view.MotionEvent) arg3).getAction();
                    if (iA1 == 0) { block = 18; continue; }
                case 7:
                    if (iA1 == i3) { block = 14; continue; }
                case 8:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 18; continue; }
                case 9:
                    iA2 = 3;
                    if (iA1 == iA2) { block = 11; continue; }
                case 10:
                    block = 22; continue;
                case 11:
                    arg1 = ((api.j5.b) self).a;
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    block = 22; continue;
                case 13:
                    ((api.android.view.View) arg1).setPressed(i2);
                    block = 22; continue;
                case 14:
                    if (o1 != null) { block = 17; continue; }
                case 15:
                    arg1 = ((api.j5.b) self).a;
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 == null) { block = 22; continue; }
                case 16:
                    ((api.android.view.View) arg1).setPressed(i2);
                    ((api.android.view.View) arg1).performClick();
                    block = 22; continue;
                case 17:
                    arg1 = ((api.e7.n) o1).d();
                    arg1 = bridge.Runtime.cast(arg1, api.t7.a.class);
                    ((api.t7.a) arg1).invoke();
                    block = 22; continue;
                case 18:
                    if (o1 != null) { block = 22; continue; }
                case 19:
                    arg1 = ((api.j5.b) self).a;
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    ((api.android.view.View) arg1).setPressed(i3);
                case 22:
                    return i3;
            }
        }
    }
}
