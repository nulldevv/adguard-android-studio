package lowered.io.sentry.android.replay.util;

/** Views.kt (io.sentry.android.replay.util.p) */
public final class Views$p {

    /** a(Landroid/widget/TextView;)I */
    public static int getTotalPaddingTopSafe(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        iA0 = ((api.android.widget.TextView) arg1).getTotalPaddingTop();
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = ((api.android.widget.TextView) arg1).getExtendedPaddingTop();
                case 4:
                    return iA0;
            }
        }
    }

    /** b(Lio/sentry/android/replay/util/o;Landroid/graphics/Rect;II)Ljava/util/List; */
    public static Object b(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "globalRect";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.e(arg2);
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.io.sentry.android.replay.util.TextLayout) arg1).e();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i1) { block = 11; continue; }
                case 4:
                    i4 = ((api.io.sentry.android.replay.util.TextLayout) arg1).d(i3);
                    i4 = Float.floatToRawIntBits(((api.io.sentry.android.replay.util.TextLayout) arg1).b(i3, i4));
                    i4 = (int) Float.intBitsToFloat(i4);
                    i5 = ((api.io.sentry.android.replay.util.TextLayout) arg1).h(i3);
                    i6 = ((api.io.sentry.android.replay.util.TextLayout) arg1).g(i3);
                    i7 = i6 - i5;
                    i8 = 1;
                    if (i5 <= 0) { block = 6; continue; }
                case 5:
                    i5 = i8;
                    block = 7; continue;
                case 6:
                    i5 = i2;
                case 7:
                    i7 = i7 + i5;
                    i5 = Float.floatToRawIntBits(((api.io.sentry.android.replay.util.TextLayout) arg1).b(i3, i7));
                    i5 = (int) Float.intBitsToFloat(i5);
                    if (i5 != 0) { block = 10; continue; }
                case 8:
                    if (i6 <= 0) { block = 10; continue; }
                case 9:
                    i6 = i6 + -1;
                    i5 = Float.floatToRawIntBits(((api.io.sentry.android.replay.util.TextLayout) arg1).b(i3, i6));
                    i5 = (int) Float.intBitsToFloat(i5);
                    i5 = i5 + i8;
                case 10:
                    i6 = ((api.io.sentry.android.replay.util.TextLayout) arg1).a(i3);
                    i7 = ((api.io.sentry.android.replay.util.TextLayout) arg1).c(i3);
                    o8 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o8).$init();
                    i9 = ((api.android.graphics.Rect) arg2).left;
                    i9 = i9 + arg3;
                    i9 = i9 + i4;
                    ((api.android.graphics.Rect) o8).left = i9;
                    i5 = i5 - i4;
                    i9 = i9 + i5;
                    ((api.android.graphics.Rect) o8).right = i9;
                    i4 = ((api.android.graphics.Rect) arg2).top;
                    i4 = i4 + arg4;
                    i4 = i4 + i6;
                    ((api.android.graphics.Rect) o8).top = i4;
                    i7 = i7 - i6;
                    i4 = i4 + i7;
                    ((api.android.graphics.Rect) o8).bottom = i4;
                    ((api.java.util.Collection) o0).add(o8);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** c(Landroid/graphics/drawable/Drawable;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.graphics.drawable.InsetDrawable ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 17; continue;
                case 2:
                    i0 = (arg1 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 17; continue;
                case 4:
                    i0 = (arg1 instanceof api.android.graphics.drawable.VectorDrawable ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 17; continue;
                case 6:
                    i0 = (arg1 instanceof api.android.graphics.drawable.GradientDrawable ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 17; continue;
                case 8:
                    i0 = (arg1 instanceof api.android.graphics.drawable.BitmapDrawable ? 1 : 0);
                    i2 = 1;
                    if (i0 == 0) { block = 16; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.BitmapDrawable.class);
                    arg1 = ((api.android.graphics.drawable.BitmapDrawable) arg1).getBitmap();
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    i0 = ((api.android.graphics.Bitmap) arg1).isRecycled();
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    i0 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    i3 = 10;
                    if (i0 <= i3) { block = 15; continue; }
                case 13:
                    iA0 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    if (iA0 <= i3) { block = 15; continue; }
                case 14:
                    i1 = i2;
                case 15:
                    return i1;
                case 16:
                    i1 = i2;
                case 17:
                    return i1;
            }
        }
    }

    /** d(Landroid/view/View;)Le7/n; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.android.view.View) arg1).isAttachedToWindow();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 15; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getWindowVisibility();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.Boolean.FALSE;
                    arg1 = api.e7.Tuples$t.a(arg1, o1);
                    return arg1;
                case 3:
                    o0 = arg1;
                case 4:
                    i2 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i2 == 0) { block = 14; continue; }
                case 5:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 29;
                    if (i2 < i3) { block = 7; continue; }
                case 6:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    i2 = Float.floatToRawIntBits(api.androidx.transition.g.a(o2));
                    block = 8; continue;
                case 7:
                    i2 = 0x3f800000;
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i3 = Float.floatToRawIntBits(((api.android.view.View) o0).getAlpha());
                    i4 = 0;
                    o4 = null;
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 <= 0) { block = 13; continue; }
                case 9:
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i2 <= 0) { block = 13; continue; }
                case 10:
                    i2 = ((api.android.view.View) o0).getVisibility();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = ((api.android.view.View) o0).getParent();
                    block = 4; continue;
                case 13:
                    arg1 = api.java.lang.Boolean.FALSE;
                    arg1 = api.e7.Tuples$t.a(arg1, o1);
                    return arg1;
                case 14:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o1 = api.android.graphics.Point.$allocate();
                    ((api.android.graphics.Point) o1).$init();
                    iA0 = ((api.android.view.View) arg1).getGlobalVisibleRect(o0, o1);
                    arg1 = api.java.lang.Boolean.valueOf(iA0);
                    arg1 = api.e7.Tuples$t.a(arg1, o0);
                    return arg1;
                case 15:
                    arg1 = api.java.lang.Boolean.FALSE;
                    arg1 = api.e7.Tuples$t.a(arg1, o1);
                    return arg1;
            }
        }
    }

    /** e(I)I */
    public static int e(int arg1) throws Throwable {
        int i0 = 0;
        i0 = -16777216;
        arg1 = arg1 | i0;
        return arg1;
    }

    /** f(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;Lio/sentry/q2;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "parentNode";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode.a;
                    i0 = ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) o0).b(arg1, arg2, arg3);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (i2 >= i1) { block = 11; continue; }
                case 8:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    o4 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode.m;
                    i5 = ((api.android.view.ViewGroup) arg1).indexOfChild(o3);
                    o4 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) o4).a(o3, arg2, i5, arg3);
                    ((api.java.util.ArrayList) o0).add(o4);
                    api.io.sentry.android.replay.util.Views$p.f(o3, o4, arg3);
                case 10:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 11:
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg2).setChildren(o0);
                    return;
            }
        }
    }
}
