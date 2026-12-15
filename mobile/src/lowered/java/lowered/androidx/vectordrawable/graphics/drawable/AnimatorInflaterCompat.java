package lowered.androidx.vectordrawable.graphics.drawable;

/** AnimatorInflaterCompat.java (androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat) */
public final class AnimatorInflaterCompat {
    public static final boolean DBG_ANIMATOR_INFLATER = false;
    public static final int MAX_NUM_POINTS = 100;
    public static final String TAG = "AnimatorInflater";
    public static final int TOGETHER = 0;
    public static final int VALUE_TYPE_COLOR = 3;
    public static final int VALUE_TYPE_FLOAT = 0;
    public static final int VALUE_TYPE_INT = 1;
    public static final int VALUE_TYPE_PATH = 2;
    public static final int VALUE_TYPE_UNDEFINED = 4;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createAnimatorFromXml(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;F)Landroid/animation/Animator; */
    public static Object createAnimatorFromXml(Object arg1, Object arg2, Object arg3, Object arg4, float arg5) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o4 = api.android.util.Xml.asAttributeSet(arg4);
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = arg1;
        o1 = arg2;
        o2 = arg3;
        o3 = arg4;
        i7 = bits4;
        arg1 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createAnimatorFromXml(o0, o1, o2, o3, o4, o5, i6, Float.intBitsToFloat(i7));
        return arg1;
    }

    /** createAnimatorFromXml(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/animation/AnimatorSet;IF)Landroid/animation/Animator; */
    public static Object createAnimatorFromXml$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, float arg8) throws Throwable {
        int bits7 = Float.floatToRawIntBits(arg8);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i12 = 0, i14 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = arg2;
                    o9 = arg3;
                    o10 = arg4;
                    o11 = arg6;
                    i12 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getDepth();
                    i0 = 0;
                    o0 = null;
                    o13 = o0;
                case 1:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg4).next();
                    i2 = 3;
                    i14 = 0;
                    o14 = null;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getDepth();
                    if (i2 <= i12) { block = 24; continue; }
                case 3:
                    i2 = 1;
                    if (i1 == i2) { block = 24; continue; }
                case 4:
                    i3 = 2;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o1 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getName();
                    o3 = "objectAnimator";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg5;
                    i4 = bits7;
                    o5 = arg4;
                    o0 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadObjectAnimator(o0, o1, o2, o3, Float.intBitsToFloat(i4), o5);
                case 8:
                    o3 = arg1;
                    block = 18; continue;
                case 9:
                    o3 = "animator";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i4 = 0;
                    o4 = null;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg5;
                    i5 = bits7;
                    o6 = arg4;
                    o0 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(o0, o1, o2, o3, o4, Float.intBitsToFloat(i5), o6);
                    block = 8; continue;
                case 11:
                    o3 = "set";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o15 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o15).$init();
                    o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_ANIMATOR_SET;
                    o7 = arg5;
                    o6 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(o8, o9, o7, o0);
                    o0 = "ordering";
                    i16 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(o6, o10, o0, i14, i14);
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = o15;
                    o17 = o6;
                    i6 = i16;
                    i7 = bits7;
                    api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createAnimatorFromXml(o0, o1, o2, o3, o4, o5, i6, Float.intBitsToFloat(i7));
                    ((api.android.content.res.TypedArray) o17).recycle();
                    o3 = arg1;
                    o0 = o15;
                    block = 18; continue;
                case 13:
                    o3 = "propertyValuesHolder";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 == 0) { block = 23; continue; }
                case 14:
                    o1 = api.android.util.Xml.asAttributeSet(arg4);
                    o3 = arg1;
                    o1 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadValues(o3, o8, o9, o10, o1);
                    if (o1 == null) { block = 17; continue; }
                case 15:
                    i4 = (o0 instanceof api.android.animation.ValueAnimator ? 1 : 0);
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.android.animation.ValueAnimator.class);
                    ((api.android.animation.ValueAnimator) o4).setValues(o1);
                case 17:
                    i14 = i2;
                case 18:
                    if (o11 == null) { block = 1; continue; }
                case 19:
                    if (i14 != 0) { block = 1; continue; }
                case 20:
                    if (o13 != null) { block = 22; continue; }
                case 21:
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                case 22:
                    ((api.java.util.ArrayList) o13).add(o0);
                    block = 1; continue;
                case 23:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown animator name: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 24:
                    if (o11 == null) { block = 32; continue; }
                case 25:
                    if (o13 == null) { block = 32; continue; }
                case 26:
                    i1 = ((api.java.util.ArrayList) o13).size();
                    o1 = new api.android.animation.Animator[i1];
                    o2 = ((api.java.util.ArrayList) o13).iterator();
                case 27:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 29; continue; }
                case 28:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.android.animation.Animator.class);
                    i4 = i14 + 1;
                    ((Object[]) o1)[i14] = o3;
                    i14 = i4;
                    block = 27; continue;
                case 29:
                    if (arg7 != 0) { block = 31; continue; }
                case 30:
                    ((api.android.animation.AnimatorSet) o11).playTogether(o1);
                    block = 32; continue;
                case 31:
                    ((api.android.animation.AnimatorSet) o11).playSequentially(o1);
                case 32:
                    return o0;
            }
        }
    }

    /** createNewKeyframe(Landroid/animation/Keyframe;F)Landroid/animation/Keyframe; */
    public static Object createNewKeyframe(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.animation.Keyframe) arg1).getType();
                    o1 = api.java.lang.Float.TYPE;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = api.android.animation.Keyframe.ofFloat(Float.intBitsToFloat(bits1));
                    block = 5; continue;
                case 2:
                    arg1 = ((api.android.animation.Keyframe) arg1).getType();
                    o0 = api.java.lang.Integer.TYPE;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = api.android.animation.Keyframe.ofInt(Float.intBitsToFloat(bits1));
                    block = 5; continue;
                case 4:
                    arg1 = api.android.animation.Keyframe.ofObject(Float.intBitsToFloat(bits1));
                case 5:
                    return arg1;
            }
        }
    }

    /** distributeKeyframes([Landroid/animation/Keyframe;FII)V */
    public static void distributeKeyframes(Object arg1, float arg2, int arg3, int arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg4 - arg3;
                    i0 = i0 + 2;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                case 1:
                    if (arg3 > arg4) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[arg3];
                    i1 = arg3 + -1;
                    o1 = ((Object[]) arg1)[i1];
                    i1 = Float.floatToRawIntBits(((api.android.animation.Keyframe) o1).getFraction());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits1));
                    ((api.android.animation.Keyframe) o0).setFraction(Float.intBitsToFloat(i1));
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** dumpKeyframes([Ljava/lang/Object;Ljava/lang/String;)V */
    public static void dumpKeyframes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = "AnimatorInflater";
                    api.android.util.Log.d(o0, arg2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= iA1) { block = 11; continue; }
                case 5:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = bridge.Runtime.cast(o2, api.android.animation.Keyframe.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Keyframe ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    o4 = ": fraction ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = Float.floatToRawIntBits(((api.android.animation.Keyframe) o2).getFraction());
                    i5 = 0;
                    o5 = null;
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    o5 = "null";
                    if (i4 >= 0) { block = 7; continue; }
                case 6:
                    o4 = o5;
                    block = 8; continue;
                case 7:
                    i4 = Float.floatToRawIntBits(((api.android.animation.Keyframe) o2).getFraction());
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
                case 8:
                    ((api.java.lang.StringBuilder) o3).append$2(o4);
                    o4 = ", , value : ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = ((api.android.animation.Keyframe) o2).hasValue();
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o5 = ((api.android.animation.Keyframe) o2).getValue();
                case 10:
                    ((api.java.lang.StringBuilder) o3).append$2(o5);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.android.util.Log.d(o0, o2);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 11:
                    return;
            }
        }
    }

    /** getPVH(Landroid/content/res/TypedArray;IIILjava/lang/String;)Landroid/animation/PropertyValuesHolder; */
    public static Object getPVH(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o9 = null, o10 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = ((api.android.content.res.TypedArray) arg1).peekValue(arg3);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i4 = i2;
                    block = 3; continue;
                case 2:
                    i4 = i3;
                case 3:
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i1 = ((api.android.util.TypedValue) o1).type;
                    block = 6; continue;
                case 5:
                    i1 = i3;
                case 6:
                    o5 = ((api.android.content.res.TypedArray) arg1).peekValue(arg4);
                    if (o5 == null) { block = 8; continue; }
                case 7:
                    i6 = i2;
                    block = 9; continue;
                case 8:
                    i6 = i3;
                case 9:
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    i5 = ((api.android.util.TypedValue) o5).type;
                    block = 12; continue;
                case 11:
                    i5 = i3;
                case 12:
                    i7 = 4;
                    i8 = 3;
                    if (arg2 != i7) { block = 19; continue; }
                case 13:
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    arg2 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(i1);
                    if (arg2 != 0) { block = 17; continue; }
                case 15:
                    if (i6 == 0) { block = 18; continue; }
                case 16:
                    arg2 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(i5);
                    if (arg2 == 0) { block = 18; continue; }
                case 17:
                    arg2 = i8;
                    block = 19; continue;
                case 18:
                    arg2 = i3;
                case 19:
                    if (arg2 != 0) { block = 21; continue; }
                case 20:
                    i7 = i2;
                    block = 22; continue;
                case 21:
                    i7 = i3;
                case 22:
                    i9 = 0;
                    o9 = null;
                    if (arg2 != i0) { block = 34; continue; }
                case 23:
                    oA1 = ((api.android.content.res.TypedArray) arg1).getString(arg3);
                    arg1 = ((api.android.content.res.TypedArray) arg1).getString(arg4);
                    oA2 = api.androidx.core.graphics.PathParser.createNodesFromPathData(oA1);
                    oA3 = api.androidx.core.graphics.PathParser.createNodesFromPathData(arg1);
                    if (oA2 != null) { block = 25; continue; }
                case 24:
                    if (oA3 == null) { block = 77; continue; }
                case 25:
                    if (oA2 == null) { block = 32; continue; }
                case 26:
                    o0 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) o0).$init();
                    if (oA3 == null) { block = 31; continue; }
                case 27:
                    i1 = api.androidx.core.graphics.PathParser.canMorph(oA2, oA3);
                    if (i1 == 0) { block = 30; continue; }
                case 28:
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) oA3};
                    arg1 = api.android.animation.PropertyValuesHolder.ofObject$2(arg5, o0, arg1);
                case 29:
                    o9 = arg1;
                    block = 77; continue;
                case 30:
                    oA2 = api.android.view.InflateException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    arg5 = " Can\'t morph from ";
                    ((api.java.lang.StringBuilder) oA3).append(arg5);
                    ((api.java.lang.StringBuilder) oA3).append(oA1);
                    oA1 = " to ";
                    ((api.java.lang.StringBuilder) oA3).append(oA1);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.android.view.InflateException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 31:
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) oA2};
                    arg1 = api.android.animation.PropertyValuesHolder.ofObject$2(arg5, o0, arg1);
                    block = 29; continue;
                case 32:
                    if (oA3 == null) { block = 77; continue; }
                case 33:
                    arg1 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) arg1).$init();
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA3};
                    o9 = api.android.animation.PropertyValuesHolder.ofObject$2(arg5, arg1, oA1);
                    block = 77; continue;
                case 34:
                    if (arg2 != i8) { block = 36; continue; }
                case 35:
                    oA1 = api.androidx.vectordrawable.graphics.drawable.ArgbEvaluator.getInstance();
                    block = 37; continue;
                case 36:
                    oA1 = o9;
                case 37:
                    i8 = 5;
                    i10 = 0;
                    o10 = null;
                    if (i7 == 0) { block = 53; continue; }
                case 38:
                    if (i4 == 0) { block = 49; continue; }
                case 39:
                    if (i1 != i8) { block = 41; continue; }
                case 40:
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(arg3, Float.intBitsToFloat(i10)));
                    block = 42; continue;
                case 41:
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(arg3, Float.intBitsToFloat(i10)));
                case 42:
                    if (i6 == 0) { block = 48; continue; }
                case 43:
                    if (i5 != i8) { block = 45; continue; }
                case 44:
                    iA0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(arg4, Float.intBitsToFloat(i10)));
                    block = 46; continue;
                case 45:
                    iA0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(arg4, Float.intBitsToFloat(i10)));
                case 46:
                    oA3 = new float[i0];
                    ((float[]) oA3)[i3] = Float.intBitsToFloat(arg3);
                    ((float[]) oA3)[i2] = Float.intBitsToFloat(iA0);
                    arg1 = api.android.animation.PropertyValuesHolder.ofFloat(arg5, oA3);
                case 47:
                    o9 = arg1;
                    block = 74; continue;
                case 48:
                    arg1 = new float[i2];
                    ((float[]) arg1)[i3] = Float.intBitsToFloat(arg3);
                    arg1 = api.android.animation.PropertyValuesHolder.ofFloat(arg5, arg1);
                    block = 47; continue;
                case 49:
                    if (i5 != i8) { block = 51; continue; }
                case 50:
                    iA0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(arg4, Float.intBitsToFloat(i10)));
                    block = 52; continue;
                case 51:
                    iA0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(arg4, Float.intBitsToFloat(i10)));
                case 52:
                    oA2 = new float[i2];
                    ((float[]) oA2)[i3] = Float.intBitsToFloat(iA0);
                    arg1 = api.android.animation.PropertyValuesHolder.ofFloat(arg5, oA2);
                    block = 47; continue;
                case 53:
                    if (i4 == 0) { block = 67; continue; }
                case 54:
                    if (i1 != i8) { block = 56; continue; }
                case 55:
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(arg3, Float.intBitsToFloat(i10)));
                    arg3 = (int) Float.intBitsToFloat(arg3);
                    block = 59; continue;
                case 56:
                    i0 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(i1);
                    if (i0 == 0) { block = 58; continue; }
                case 57:
                    arg3 = ((api.android.content.res.TypedArray) arg1).getColor(arg3, i3);
                    block = 59; continue;
                case 58:
                    arg3 = ((api.android.content.res.TypedArray) arg1).getInt(arg3, i3);
                case 59:
                    if (i6 == 0) { block = 66; continue; }
                case 60:
                    if (i5 != i8) { block = 62; continue; }
                case 61:
                    iA0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(arg4, Float.intBitsToFloat(i10)));
                    iA0 = (int) Float.intBitsToFloat(iA0);
                    block = 65; continue;
                case 62:
                    i0 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(i5);
                    if (i0 == 0) { block = 64; continue; }
                case 63:
                    iA0 = ((api.android.content.res.TypedArray) arg1).getColor(arg4, i3);
                    block = 65; continue;
                case 64:
                    iA0 = ((api.android.content.res.TypedArray) arg1).getInt(arg4, i3);
                case 65:
                    arg1 = new int[] {arg3, iA0};
                    o9 = api.android.animation.PropertyValuesHolder.ofInt(arg5, arg1);
                    block = 74; continue;
                case 66:
                    arg1 = new int[] {arg3};
                    o9 = api.android.animation.PropertyValuesHolder.ofInt(arg5, arg1);
                    block = 74; continue;
                case 67:
                    if (i6 == 0) { block = 74; continue; }
                case 68:
                    if (i5 != i8) { block = 70; continue; }
                case 69:
                    iA0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(arg4, Float.intBitsToFloat(i10)));
                    iA0 = (int) Float.intBitsToFloat(iA0);
                    block = 73; continue;
                case 70:
                    arg3 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(i5);
                    if (arg3 == 0) { block = 72; continue; }
                case 71:
                    iA0 = ((api.android.content.res.TypedArray) arg1).getColor(arg4, i3);
                    block = 73; continue;
                case 72:
                    iA0 = ((api.android.content.res.TypedArray) arg1).getInt(arg4, i3);
                case 73:
                    arg1 = new int[] {iA0};
                    o9 = api.android.animation.PropertyValuesHolder.ofInt(arg5, arg1);
                case 74:
                    if (o9 == null) { block = 77; continue; }
                case 75:
                    if (oA1 == null) { block = 77; continue; }
                case 76:
                    ((api.android.animation.PropertyValuesHolder) o9).setEvaluator(oA1);
                case 77:
                    return o9;
            }
        }
    }

    /** inferValueTypeFromValues(Landroid/content/res/TypedArray;II)I */
    public static int inferValueTypeFromValues(Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.content.res.TypedArray) arg1).peekValue(arg2);
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    i2 = i0;
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.android.util.TypedValue) oA1).type;
                    block = 6; continue;
                case 5:
                    arg2 = i1;
                case 6:
                    arg1 = ((api.android.content.res.TypedArray) arg1).peekValue(arg3);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    iA0 = ((api.android.util.TypedValue) arg1).type;
                    block = 12; continue;
                case 11:
                    iA0 = i1;
                case 12:
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    arg2 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(arg2);
                    if (arg2 != 0) { block = 16; continue; }
                case 14:
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    iA0 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(iA0);
                    if (iA0 == 0) { block = 17; continue; }
                case 16:
                    i1 = 3;
                case 17:
                    return i1;
            }
        }
    }

    /** inferValueTypeOfKeyframe(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Lorg/xmlpull/v1/XmlPullParser;)I */
    public static int inferValueTypeOfKeyframe(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_KEYFRAME;
                    arg1 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg1, arg2, arg3, o0);
                    arg2 = "value";
                    iA2 = 0;
                    arg3 = null;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.peekNamedValue(arg1, arg4, arg2, iA2);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.util.TypedValue) arg2).type;
                    iA1 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(iA1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA2 = 3;
                case 3:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return iA2;
            }
        }
    }

    /** isColorType(I)Z */
    public static int isColorType(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 28;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = 31;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** loadAnimator(Landroid/content/Context;I)Landroid/animation/Animator; */
    public static Object loadAnimator(Object arg1, int arg2) throws Throwable {
        arg1 = api.android.animation.AnimatorInflater.loadAnimator(arg1, arg2);
        return arg1;
    }

    /** loadAnimator(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;I)Landroid/animation/Animator; */
    public static Object loadAnimator$2(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        i0 = 0x3f800000;
        arg1 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(arg1, arg2, arg3, arg4, Float.intBitsToFloat(i0));
        return arg1;
    }

    /** loadAnimator(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;IF)Landroid/animation/Animator; */
    public static Object loadAnimator$3(Object arg1, Object arg2, Object arg3, int arg4, float arg5) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, oA3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Can\'t load animation resource ID #0x";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o1 = ((api.android.content.res.Resources) arg2).getAnimation(arg4);
                        arg1 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createAnimatorFromXml(arg1, arg2, arg3, o1, Float.intBitsToFloat(bits4));
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.content.res.XmlResourceParser) o1).close();
                case 4:
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    block = 10; continue;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    block = 9; continue;
                case 8:
                    try {
                        arg2 = api.android.content.res.Resources$NotFoundException.$allocate();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        ((api.java.lang.StringBuilder) arg3).append(o0);
                        oA3 = api.java.lang.Integer.toHexString(arg4);
                        ((api.java.lang.StringBuilder) arg3).append(oA3);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.android.content.res.Resources$NotFoundException) arg2).$init(arg3);
                        ((api.java.lang.Throwable) arg2).initCause(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg2 = api.android.content.res.Resources$NotFoundException.$allocate();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        ((api.java.lang.StringBuilder) arg3).append(o0);
                        oA3 = api.java.lang.Integer.toHexString(arg4);
                        ((api.java.lang.StringBuilder) arg3).append(oA3);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.android.content.res.Resources$NotFoundException) arg2).$init(arg3);
                        ((api.java.lang.Throwable) arg2).initCause(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.android.content.res.XmlResourceParser) o1).close();
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** loadAnimator(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Landroid/animation/ValueAnimator;FLorg/xmlpull/v1/XmlPullParser;)Landroid/animation/ValueAnimator; */
    public static Object loadAnimator$4(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, float arg6, Object arg7) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg6);
        Object o0 = null, o1 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_ANIMATOR;
                    o0 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg2, arg3, arg4, o0);
                    o1 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_PROPERTY_ANIMATOR;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg2, arg3, arg4, o1);
                    if (arg5 != null) { block = 2; continue; }
                case 1:
                    arg5 = api.android.animation.ValueAnimator.$allocate();
                    ((api.android.animation.ValueAnimator) arg5).$init();
                case 2:
                    api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.parseAnimatorFromTypeArray(arg5, o0, arg2, Float.intBitsToFloat(bits5), arg7);
                    arg3 = "interpolator";
                    iA3 = 0;
                    arg4 = null;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getNamedResourceId(o0, arg7, arg3, iA3, iA3);
                    if (iA2 <= 0) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator(arg1, iA2);
                    ((api.android.animation.ValueAnimator) arg5).setInterpolator(arg1);
                case 4:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                case 6:
                    return arg5;
            }
        }
    }

    /** loadKeyframe(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;ILorg/xmlpull/v1/XmlPullParser;)Landroid/animation/Keyframe; */
    public static Object loadKeyframe(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_KEYFRAME;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg2, arg3, arg4, o0);
                    iA2 = -1082130432;
                    arg4 = "fraction";
                    i0 = 3;
                    iA2 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg2, arg6, arg4, i0, Float.intBitsToFloat(iA2)));
                    arg4 = "value";
                    i1 = 0;
                    o1 = null;
                    o2 = api.androidx.core.content.res.TypedArrayUtils.peekNamedValue(arg2, arg6, arg4, i1);
                    i3 = 1;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i4 = i3;
                    block = 3; continue;
                case 2:
                    i4 = i1;
                case 3:
                    i5 = 4;
                    if (arg5 != i5) { block = 8; continue; }
                case 4:
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    arg5 = ((api.android.util.TypedValue) o2).type;
                    arg5 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(arg5);
                    if (arg5 == 0) { block = 7; continue; }
                case 6:
                    arg5 = i0;
                    block = 8; continue;
                case 7:
                    arg5 = i1;
                case 8:
                    if (i4 == 0) { block = 15; continue; }
                case 9:
                    if (arg5 == 0) { block = 14; continue; }
                case 10:
                    if (arg5 == i3) { block = 13; continue; }
                case 11:
                    if (arg5 == i0) { block = 13; continue; }
                case 12:
                    iA2 = 0;
                    arg3 = null;
                    block = 18; continue;
                case 13:
                    iA3 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg2, arg6, arg4, i1, i1);
                    arg3 = api.android.animation.Keyframe.ofInt(Float.intBitsToFloat(iA2), iA3);
                    block = 18; continue;
                case 14:
                    arg5 = 0;
                    oA4 = null;
                    iA3 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg2, arg6, arg4, i1, Float.intBitsToFloat(arg5)));
                    arg3 = api.android.animation.Keyframe.ofFloat(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA3));
                    block = 18; continue;
                case 15:
                    if (arg5 != 0) { block = 17; continue; }
                case 16:
                    arg3 = api.android.animation.Keyframe.ofFloat(Float.intBitsToFloat(iA2));
                    block = 18; continue;
                case 17:
                    arg3 = api.android.animation.Keyframe.ofInt(Float.intBitsToFloat(iA2));
                case 18:
                    arg4 = "interpolator";
                    iA3 = api.androidx.core.content.res.TypedArrayUtils.getNamedResourceId(arg2, arg6, arg4, i3, i1);
                    if (iA3 <= 0) { block = 20; continue; }
                case 19:
                    arg1 = api.androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator(arg1, iA3);
                    ((api.android.animation.Keyframe) arg3).setInterpolator(arg1);
                case 20:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return arg3;
            }
        }
    }

    /** loadObjectAnimator(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;FLorg/xmlpull/v1/XmlPullParser;)Landroid/animation/ObjectAnimator; */
    public static Object loadObjectAnimator(Object arg1, Object arg2, Object arg3, Object arg4, float arg5, Object arg6) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0;
        o7 = api.android.animation.ObjectAnimator.$allocate();
        ((api.android.animation.ObjectAnimator) o7).$init();
        o0 = arg1;
        o1 = arg2;
        o2 = arg3;
        o3 = arg4;
        o4 = o7;
        i5 = bits4;
        o6 = arg6;
        api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(o0, o1, o2, o3, o4, Float.intBitsToFloat(i5), o6);
        return o7;
    }

    /** loadPvh(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Landroid/animation/PropertyValuesHolder; */
    public static Object loadPvh(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, iA0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg4).next();
                    i3 = 3;
                    if (i2 == i3) { block = 11; continue; }
                case 2:
                    i4 = 1;
                    if (i2 == i4) { block = 11; continue; }
                case 3:
                    o2 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getName();
                    o3 = "keyframe";
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    i2 = 4;
                    if (arg6 != i2) { block = 6; continue; }
                case 5:
                    oA5 = api.android.util.Xml.asAttributeSet(arg4);
                    arg6 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.inferValueTypeOfKeyframe(arg2, arg3, oA5, arg4);
                case 6:
                    o5 = api.android.util.Xml.asAttributeSet(arg4);
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i6 = arg6;
                    o7 = arg4;
                    o2 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadKeyframe(o2, o3, o4, o5, i6, o7);
                    if (o2 == null) { block = 10; continue; }
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 9:
                    ((api.java.util.ArrayList) o1).add(o2);
                case 10:
                    ((api.org.xmlpull.v1.XmlPullParser) arg4).next();
                    block = 1; continue;
                case 11:
                    if (o1 == null) { block = 37; continue; }
                case 12:
                    iA0 = ((api.java.util.ArrayList) o1).size();
                    if (iA0 <= 0) { block = 37; continue; }
                case 13:
                    iA1 = 0;
                    arg2 = null;
                    arg3 = ((api.java.util.ArrayList) o1).get(iA1);
                    arg3 = bridge.Runtime.cast(arg3, api.android.animation.Keyframe.class);
                    iA3 = iA0 + -1;
                    arg4 = ((api.java.util.ArrayList) o1).get(iA3);
                    arg4 = bridge.Runtime.cast(arg4, api.android.animation.Keyframe.class);
                    i0 = Float.floatToRawIntBits(((api.android.animation.Keyframe) arg4).getFraction());
                    i2 = 0x3f800000;
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    i5 = 0;
                    o5 = null;
                    if (i4 >= 0) { block = 17; continue; }
                case 14:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i5));
                    if (i0 >= 0) { block = 16; continue; }
                case 15:
                    ((api.android.animation.Keyframe) arg4).setFraction(Float.intBitsToFloat(i2));
                    block = 17; continue;
                case 16:
                    i0 = ((api.java.util.ArrayList) o1).size();
                    arg4 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createNewKeyframe(arg4, Float.intBitsToFloat(i2));
                    ((api.java.util.ArrayList) o1).add(i0, arg4);
                    iA0 = iA0 + 1;
                case 17:
                    iA3 = Float.floatToRawIntBits(((api.android.animation.Keyframe) arg3).getFraction());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA3), Float.intBitsToFloat(i5));
                    if (i0 == 0) { block = 21; continue; }
                case 18:
                    iA3 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA3), Float.intBitsToFloat(i5));
                    if (iA3 >= 0) { block = 20; continue; }
                case 19:
                    ((api.android.animation.Keyframe) arg3).setFraction(Float.intBitsToFloat(i5));
                    block = 21; continue;
                case 20:
                    arg3 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createNewKeyframe(arg3, Float.intBitsToFloat(i5));
                    ((api.java.util.ArrayList) o1).add(iA1, arg3);
                    iA0 = iA0 + 1;
                case 21:
                    arg3 = new api.android.animation.Keyframe[iA0];
                    ((api.java.util.ArrayList) o1).toArray(arg3);
                case 22:
                    if (iA1 >= iA0) { block = 35; continue; }
                case 23:
                    arg4 = ((Object[]) arg3)[iA1];
                    i0 = Float.floatToRawIntBits(((api.android.animation.Keyframe) arg4).getFraction());
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i5));
                    if (i0 >= 0) { block = 34; continue; }
                case 24:
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    ((api.android.animation.Keyframe) arg4).setFraction(Float.intBitsToFloat(i5));
                    block = 34; continue;
                case 26:
                    i0 = iA0 + -1;
                    if (iA1 != i0) { block = 28; continue; }
                case 27:
                    ((api.android.animation.Keyframe) arg4).setFraction(Float.intBitsToFloat(i2));
                    block = 34; continue;
                case 28:
                    iA3 = iA1 + 1;
                    i1 = iA1;
                case 29:
                    if (iA3 >= i0) { block = 33; continue; }
                case 30:
                    o4 = ((Object[]) arg3)[iA3];
                    i4 = Float.floatToRawIntBits(((api.android.animation.Keyframe) o4).getFraction());
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i4 < 0) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    i1 = iA3 + 1;
                    i8 = i1;
                    i1 = iA3;
                    iA3 = i8;
                    block = 29; continue;
                case 33:
                    iA3 = i1 + 1;
                    arg4 = ((Object[]) arg3)[iA3];
                    iA3 = Float.floatToRawIntBits(((api.android.animation.Keyframe) arg4).getFraction());
                    i0 = iA1 + -1;
                    o0 = ((Object[]) arg3)[i0];
                    i0 = Float.floatToRawIntBits(((api.android.animation.Keyframe) o0).getFraction());
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) - Float.intBitsToFloat(i0));
                    api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.distributeKeyframes(arg3, Float.intBitsToFloat(iA3), iA1, i1);
                case 34:
                    iA1 = iA1 + 1;
                    block = 22; continue;
                case 35:
                    o0 = api.android.animation.PropertyValuesHolder.ofKeyframe(arg5, arg3);
                    if (arg6 != i3) { block = 37; continue; }
                case 36:
                    arg1 = api.androidx.vectordrawable.graphics.drawable.ArgbEvaluator.getInstance();
                    ((api.android.animation.PropertyValuesHolder) o0).setEvaluator(arg1);
                case 37:
                    return o0;
            }
        }
    }

    /** loadValues(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)[Landroid/animation/PropertyValuesHolder; */
    public static Object loadValues(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = arg4;
                    i7 = 0;
                    o7 = null;
                    o8 = o7;
                case 1:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getEventType();
                    i9 = 0;
                    o9 = null;
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i10 = 1;
                    if (i0 == i10) { block = 15; continue; }
                case 3:
                    i2 = 2;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    ((api.org.xmlpull.v1.XmlPullParser) arg4).next();
                    block = 1; continue;
                case 5:
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getName();
                    o3 = "propertyValuesHolder";
                    i0 = ((api.java.lang.String) o0).$equals(o3);
                    if (i0 == 0) { block = 13; continue; }
                case 6:
                    o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_PROPERTY_VALUES_HOLDER;
                    o11 = arg2;
                    o12 = arg3;
                    o13 = arg5;
                    o14 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(o11, o12, o13, o0);
                    o0 = "propertyName";
                    o15 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(o14, o6, o0, i1);
                    o0 = "valueType";
                    i1 = 4;
                    i5 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(o14, o6, o0, i2, i1);
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = o15;
                    i16 = i5;
                    o0 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadPvh(o0, o1, o2, o3, o4, i5);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    i1 = i16;
                    o0 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.getPVH(o14, i1, i9, i10, o15);
                case 8:
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    if (o8 != null) { block = 11; continue; }
                case 10:
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                case 11:
                    ((api.java.util.ArrayList) o8).add(o0);
                case 12:
                    ((api.android.content.res.TypedArray) o14).recycle();
                    block = 14; continue;
                case 13:
                    o11 = arg2;
                    o12 = arg3;
                    o13 = arg5;
                case 14:
                    ((api.org.xmlpull.v1.XmlPullParser) arg4).next();
                    block = 1; continue;
                case 15:
                    if (o8 == null) { block = 19; continue; }
                case 16:
                    i0 = ((api.java.util.ArrayList) o8).size();
                    o7 = new api.android.animation.PropertyValuesHolder[i0];
                case 17:
                    if (i9 >= i0) { block = 19; continue; }
                case 18:
                    o1 = ((api.java.util.ArrayList) o8).get(i9);
                    o1 = bridge.Runtime.cast(o1, api.android.animation.PropertyValuesHolder.class);
                    ((Object[]) o7)[i9] = o1;
                    i9 = i9 + 1;
                    block = 17; continue;
                case 19:
                    return o7;
            }
        }
    }

    /** parseAnimatorFromTypeArray(Landroid/animation/ValueAnimator;Landroid/content/res/TypedArray;Landroid/content/res/TypedArray;FLorg/xmlpull/v1/XmlPullParser;)V */
    public static void parseAnimatorFromTypeArray(Object arg1, Object arg2, Object arg3, float arg4, Object arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 300;
                    o1 = "duration";
                    i2 = 1;
                    i0 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg2, arg5, o1, i2, i0);
                    l0 = (long) i0;
                    o3 = "startOffset";
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i3 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg2, arg5, o3, i4, i5);
                    l3 = (long) i3;
                    o6 = "valueType";
                    i7 = 7;
                    i8 = 4;
                    i6 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg2, arg5, o6, i7, i8);
                    o7 = "valueFrom";
                    i7 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(arg5, o7);
                    if (i7 == 0) { block = 6; continue; }
                case 1:
                    o7 = "valueTo";
                    i7 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(arg5, o7);
                    if (i7 == 0) { block = 6; continue; }
                case 2:
                    i7 = 6;
                    i9 = 5;
                    if (i6 != i8) { block = 4; continue; }
                case 3:
                    i6 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.inferValueTypeFromValues(arg2, i9, i7);
                case 4:
                    o10 = "";
                    o7 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.getPVH(arg2, i6, i9, i7, o10);
                    if (o7 == null) { block = 6; continue; }
                case 5:
                    o7 = new api.android.animation.PropertyValuesHolder[] {(api.android.animation.PropertyValuesHolder) o7};
                    ((api.android.animation.ValueAnimator) arg1).setValues(o7);
                case 6:
                    ((api.android.animation.ValueAnimator) arg1).setDuration(l0);
                    ((api.android.animation.ValueAnimator) arg1).setStartDelay(l3);
                    o0 = "repeatCount";
                    i1 = 3;
                    i0 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg2, arg5, o0, i1, i5);
                    ((api.android.animation.ValueAnimator) arg1).setRepeatCount(i0);
                    o0 = "repeatMode";
                    iA1 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg2, arg5, o0, i8, i2);
                    ((api.android.animation.ValueAnimator) arg1).setRepeatMode(iA1);
                    if (arg3 == null) { block = 8; continue; }
                case 7:
                    api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.setupObjectAnimator(arg1, arg3, i6, Float.intBitsToFloat(bits3), arg5);
                case 8:
                    return;
            }
        }
    }

    /** setupObjectAnimator(Landroid/animation/ValueAnimator;Landroid/content/res/TypedArray;IFLorg/xmlpull/v1/XmlPullParser;)V */
    public static void setupObjectAnimator(Object arg1, Object arg2, int arg3, float arg4, Object arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o3 = null, oA2 = null, oA3 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.android.animation.ObjectAnimator.class);
                    o0 = "pathData";
                    i1 = 1;
                    o0 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(arg2, arg5, o0, i1);
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o1 = "propertyXName";
                    i2 = 2;
                    o1 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(arg2, arg5, o1, i2);
                    o3 = "propertyYName";
                    i4 = 3;
                    arg5 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(arg2, arg5, o3, i4);
                    if (arg3 == i2) { block = 3; continue; }
                case 2:
                    i2 = 4;
                case 3:
                    if (o1 != null) { block = 7; continue; }
                case 4:
                    if (arg5 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.android.view.InflateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg2 = ((api.android.content.res.TypedArray) arg2).getPositionDescription();
                    ((api.java.lang.StringBuilder) oA2).append(arg2);
                    arg2 = " propertyXName or propertyYName is needed for PathData";
                    ((api.java.lang.StringBuilder) oA2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.android.view.InflateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    arg2 = api.androidx.core.graphics.PathParser.createPathFromPathData(o0);
                    arg3 = 0x3f000000;
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(arg3));
                    api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.setupPathMotion(arg2, arg1, Float.intBitsToFloat(bits3), o1, arg5);
                    block = 9; continue;
                case 8:
                    oA2 = "propertyName";
                    bits3 = 0;
                    oA3 = null;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(arg2, arg5, oA2, bits3);
                    ((api.android.animation.ObjectAnimator) arg1).setPropertyName(arg2);
                case 9:
                    return;
            }
        }
    }

    /** setupPathMotion(Landroid/graphics/Path;Landroid/animation/ObjectAnimator;FLjava/lang/String;Ljava/lang/String;)V */
    public static void setupPathMotion(Object arg1, Object arg2, float arg3, Object arg4, Object arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o15 = null, o16 = null;
        int i0 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg4;
                    o3 = arg5;
                    o4 = api.android.graphics.PathMeasure.$allocate();
                    i5 = 0;
                    o5 = null;
                    ((api.android.graphics.PathMeasure) o4).$init(o0, i5);
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    i7 = 0;
                    o7 = null;
                    o8 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                    ((api.java.util.ArrayList) o6).add(o8);
                    i8 = i7;
                case 1:
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o4).getLength());
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i9));
                    o9 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i8));
                    ((api.java.util.ArrayList) o6).add(o9);
                    i9 = ((api.android.graphics.PathMeasure) o4).nextContour();
                    if (i9 != 0) { block = 1; continue; }
                case 2:
                    o4 = api.android.graphics.PathMeasure.$allocate();
                    ((api.android.graphics.PathMeasure) o4).$init(o0, i5);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(bits2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i9 = 1;
                    i0 = i0 + i9;
                    i10 = 100;
                    i0 = api.java.lang.Math.min(i10, i0);
                    o10 = new float[i0];
                    o11 = new float[i0];
                    i12 = 2;
                    o12 = new float[i12];
                    i13 = i0 + -1;
                    i13 = Float.floatToRawIntBits((float) i13);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i13));
                    i13 = i5;
                    i14 = i13;
                case 3:
                    i15 = 0;
                    o15 = null;
                    if (i13 >= i0) { block = 8; continue; }
                case 4:
                    o16 = ((api.java.util.ArrayList) o6).get(i14);
                    o16 = bridge.Runtime.cast(o16, api.java.lang.Float.class);
                    i16 = Float.floatToRawIntBits(((api.java.lang.Float) o16).floatValue());
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i16));
                    ((api.android.graphics.PathMeasure) o4).getPosTan(Float.intBitsToFloat(i9), o12, o15);
                    i9 = Float.floatToRawIntBits(((float[]) o12)[i5]);
                    ((float[]) o10)[i13] = Float.intBitsToFloat(i9);
                    i9 = 1;
                    i15 = Float.floatToRawIntBits(((float[]) o12)[i9]);
                    ((float[]) o11)[i13] = Float.intBitsToFloat(i15);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i8));
                    i15 = i14 + 1;
                    i5 = ((api.java.util.ArrayList) o6).size();
                    if (i15 >= i5) { block = 7; continue; }
                case 5:
                    o5 = ((api.java.util.ArrayList) o6).get(i15);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Float.class);
                    i5 = Float.floatToRawIntBits(((api.java.lang.Float) o5).floatValue());
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i5));
                    if (i5 <= 0) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.PathMeasure) o4).nextContour();
                    i14 = i15;
                case 7:
                    i13 = i13 + 1;
                    i5 = 0;
                    o5 = null;
                    block = 3; continue;
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o0 = api.android.animation.PropertyValuesHolder.ofFloat(o2, o10);
                    block = 11; continue;
                case 10:
                    o0 = o15;
                case 11:
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    o15 = api.android.animation.PropertyValuesHolder.ofFloat(o3, o11);
                case 13:
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = new api.android.animation.PropertyValuesHolder[] {(api.android.animation.PropertyValuesHolder) o15};
                    ((api.android.animation.ValueAnimator) o1).setValues(o0);
                    block = 18; continue;
                case 15:
                    if (o15 != null) { block = 17; continue; }
                case 16:
                    o0 = new api.android.animation.PropertyValuesHolder[] {(api.android.animation.PropertyValuesHolder) o0};
                    ((api.android.animation.ValueAnimator) o1).setValues(o0);
                    block = 18; continue;
                case 17:
                    o0 = new api.android.animation.PropertyValuesHolder[] {(api.android.animation.PropertyValuesHolder) o0, (api.android.animation.PropertyValuesHolder) o15};
                    ((api.android.animation.ValueAnimator) o1).setValues(o0);
                case 18:
                    return;
            }
        }
    }
}
