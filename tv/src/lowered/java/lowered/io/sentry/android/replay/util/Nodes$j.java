package lowered.io.sentry.android.replay.util;

/** Nodes.kt (io.sentry.android.replay.util.j) */
public final class Nodes$j {

    /** a(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroid/graphics/Rect; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) arg1).$init();
                    return arg1;
                case 2:
                    l0 = ((api.androidx.compose.ui.layout.LayoutCoordinates) arg2).getSize$u002dYbymL2g();
                    i0 = api.androidx.compose.ui.unit.IntSize.getWidth$u002dimpl(l0);
                    i0 = Float.floatToRawIntBits((float) i0);
                    l1 = ((api.androidx.compose.ui.layout.LayoutCoordinates) arg2).getSize$u002dYbymL2g();
                    i1 = api.androidx.compose.ui.unit.IntSize.getHeight$u002dimpl(l1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(arg2, arg1, i4, i2, o3);
                    i2 = Float.floatToRawIntBits(((api.androidx.compose.ui.geometry.Rect) arg1).getLeft());
                    i3 = 0;
                    o3 = null;
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i4 >= 0) { block = 4; continue; }
                case 3:
                    i2 = i3;
                case 4:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    if (i4 <= 0) { block = 6; continue; }
                case 5:
                    i2 = i0;
                case 6:
                    i4 = Float.floatToRawIntBits(((api.androidx.compose.ui.geometry.Rect) arg1).getTop());
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    if (i5 >= 0) { block = 8; continue; }
                case 7:
                    i4 = i3;
                case 8:
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    if (i5 <= 0) { block = 10; continue; }
                case 9:
                    i4 = i1;
                case 10:
                    i5 = Float.floatToRawIntBits(((api.androidx.compose.ui.geometry.Rect) arg1).getRight());
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i3));
                    if (i6 >= 0) { block = 12; continue; }
                case 11:
                    i5 = i3;
                case 12:
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i0));
                    if (i6 <= 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = i5;
                case 15:
                    iA0 = Float.floatToRawIntBits(((api.androidx.compose.ui.geometry.Rect) arg1).getBottom());
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA0), Float.intBitsToFloat(i3));
                    if (i5 >= 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i3 = iA0;
                case 18:
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    if (iA0 <= 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = i3;
                case 21:
                    iA0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    if (iA0 != 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    iA0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    if (iA0 != 0) { block = 25; continue; }
                case 24:
                    arg1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) arg1).$init();
                    return arg1;
                case 25:
                    l5 = api.androidx.compose.ui.geometry.OffsetKt.Offset(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    l5 = ((api.androidx.compose.ui.layout.LayoutCoordinates) arg2).localToWindow$u002dMK$u002dHz9U(l5);
                    l3 = api.androidx.compose.ui.geometry.OffsetKt.Offset(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    l3 = ((api.androidx.compose.ui.layout.LayoutCoordinates) arg2).localToWindow$u002dMK$u002dHz9U(l3);
                    l7 = api.androidx.compose.ui.geometry.OffsetKt.Offset(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    l7 = ((api.androidx.compose.ui.layout.LayoutCoordinates) arg2).localToWindow$u002dMK$u002dHz9U(l7);
                    l0 = api.androidx.compose.ui.geometry.OffsetKt.Offset(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    lA0 = ((api.androidx.compose.ui.layout.LayoutCoordinates) arg2).localToWindow$u002dMK$u002dHz9U(l0);
                    i0 = Float.floatToRawIntBits(api.androidx.compose.ui.geometry.Offset.getX$u002dimpl(l5));
                    i1 = Float.floatToRawIntBits(api.androidx.compose.ui.geometry.Offset.getX$u002dimpl(l3));
                    i2 = Float.floatToRawIntBits(api.androidx.compose.ui.geometry.Offset.getX$u002dimpl(lA0));
                    i9 = Float.floatToRawIntBits(api.androidx.compose.ui.geometry.Offset.getX$u002dimpl(l7));
                    i10 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i9)));
                    i10 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(i10)));
                    i10 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(i10)));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i9)));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    i1 = Float.floatToRawIntBits(api.androidx.compose.ui.geometry.Offset.getY$u002dimpl(l5));
                    i2 = Float.floatToRawIntBits(api.androidx.compose.ui.geometry.Offset.getY$u002dimpl(l3));
                    iA0 = Float.floatToRawIntBits(api.androidx.compose.ui.geometry.Offset.getY$u002dimpl(lA0));
                    iA1 = Float.floatToRawIntBits(api.androidx.compose.ui.geometry.Offset.getY$u002dimpl(l7));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(iA0), Float.intBitsToFloat(iA1)));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3)));
                    iA0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(iA0), Float.intBitsToFloat(iA1)));
                    iA0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(iA0)));
                    iA0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA0)));
                    arg2 = api.android.graphics.Rect.$allocate();
                    i1 = (int) Float.intBitsToFloat(i10);
                    i2 = (int) Float.intBitsToFloat(i3);
                    i0 = (int) Float.intBitsToFloat(i0);
                    iA0 = (int) Float.intBitsToFloat(iA0);
                    ((api.android.graphics.Rect) arg2).$init(i1, i2, i0, iA0);
                    return arg2;
            }
        }
    }

    /** b(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/graphics/painter/Painter; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.androidx.compose.ui.node.LayoutNode) arg1).getModifierInfo();
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 0;
                    o3 = null;
                    if (i2 >= i0) { block = 8; continue; }
                case 2:
                    o4 = ((api.java.util.List) arg1).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.compose.ui.layout.ModifierInfo.class);
                    o4 = ((api.androidx.compose.ui.layout.ModifierInfo) o4).getModifier();
                    o5 = ((api.java.lang.Object) o4).$getClass();
                    o5 = ((api.java.lang.Class) o5).getName();
                    o6 = "modifier::class.java.name";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o6 = "Painter";
                    i7 = 2;
                    i5 = api.V7.o.P(o5, o6, i1, i7, o3);
                    if (i5 == 0) { block = 7; continue; }
                case 3:
                    try {
                        arg1 = ((api.java.lang.Object) o4).$getClass();
                        o0 = "painter";
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredField(o0);
                        i0 = 1;
                        ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(i0);
                        arg1 = ((api.java.lang.reflect.Field) arg1).get(o4);
                        i0 = (arg1 instanceof api.androidx.compose.ui.graphics.painter.Painter ? 1 : 0);
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.compose.ui.graphics.painter.Painter.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o3 = arg1;
                case 6:
                    return o3;
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    return o3;
            }
        }
    }

    /** c(Landroidx/compose/ui/node/LayoutNode;)Lio/sentry/android/replay/util/n; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.androidx.compose.ui.node.LayoutNode) arg1).getModifierInfo();
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o4 = o1;
                    i3 = i2;
                    i5 = i3;
                case 1:
                    if (i3 >= i0) { block = 13; continue; }
                case 2:
                    o6 = ((api.java.util.List) arg1).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.androidx.compose.ui.layout.ModifierInfo.class);
                    o6 = ((api.androidx.compose.ui.layout.ModifierInfo) o6).getModifier();
                    o7 = ((api.java.lang.Object) o6).$getClass();
                    o7 = ((api.java.lang.Class) o7).getName();
                    o8 = "modifierClassName";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                    o8 = "Text";
                    i9 = 2;
                    i8 = api.V7.o.P(o7, o8, i2, i9, o1);
                    i10 = 1;
                    if (i8 == 0) { block = 10; continue; }
                case 3:
                    try {
                        o4 = ((api.java.lang.Object) o6).$getClass();
                        o7 = "color";
                        o4 = ((api.java.lang.Class) o4).getDeclaredField(o7);
                        ((api.java.lang.reflect.AccessibleObject) o4).setAccessible(i10);
                        o4 = ((api.java.lang.reflect.Field) o4).get(o6);
                        i6 = (o4 instanceof api.androidx.compose.ui.graphics.ColorProducer ? 1 : 0);
                        if (i6 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o4 = bridge.Runtime.cast(o4, api.androidx.compose.ui.graphics.ColorProducer.class);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o4 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (o4 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        l6 = ((api.androidx.compose.ui.graphics.ColorProducer) o4).invoke$u002d0d7_KjU();
                        o4 = api.androidx.compose.ui.graphics.Color.box$u002dimpl(l6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 12; continue;
                case 9:
                    o4 = o1;
                    block = 12; continue;
                case 10:
                    o6 = "Fill";
                    i6 = api.V7.o.P(o7, o6, i2, i9, o1);
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    i5 = i10;
                case 12:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 13:
                    arg1 = api.io.sentry.android.replay.util.Nodes$n.$allocate();
                    ((api.io.sentry.android.replay.util.Nodes$n) arg1).$init(o4, i5, o1);
                    return arg1;
            }
        }
    }

    /** d(Landroidx/compose/ui/graphics/painter/Painter;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o0 = "className";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o0 = "Vector";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i0 = api.V7.o.P(arg1, o0, i1, i2, o3);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "Color";
                    i0 = api.V7.o.P(arg1, o0, i1, i2, o3);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = "Brush";
                    iA0 = api.V7.o.P(arg1, o0, i1, i2, o3);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }
}
