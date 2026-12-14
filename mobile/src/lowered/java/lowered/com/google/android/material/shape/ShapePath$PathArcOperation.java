package lowered.com.google.android.material.shape;

/** com.google.android.material.shape.ShapePath$PathArcOperation */
public final class ShapePath$PathArcOperation {
    /** Landroid/graphics/RectF; */
    public static Object rectF;
    public float bottom;
    public float left;
    public float right;
    public float startAngle;
    public float sweepAngle;
    public float top;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        api.com.google.android.material.shape.ShapePath$PathArcOperation.rectF = o0;
        return;
    }

    /** <init>(FFFF)V */
    public static void initialize(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        ((api.com.google.android.material.shape.ShapePath$PathOperation) self).$init();
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).setLeft(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).setTop(Float.intBitsToFloat(bits2));
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).setRight(Float.intBitsToFloat(bits3));
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).setBottom(Float.intBitsToFloat(bits4));
        return;
    }

    /** access$1000(Lcom/google/android/material/shape/ShapePath$PathArcOperation;)F */
    public static float access$1000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) arg1).getLeft());
        return Float.intBitsToFloat(iA0);
    }

    /** access$1100(Lcom/google/android/material/shape/ShapePath$PathArcOperation;)F */
    public static float access$1100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) arg1).getTop());
        return Float.intBitsToFloat(iA0);
    }

    /** access$1200(Lcom/google/android/material/shape/ShapePath$PathArcOperation;)F */
    public static float access$1200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) arg1).getRight());
        return Float.intBitsToFloat(iA0);
    }

    /** access$1300(Lcom/google/android/material/shape/ShapePath$PathArcOperation;)F */
    public static float access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) arg1).getBottom());
        return Float.intBitsToFloat(iA0);
    }

    /** access$600(Lcom/google/android/material/shape/ShapePath$PathArcOperation;F)V */
    public static void access$600(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) arg1).setStartAngle(Float.intBitsToFloat(bits1));
        return;
    }

    /** access$700(Lcom/google/android/material/shape/ShapePath$PathArcOperation;F)V */
    public static void access$700(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) arg1).setSweepAngle(Float.intBitsToFloat(bits1));
        return;
    }

    /** access$800(Lcom/google/android/material/shape/ShapePath$PathArcOperation;)F */
    public static float access$800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) arg1).getStartAngle());
        return Float.intBitsToFloat(iA0);
    }

    /** access$900(Lcom/google/android/material/shape/ShapePath$PathArcOperation;)F */
    public static float access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) arg1).getSweepAngle());
        return Float.intBitsToFloat(iA0);
    }

    /** getBottom()F */
    public static float getBottom(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).bottom);
        return Float.intBitsToFloat(i0);
    }

    /** getLeft()F */
    public static float getLeft(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).left);
        return Float.intBitsToFloat(i0);
    }

    /** getRight()F */
    public static float getRight(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).right);
        return Float.intBitsToFloat(i0);
    }

    /** getStartAngle()F */
    public static float getStartAngle(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).startAngle);
        return Float.intBitsToFloat(i0);
    }

    /** getSweepAngle()F */
    public static float getSweepAngle(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).sweepAngle);
        return Float.intBitsToFloat(i0);
    }

    /** getTop()F */
    public static float getTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).top);
        return Float.intBitsToFloat(i0);
    }

    /** setBottom(F)V */
    public static void setBottom(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).bottom = Float.intBitsToFloat(bits1);
        return;
    }

    /** setLeft(F)V */
    public static void setLeft(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).left = Float.intBitsToFloat(bits1);
        return;
    }

    /** setRight(F)V */
    public static void setRight(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).right = Float.intBitsToFloat(bits1);
        return;
    }

    /** setStartAngle(F)V */
    public static void setStartAngle(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).startAngle = Float.intBitsToFloat(bits1);
        return;
    }

    /** setSweepAngle(F)V */
    public static void setSweepAngle(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).sweepAngle = Float.intBitsToFloat(bits1);
        return;
    }

    /** setTop(F)V */
    public static void setTop(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).top = Float.intBitsToFloat(bits1);
        return;
    }

    /** applyToPath(Landroid/graphics/Matrix;Landroid/graphics/Path;)V */
    public static void applyToPath(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.google.android.material.shape.ShapePath$PathOperation) self).matrix;
        ((api.android.graphics.Matrix) arg1).invert(o0);
        ((api.android.graphics.Path) arg2).transform(o0);
        o0 = api.com.google.android.material.shape.ShapePath$PathArcOperation.rectF;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).getLeft());
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).getTop());
        i3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).getRight());
        i4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).getBottom());
        ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).getStartAngle());
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath$PathArcOperation) self).getSweepAngle());
        i3 = 0;
        o3 = null;
        ((api.android.graphics.Path) arg2).arcTo(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), i3);
        ((api.android.graphics.Path) arg2).transform(arg1);
        return;
    }
}
