package lowered.androidx.constraintlayout.helper.widget;

/** androidx.constraintlayout.helper.widget.MotionEffect */
public final class MotionEffect {
    public static final int AUTO = -1;
    public static final int EAST = 2;
    public static final int NORTH = 0;
    public static final int SOUTH = 1;
    public static final String TAG = "FadeMove";
    public static final int UNSET = -1;
    public static final int WEST = 3;
    public int fadeMove;
    public float motionEffectAlpha;
    public int motionEffectEnd;
    public int motionEffectStart;
    public boolean motionEffectStrictMove;
    public int motionEffectTranslationX;
    public int motionEffectTranslationY;
    public int viewTransitionId;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).$init(arg1);
        iA1 = 0x3dcccccd;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectAlpha = Float.intBitsToFloat(iA1);
        iA1 = 49;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStart = iA1;
        iA1 = 50;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectEnd = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationX = iA1;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationY = iA1;
        iA1 = 1;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStrictMove = iA1;
        iA1 = -1;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).viewTransitionId = iA1;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).fadeMove = iA1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).$init(arg1, arg2);
        i0 = 0x3dcccccd;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectAlpha = Float.intBitsToFloat(i0);
        i0 = 49;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStart = i0;
        i0 = 50;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectEnd = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationX = i0;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationY = i0;
        i0 = 1;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStrictMove = i0;
        i0 = -1;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).viewTransitionId = i0;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).fadeMove = i0;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).$init(arg1, arg2, arg3);
        arg3 = 0x3dcccccd;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectAlpha = Float.intBitsToFloat(arg3);
        arg3 = 49;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStart = arg3;
        arg3 = 50;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectEnd = arg3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationX = arg3;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationY = arg3;
        arg3 = 1;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStrictMove = arg3;
        arg3 = -1;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).viewTransitionId = arg3;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).fadeMove = arg3;
        ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).init(arg1, arg2);
        return;
    }

    /** init(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 25; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 2:
                    if (i1 >= iA2) { block = 20; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect_motionEffect_start;
                    i4 = 99;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStart;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStart = i2;
                    i2 = api.java.lang.Math.min(i2, i4);
                    i2 = api.java.lang.Math.max(i2, i0);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStart = i2;
                    block = 19; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect_motionEffect_end;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectEnd;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectEnd = i2;
                    i2 = api.java.lang.Math.min(i2, i4);
                    i2 = api.java.lang.Math.max(i2, i0);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectEnd = i2;
                    block = 19; continue;
                case 7:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect_motionEffect_translationX;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i3 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationX;
                    i2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i2, i3);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationX = i2;
                    block = 19; continue;
                case 9:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect_motionEffect_translationY;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i3 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationY;
                    i2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i2, i3);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectTranslationY = i2;
                    block = 19; continue;
                case 11:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect_motionEffect_alpha;
                    if (i2 != i3) { block = 13; continue; }
                case 12:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectAlpha);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectAlpha = Float.intBitsToFloat(i2);
                    block = 19; continue;
                case 13:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect_motionEffect_move;
                    if (i2 != i3) { block = 15; continue; }
                case 14:
                    i3 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).fadeMove;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).fadeMove = i2;
                    block = 19; continue;
                case 15:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect_motionEffect_strict;
                    if (i2 != i3) { block = 17; continue; }
                case 16:
                    i3 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStrictMove;
                    i2 = ((api.android.content.res.TypedArray) arg1).getBoolean(i2, i3);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStrictMove = i2;
                    block = 19; continue;
                case 17:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionEffect_motionEffect_viewTransition;
                    if (i2 != i3) { block = 19; continue; }
                case 18:
                    i3 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).viewTransitionId;
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i2, i3);
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).viewTransitionId = i2;
                case 19:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 20:
                    iA2 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStart;
                    i0 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectEnd;
                    if (iA2 != i0) { block = 24; continue; }
                case 21:
                    if (iA2 <= 0) { block = 23; continue; }
                case 22:
                    iA2 = iA2 + -1;
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectStart = iA2;
                    block = 24; continue;
                case 23:
                    i0 = i0 + 1;
                    ((api.androidx.constraintlayout.helper.widget.MotionEffect) self).motionEffectEnd = i0;
                case 24:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 25:
                    return;
            }
        }
    }

    /** isDecorator()Z */
    public static int isDecorator(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onPreSetup(Landroidx/constraintlayout/motion/widget/MotionLayout;Ljava/util/HashMap;)V */
    public static void onPreSetup(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = ((api.android.view.View) self).getParent();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) o0).getViews(o2);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.androidx.constraintlayout.motion.widget.Debug.getLoc();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " views = null";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "FadeMove";
                    api.android.util.Log.v(o2, o1);
                    return;
                case 2:
                    o3 = api.androidx.constraintlayout.motion.widget.KeyAttributes.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o3).$init();
                    o4 = api.androidx.constraintlayout.motion.widget.KeyAttributes.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o4).$init();
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectAlpha);
                    o5 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i5));
                    o6 = "alpha";
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o3).setValue(o6, o5);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectAlpha);
                    o5 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o4).setValue(o6, o5);
                    i5 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectStart;
                    ((api.androidx.constraintlayout.motion.widget.Key) o3).setFramePosition(i5);
                    i5 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectEnd;
                    ((api.androidx.constraintlayout.motion.widget.Key) o4).setFramePosition(i5);
                    o5 = api.androidx.constraintlayout.motion.widget.KeyPosition.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o5).$init();
                    i6 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectStart;
                    ((api.androidx.constraintlayout.motion.widget.Key) o5).setFramePosition(i6);
                    i6 = 0;
                    o6 = null;
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o5).setType(i6);
                    o7 = api.java.lang.Integer.valueOf(i6);
                    o8 = "percentX";
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o5).setValue(o8, o7);
                    o7 = api.java.lang.Integer.valueOf(i6);
                    o9 = "percentY";
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o5).setValue(o9, o7);
                    o7 = api.androidx.constraintlayout.motion.widget.KeyPosition.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o7).$init();
                    i10 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectEnd;
                    ((api.androidx.constraintlayout.motion.widget.Key) o7).setFramePosition(i10);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o7).setType(i6);
                    i10 = 1;
                    o11 = api.java.lang.Integer.valueOf(i10);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o7).setValue(o8, o11);
                    o8 = api.java.lang.Integer.valueOf(i10);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o7).setValue(o9, o8);
                    i8 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectTranslationX;
                    i9 = 0;
                    o9 = null;
                    if (i8 <= 0) { block = 4; continue; }
                case 3:
                    o8 = api.androidx.constraintlayout.motion.widget.KeyAttributes.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o8).$init();
                    o11 = api.androidx.constraintlayout.motion.widget.KeyAttributes.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o11).$init();
                    i12 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectTranslationX;
                    o12 = api.java.lang.Integer.valueOf(i12);
                    o13 = "translationX";
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o8).setValue(o13, o12);
                    i12 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectEnd;
                    ((api.androidx.constraintlayout.motion.widget.Key) o8).setFramePosition(i12);
                    o12 = api.java.lang.Integer.valueOf(i6);
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o11).setValue(o13, o12);
                    i12 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectEnd;
                    i12 = i12 - i10;
                    ((api.androidx.constraintlayout.motion.widget.Key) o11).setFramePosition(i12);
                    block = 5; continue;
                case 4:
                    o8 = o9;
                    o11 = o8;
                case 5:
                    i12 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectTranslationY;
                    if (i12 <= 0) { block = 7; continue; }
                case 6:
                    o9 = api.androidx.constraintlayout.motion.widget.KeyAttributes.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o9).$init();
                    o12 = api.androidx.constraintlayout.motion.widget.KeyAttributes.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o12).$init();
                    i13 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectTranslationY;
                    o13 = api.java.lang.Integer.valueOf(i13);
                    o14 = "translationY";
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o9).setValue(o14, o13);
                    i13 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectEnd;
                    ((api.androidx.constraintlayout.motion.widget.Key) o9).setFramePosition(i13);
                    o13 = api.java.lang.Integer.valueOf(i6);
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o12).setValue(o14, o13);
                    i13 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectEnd;
                    i13 = i13 - i10;
                    ((api.androidx.constraintlayout.motion.widget.Key) o12).setFramePosition(i13);
                    block = 8; continue;
                case 7:
                    o12 = o9;
                case 8:
                    i13 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).fadeMove;
                    i14 = -1;
                    i17 = 0;
                    o17 = null;
                    if (i13 != i14) { block = 27; continue; }
                case 9:
                    i13 = 4;
                    o14 = new int[i13];
                    i13 = i6;
                case 10:
                    i15 = java.lang.reflect.Array.getLength(o2);
                    if (i13 >= i15) { block = 22; continue; }
                case 11:
                    o15 = ((Object[]) o2)[i13];
                    o15 = ((api.java.util.HashMap) o1).get(o15);
                    o15 = bridge.Runtime.cast(o15, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o15 != null) { block = 13; continue; }
                case 12:
                    block = 21; continue;
                case 13:
                    i20 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o15).getFinalX());
                    i21 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o15).getStartX());
                    i20 = Float.floatToRawIntBits(Float.intBitsToFloat(i20) - Float.intBitsToFloat(i21));
                    i21 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o15).getFinalY());
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o15).getStartY());
                    i21 = Float.floatToRawIntBits(Float.intBitsToFloat(i21) - Float.intBitsToFloat(i15));
                    i15 = bridge.Runtime.cmpg(Float.intBitsToFloat(i21), Float.intBitsToFloat(i17));
                    if (i15 >= 0) { block = 15; continue; }
                case 14:
                    i15 = ((int[]) o14)[i10];
                    i15 = i15 + i10;
                    ((int[]) o14)[i10] = i15;
                case 15:
                    i15 = bridge.Runtime.cmpl(Float.intBitsToFloat(i21), Float.intBitsToFloat(i17));
                    if (i15 <= 0) { block = 17; continue; }
                case 16:
                    i15 = ((int[]) o14)[i6];
                    i15 = i15 + i10;
                    ((int[]) o14)[i6] = i15;
                case 17:
                    i15 = bridge.Runtime.cmpl(Float.intBitsToFloat(i20), Float.intBitsToFloat(i17));
                    if (i15 <= 0) { block = 19; continue; }
                case 18:
                    i15 = 3;
                    i19 = ((int[]) o14)[i15];
                    i19 = i19 + 1;
                    ((int[]) o14)[i15] = i19;
                case 19:
                    i15 = bridge.Runtime.cmpg(Float.intBitsToFloat(i20), Float.intBitsToFloat(i17));
                    if (i15 >= 0) { block = 21; continue; }
                case 20:
                    i15 = 2;
                    i16 = ((int[]) o14)[i15];
                    i16 = i16 + 1;
                    ((int[]) o14)[i15] = i16;
                case 21:
                    i13 = i13 + 1;
                    block = 10; continue;
                case 22:
                    i13 = ((int[]) o14)[i6];
                    i15 = i13;
                    i13 = i6;
                case 23:
                    i6 = 4;
                    if (i10 >= i6) { block = 27; continue; }
                case 24:
                    i6 = ((int[]) o14)[i10];
                    if (i15 >= i6) { block = 26; continue; }
                case 25:
                    i15 = i6;
                    i13 = i10;
                case 26:
                    i10 = i10 + 1;
                    block = 23; continue;
                case 27:
                    i6 = 0;
                    o6 = null;
                case 28:
                    i10 = java.lang.reflect.Array.getLength(o2);
                    if (i6 >= i10) { block = 61; continue; }
                case 29:
                    o10 = ((Object[]) o2)[i6];
                    o10 = ((api.java.util.HashMap) o1).get(o10);
                    o10 = bridge.Runtime.cast(o10, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o10 != null) { block = 31; continue; }
                case 30:
                    o1 = arg1;
                    i15 = -1;
                    block = 60; continue;
                case 31:
                    i14 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o10).getFinalX());
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o10).getStartX());
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) - Float.intBitsToFloat(i15));
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o10).getFinalY());
                    i18 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o10).getStartY());
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) - Float.intBitsToFloat(i18));
                    if (i13 != 0) { block = 38; continue; }
                case 32:
                    i15 = bridge.Runtime.cmpl(Float.intBitsToFloat(i15), Float.intBitsToFloat(i17));
                    if (i15 <= 0) { block = 36; continue; }
                case 33:
                    i15 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectStrictMove;
                    if (i15 == 0) { block = 37; continue; }
                case 34:
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i14), Float.intBitsToFloat(i17));
                    if (i14 != 0) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    i1 = 3;
                    block = 53; continue;
                case 37:
                    i1 = 3;
                    block = 52; continue;
                case 38:
                    i1 = 1;
                    if (i13 != i1) { block = 43; continue; }
                case 39:
                    i15 = bridge.Runtime.cmpg(Float.intBitsToFloat(i15), Float.intBitsToFloat(i17));
                    if (i15 >= 0) { block = 36; continue; }
                case 40:
                    i15 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectStrictMove;
                    if (i15 == 0) { block = 37; continue; }
                case 41:
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i14), Float.intBitsToFloat(i17));
                    if (i14 != 0) { block = 36; continue; }
                case 42:
                    block = 37; continue;
                case 43:
                    i1 = 2;
                    if (i13 != i1) { block = 48; continue; }
                case 44:
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i14), Float.intBitsToFloat(i17));
                    if (i14 >= 0) { block = 36; continue; }
                case 45:
                    i14 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectStrictMove;
                    if (i14 == 0) { block = 37; continue; }
                case 46:
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i15), Float.intBitsToFloat(i17));
                    if (i14 != 0) { block = 36; continue; }
                case 47:
                    block = 37; continue;
                case 48:
                    i1 = 3;
                    if (i13 != i1) { block = 53; continue; }
                case 49:
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i14), Float.intBitsToFloat(i17));
                    if (i14 <= 0) { block = 53; continue; }
                case 50:
                    i14 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectStrictMove;
                    if (i14 == 0) { block = 30; continue; }
                case 51:
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i15), Float.intBitsToFloat(i17));
                    if (i14 != 0) { block = 53; continue; }
                case 52:
                    block = 30; continue;
                case 53:
                    i14 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).viewTransitionId;
                    i15 = -1;
                    if (i14 != i15) { block = 59; continue; }
                case 54:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o10).addKey(o3);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o10).addKey(o4);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o10).addKey(o5);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o10).addKey(o7);
                    i14 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectTranslationX;
                    if (i14 <= 0) { block = 56; continue; }
                case 55:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o10).addKey(o8);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o10).addKey(o11);
                case 56:
                    i14 = ((api.androidx.constraintlayout.helper.widget.MotionEffect) o0).motionEffectTranslationY;
                    if (i14 <= 0) { block = 58; continue; }
                case 57:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o10).addKey(o9);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o10).addKey(o12);
                case 58:
                    o1 = arg1;
                    block = 60; continue;
                case 59:
                    o1 = arg1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).applyViewTransition(i14, o10);
                case 60:
                    i6 = i6 + 1;
                    o1 = arg2;
                    block = 28; continue;
                case 61:
                    return;
            }
        }
    }
}
