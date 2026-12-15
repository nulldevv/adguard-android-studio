package lowered.com.google.android.material.shape;

/** ShapeAppearanceModel.java (com.google.android.material.shape.ShapeAppearanceModel) */
public final class ShapeAppearanceModel {
    /** Lcom/google/android/material/shape/CornerSize; */
    public static Object PILL;
    /** Lcom/google/android/material/shape/EdgeTreatment; */
    public Object bottomEdge;
    /** Lcom/google/android/material/shape/CornerTreatment; */
    public Object bottomLeftCorner;
    /** Lcom/google/android/material/shape/CornerSize; */
    public Object bottomLeftCornerSize;
    /** Lcom/google/android/material/shape/CornerTreatment; */
    public Object bottomRightCorner;
    /** Lcom/google/android/material/shape/CornerSize; */
    public Object bottomRightCornerSize;
    /** Lcom/google/android/material/shape/EdgeTreatment; */
    public Object leftEdge;
    /** Lcom/google/android/material/shape/EdgeTreatment; */
    public Object rightEdge;
    /** Lcom/google/android/material/shape/EdgeTreatment; */
    public Object topEdge;
    /** Lcom/google/android/material/shape/CornerTreatment; */
    public Object topLeftCorner;
    /** Lcom/google/android/material/shape/CornerSize; */
    public Object topLeftCornerSize;
    /** Lcom/google/android/material/shape/CornerTreatment; */
    public Object topRightCorner;
    /** Lcom/google/android/material/shape/CornerSize; */
    public Object topRightCornerSize;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.google.android.material.shape.RelativeCornerSize.$allocate();
        i1 = 0x3f000000;
        ((api.com.google.android.material.shape.RelativeCornerSize) o0).$init(Float.intBitsToFloat(i1));
        api.com.google.android.material.shape.ShapeAppearanceModel.PILL = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topLeftCorner = o0;
        o0 = api.com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topRightCorner = o0;
        o0 = api.com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomRightCorner = o0;
        o0 = api.com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomLeftCorner = o0;
        o0 = api.com.google.android.material.shape.AbsoluteCornerSize.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.shape.AbsoluteCornerSize) o0).$init(Float.intBitsToFloat(i1));
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topLeftCornerSize = o0;
        o0 = api.com.google.android.material.shape.AbsoluteCornerSize.$allocate();
        ((api.com.google.android.material.shape.AbsoluteCornerSize) o0).$init(Float.intBitsToFloat(i1));
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topRightCornerSize = o0;
        o0 = api.com.google.android.material.shape.AbsoluteCornerSize.$allocate();
        ((api.com.google.android.material.shape.AbsoluteCornerSize) o0).$init(Float.intBitsToFloat(i1));
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomRightCornerSize = o0;
        o0 = api.com.google.android.material.shape.AbsoluteCornerSize.$allocate();
        ((api.com.google.android.material.shape.AbsoluteCornerSize) o0).$init(Float.intBitsToFloat(i1));
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomLeftCornerSize = o0;
        o0 = api.com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topEdge = o0;
        o0 = api.com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).rightEdge = o0;
        o0 = api.com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomEdge = o0;
        o0 = api.com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).leftEdge = o0;
        return;
    }

    /** <init>(Lcom/google/android/material/shape/ShapeAppearanceModel$Builder;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$100(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topLeftCorner = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$200(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topRightCorner = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$300(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomRightCorner = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$400(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomLeftCorner = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$500(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topLeftCornerSize = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$600(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topRightCornerSize = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$700(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomRightCornerSize = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$800(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomLeftCornerSize = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$900(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topEdge = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$1000(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).rightEdge = o0;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$1100(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomEdge = o0;
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.access$1200(arg1);
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).leftEdge = arg1;
        return;
    }

    /** <init>(Lcom/google/android/material/shape/ShapeAppearanceModel$Builder;Lcom/google/android/material/shape/ShapeAppearanceModel$1;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.shape.ShapeAppearanceModel) self).$init(arg1);
        return;
    }

    /** builder()Lcom/google/android/material/shape/ShapeAppearanceModel$Builder; */
    public static Object builder() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.$allocate();
        ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).$init();
        return o0;
    }

    /** builder(Landroid/content/Context;II)Lcom/google/android/material/shape/ShapeAppearanceModel$Builder; */
    public static Object builder$2(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** builder(Landroid/content/Context;III)Lcom/google/android/material/shape/ShapeAppearanceModel$Builder; */
    public static Object builder$3(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.shape.AbsoluteCornerSize.$allocate();
        arg4 = Float.floatToRawIntBits((float) arg4);
        ((api.com.google.android.material.shape.AbsoluteCornerSize) o0).$init(Float.intBitsToFloat(arg4));
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, arg3, o0);
        return arg1;
    }

    /** builder(Landroid/content/Context;IILcom/google/android/material/shape/CornerSize;)Lcom/google/android/material/shape/ShapeAppearanceModel$Builder; */
    public static Object builder$4(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.view.ContextThemeWrapper.$allocate();
                    ((api.android.view.ContextThemeWrapper) o0).$init(arg1, arg2);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.android.view.ContextThemeWrapper.$allocate();
                    ((api.android.view.ContextThemeWrapper) arg1).$init(o0, arg3);
                    o0 = arg1;
                case 2:
                    arg1 = api.com.google.android.material.R$styleable.ShapeAppearance;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1);
                case 3:
                    try {
                        arg2 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerFamily;
                        arg3 = 0;
                        oA2 = null;
                        arg2 = ((api.android.content.res.TypedArray) arg1).getInt(arg2, arg3);
                        arg3 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerFamilyTopLeft;
                        arg3 = ((api.android.content.res.TypedArray) arg1).getInt(arg3, arg2);
                        i0 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerFamilyTopRight;
                        i0 = ((api.android.content.res.TypedArray) arg1).getInt(i0, arg2);
                        i1 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerFamilyBottomRight;
                        i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, arg2);
                        i2 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerFamilyBottomLeft;
                        arg2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, arg2);
                        i2 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerSize;
                        arg4 = api.com.google.android.material.shape.ShapeAppearanceModel.getCornerSize(arg1, i2, arg4);
                        i2 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerSizeTopLeft;
                        o2 = api.com.google.android.material.shape.ShapeAppearanceModel.getCornerSize(arg1, i2, arg4);
                        i3 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerSizeTopRight;
                        o3 = api.com.google.android.material.shape.ShapeAppearanceModel.getCornerSize(arg1, i3, arg4);
                        i4 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerSizeBottomRight;
                        o4 = api.com.google.android.material.shape.ShapeAppearanceModel.getCornerSize(arg1, i4, arg4);
                        i5 = api.com.google.android.material.R$styleable.ShapeAppearance_cornerSizeBottomLeft;
                        arg4 = api.com.google.android.material.shape.ShapeAppearanceModel.getCornerSize(arg1, i5, arg4);
                        o5 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.$allocate();
                        ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o5).$init();
                        oA2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o5).setTopLeftCorner(arg3, o2);
                        oA2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA2).setTopRightCorner(i0, o3);
                        oA2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA2).setBottomRightCorner(i1, o4);
                        oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA2).setBottomLeftCorner(arg2, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return oA1;
                case 5:
                    oA1 = caughtError;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    throw (Throwable) oA1;
            }
        }
    }

    /** builder(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/google/android/material/shape/ShapeAppearanceModel$Builder; */
    public static Object builder$5(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, arg3, arg4, i0);
        return arg1;
    }

    /** builder(Landroid/content/Context;Landroid/util/AttributeSet;III)Lcom/google/android/material/shape/ShapeAppearanceModel$Builder; */
    public static Object builder$6(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.shape.AbsoluteCornerSize.$allocate();
        arg5 = Float.floatToRawIntBits((float) arg5);
        ((api.com.google.android.material.shape.AbsoluteCornerSize) o0).$init(Float.intBitsToFloat(arg5));
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, arg3, arg4, o0);
        return arg1;
    }

    /** builder(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/google/android/material/shape/CornerSize;)Lcom/google/android/material/shape/ShapeAppearanceModel$Builder; */
    public static Object builder$7(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0;
        o0 = api.com.google.android.material.R$styleable.MaterialShape;
        arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
        arg3 = api.com.google.android.material.R$styleable.MaterialShape_shapeAppearance;
        arg4 = 0;
        oA3 = null;
        arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, arg4);
        i0 = api.com.google.android.material.R$styleable.MaterialShape_shapeAppearanceOverlay;
        arg4 = ((api.android.content.res.TypedArray) arg2).getResourceId(i0, arg4);
        ((api.android.content.res.TypedArray) arg2).recycle();
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg3, arg4, arg5);
        return arg1;
    }

    /** getCornerSize(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/CornerSize;)Lcom/google/android/material/shape/CornerSize; */
    public static Object getCornerSize(Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.content.res.TypedArray) arg1).peekValue(arg2);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    i0 = ((api.android.util.TypedValue) oA1).type;
                    i1 = 5;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg3 = api.com.google.android.material.shape.AbsoluteCornerSize.$allocate();
                    arg2 = ((api.android.util.TypedValue) oA1).data;
                    arg1 = ((api.android.content.res.TypedArray) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    iA0 = api.android.util.TypedValue.complexToDimensionPixelSize(arg2, arg1);
                    iA0 = Float.floatToRawIntBits((float) iA0);
                    ((api.com.google.android.material.shape.AbsoluteCornerSize) arg3).$init(Float.intBitsToFloat(iA0));
                    return arg3;
                case 4:
                    iA0 = 6;
                    if (i0 != iA0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.google.android.material.shape.RelativeCornerSize.$allocate();
                    iA2 = 0x3f800000;
                    arg2 = Float.floatToRawIntBits(((api.android.util.TypedValue) oA1).getFraction(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA2)));
                    ((api.com.google.android.material.shape.RelativeCornerSize) arg1).$init(Float.intBitsToFloat(arg2));
                    return arg1;
                case 6:
                    return arg3;
            }
        }
    }

    /** getBottomEdge()Lcom/google/android/material/shape/EdgeTreatment; */
    public static Object getBottomEdge(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomEdge;
        return o0;
    }

    /** getBottomLeftCorner()Lcom/google/android/material/shape/CornerTreatment; */
    public static Object getBottomLeftCorner(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomLeftCorner;
        return o0;
    }

    /** getBottomLeftCornerSize()Lcom/google/android/material/shape/CornerSize; */
    public static Object getBottomLeftCornerSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomLeftCornerSize;
        return o0;
    }

    /** getBottomRightCorner()Lcom/google/android/material/shape/CornerTreatment; */
    public static Object getBottomRightCorner(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomRightCorner;
        return o0;
    }

    /** getBottomRightCornerSize()Lcom/google/android/material/shape/CornerSize; */
    public static Object getBottomRightCornerSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomRightCornerSize;
        return o0;
    }

    /** getLeftEdge()Lcom/google/android/material/shape/EdgeTreatment; */
    public static Object getLeftEdge(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).leftEdge;
        return o0;
    }

    /** getRightEdge()Lcom/google/android/material/shape/EdgeTreatment; */
    public static Object getRightEdge(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).rightEdge;
        return o0;
    }

    /** getTopEdge()Lcom/google/android/material/shape/EdgeTreatment; */
    public static Object getTopEdge(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topEdge;
        return o0;
    }

    /** getTopLeftCorner()Lcom/google/android/material/shape/CornerTreatment; */
    public static Object getTopLeftCorner(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topLeftCorner;
        return o0;
    }

    /** getTopLeftCornerSize()Lcom/google/android/material/shape/CornerSize; */
    public static Object getTopLeftCornerSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topLeftCornerSize;
        return o0;
    }

    /** getTopRightCorner()Lcom/google/android/material/shape/CornerTreatment; */
    public static Object getTopRightCorner(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topRightCorner;
        return o0;
    }

    /** getTopRightCornerSize()Lcom/google/android/material/shape/CornerSize; */
    public static Object getTopRightCornerSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topRightCornerSize;
        return o0;
    }

    /** isRoundRect(Landroid/graphics/RectF;)Z */
    public static int isRoundRect(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).leftEdge;
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o1 = api.com.google.android.material.shape.EdgeTreatment.class;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).rightEdge;
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topEdge;
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomEdge;
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i3;
                    block = 6; continue;
                case 5:
                    i0 = i2;
                case 6:
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topLeftCornerSize;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o1).getCornerSize(arg1));
                    o4 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topRightCornerSize;
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o4).getCornerSize(arg1));
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    if (i4 != 0) { block = 10; continue; }
                case 7:
                    o4 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomLeftCornerSize;
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o4).getCornerSize(arg1));
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    if (i4 != 0) { block = 10; continue; }
                case 8:
                    o4 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomRightCornerSize;
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o4).getCornerSize(arg1));
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    iA1 = i3;
                    block = 11; continue;
                case 10:
                    iA1 = i2;
                case 11:
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topRightCorner;
                    i1 = (o1 instanceof api.com.google.android.material.shape.RoundedCornerTreatment ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 12:
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).topLeftCorner;
                    i1 = (o1 instanceof api.com.google.android.material.shape.RoundedCornerTreatment ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomRightCorner;
                    i1 = (o1 instanceof api.com.google.android.material.shape.RoundedCornerTreatment ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 14:
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).bottomLeftCorner;
                    i1 = (o1 instanceof api.com.google.android.material.shape.RoundedCornerTreatment ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    i1 = i3;
                    block = 17; continue;
                case 16:
                    i1 = i2;
                case 17:
                    if (i0 == 0) { block = 21; continue; }
                case 18:
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    i2 = i3;
                case 21:
                    return i2;
            }
        }
    }

    /** toBuilder()Lcom/google/android/material/shape/ShapeAppearanceModel$Builder; */
    public static Object toBuilder(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel$Builder.$allocate();
        ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).$init(self);
        return o0;
    }

    /** withCornerSize(F)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object withCornerSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).toBuilder();
        oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setAllCornerSizes(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).build();
        return oA1;
    }

    /** withCornerSize(Lcom/google/android/material/shape/CornerSize;)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object withCornerSize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).toBuilder();
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setAllCornerSizes(arg1);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
        return arg1;
    }

    /** withTransformedCornerSizes(Lcom/google/android/material/shape/ShapeAppearanceModel$CornerSizeUnaryOperator;)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object withTransformedCornerSizes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).toBuilder();
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).getTopLeftCornerSize();
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$CornerSizeUnaryOperator) arg1).apply(o1);
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setTopLeftCornerSize(o1);
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).getTopRightCornerSize();
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$CornerSizeUnaryOperator) arg1).apply(o1);
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setTopRightCornerSize(o1);
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).getBottomLeftCornerSize();
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$CornerSizeUnaryOperator) arg1).apply(o1);
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setBottomLeftCornerSize(o1);
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) self).getBottomRightCornerSize();
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$CornerSizeUnaryOperator) arg1).apply(o1);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setBottomRightCornerSize(arg1);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
        return arg1;
    }
}
