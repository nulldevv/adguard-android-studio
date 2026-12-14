package lowered.androidx.customview.widget;

/** androidx.customview.widget.FocusStrategy */
public final class FocusStrategy {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** beamBeats(ILandroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;)Z */
    public static int beamBeats(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.customview.widget.FocusStrategy.beamsOverlap(arg1, arg2, arg3);
                    i1 = api.androidx.customview.widget.FocusStrategy.beamsOverlap(arg1, arg2, arg4);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 12; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    i0 = api.androidx.customview.widget.FocusStrategy.isToDirectionOf(arg1, arg2, arg4);
                    i1 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = 17;
                    if (arg1 == i0) { block = 11; continue; }
                case 6:
                    i0 = 66;
                    if (arg1 != i0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    iA2 = api.androidx.customview.widget.FocusStrategy.majorAxisDistance(arg1, arg2, arg3);
                    arg1 = api.androidx.customview.widget.FocusStrategy.majorAxisDistanceToFarEdge(arg1, arg2, arg4);
                    if (iA2 >= arg1) { block = 10; continue; }
                case 9:
                    i2 = i1;
                case 10:
                    return i2;
                case 11:
                    return i1;
                case 12:
                    return i2;
            }
        }
    }

    /** beamsOverlap(ILandroid/graphics/Rect;Landroid/graphics/Rect;)Z */
    public static int beamsOverlap(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 33;
                    if (arg1 == i0) { block = 6; continue; }
                case 2:
                    i0 = 66;
                    if (arg1 == i0) { block = 10; continue; }
                case 3:
                    i0 = 130;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 6:
                    arg1 = ((api.android.graphics.Rect) arg3).right;
                    i0 = ((api.android.graphics.Rect) arg2).left;
                    if (arg1 < i0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.android.graphics.Rect) arg3).left;
                    iA1 = ((api.android.graphics.Rect) arg2).right;
                    if (arg1 > iA1) { block = 9; continue; }
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
                case 10:
                    arg1 = ((api.android.graphics.Rect) arg3).bottom;
                    i0 = ((api.android.graphics.Rect) arg2).top;
                    if (arg1 < i0) { block = 13; continue; }
                case 11:
                    arg1 = ((api.android.graphics.Rect) arg3).top;
                    iA1 = ((api.android.graphics.Rect) arg2).bottom;
                    if (arg1 > iA1) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    return i1;
            }
        }
    }

    /** findNextFocusInAbsoluteDirection(Ljava/lang/Object;Landroidx/customview/widget/FocusStrategy$CollectionAdapter;Landroidx/customview/widget/FocusStrategy$BoundsAdapter;Ljava/lang/Object;Landroid/graphics/Rect;I)Ljava/lang/Object; */
    public static Object findNextFocusInAbsoluteDirection(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init(arg5);
                    i1 = 17;
                    i2 = 0;
                    o2 = null;
                    if (arg6 == i1) { block = 8; continue; }
                case 1:
                    i1 = 33;
                    if (arg6 == i1) { block = 7; continue; }
                case 2:
                    i1 = 66;
                    if (arg6 == i1) { block = 6; continue; }
                case 3:
                    i1 = 130;
                    if (arg6 != i1) { block = 5; continue; }
                case 4:
                    i1 = ((api.android.graphics.Rect) arg5).height();
                    i1 = i1 + 1;
                    i1 = -i1;
                    ((api.android.graphics.Rect) o0).offset(i2, i1);
                    block = 9; continue;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    i1 = ((api.android.graphics.Rect) arg5).width();
                    i1 = i1 + 1;
                    i1 = -i1;
                    ((api.android.graphics.Rect) o0).offset(i1, i2);
                    block = 9; continue;
                case 7:
                    i1 = ((api.android.graphics.Rect) arg5).height();
                    i1 = i1 + 1;
                    ((api.android.graphics.Rect) o0).offset(i2, i1);
                    block = 9; continue;
                case 8:
                    i1 = ((api.android.graphics.Rect) arg5).width();
                    i1 = i1 + 1;
                    ((api.android.graphics.Rect) o0).offset(i1, i2);
                case 9:
                    i1 = ((api.androidx.customview.widget.FocusStrategy$CollectionAdapter) arg2).size(arg1);
                    o3 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o3).$init();
                    i4 = 0;
                    o4 = null;
                case 10:
                    if (i2 >= i1) { block = 16; continue; }
                case 11:
                    o5 = ((api.androidx.customview.widget.FocusStrategy$CollectionAdapter) arg2).get(arg1, i2);
                    if (o5 != arg4) { block = 13; continue; }
                case 12:
                    block = 15; continue;
                case 13:
                    ((api.androidx.customview.widget.FocusStrategy$BoundsAdapter) arg3).obtainBounds(o5, o3);
                    i6 = api.androidx.customview.widget.FocusStrategy.isBetterCandidate(arg6, arg5, o3, o0);
                    if (i6 == 0) { block = 15; continue; }
                case 14:
                    ((api.android.graphics.Rect) o0).set(o3);
                    o4 = o5;
                case 15:
                    i2 = i2 + 1;
                    block = 10; continue;
                case 16:
                    return o4;
            }
        }
    }

    /** findNextFocusInRelativeDirection(Ljava/lang/Object;Landroidx/customview/widget/FocusStrategy$CollectionAdapter;Landroidx/customview/widget/FocusStrategy$BoundsAdapter;Ljava/lang/Object;IZZ)Ljava/lang/Object; */
    public static Object findNextFocusInRelativeDirection(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.FocusStrategy$CollectionAdapter) arg2).size(arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.customview.widget.FocusStrategy$CollectionAdapter) arg2).get(arg1, i2);
                    ((api.java.util.ArrayList) o1).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.androidx.customview.widget.FocusStrategy$SequentialComparator.$allocate();
                    ((api.androidx.customview.widget.FocusStrategy$SequentialComparator) arg1).$init(arg6, arg3);
                    api.java.util.Collections.sort(o1, arg1);
                    iA0 = 1;
                    if (arg5 == iA0) { block = 7; continue; }
                case 4:
                    iA0 = 2;
                    if (arg5 != iA0) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.customview.widget.FocusStrategy.getNextFocusable(arg4, o1, arg7);
                    return arg1;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.androidx.customview.widget.FocusStrategy.getPreviousFocusable(arg4, o1, arg7);
                    return arg1;
            }
        }
    }

    /** getNextFocusable(Ljava/lang/Object;Ljava/util/ArrayList;Z)Ljava/lang/Object; */
    public static Object getNextFocusable(Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg2).size();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = -1;
                    block = 3; continue;
                case 2:
                    iA0 = ((api.java.util.ArrayList) arg2).lastIndexOf(arg1);
                case 3:
                    iA0 = iA0 + 1;
                    if (iA0 >= i0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.util.ArrayList) arg2).get(iA0);
                    return arg1;
                case 5:
                    if (arg3 == 0) { block = 8; continue; }
                case 6:
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = ((api.java.util.ArrayList) arg2).get(iA0);
                    return arg1;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getPreviousFocusable(Ljava/lang/Object;Ljava/util/ArrayList;Z)Ljava/lang/Object; */
    public static Object getPreviousFocusable(Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg2).size();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = i0;
                    block = 3; continue;
                case 2:
                    iA0 = ((api.java.util.ArrayList) arg2).indexOf(arg1);
                case 3:
                    iA0 = iA0 + -1;
                    if (iA0 < 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.util.ArrayList) arg2).get(iA0);
                    return arg1;
                case 5:
                    if (arg3 == 0) { block = 8; continue; }
                case 6:
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    i0 = i0 + -1;
                    arg1 = ((api.java.util.ArrayList) arg2).get(i0);
                    return arg1;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getWeightedDistanceFor(II)I */
    public static int getWeightedDistanceFor(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = arg1 * 13;
        i0 = i0 * arg1;
        arg2 = arg2 * arg2;
        i0 = i0 + arg2;
        return i0;
    }

    /** isBetterCandidate(ILandroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;)Z */
    public static int isBetterCandidate(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.customview.widget.FocusStrategy.isCandidate(arg2, arg3, arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = api.androidx.customview.widget.FocusStrategy.isCandidate(arg2, arg4, arg1);
                    i2 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i0 = api.androidx.customview.widget.FocusStrategy.beamBeats(arg1, arg2, arg3, arg4);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i0 = api.androidx.customview.widget.FocusStrategy.beamBeats(arg1, arg2, arg4, arg3);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i0 = api.androidx.customview.widget.FocusStrategy.majorAxisDistance(arg1, arg2, arg3);
                    iA2 = api.androidx.customview.widget.FocusStrategy.minorAxisDistance(arg1, arg2, arg3);
                    iA2 = api.androidx.customview.widget.FocusStrategy.getWeightedDistanceFor(i0, iA2);
                    i0 = api.androidx.customview.widget.FocusStrategy.majorAxisDistance(arg1, arg2, arg4);
                    arg1 = api.androidx.customview.widget.FocusStrategy.minorAxisDistance(arg1, arg2, arg4);
                    arg1 = api.androidx.customview.widget.FocusStrategy.getWeightedDistanceFor(i0, arg1);
                    if (iA2 >= arg1) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    return i1;
            }
        }
    }

    /** isCandidate(Landroid/graphics/Rect;Landroid/graphics/Rect;I)Z */
    public static int isCandidate(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg3 == i0) { block = 20; continue; }
                case 1:
                    i0 = 33;
                    if (arg3 == i0) { block = 15; continue; }
                case 2:
                    i0 = 66;
                    if (arg3 == i0) { block = 10; continue; }
                case 3:
                    i0 = 130;
                    if (arg3 != i0) { block = 9; continue; }
                case 4:
                    arg3 = ((api.android.graphics.Rect) arg1).top;
                    i0 = ((api.android.graphics.Rect) arg2).top;
                    if (arg3 < i0) { block = 6; continue; }
                case 5:
                    arg3 = ((api.android.graphics.Rect) arg1).bottom;
                    if (arg3 > i0) { block = 8; continue; }
                case 6:
                    iA0 = ((api.android.graphics.Rect) arg1).bottom;
                    iA1 = ((api.android.graphics.Rect) arg2).bottom;
                    if (iA0 >= iA1) { block = 8; continue; }
                case 7:
                    i1 = i2;
                case 8:
                    return i1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    arg3 = ((api.android.graphics.Rect) arg1).left;
                    i0 = ((api.android.graphics.Rect) arg2).left;
                    if (arg3 < i0) { block = 12; continue; }
                case 11:
                    arg3 = ((api.android.graphics.Rect) arg1).right;
                    if (arg3 > i0) { block = 14; continue; }
                case 12:
                    iA0 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = ((api.android.graphics.Rect) arg2).right;
                    if (iA0 >= iA1) { block = 14; continue; }
                case 13:
                    i1 = i2;
                case 14:
                    return i1;
                case 15:
                    arg3 = ((api.android.graphics.Rect) arg1).bottom;
                    i0 = ((api.android.graphics.Rect) arg2).bottom;
                    if (arg3 > i0) { block = 17; continue; }
                case 16:
                    arg3 = ((api.android.graphics.Rect) arg1).top;
                    if (arg3 < i0) { block = 19; continue; }
                case 17:
                    iA0 = ((api.android.graphics.Rect) arg1).top;
                    iA1 = ((api.android.graphics.Rect) arg2).top;
                    if (iA0 <= iA1) { block = 19; continue; }
                case 18:
                    i1 = i2;
                case 19:
                    return i1;
                case 20:
                    arg3 = ((api.android.graphics.Rect) arg1).right;
                    i0 = ((api.android.graphics.Rect) arg2).right;
                    if (arg3 > i0) { block = 22; continue; }
                case 21:
                    arg3 = ((api.android.graphics.Rect) arg1).left;
                    if (arg3 < i0) { block = 24; continue; }
                case 22:
                    iA0 = ((api.android.graphics.Rect) arg1).left;
                    iA1 = ((api.android.graphics.Rect) arg2).left;
                    if (iA0 <= iA1) { block = 24; continue; }
                case 23:
                    i1 = i2;
                case 24:
                    return i1;
            }
        }
    }

    /** isToDirectionOf(ILandroid/graphics/Rect;Landroid/graphics/Rect;)Z */
    public static int isToDirectionOf(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 == i0) { block = 14; continue; }
                case 1:
                    i0 = 33;
                    if (arg1 == i0) { block = 11; continue; }
                case 2:
                    i0 = 66;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 130;
                    if (arg1 != i0) { block = 7; continue; }
                case 4:
                    arg1 = ((api.android.graphics.Rect) arg2).bottom;
                    iA1 = ((api.android.graphics.Rect) arg3).top;
                    if (arg1 > iA1) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
                case 7:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 8:
                    arg1 = ((api.android.graphics.Rect) arg2).right;
                    iA1 = ((api.android.graphics.Rect) arg3).left;
                    if (arg1 > iA1) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    return i1;
                case 11:
                    arg1 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = ((api.android.graphics.Rect) arg3).bottom;
                    if (arg1 < iA1) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    return i1;
                case 14:
                    arg1 = ((api.android.graphics.Rect) arg2).left;
                    iA1 = ((api.android.graphics.Rect) arg3).right;
                    if (arg1 < iA1) { block = 16; continue; }
                case 15:
                    i1 = i2;
                case 16:
                    return i1;
            }
        }
    }

    /** majorAxisDistance(ILandroid/graphics/Rect;Landroid/graphics/Rect;)I */
    public static int majorAxisDistance(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.androidx.customview.widget.FocusStrategy.majorAxisDistanceRaw(arg1, arg2, arg3);
        arg1 = api.java.lang.Math.max(i0, arg1);
        return arg1;
    }

    /** majorAxisDistanceRaw(ILandroid/graphics/Rect;Landroid/graphics/Rect;)I */
    public static int majorAxisDistanceRaw(int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    if (arg1 == i0) { block = 9; continue; }
                case 1:
                    i0 = 33;
                    if (arg1 == i0) { block = 8; continue; }
                case 2:
                    i0 = 66;
                    if (arg1 == i0) { block = 7; continue; }
                case 3:
                    i0 = 130;
                    if (arg1 != i0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.android.graphics.Rect) arg3).top;
                    iA1 = ((api.android.graphics.Rect) arg2).bottom;
                case 5:
                    arg1 = arg1 - iA1;
                    return arg1;
                case 6:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 7:
                    arg1 = ((api.android.graphics.Rect) arg3).left;
                    iA1 = ((api.android.graphics.Rect) arg2).right;
                    block = 5; continue;
                case 8:
                    arg1 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = ((api.android.graphics.Rect) arg3).bottom;
                    block = 5; continue;
                case 9:
                    arg1 = ((api.android.graphics.Rect) arg2).left;
                    iA1 = ((api.android.graphics.Rect) arg3).right;
                    block = 5; continue;
            }
        }
    }

    /** majorAxisDistanceToFarEdge(ILandroid/graphics/Rect;Landroid/graphics/Rect;)I */
    public static int majorAxisDistanceToFarEdge(int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = api.androidx.customview.widget.FocusStrategy.majorAxisDistanceToFarEdgeRaw(arg1, arg2, arg3);
        arg1 = api.java.lang.Math.max(i0, arg1);
        return arg1;
    }

    /** majorAxisDistanceToFarEdgeRaw(ILandroid/graphics/Rect;Landroid/graphics/Rect;)I */
    public static int majorAxisDistanceToFarEdgeRaw(int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    if (arg1 == i0) { block = 9; continue; }
                case 1:
                    i0 = 33;
                    if (arg1 == i0) { block = 8; continue; }
                case 2:
                    i0 = 66;
                    if (arg1 == i0) { block = 7; continue; }
                case 3:
                    i0 = 130;
                    if (arg1 != i0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.android.graphics.Rect) arg3).bottom;
                    iA1 = ((api.android.graphics.Rect) arg2).bottom;
                case 5:
                    arg1 = arg1 - iA1;
                    return arg1;
                case 6:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 7:
                    arg1 = ((api.android.graphics.Rect) arg3).right;
                    iA1 = ((api.android.graphics.Rect) arg2).right;
                    block = 5; continue;
                case 8:
                    arg1 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = ((api.android.graphics.Rect) arg3).top;
                    block = 5; continue;
                case 9:
                    arg1 = ((api.android.graphics.Rect) arg2).left;
                    iA1 = ((api.android.graphics.Rect) arg3).left;
                    block = 5; continue;
            }
        }
    }

    /** minorAxisDistance(ILandroid/graphics/Rect;Landroid/graphics/Rect;)I */
    public static int minorAxisDistance(int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 33;
                    if (arg1 == i0) { block = 6; continue; }
                case 2:
                    i0 = 66;
                    if (arg1 == i0) { block = 7; continue; }
                case 3:
                    i0 = 130;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 6:
                    arg1 = ((api.android.graphics.Rect) arg2).left;
                    iA1 = ((api.android.graphics.Rect) arg2).width();
                    iA1 = iA1 / 2;
                    arg1 = arg1 + iA1;
                    iA1 = ((api.android.graphics.Rect) arg3).left;
                    iA2 = ((api.android.graphics.Rect) arg3).width();
                    iA2 = iA2 / 2;
                    iA1 = iA1 + iA2;
                    arg1 = arg1 - iA1;
                    arg1 = api.java.lang.Math.abs(arg1);
                    return arg1;
                case 7:
                    arg1 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = ((api.android.graphics.Rect) arg2).height();
                    iA1 = iA1 / 2;
                    arg1 = arg1 + iA1;
                    iA1 = ((api.android.graphics.Rect) arg3).top;
                    iA2 = ((api.android.graphics.Rect) arg3).height();
                    iA2 = iA2 / 2;
                    iA1 = iA1 + iA2;
                    arg1 = arg1 - iA1;
                    arg1 = api.java.lang.Math.abs(arg1);
                    return arg1;
            }
        }
    }
}
