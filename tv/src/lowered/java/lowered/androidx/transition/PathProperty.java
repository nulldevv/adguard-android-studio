package lowered.androidx.transition;

/** androidx.transition.PathProperty */
public final class PathProperty {
    public float mCurrentFraction;
    public float mPathLength;
    /** Landroid/graphics/PathMeasure; */
    public Object mPathMeasure;
    /** Landroid/graphics/PointF; */
    public Object mPointF;
    /** [F */
    public float[] mPosition;
    /** Landroid/util/Property; */
    public Object mProperty;

    /** <init>(Landroid/util/Property;Landroid/graphics/Path;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.android.util.Property) arg1).getName();
        o1 = api.java.lang.Float.class;
        ((api.android.util.Property) self).$init(o1, o0);
        i0 = 2;
        o0 = new float[i0];
        ((api.androidx.transition.PathProperty) self).mPosition = o0;
        o0 = api.android.graphics.PointF.$allocate();
        ((api.android.graphics.PointF) o0).$init();
        ((api.androidx.transition.PathProperty) self).mPointF = o0;
        ((api.androidx.transition.PathProperty) self).mProperty = arg1;
        arg1 = api.android.graphics.PathMeasure.$allocate();
        i0 = 0;
        o0 = null;
        ((api.android.graphics.PathMeasure) arg1).$init(arg2, i0);
        ((api.androidx.transition.PathProperty) self).mPathMeasure = arg1;
        iA1 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) arg1).getLength());
        ((api.androidx.transition.PathProperty) self).mPathLength = Float.intBitsToFloat(iA1);
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Float; */
    public static Object get(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = Float.floatToRawIntBits(((api.androidx.transition.PathProperty) self).mCurrentFraction);
        arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
        return arg1;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.PathProperty) self).get(arg1);
        return arg1;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Float;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        i0 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
        ((api.androidx.transition.PathProperty) self).mCurrentFraction = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.transition.PathProperty) self).mPathMeasure;
        i1 = Float.floatToRawIntBits(((api.androidx.transition.PathProperty) self).mPathLength);
        iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA2));
        arg2 = ((api.androidx.transition.PathProperty) self).mPosition;
        i2 = 0;
        o2 = null;
        ((api.android.graphics.PathMeasure) o0).getPosTan(Float.intBitsToFloat(i1), arg2, o2);
        arg2 = ((api.androidx.transition.PathProperty) self).mPointF;
        o0 = ((api.androidx.transition.PathProperty) self).mPosition;
        i1 = 0;
        o1 = null;
        i1 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        ((api.android.graphics.PointF) arg2).x = Float.intBitsToFloat(i1);
        i1 = 1;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        ((api.android.graphics.PointF) arg2).y = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.transition.PathProperty) self).mProperty;
        ((api.android.util.Property) o0).set(arg1, arg2);
        return;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
        ((api.androidx.transition.PathProperty) self).set(arg1, arg2);
        return;
    }
}
