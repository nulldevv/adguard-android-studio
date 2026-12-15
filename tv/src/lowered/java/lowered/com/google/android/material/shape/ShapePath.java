package lowered.com.google.android.material.shape;

/** ShapePath.java (com.google.android.material.shape.ShapePath) */
public final class ShapePath {
    public static final float ANGLE_LEFT = 0x1.6800000000000p+7f;
    public static final float ANGLE_UP = 0x1.0e00000000000p+8f;
    public boolean containsIncompatibleShadowOp;
    public float currentShadowAngle;
    public float endShadowAngle;
    public float endX;
    public float endY;
    /** Ljava/util/List; */
    public Object operations;
    /** Ljava/util/List; */
    public Object shadowCompatOperations;
    public float startX;
    public float startY;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.shape.ShapePath) self).operations = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.shape.ShapePath) self).shadowCompatOperations = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.shape.ShapePath) self).reset(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
        return;
    }

    /** <init>(FF)V */
    public static void initialize$2(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.shape.ShapePath) self).operations = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.shape.ShapePath) self).shadowCompatOperations = o0;
        ((api.com.google.android.material.shape.ShapePath) self).reset(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return;
    }

    /** addConnectingShadowIfNecessary(F)V */
    public static void addConnectingShadowIfNecessary(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getCurrentShadowAngle());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getCurrentShadowAngle());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i1 = 0x43b40000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) % Float.intBitsToFloat(i1));
                    i1 = 0x43340000;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.com.google.android.material.shape.ShapePath$PathArcOperation.$allocate();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndX());
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndY());
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndX());
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndY());
                    ((api.com.google.android.material.shape.ShapePath$PathArcOperation) o1).$init(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getCurrentShadowAngle());
                    api.com.google.android.material.shape.ShapePath$PathArcOperation.access$600(o1, Float.intBitsToFloat(i2));
                    api.com.google.android.material.shape.ShapePath$PathArcOperation.access$700(o1, Float.intBitsToFloat(i0));
                    o0 = ((api.com.google.android.material.shape.ShapePath) self).shadowCompatOperations;
                    o2 = api.com.google.android.material.shape.ShapePath$ArcShadowOperation.$allocate();
                    ((api.com.google.android.material.shape.ShapePath$ArcShadowOperation) o2).$init(o1);
                    ((api.java.util.List) o0).add(o2);
                    ((api.com.google.android.material.shape.ShapePath) self).setCurrentShadowAngle(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** addShadowCompatOperation(Lcom/google/android/material/shape/ShapePath$ShadowCompatOperation;FF)V */
    public static void addShadowCompatOperation(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object oA2 = null;
        ((api.com.google.android.material.shape.ShapePath) self).addConnectingShadowIfNecessary(Float.intBitsToFloat(bits2));
        oA2 = ((api.com.google.android.material.shape.ShapePath) self).shadowCompatOperations;
        ((api.java.util.List) oA2).add(arg1);
        ((api.com.google.android.material.shape.ShapePath) self).setCurrentShadowAngle(Float.intBitsToFloat(bits3));
        return;
    }

    /** getCurrentShadowAngle()F */
    public static float getCurrentShadowAngle(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).currentShadowAngle);
        return Float.intBitsToFloat(i0);
    }

    /** getEndShadowAngle()F */
    public static float getEndShadowAngle(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).endShadowAngle);
        return Float.intBitsToFloat(i0);
    }

    /** setCurrentShadowAngle(F)V */
    public static void setCurrentShadowAngle(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath) self).currentShadowAngle = Float.intBitsToFloat(bits1);
        return;
    }

    /** setEndShadowAngle(F)V */
    public static void setEndShadowAngle(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath) self).endShadowAngle = Float.intBitsToFloat(bits1);
        return;
    }

    /** setEndX(F)V */
    public static void setEndX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath) self).endX = Float.intBitsToFloat(bits1);
        return;
    }

    /** setEndY(F)V */
    public static void setEndY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath) self).endY = Float.intBitsToFloat(bits1);
        return;
    }

    /** setStartX(F)V */
    public static void setStartX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath) self).startX = Float.intBitsToFloat(bits1);
        return;
    }

    /** setStartY(F)V */
    public static void setStartY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath) self).startY = Float.intBitsToFloat(bits1);
        return;
    }

    /** addArc(FFFFFF)V */
    public static void addArc(Object self, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, o1 = null, o2 = null, oA6 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.shape.ShapePath$PathArcOperation.$allocate();
                    ((api.com.google.android.material.shape.ShapePath$PathArcOperation) o0).$init(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    api.com.google.android.material.shape.ShapePath$PathArcOperation.access$600(o0, Float.intBitsToFloat(bits5));
                    api.com.google.android.material.shape.ShapePath$PathArcOperation.access$700(o0, Float.intBitsToFloat(bits6));
                    o1 = ((api.com.google.android.material.shape.ShapePath) self).operations;
                    ((api.java.util.List) o1).add(o0);
                    o1 = api.com.google.android.material.shape.ShapePath$ArcShadowOperation.$allocate();
                    ((api.com.google.android.material.shape.ShapePath$ArcShadowOperation) o1).$init(o0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) + Float.intBitsToFloat(bits6));
                    i2 = 0;
                    o2 = null;
                    bits6 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits6), Float.intBitsToFloat(i2));
                    if (bits6 >= 0) { block = 2; continue; }
                case 1:
                    bits6 = 1;
                    block = 3; continue;
                case 2:
                    bits6 = 0;
                    oA6 = null;
                case 3:
                    i2 = 0x43b40000;
                    i3 = 0x43340000;
                    if (bits6 == 0) { block = 5; continue; }
                case 4:
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) + Float.intBitsToFloat(i3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) % Float.intBitsToFloat(i2));
                case 5:
                    if (bits6 == 0) { block = 7; continue; }
                case 6:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) % Float.intBitsToFloat(i2));
                    block = 8; continue;
                case 7:
                    i3 = i0;
                case 8:
                    ((api.com.google.android.material.shape.ShapePath) self).addShadowCompatOperation(o1, Float.intBitsToFloat(bits5), Float.intBitsToFloat(i3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits3));
                    bits6 = 0x3f000000;
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) * Float.intBitsToFloat(bits6));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
                    bits1 = 0x40000000;
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(bits1));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i2));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) + Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.shape.ShapePath) self).setEndX(Float.intBitsToFloat(bits5));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits4));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits6));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(bits1));
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(lA1)));
                    bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(bits1));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(bits4));
                    ((api.com.google.android.material.shape.ShapePath) self).setEndY(Float.intBitsToFloat(bits3));
                    return;
            }
        }
    }

    /** applyToPath(Landroid/graphics/Matrix;Landroid/graphics/Path;)V */
    public static void applyToPath(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.ShapePath) self).operations;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.shape.ShapePath) self).operations;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.shape.ShapePath$PathOperation.class);
                    ((api.com.google.android.material.shape.ShapePath$PathOperation) o2).applyToPath(arg1, arg2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** containsIncompatibleShadowOp()Z */
    public static int containsIncompatibleShadowOp(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.shape.ShapePath) self).containsIncompatibleShadowOp;
        return i0;
    }

    /** createShadowCompatOperation(Landroid/graphics/Matrix;)Lcom/google/android/material/shape/ShapePath$ShadowCompatOperation; */
    public static Object createShadowCompatOperation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndShadowAngle());
        ((api.com.google.android.material.shape.ShapePath) self).addConnectingShadowIfNecessary(Float.intBitsToFloat(i0));
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        o1 = ((api.com.google.android.material.shape.ShapePath) self).shadowCompatOperations;
        ((api.java.util.ArrayList) arg1).$init(o1);
        o1 = api.com.google.android.material.shape.ShapePath$1.$allocate();
        ((api.com.google.android.material.shape.ShapePath$1) o1).$init(self, arg1, o0);
        return o1;
    }

    /** cubicToPoint(FFFFFF)V */
    public static void cubicToPoint(Object self, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, o7 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o7 = api.com.google.android.material.shape.ShapePath$PathCubicOperation.$allocate();
        o0 = o7;
        i1 = bits1;
        i2 = bits2;
        i3 = bits3;
        i4 = bits4;
        i5 = bits5;
        i6 = bits6;
        ((api.com.google.android.material.shape.ShapePath$PathCubicOperation) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
        oA1 = ((api.com.google.android.material.shape.ShapePath) self).operations;
        ((api.java.util.List) oA1).add(o7);
        bits1 = 1;
        ((api.com.google.android.material.shape.ShapePath) self).containsIncompatibleShadowOp = bits1;
        ((api.com.google.android.material.shape.ShapePath) self).setEndX(Float.intBitsToFloat(bits5));
        ((api.com.google.android.material.shape.ShapePath) self).setEndY(Float.intBitsToFloat(bits6));
        return;
    }

    /** getEndX()F */
    public static float getEndX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).endX);
        return Float.intBitsToFloat(i0);
    }

    /** getEndY()F */
    public static float getEndY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).endY);
        return Float.intBitsToFloat(i0);
    }

    /** getStartX()F */
    public static float getStartX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).startX);
        return Float.intBitsToFloat(i0);
    }

    /** getStartY()F */
    public static float getStartY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).startY);
        return Float.intBitsToFloat(i0);
    }

    /** lineTo(FF)V */
    public static void lineTo(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.com.google.android.material.shape.ShapePath$PathLineOperation.$allocate();
        ((api.com.google.android.material.shape.ShapePath$PathLineOperation) o0).$init();
        api.com.google.android.material.shape.ShapePath$PathLineOperation.access$002(o0, Float.intBitsToFloat(bits1));
        api.com.google.android.material.shape.ShapePath$PathLineOperation.access$102(o0, Float.intBitsToFloat(bits2));
        o1 = ((api.com.google.android.material.shape.ShapePath) self).operations;
        ((api.java.util.List) o1).add(o0);
        o1 = api.com.google.android.material.shape.ShapePath$LineShadowOperation.$allocate();
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndX());
        i3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndY());
        ((api.com.google.android.material.shape.ShapePath$LineShadowOperation) o1).$init(o0, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$LineShadowOperation) o1).getAngle());
        i2 = 0x43870000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
        i3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$LineShadowOperation) o1).getAngle());
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
        ((api.com.google.android.material.shape.ShapePath) self).addShadowCompatOperation(o1, Float.intBitsToFloat(i0), Float.intBitsToFloat(i3));
        ((api.com.google.android.material.shape.ShapePath) self).setEndX(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.shape.ShapePath) self).setEndY(Float.intBitsToFloat(bits2));
        return;
    }

    /** lineTo(FFFF)V */
    public static void lineTo$2(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndX());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i1 = 0x3a83126f;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndY());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 < 0) { block = 4; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits3));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits4));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.shape.ShapePath) self).lineTo(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    return;
                case 5:
                    o0 = api.com.google.android.material.shape.ShapePath$PathLineOperation.$allocate();
                    ((api.com.google.android.material.shape.ShapePath$PathLineOperation) o0).$init();
                    api.com.google.android.material.shape.ShapePath$PathLineOperation.access$002(o0, Float.intBitsToFloat(bits1));
                    api.com.google.android.material.shape.ShapePath$PathLineOperation.access$102(o0, Float.intBitsToFloat(bits2));
                    o1 = ((api.com.google.android.material.shape.ShapePath) self).operations;
                    ((api.java.util.List) o1).add(o0);
                    o1 = api.com.google.android.material.shape.ShapePath$PathLineOperation.$allocate();
                    ((api.com.google.android.material.shape.ShapePath$PathLineOperation) o1).$init();
                    api.com.google.android.material.shape.ShapePath$PathLineOperation.access$002(o1, Float.intBitsToFloat(bits3));
                    api.com.google.android.material.shape.ShapePath$PathLineOperation.access$102(o1, Float.intBitsToFloat(bits4));
                    o2 = ((api.com.google.android.material.shape.ShapePath) self).operations;
                    ((api.java.util.List) o2).add(o1);
                    o2 = api.com.google.android.material.shape.ShapePath$InnerCornerShadowOperation.$allocate();
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndX());
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) self).getEndY());
                    ((api.com.google.android.material.shape.ShapePath$InnerCornerShadowOperation) o2).$init(o0, o1, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$InnerCornerShadowOperation) o2).getSweepAngle());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.shape.ShapePath) self).lineTo(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    ((api.com.google.android.material.shape.ShapePath) self).lineTo(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    return;
                case 7:
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$InnerCornerShadowOperation) o2).getStartAngle());
                    bits2 = 0x43870000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$InnerCornerShadowOperation) o2).getEndAngle());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits2));
                    ((api.com.google.android.material.shape.ShapePath) self).addShadowCompatOperation(o2, Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    ((api.com.google.android.material.shape.ShapePath) self).setEndX(Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.shape.ShapePath) self).setEndY(Float.intBitsToFloat(bits4));
                    return;
            }
        }
    }

    /** quadToPoint(FFFF)V */
    public static void quadToPoint(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, oA1 = null;
        o0 = api.com.google.android.material.shape.ShapePath$PathQuadOperation.$allocate();
        ((api.com.google.android.material.shape.ShapePath$PathQuadOperation) o0).$init();
        api.com.google.android.material.shape.ShapePath$PathQuadOperation.access$200(o0, Float.intBitsToFloat(bits1));
        api.com.google.android.material.shape.ShapePath$PathQuadOperation.access$300(o0, Float.intBitsToFloat(bits2));
        api.com.google.android.material.shape.ShapePath$PathQuadOperation.access$400(o0, Float.intBitsToFloat(bits3));
        api.com.google.android.material.shape.ShapePath$PathQuadOperation.access$500(o0, Float.intBitsToFloat(bits4));
        oA1 = ((api.com.google.android.material.shape.ShapePath) self).operations;
        ((api.java.util.List) oA1).add(o0);
        bits1 = 1;
        ((api.com.google.android.material.shape.ShapePath) self).containsIncompatibleShadowOp = bits1;
        ((api.com.google.android.material.shape.ShapePath) self).setEndX(Float.intBitsToFloat(bits3));
        ((api.com.google.android.material.shape.ShapePath) self).setEndY(Float.intBitsToFloat(bits4));
        return;
    }

    /** reset(FF)V */
    public static void reset(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0x43870000;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.shape.ShapePath) self).reset(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        return;
    }

    /** reset(FFFF)V */
    public static void reset$2(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object oA1 = null;
        ((api.com.google.android.material.shape.ShapePath) self).setStartX(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.shape.ShapePath) self).setStartY(Float.intBitsToFloat(bits2));
        ((api.com.google.android.material.shape.ShapePath) self).setEndX(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.shape.ShapePath) self).setEndY(Float.intBitsToFloat(bits2));
        ((api.com.google.android.material.shape.ShapePath) self).setCurrentShadowAngle(Float.intBitsToFloat(bits3));
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(bits4));
        bits1 = 0x43b40000;
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) % Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.shape.ShapePath) self).setEndShadowAngle(Float.intBitsToFloat(bits3));
        oA1 = ((api.com.google.android.material.shape.ShapePath) self).operations;
        ((api.java.util.List) oA1).clear();
        oA1 = ((api.com.google.android.material.shape.ShapePath) self).shadowCompatOperations;
        ((api.java.util.List) oA1).clear();
        bits1 = 0;
        oA1 = null;
        ((api.com.google.android.material.shape.ShapePath) self).containsIncompatibleShadowOp = bits1;
        return;
    }
}
