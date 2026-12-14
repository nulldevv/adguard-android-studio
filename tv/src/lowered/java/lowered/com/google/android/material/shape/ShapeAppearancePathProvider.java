package lowered.com.google.android.material.shape;

/** com.google.android.material.shape.ShapeAppearancePathProvider */
public final class ShapeAppearancePathProvider {
    /** Landroid/graphics/Path; */
    public Object boundsPath;
    /** Landroid/graphics/Path; */
    public Object cornerPath;
    /** [Lcom/google/android/material/shape/ShapePath; */
    public Object[] cornerPaths;
    /** [Landroid/graphics/Matrix; */
    public Object[] cornerTransforms;
    public boolean edgeIntersectionCheckEnabled;
    /** Landroid/graphics/Path; */
    public Object edgePath;
    /** [Landroid/graphics/Matrix; */
    public Object[] edgeTransforms;
    /** Landroid/graphics/Path; */
    public Object overlappedEdgePath;
    /** Landroid/graphics/PointF; */
    public Object pointF;
    /** [F */
    public float[] scratch;
    /** [F */
    public float[] scratch2;
    /** Lcom/google/android/material/shape/ShapePath; */
    public Object shapePath;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 4;
                    o1 = new api.com.google.android.material.shape.ShapePath[i0];
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths = o1;
                    o1 = new api.android.graphics.Matrix[i0];
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms = o1;
                    o1 = new api.android.graphics.Matrix[i0];
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms = o1;
                    o1 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o1).$init();
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).pointF = o1;
                    o1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o1).$init();
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).overlappedEdgePath = o1;
                    o1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o1).$init();
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).boundsPath = o1;
                    o1 = api.com.google.android.material.shape.ShapePath.$allocate();
                    ((api.com.google.android.material.shape.ShapePath) o1).$init();
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath = o1;
                    i1 = 2;
                    o2 = new float[i1];
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch = o2;
                    o1 = new float[i1];
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch2 = o1;
                    o1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o1).$init();
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgePath = o1;
                    o1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o1).$init();
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPath = o1;
                    i1 = 1;
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeIntersectionCheckEnabled = i1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o3 = api.com.google.android.material.shape.ShapePath.$allocate();
                    ((api.com.google.android.material.shape.ShapePath) o3).$init();
                    ((Object[]) o2)[i1] = o3;
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
                    o3 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o3).$init();
                    ((Object[]) o2)[i1] = o3;
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
                    o3 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o3).$init();
                    ((Object[]) o2)[i1] = o3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** angleOfEdge(I)F */
    public static float angleOfEdge(Object self, int arg1) throws Throwable {
        arg1 = arg1 + 1;
        arg1 = arg1 % 4;
        arg1 = arg1 * 90;
        arg1 = Float.floatToRawIntBits((float) arg1);
        return Float.intBitsToFloat(arg1);
    }

    /** appendCornerPath(Lcom/google/android/material/shape/ShapeAppearancePathProvider$ShapeAppearancePathSpec;I)V */
    public static void appendCornerPath(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o1 = ((Object[]) o1)[arg2];
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o1).getStartX());
                    i2 = 0;
                    o2 = null;
                    ((float[]) o0)[i2] = Float.intBitsToFloat(i1);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o1 = ((Object[]) o1)[arg2];
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o1).getStartY());
                    i3 = 1;
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i1);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
                    o0 = ((Object[]) o0)[arg2];
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    ((api.android.graphics.Matrix) o0).mapPoints(o1);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).path;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    ((api.android.graphics.Path) o0).moveTo(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).path;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                case 3:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o0 = ((Object[]) o0)[arg2];
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
                    o1 = ((Object[]) o1)[arg2];
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).path;
                    ((api.com.google.android.material.shape.ShapePath) o0).applyToPath(o1, o2);
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).pathListener;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o0 = ((Object[]) o0)[arg2];
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
                    o1 = ((Object[]) o1)[arg2];
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider$PathListener) arg1).onCornerPathCreated(o0, o1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** appendEdgePath(Lcom/google/android/material/shape/ShapeAppearancePathProvider$ShapeAppearancePathSpec;I)V */
    public static void appendEdgePath(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l1 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + 1;
                    i0 = i0 % 4;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o2 = ((Object[]) o2)[arg2];
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o2).getEndX());
                    i3 = 0;
                    o3 = null;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i2);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o2 = ((Object[]) o2)[arg2];
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o2).getEndY());
                    i4 = 1;
                    ((float[]) o1)[i4] = Float.intBitsToFloat(i2);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
                    o1 = ((Object[]) o1)[arg2];
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    ((api.android.graphics.Matrix) o1).mapPoints(o2);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch2;
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o2 = ((Object[]) o2)[i0];
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o2).getStartX());
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i2);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch2;
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o2 = ((Object[]) o2)[i0];
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o2).getStartY());
                    ((float[]) o1)[i4] = Float.intBitsToFloat(i2);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch2;
                    ((api.android.graphics.Matrix) o1).mapPoints(o2);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    o5 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch2;
                    i6 = Float.floatToRawIntBits(((float[]) o5)[i3]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i6));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i4]);
                    i2 = Float.floatToRawIntBits(((float[]) o5)[i4]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l6), Double.longBitsToDouble(l1)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i2 = 0x3a83126f;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i2 = 0;
                    o2 = null;
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    o5 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).bounds;
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).getEdgeCenterForIndex(o5, arg2));
                    o6 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath;
                    ((api.com.google.android.material.shape.ShapePath) o6).reset(Float.intBitsToFloat(i2), Float.intBitsToFloat(i2));
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).shapeAppearanceModel;
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).getEdgeTreatmentForIndex(arg2, o2);
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).interpolation);
                    o7 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath;
                    ((api.com.google.android.material.shape.EdgeTreatment) o2).getEdgePath(Float.intBitsToFloat(i1), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgePath;
                    ((api.android.graphics.Path) o1).reset();
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath;
                    o5 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
                    o5 = ((Object[]) o5)[arg2];
                    o6 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgePath;
                    ((api.com.google.android.material.shape.ShapePath) o1).applyToPath(o5, o6);
                    i1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeIntersectionCheckEnabled;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.shape.EdgeTreatment) o2).forceIntersection();
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgePath;
                    i1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).pathOverlapsCorner(o1, arg2);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgePath;
                    i0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).pathOverlapsCorner(o1, i0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgePath;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).boundsPath;
                    o2 = api.android.graphics.Path$Op.DIFFERENCE;
                    ((api.android.graphics.Path) o0).op(o0, o1, o2);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o1).getStartX());
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i1);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o1).getStartY());
                    ((float[]) o0)[i4] = Float.intBitsToFloat(i1);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
                    o0 = ((Object[]) o0)[arg2];
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    ((api.android.graphics.Matrix) o0).mapPoints(o1);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).overlappedEdgePath;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i4]);
                    ((api.android.graphics.Path) o0).moveTo(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
                    o1 = ((Object[]) o1)[arg2];
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).overlappedEdgePath;
                    ((api.com.google.android.material.shape.ShapePath) o0).applyToPath(o1, o2);
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
                    o1 = ((Object[]) o1)[arg2];
                    o2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).path;
                    ((api.com.google.android.material.shape.ShapePath) o0).applyToPath(o1, o2);
                case 6:
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).pathListener;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).shapePath;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
                    o1 = ((Object[]) o1)[arg2];
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider$PathListener) arg1).onEdgePathCreated(o0, o1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** getCoordinatesOfCorner(ILandroid/graphics/RectF;Landroid/graphics/PointF;)V */
    public static void getCoordinatesOfCorner(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).right);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).top);
                    ((api.android.graphics.PointF) arg3).set(Float.intBitsToFloat(arg1), Float.intBitsToFloat(iA2));
                    block = 7; continue;
                case 4:
                    arg1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).left);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).top);
                    ((api.android.graphics.PointF) arg3).set(Float.intBitsToFloat(arg1), Float.intBitsToFloat(iA2));
                    block = 7; continue;
                case 5:
                    arg1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).left);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).bottom);
                    ((api.android.graphics.PointF) arg3).set(Float.intBitsToFloat(arg1), Float.intBitsToFloat(iA2));
                    block = 7; continue;
                case 6:
                    arg1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).right);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).bottom);
                    ((api.android.graphics.PointF) arg3).set(Float.intBitsToFloat(arg1), Float.intBitsToFloat(iA2));
                case 7:
                    return;
            }
        }
    }

    /** getCornerSizeForIndex(ILcom/google/android/material/shape/ShapeAppearanceModel;)Lcom/google/android/material/shape/CornerSize; */
    public static Object getCornerSizeForIndex(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getTopRightCornerSize();
                    return oA1;
                case 4:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getTopLeftCornerSize();
                    return oA1;
                case 5:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getBottomLeftCornerSize();
                    return oA1;
                case 6:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getBottomRightCornerSize();
                    return oA1;
            }
        }
    }

    /** getCornerTreatmentForIndex(ILcom/google/android/material/shape/ShapeAppearanceModel;)Lcom/google/android/material/shape/CornerTreatment; */
    public static Object getCornerTreatmentForIndex(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getTopRightCorner();
                    return oA1;
                case 4:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getTopLeftCorner();
                    return oA1;
                case 5:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getBottomLeftCorner();
                    return oA1;
                case 6:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getBottomRightCorner();
                    return oA1;
            }
        }
    }

    /** getEdgeCenterForIndex(Landroid/graphics/RectF;I)F */
    public static float getEdgeCenterForIndex(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o1 = ((Object[]) o1)[arg2];
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o1).endX);
                    i3 = 0;
                    o3 = null;
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i2);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o1).endY);
                    i2 = 1;
                    ((float[]) o0)[i2] = Float.intBitsToFloat(i1);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
                    o1 = ((Object[]) o1)[arg2];
                    ((api.android.graphics.Matrix) o1).mapPoints(o0);
                    if (arg2 == i2) { block = 3; continue; }
                case 1:
                    i0 = 3;
                    if (arg2 == i0) { block = 3; continue; }
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerY());
                    oA2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    arg2 = Float.floatToRawIntBits(((float[]) oA2)[i2]);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(arg2));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    return Float.intBitsToFloat(iA1);
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerX());
                    oA2 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
                    arg2 = Float.floatToRawIntBits(((float[]) oA2)[i3]);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(arg2));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** getEdgeTreatmentForIndex(ILcom/google/android/material/shape/ShapeAppearanceModel;)Lcom/google/android/material/shape/EdgeTreatment; */
    public static Object getEdgeTreatmentForIndex(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getRightEdge();
                    return oA1;
                case 4:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getTopEdge();
                    return oA1;
                case 5:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getLeftEdge();
                    return oA1;
                case 6:
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getBottomEdge();
                    return oA1;
            }
        }
    }

    /** getInstance()Lcom/google/android/material/shape/ShapeAppearancePathProvider; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.shape.ShapeAppearancePathProvider$Lazy.INSTANCE;
        return o0;
    }

    /** pathOverlapsCorner(Landroid/graphics/Path;I)Z */
    public static int pathOverlapsCorner(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPath;
                    ((api.android.graphics.Path) o0).reset();
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
                    o0 = ((Object[]) o0)[arg2];
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
                    oA2 = ((Object[]) o1)[arg2];
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPath;
                    ((api.com.google.android.material.shape.ShapePath) o0).applyToPath(oA2, o1);
                    oA2 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) oA2).$init();
                    i0 = 1;
                    ((api.android.graphics.Path) arg1).computeBounds(oA2, i0);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPath;
                    ((api.android.graphics.Path) o1).computeBounds(oA2, i0);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPath;
                    o2 = api.android.graphics.Path$Op.INTERSECT;
                    ((api.android.graphics.Path) arg1).op(o1, o2);
                    ((api.android.graphics.Path) arg1).computeBounds(oA2, i0);
                    iA1 = ((api.android.graphics.RectF) oA2).isEmpty();
                    if (iA1 == 0) { block = 5; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) oA2).width());
                    i1 = 0x3f800000;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 <= 0) { block = 4; continue; }
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) oA2).height());
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 <= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** setCornerPathAndTransform(Lcom/google/android/material/shape/ShapeAppearancePathProvider$ShapeAppearancePathSpec;I)V */
    public static void setCornerPathAndTransform(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).shapeAppearanceModel;
        o6 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).getCornerSizeForIndex(arg2, o0);
        o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).shapeAppearanceModel;
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).getCornerTreatmentForIndex(arg2, o0);
        o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
        o2 = ((Object[]) o0)[arg2];
        i4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).interpolation);
        o5 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).bounds;
        i3 = 0x42b40000;
        ((api.com.google.android.material.shape.CornerTreatment) o1).getCornerPath(o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5, o6);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).angleOfEdge(arg2));
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
        o1 = ((Object[]) o1)[arg2];
        ((api.android.graphics.Matrix) o1).reset();
        arg1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) arg1).bounds;
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).pointF;
        ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).getCoordinatesOfCorner(arg2, arg1, o1);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
        arg1 = ((Object[]) arg1)[arg2];
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).pointF;
        i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
        i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
        ((api.android.graphics.Matrix) arg1).setTranslate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
        arg1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
        arg1 = ((Object[]) arg1)[arg2];
        ((api.android.graphics.Matrix) arg1).preRotate(Float.intBitsToFloat(i0));
        return;
    }

    /** setEdgePathAndTransform(I)V */
    public static void setEdgePathAndTransform(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
        o1 = ((Object[]) o1)[arg1];
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o1).getEndX());
        i2 = 0;
        o2 = null;
        ((float[]) o0)[i2] = Float.intBitsToFloat(i1);
        o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerPaths;
        o1 = ((Object[]) o1)[arg1];
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapePath) o1).getEndY());
        i3 = 1;
        ((float[]) o0)[i3] = Float.intBitsToFloat(i1);
        o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).cornerTransforms;
        o0 = ((Object[]) o0)[arg1];
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
        ((api.android.graphics.Matrix) o0).mapPoints(o1);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).angleOfEdge(arg1));
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
        o1 = ((Object[]) o1)[arg1];
        ((api.android.graphics.Matrix) o1).reset();
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
        o1 = ((Object[]) o1)[arg1];
        o4 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).scratch;
        i2 = Float.floatToRawIntBits(((float[]) o4)[i2]);
        i3 = Float.floatToRawIntBits(((float[]) o4)[i3]);
        ((api.android.graphics.Matrix) o1).setTranslate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        o1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeTransforms;
        oA1 = ((Object[]) o1)[arg1];
        ((api.android.graphics.Matrix) oA1).preRotate(Float.intBitsToFloat(i0));
        return;
    }

    /** calculatePath(Lcom/google/android/material/shape/ShapeAppearanceModel;FLandroid/graphics/RectF;Landroid/graphics/Path;)V */
    public static void calculatePath(Object self, Object arg1, float arg2, Object arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = arg1;
        i2 = bits2;
        o3 = arg3;
        o5 = arg4;
        ((api.com.google.android.material.shape.ShapeAppearancePathProvider) o0).calculatePath(o1, Float.intBitsToFloat(i2), o3, o4, o5);
        return;
    }

    /** calculatePath(Lcom/google/android/material/shape/ShapeAppearanceModel;FLandroid/graphics/RectF;Lcom/google/android/material/shape/ShapeAppearancePathProvider$PathListener;Landroid/graphics/Path;)V */
    public static void calculatePath$2(Object self, Object arg1, float arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, oA2 = null;
        int i4 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Path) arg5).rewind();
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).overlappedEdgePath;
                    ((api.android.graphics.Path) o0).rewind();
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).boundsPath;
                    ((api.android.graphics.Path) o0).rewind();
                    o0 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).boundsPath;
                    o1 = api.android.graphics.Path$Direction.CW;
                    ((api.android.graphics.Path) o0).addRect(arg3, o1);
                    o0 = api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec.$allocate();
                    o2 = o0;
                    o3 = arg1;
                    i4 = bits2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec) o2).$init(o3, Float.intBitsToFloat(i4), o5, o6, o7);
                    iA1 = 0;
                    arg1 = null;
                    bits2 = iA1;
                case 1:
                    iA3 = 4;
                    if (bits2 >= iA3) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).setCornerPathAndTransform(o0, bits2);
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).setEdgePathAndTransform(bits2);
                    bits2 = bits2 + 1;
                    block = 1; continue;
                case 3:
                    if (iA1 >= iA3) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).appendCornerPath(o0, iA1);
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).appendEdgePath(o0, iA1);
                    iA1 = iA1 + 1;
                    block = 3; continue;
                case 5:
                    ((api.android.graphics.Path) arg5).close();
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).overlappedEdgePath;
                    ((api.android.graphics.Path) arg1).close();
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).overlappedEdgePath;
                    iA1 = ((api.android.graphics.Path) arg1).isEmpty();
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).overlappedEdgePath;
                    oA2 = api.android.graphics.Path$Op.UNION;
                    ((api.android.graphics.Path) arg5).op(arg1, oA2);
                case 7:
                    return;
            }
        }
    }

    /** setEdgeIntersectionCheckEnable(Z)V */
    public static void setEdgeIntersectionCheckEnable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.shape.ShapeAppearancePathProvider) self).edgeIntersectionCheckEnabled = arg1;
        return;
    }
}
