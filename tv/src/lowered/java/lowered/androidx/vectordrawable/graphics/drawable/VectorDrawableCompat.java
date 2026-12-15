package lowered.androidx.vectordrawable.graphics.drawable;

/** VectorDrawableCompat.java (androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) */
public final class VectorDrawableCompat {
    public static final boolean DBG_VECTOR_DRAWABLE = false;
    /** Landroid/graphics/PorterDuff$Mode; */
    public static Object DEFAULT_TINT_MODE;
    public static final int LINECAP_BUTT = 0;
    public static final int LINECAP_ROUND = 1;
    public static final int LINECAP_SQUARE = 2;
    public static final int LINEJOIN_BEVEL = 2;
    public static final int LINEJOIN_MITER = 0;
    public static final int LINEJOIN_ROUND = 1;
    public static final String LOGTAG = "VectorDrawableCompat";
    public static final int MAX_CACHED_BITMAP_SIZE = 2048;
    public static final String SHAPE_CLIP_PATH = "clip-path";
    public static final String SHAPE_GROUP = "group";
    public static final String SHAPE_PATH = "path";
    public static final String SHAPE_VECTOR = "vector";
    public boolean mAllowCaching;
    /** Landroid/graphics/drawable/Drawable$ConstantState; */
    public Object mCachedConstantStateDelegate;
    /** Landroid/graphics/ColorFilter; */
    public Object mColorFilter;
    public boolean mMutated;
    /** Landroid/graphics/PorterDuffColorFilter; */
    public Object mTintFilter;
    /** Landroid/graphics/Rect; */
    public Object mTmpBounds;
    /** [F */
    public float[] mTmpFloats;
    /** Landroid/graphics/Matrix; */
    public Object mTmpMatrix;
    /** Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VectorDrawableCompatState; */
    public Object mVectorState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.PorterDuff$Mode.SRC_IN;
        api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.DEFAULT_TINT_MODE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$init();
        i0 = 1;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mAllowCaching = i0;
        i0 = 9;
        o0 = new float[i0];
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpFloats = o0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpMatrix = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds = o0;
        o0 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.$allocate();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState = o0;
        return;
    }

    /** <init>(Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VectorDrawableCompatState;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$init();
        i0 = 1;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mAllowCaching = i0;
        i0 = 9;
        o0 = new float[i0];
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpFloats = o0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpMatrix = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds = o0;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState = arg1;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter;
        o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) arg1).mTint;
        arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) arg1).mTintMode;
        arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).updateTintFilter(o0, o1, arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter = arg1;
        return;
    }

    /** applyAlpha(IF)I */
    public static int applyAlpha(int arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int i0 = 0, i1 = 0;
        i0 = api.android.graphics.Color.alpha(arg1);
        i1 = 0xffffff;
        arg1 = arg1 & i1;
        i0 = Float.floatToRawIntBits((float) i0);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
        bits1 = (int) Float.intBitsToFloat(i0);
        bits1 = bits1 << 24;
        arg1 = arg1 | bits1;
        return arg1;
    }

    /** create(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat; */
    public static Object create(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.$allocate();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).$init();
        arg1 = api.androidx.core.content.res.ResourcesCompat.getDrawable(arg1, arg2, arg3);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) o0).mDelegateDrawable = arg1;
        arg1 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState.$allocate();
        oA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) o0).mDelegateDrawable;
        oA1 = ((api.android.graphics.drawable.Drawable) oA1).getConstantState();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState) arg1).$init(oA1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).mCachedConstantStateDelegate = arg1;
        return o0;
    }

    /** createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat; */
    public static Object createFromXmlInner(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.$allocate();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).inflate(arg1, arg2, arg3, arg4);
        return o0;
    }

    /** inflateInternal(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflateInternal(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
                    o2 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o2).$init();
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mRootGroup;
                    ((api.java.util.ArrayDeque) o2).push(o3);
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getEventType();
                    i4 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    i5 = 1;
                    i4 = i4 + i5;
                    i6 = i5;
                case 1:
                    if (i3 == i5) { block = 21; continue; }
                case 2:
                    i7 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    i8 = 3;
                    if (i7 >= i4) { block = 4; continue; }
                case 3:
                    if (i3 == i8) { block = 21; continue; }
                case 4:
                    i7 = 2;
                    o9 = "group";
                    if (i3 != i7) { block = 17; continue; }
                case 5:
                    o3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o7 = ((api.java.util.ArrayDeque) o2).peek();
                    o7 = bridge.Runtime.cast(o7, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.class);
                    o8 = "path";
                    i8 = ((api.java.lang.String) o8).$equals(o3);
                    if (i8 == 0) { block = 9; continue; }
                case 6:
                    o3 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) o3).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) o3).inflate(arg1, arg3, arg4, arg2);
                    o6 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o7).mChildren;
                    ((api.java.util.ArrayList) o6).add(o3);
                    o6 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) o3).getPathName();
                    if (o6 == null) { block = 8; continue; }
                case 7:
                    o6 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mVGTargetsMap;
                    o7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) o3).getPathName();
                    ((api.androidx.collection.SimpleArrayMap) o6).put(o7, o3);
                case 8:
                    i6 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mChangingConfigurations;
                    i3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) o3).mChangingConfigurations;
                    i3 = i3 | i6;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mChangingConfigurations = i3;
                    i6 = 0;
                    o6 = null;
                    block = 20; continue;
                case 9:
                    o8 = "clip-path";
                    i8 = ((api.java.lang.String) o8).$equals(o3);
                    if (i8 == 0) { block = 13; continue; }
                case 10:
                    o3 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath) o3).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath) o3).inflate(arg1, arg3, arg4, arg2);
                    o7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o7).mChildren;
                    ((api.java.util.ArrayList) o7).add(o3);
                    o7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) o3).getPathName();
                    if (o7 == null) { block = 12; continue; }
                case 11:
                    o7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mVGTargetsMap;
                    o8 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) o3).getPathName();
                    ((api.androidx.collection.SimpleArrayMap) o7).put(o8, o3);
                case 12:
                    i7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mChangingConfigurations;
                    i3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) o3).mChangingConfigurations;
                    i3 = i3 | i7;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mChangingConfigurations = i3;
                    block = 20; continue;
                case 13:
                    i3 = ((api.java.lang.String) o9).$equals(o3);
                    if (i3 == 0) { block = 20; continue; }
                case 14:
                    o3 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o3).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o3).inflate(arg1, arg3, arg4, arg2);
                    o7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o7).mChildren;
                    ((api.java.util.ArrayList) o7).add(o3);
                    ((api.java.util.ArrayDeque) o2).push(o3);
                    o7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o3).getGroupName();
                    if (o7 == null) { block = 16; continue; }
                case 15:
                    o7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mVGTargetsMap;
                    o8 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o3).getGroupName();
                    ((api.androidx.collection.SimpleArrayMap) o7).put(o8, o3);
                case 16:
                    i7 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mChangingConfigurations;
                    i3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o3).mChangingConfigurations;
                    i3 = i3 | i7;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mChangingConfigurations = i3;
                    block = 20; continue;
                case 17:
                    if (i3 != i8) { block = 20; continue; }
                case 18:
                    o3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    i3 = ((api.java.lang.String) o9).$equals(o3);
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    ((api.java.util.ArrayDeque) o2).pop();
                case 20:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    block = 1; continue;
                case 21:
                    if (i6 != 0) { block = 23; continue; }
                case 22:
                    return;
                case 23:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = "no path defined";
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** needMirroring()Z */
    public static int needMirroring(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).isAutoMirrored();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** parseTintModeCompat(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode; */
    public static Object parseTintModeCompat(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 5;
                    if (arg1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 9;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    switch (arg1) {
                        case 14: block = 7; continue;
                        case 15: block = 6; continue;
                        case 16: block = 5; continue;
                    }
                case 4:
                    return arg2;
                case 5:
                    oA0 = api.android.graphics.PorterDuff$Mode.ADD;
                    return oA0;
                case 6:
                    oA0 = api.android.graphics.PorterDuff$Mode.SCREEN;
                    return oA0;
                case 7:
                    oA0 = api.android.graphics.PorterDuff$Mode.MULTIPLY;
                    return oA0;
                case 8:
                    oA0 = api.android.graphics.PorterDuff$Mode.SRC_ATOP;
                    return oA0;
                case 9:
                    oA0 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    return oA0;
                case 10:
                    oA0 = api.android.graphics.PorterDuff$Mode.SRC_OVER;
                    return oA0;
            }
        }
    }

    /** printGroupTree(Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VGroup;I)V */
    public static void printGroupTree(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "";
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= arg2) { block = 3; continue; }
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "    ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = "current group is :";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).getGroupName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = " rotation is ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mRotate);
                    ((api.java.lang.StringBuilder) o2).append(Float.intBitsToFloat(i3));
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o3 = "VectorDrawableCompat";
                    api.android.util.Log.v(o3, o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "matrix is :";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).getLocalMatrix();
                    o0 = ((api.android.graphics.Matrix) o0).$toString();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.android.util.Log.v(o3, o0);
                case 4:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mChildren;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mChildren;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject.class);
                    i2 = (o0 instanceof api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.class);
                    i2 = arg2 + 1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).printGroupTree(o0, i2);
                    block = 8; continue;
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath.class);
                    i2 = arg2 + 1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) o0).printVPath(i2);
                case 8:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 9:
                    return;
            }
        }
    }

    /** updateStateFromTypedArray(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)V */
    public static void updateStateFromTypedArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
                    i2 = 6;
                    i3 = -1;
                    o4 = "tintMode";
                    i2 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg1, arg2, o4, i2, i3);
                    o3 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    o2 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.parseTintModeCompat(i2, o3);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTintMode = o2;
                    o2 = "tint";
                    i3 = 1;
                    arg3 = api.androidx.core.content.res.TypedArrayUtils.getNamedColorStateList(arg1, arg2, arg3, o2, i3);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTint = arg3;
                case 2:
                    iA3 = 5;
                    i2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mAutoMirrored;
                    o3 = "autoMirrored";
                    iA3 = api.androidx.core.content.res.TypedArrayUtils.getNamedBoolean(arg1, arg2, o3, iA3, i2);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mAutoMirrored = iA3;
                    iA3 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mViewportWidth);
                    o0 = "viewportWidth";
                    i2 = 7;
                    iA3 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o0, i2, Float.intBitsToFloat(iA3)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mViewportWidth = Float.intBitsToFloat(iA3);
                    iA3 = 8;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mViewportHeight);
                    o2 = "viewportHeight";
                    iA3 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mViewportHeight = Float.intBitsToFloat(iA3);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mViewportWidth);
                    i2 = 0;
                    o2 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 <= 0) { block = 12; continue; }
                case 3:
                    iA3 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA3), Float.intBitsToFloat(i2));
                    if (iA3 <= 0) { block = 11; continue; }
                case 4:
                    iA3 = 3;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mBaseWidth);
                    iA3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mBaseWidth = Float.intBitsToFloat(iA3);
                    iA3 = 2;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mBaseHeight);
                    iA3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mBaseHeight = Float.intBitsToFloat(iA3);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mBaseWidth);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 <= 0) { block = 10; continue; }
                case 5:
                    iA3 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA3), Float.intBitsToFloat(i2));
                    if (iA3 <= 0) { block = 9; continue; }
                case 6:
                    iA3 = 4;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).getAlpha());
                    o2 = "alpha";
                    iA2 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).setAlpha(Float.intBitsToFloat(iA2));
                    iA2 = 0;
                    arg2 = null;
                    arg1 = ((api.android.content.res.TypedArray) arg1).getString(iA2);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mRootName = arg1;
                    arg2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).mVGTargetsMap;
                    ((api.androidx.collection.SimpleArrayMap) arg2).put(arg1, o1);
                case 8:
                    return;
                case 9:
                    arg2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg1 = ((api.android.content.res.TypedArray) arg1).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = "<vector> tag requires height > 0";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 10:
                    arg2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg1 = ((api.android.content.res.TypedArray) arg1).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = "<vector> tag requires width > 0";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 11:
                    arg2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg1 = ((api.android.content.res.TypedArray) arg1).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = "<vector> tag requires viewportHeight > 0";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 12:
                    arg2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg1 = ((api.android.content.res.TypedArray) arg1).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = "<vector> tag requires viewportWidth > 0";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** applyTheme(Landroid/content/res/Resources$Theme;)V */
    public static void applyTheme(Object self, Object arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$applyTheme(arg1);
        return;
    }

    /** canApplyTheme()Z */
    public static int canApplyTheme(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.canApplyTheme(o0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** clearColorFilter()V */
    public static void clearColorFilter(Object self) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$clearColorFilter();
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    ((api.android.graphics.drawable.Drawable) self).copyBounds(o0);
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    i0 = ((api.android.graphics.Rect) o0).width();
                    if (i0 <= 0) { block = 20; continue; }
                case 3:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    i0 = ((api.android.graphics.Rect) o0).height();
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mColorFilter;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter;
                case 7:
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpMatrix;
                    ((api.android.graphics.Canvas) arg1).getMatrix(o1);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpMatrix;
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpFloats;
                    ((api.android.graphics.Matrix) o1).getValues(o2);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpFloats;
                    i2 = 0;
                    o2 = null;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpFloats;
                    i4 = 4;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpFloats;
                    i5 = 1;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i5]);
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    o5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpFloats;
                    i6 = 3;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i6]);
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i5)));
                    i6 = 0;
                    o6 = null;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i6));
                    i7 = 0x3f800000;
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    i1 = i7;
                    i3 = i1;
                case 10:
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    i4 = ((api.android.graphics.Rect) o4).width();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i4);
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    i4 = ((api.android.graphics.Rect) o4).height();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i3 = (int) Float.intBitsToFloat(i4);
                    i4 = 2048;
                    i1 = api.java.lang.Math.min(i4, i1);
                    i3 = api.java.lang.Math.min(i4, i3);
                    if (i1 <= 0) { block = 20; continue; }
                case 11:
                    if (i3 > 0) { block = 13; continue; }
                case 12:
                    block = 20; continue;
                case 13:
                    i4 = ((api.android.graphics.Canvas) arg1).save();
                    o5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    i8 = ((api.android.graphics.Rect) o5).left;
                    i8 = Float.floatToRawIntBits((float) i8);
                    i5 = ((api.android.graphics.Rect) o5).top;
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i8), Float.intBitsToFloat(i5));
                    i5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).needMirroring();
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    i5 = ((api.android.graphics.Rect) o5).width();
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    i5 = -1082130432;
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7));
                case 15:
                    o5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    ((api.android.graphics.Rect) o5).offsetTo(i2, i2);
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o2).createCachedBitmapIfNeeded(i1, i3);
                    i2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mAllowCaching;
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o2).updateCachedBitmap(i1, i3);
                    block = 19; continue;
                case 17:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    i2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o2).canReuseCache();
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o2).updateCachedBitmap(i1, i3);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o1).updateCacheStates();
                case 19:
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTmpBounds;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o1).drawCachedBitmapWithRootAlpha(arg1, o0, o2);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i4);
                case 20:
                    return;
            }
        }
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.getAlpha(o0);
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).getRootAlpha();
                    return i0;
            }
        }
    }

    /** getChangingConfigurations()I */
    public static int getChangingConfigurations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getChangingConfigurations();
                    return i0;
                case 2:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$getChangingConfigurations();
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    i1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o1).getChangingConfigurations();
                    i0 = i0 | i1;
                    return i0;
            }
        }
    }

    /** getColorFilter()Landroid/graphics/ColorFilter; */
    public static Object getColorFilter(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.getColorFilter(o0);
                    return o0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mColorFilter;
                    return o0;
            }
        }
    }

    /** getConstantState()Landroid/graphics/drawable/Drawable$ConstantState; */
    public static Object getConstantState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState.$allocate();
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    o1 = ((api.android.graphics.drawable.Drawable) o1).getConstantState();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState) o0).$init(o1);
                    return o0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    i1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).getChangingConfigurations();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mChangingConfigurations = i1;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    return o0;
            }
        }
    }

    /** getCurrent()Landroid/graphics/drawable/Drawable; */
    public static Object getCurrent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getCurrent();
        return o0;
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).mBaseHeight);
                    i0 = (int) Float.intBitsToFloat(i0);
                    return i0;
            }
        }
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).mBaseWidth);
                    i0 = (int) Float.intBitsToFloat(i0);
                    return i0;
            }
        }
    }

    /** getMinimumHeight()I */
    public static int getMinimumHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getMinimumHeight();
        return i0;
    }

    /** getMinimumWidth()I */
    public static int getMinimumWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getMinimumWidth();
        return i0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getOpacity();
                    return i0;
                case 2:
                    i0 = -3;
                    return i0;
            }
        }
    }

    /** getPadding(Landroid/graphics/Rect;)Z */
    public static int getPadding(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getPadding(arg1);
        return iA1;
    }

    /** getPixelSize()F */
    public static float getPixelSize(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).mBaseWidth);
                    i2 = 0;
                    o2 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i3 == 0) { block = 8; continue; }
                case 3:
                    i3 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).mBaseHeight);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    if (i4 == 0) { block = 8; continue; }
                case 4:
                    i4 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).mViewportHeight);
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i2));
                    if (i5 == 0) { block = 8; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).mViewportWidth);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4)));
                    return Float.intBitsToFloat(i0);
                case 8:
                    i0 = 0x3f800000;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getState()[I */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getState();
        return o0;
    }

    /** getTargetByName(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object getTargetByName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).mVGTargetsMap;
        arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
        return arg1;
    }

    /** getTransparentRegion()Landroid/graphics/Region; */
    public static Object getTransparentRegion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getTransparentRegion();
        return o0;
    }

    /** inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)V */
    public static void inflate(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).inflate(arg1, arg2, arg3);
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).inflate(arg1, arg2, arg3, o0);
                    return;
            }
        }
    }

    /** inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflate$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.inflate(o0, arg1, arg2, arg3, arg4);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o1 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o1).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer = o1;
                    o1 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY;
                    o1 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg1, arg4, arg3, o1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).updateStateFromTypedArray(o1, arg2, arg4);
                    ((api.android.content.res.TypedArray) o1).recycle();
                    i1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).getChangingConfigurations();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mChangingConfigurations = i1;
                    i1 = 1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mCacheDirty = i1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).inflateInternal(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter;
                    arg2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTint;
                    arg3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTintMode;
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).updateTintFilter(arg1, arg2, arg3);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter = arg1;
                    return;
            }
        }
    }

    /** invalidateSelf()V */
    public static void invalidateSelf(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).invalidateSelf();
                    return;
                case 2:
                    ((api.android.graphics.drawable.Drawable) self).$parent$invalidateSelf();
                    return;
            }
        }
    }

    /** isAutoMirrored()Z */
    public static int isAutoMirrored(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(o0);
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mAutoMirrored;
                    return i0;
            }
        }
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    return i0;
                case 2:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$isStateful();
                    if (i0 != 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).isStateful();
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTint;
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                    block = 10; continue;
                case 9:
                    i0 = 1;
                case 10:
                    return i0;
            }
        }
    }

    /** jumpToCurrentState()V */
    public static void jumpToCurrentState(Object self) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$jumpToCurrentState();
        return;
    }

    /** mutate()Landroid/graphics/drawable/Drawable; */
    public static Object mutate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).mutate();
                    return self;
                case 2:
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mMutated;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.android.graphics.drawable.Drawable) self).$parent$mutate();
                    if (o0 != self) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.$allocate();
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).$init(o1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState = o0;
                    i0 = 1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mMutated = i0;
                case 5:
                    return self;
            }
        }
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.graphics.drawable.Drawable) o0).setState(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTint;
                    i2 = 1;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTintMode;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).updateTintFilter(o4, o1, o3);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter = o1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).invalidateSelf();
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    i3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).isStateful();
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    iA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).onStateChanged(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).invalidateSelf();
                    block = 10; continue;
                case 9:
                    i2 = i1;
                case 10:
                    return i2;
            }
        }
    }

    /** scheduleSelf(Ljava/lang/Runnable;J)V */
    public static void scheduleSelf(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).scheduleSelf(arg1, arg2);
                    return;
                case 2:
                    ((api.android.graphics.drawable.Drawable) self).$parent$scheduleSelf(arg1, arg2);
                    return;
            }
        }
    }

    /** setAllowCaching(Z)V */
    public static void setAllowCaching(Object self, int arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mAllowCaching = arg1;
        return;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setAlpha(arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).getRootAlpha();
                    if (i0 == arg1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mVPathRenderer;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).setRootAlpha(arg1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).invalidateSelf();
                case 4:
                    return;
            }
        }
    }

    /** setAutoMirrored(Z)V */
    public static void setAutoMirrored(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(o0, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mAutoMirrored = arg1;
                    return;
            }
        }
    }

    /** setChangingConfigurations(I)V */
    public static void setChangingConfigurations(Object self, int arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setChangingConfigurations(arg1);
        return;
    }

    /** setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V */
    public static void setColorFilter(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setColorFilter(arg1, arg2);
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(arg1);
                    return;
                case 2:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mColorFilter = arg1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).invalidateSelf();
                    return;
            }
        }
    }

    /** setFilterBitmap(Z)V */
    public static void setFilterBitmap(Object self, int arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setFilterBitmap(arg1);
        return;
    }

    /** setHotspot(FF)V */
    public static void setHotspot(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setHotspot(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return;
    }

    /** setHotspotBounds(IIII)V */
    public static void setHotspotBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setHotspotBounds(arg1, arg2, arg3, arg4);
        return;
    }

    /** setState([I)Z */
    public static int setState(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setState(arg1);
        return iA1;
    }

    /** setTint(I)V */
    public static void setTint(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(o0, arg1);
                    return;
                case 2:
                    oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).setTintList(oA1);
                    return;
            }
        }
    }

    /** setTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTint;
                    if (o1 == arg1) { block = 4; continue; }
                case 3:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTint = arg1;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTintMode;
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).updateTintFilter(o1, arg1, o0);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter = arg1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).invalidateSelf();
                case 4:
                    return;
            }
        }
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mVectorState;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTintMode;
                    if (o1 == arg1) { block = 4; continue; }
                case 3:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTintMode = arg1;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState) o0).mTint;
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).updateTintFilter(o1, o0, arg1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).mTintFilter = arg1;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).invalidateSelf();
                case 4:
                    return;
            }
        }
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.graphics.drawable.Drawable) o0).setVisible(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).$parent$setVisible(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** unscheduleSelf(Ljava/lang/Runnable;)V */
    public static void unscheduleSelf(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).unscheduleSelf(arg1);
                    return;
                case 2:
                    ((api.android.graphics.drawable.Drawable) self).$parent$unscheduleSelf(arg1);
                    return;
            }
        }
    }

    /** updateTintFilter(Landroid/graphics/PorterDuffColorFilter;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter; */
    public static Object updateTintFilter(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) self).getState();
                    i0 = 0;
                    o0 = null;
                    iA1 = ((api.android.content.res.ColorStateList) arg2).getColorForState(arg1, i0);
                    arg2 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    ((api.android.graphics.PorterDuffColorFilter) arg2).$init(iA1, arg3);
                    return arg2;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
