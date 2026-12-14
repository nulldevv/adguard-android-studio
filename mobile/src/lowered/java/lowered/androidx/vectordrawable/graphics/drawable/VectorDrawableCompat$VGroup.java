package lowered.androidx.vectordrawable.graphics.drawable;

/** androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup */
public final class VectorDrawableCompat$VGroup {
    public int mChangingConfigurations;
    /** Ljava/util/ArrayList; */
    public Object mChildren;
    public String mGroupName;
    /** Landroid/graphics/Matrix; */
    public Object mLocalMatrix;
    public float mPivotX;
    public float mPivotY;
    public float mRotate;
    public float mScaleX;
    public float mScaleY;
    /** Landroid/graphics/Matrix; */
    public Object mStackedMatrix;
    /** [I */
    public int[] mThemeAttrs;
    public float mTranslateX;
    public float mTranslateY;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject) self).$init(o0);
        o1 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o1).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mStackedMatrix = o1;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChildren = o1;
        i1 = 0;
        o1 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY = Float.intBitsToFloat(i1);
        i2 = 0x3f800000;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX = Float.intBitsToFloat(i2);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY = Float.intBitsToFloat(i2);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY = Float.intBitsToFloat(i1);
        o1 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o1).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mLocalMatrix = o1;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mGroupName = o0;
        return;
    }

    /** <init>(Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VGroup;Landroidx/collection/ArrayMap;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject) self).$init(o0);
                    o1 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o1).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mStackedMatrix = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChildren = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate = Float.intBitsToFloat(i1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX = Float.intBitsToFloat(i1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY = Float.intBitsToFloat(i1);
                    i2 = 0x3f800000;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX = Float.intBitsToFloat(i2);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY = Float.intBitsToFloat(i2);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX = Float.intBitsToFloat(i1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY = Float.intBitsToFloat(i1);
                    o1 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o1).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mLocalMatrix = o1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mGroupName = o0;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mRotate);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mPivotX);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mPivotY);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mScaleX);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mScaleY);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mTranslateX);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mTranslateY);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mThemeAttrs;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mThemeAttrs = o0;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mGroupName;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mGroupName = o0;
                    i2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mChangingConfigurations;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChangingConfigurations = i2;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SimpleArrayMap) arg2).put(o0, self);
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mLocalMatrix;
                    ((api.android.graphics.Matrix) o1).set(o0);
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mChildren;
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.java.util.ArrayList) arg1).size();
                    if (i0 >= i1) { block = 14; continue; }
                case 4:
                    o1 = ((api.java.util.ArrayList) arg1).get(i0);
                    i2 = (o1 instanceof api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.class);
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChildren;
                    o3 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o3).$init(o1, arg2);
                    ((api.java.util.ArrayList) o2).add(o3);
                    block = 12; continue;
                case 6:
                    i2 = (o1 instanceof api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.class);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) o2).$init(o1);
                    block = 10; continue;
                case 8:
                    i2 = (o1 instanceof api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath ? 1 : 0);
                    if (i2 == 0) { block = 13; continue; }
                case 9:
                    o2 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.class);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath) o2).$init(o1);
                case 10:
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChildren;
                    ((api.java.util.ArrayList) o1).add(o2);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) o2).mPathName;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.collection.SimpleArrayMap) arg2).put(o1, o2);
                case 12:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 13:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Unknown object in the tree!";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 14:
                    return;
            }
        }
    }

    /** updateLocalMatrix()V */
    public static void updateLocalMatrix(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mLocalMatrix;
        ((api.android.graphics.Matrix) o0).reset();
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mLocalMatrix;
        i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX);
        i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
        i2 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY);
        i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
        ((api.android.graphics.Matrix) o0).postTranslate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mLocalMatrix;
        i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX);
        i2 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY);
        ((api.android.graphics.Matrix) o0).postScale(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mLocalMatrix;
        i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate);
        i2 = 0;
        o2 = null;
        ((api.android.graphics.Matrix) o0).postRotate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i2));
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mLocalMatrix;
        i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX);
        i2 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY);
        i3 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        ((api.android.graphics.Matrix) o0).postTranslate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        return;
    }

    /** updateStateFromTypedArray(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void updateStateFromTypedArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mThemeAttrs = o0;
                    i0 = 5;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate);
                    o2 = "rotation";
                    i0 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate = Float.intBitsToFloat(i0);
                    i0 = 1;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX = Float.intBitsToFloat(i0);
                    i0 = 2;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY = Float.intBitsToFloat(i0);
                    i0 = 3;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX);
                    o2 = "scaleX";
                    i0 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX = Float.intBitsToFloat(i0);
                    i0 = 4;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY);
                    o2 = "scaleY";
                    i0 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY = Float.intBitsToFloat(i0);
                    i0 = 6;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX);
                    o2 = "translateX";
                    i0 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX = Float.intBitsToFloat(i0);
                    i0 = 7;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY);
                    o2 = "translateY";
                    iA2 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY = Float.intBitsToFloat(iA2);
                    iA2 = 0;
                    arg2 = null;
                    arg1 = ((api.android.content.res.TypedArray) arg1).getString(iA2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mGroupName = arg1;
                case 2:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateLocalMatrix();
                    return;
            }
        }
    }

    /** getGroupName()Ljava/lang/String; */
    public static Object getGroupName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mGroupName;
        return o0;
    }

    /** getLocalMatrix()Landroid/graphics/Matrix; */
    public static Object getLocalMatrix(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mLocalMatrix;
        return o0;
    }

    /** getPivotX()F */
    public static float getPivotX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX);
        return Float.intBitsToFloat(i0);
    }

    /** getPivotY()F */
    public static float getPivotY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY);
        return Float.intBitsToFloat(i0);
    }

    /** getRotation()F */
    public static float getRotation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate);
        return Float.intBitsToFloat(i0);
    }

    /** getScaleX()F */
    public static float getScaleX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX);
        return Float.intBitsToFloat(i0);
    }

    /** getScaleY()F */
    public static float getScaleY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY);
        return Float.intBitsToFloat(i0);
    }

    /** getTranslateX()F */
    public static float getTranslateX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX);
        return Float.intBitsToFloat(i0);
    }

    /** getTranslateY()F */
    public static float getTranslateY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY);
        return Float.intBitsToFloat(i0);
    }

    /** inflate(Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void inflate(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_VECTOR_DRAWABLE_GROUP;
        arg1 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg1, arg3, arg2, o0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateStateFromTypedArray(arg1, arg4);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChildren;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChildren;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject.class);
                    i2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject) o2).isStateful();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** onStateChanged([I)Z */
    public static int onStateChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChildren;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mChildren;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject.class);
                    i2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject) o2).onStateChanged(arg1);
                    i1 = i1 | i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return i1;
            }
        }
    }

    /** setPivotX(F)V */
    public static void setPivotX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotX = Float.intBitsToFloat(bits1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateLocalMatrix();
                case 2:
                    return;
            }
        }
    }

    /** setPivotY(F)V */
    public static void setPivotY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mPivotY = Float.intBitsToFloat(bits1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateLocalMatrix();
                case 2:
                    return;
            }
        }
    }

    /** setRotation(F)V */
    public static void setRotation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mRotate = Float.intBitsToFloat(bits1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateLocalMatrix();
                case 2:
                    return;
            }
        }
    }

    /** setScaleX(F)V */
    public static void setScaleX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleX = Float.intBitsToFloat(bits1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateLocalMatrix();
                case 2:
                    return;
            }
        }
    }

    /** setScaleY(F)V */
    public static void setScaleY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mScaleY = Float.intBitsToFloat(bits1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateLocalMatrix();
                case 2:
                    return;
            }
        }
    }

    /** setTranslateX(F)V */
    public static void setTranslateX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateX = Float.intBitsToFloat(bits1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateLocalMatrix();
                case 2:
                    return;
            }
        }
    }

    /** setTranslateY(F)V */
    public static void setTranslateY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).mTranslateY = Float.intBitsToFloat(bits1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) self).updateLocalMatrix();
                case 2:
                    return;
            }
        }
    }
}
