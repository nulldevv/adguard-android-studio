package lowered.androidx.constraintlayout.core.state;

/** WidgetFrame.java (androidx.constraintlayout.core.state.WidgetFrame) */
public final class WidgetFrame {
    public static final boolean OLD_SYSTEM = true;
    public static float phone_orientation;
    public float alpha;
    public int bottom;
    public float interpolatedPos;
    public int left;
    /** Ljava/util/HashMap; */
    public Object mCustom;
    public String name;
    public float pivotX;
    public float pivotY;
    public int right;
    public float rotationX;
    public float rotationY;
    public float rotationZ;
    public float scaleX;
    public float scaleY;
    public int top;
    public float translationX;
    public float translationY;
    public float translationZ;
    public int visibility;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object widget;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom = i1;
        i2 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).alpha = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).interpolatedPos = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).visibility = i1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom = o1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).name = o0;
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/state/WidgetFrame;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom = i1;
        i2 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).alpha = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).interpolatedPos = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).visibility = i1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom = o1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).name = o0;
        o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).widget;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget = o0;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).left;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left = i0;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).top;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top = i0;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).right;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right = i0;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).bottom;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom = i0;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).updateAttributes(arg1);
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right = i1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom = i1;
        i2 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).alpha = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).interpolatedPos = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).visibility = i1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom = o1;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).name = o0;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget = arg1;
        return;
    }

    /** add(Ljava/lang/StringBuilder;Ljava/lang/String;F)V */
    public static void add(Object arg1, Object arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits2));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ": ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(Float.intBitsToFloat(bits2));
                    arg2 = ",\n";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** add(Ljava/lang/StringBuilder;Ljava/lang/String;I)V */
    public static void add$2(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        arg2 = ": ";
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        ((api.java.lang.StringBuilder) arg1).append(arg3);
        arg2 = ",\n";
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        return;
    }

    /** interpolate(FFFF)F */
    public static float interpolate(float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits0));
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    bits0 = 0x7fc00000;
                    return Float.intBitsToFloat(bits0);
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    bits0 = bits2;
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    bits1 = bits2;
                case 7:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits1));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(bits3));
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** interpolate(IILandroidx/constraintlayout/core/state/WidgetFrame;Landroidx/constraintlayout/core/state/WidgetFrame;Landroidx/constraintlayout/core/state/WidgetFrame;Landroidx/constraintlayout/core/state/Transition;F)V */
    public static void interpolate$2(int arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, float arg7) throws Throwable {
        int bits6 = Float.floatToRawIntBits(arg7);
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o16 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    i1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = arg6;
                    i6 = bits6;
                    i7 = 0x42c80000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i6));
                    i8 = (int) Float.intBitsToFloat(i7);
                    i9 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o3).left;
                    i10 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o3).top;
                    i11 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o4).left;
                    i12 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o4).top;
                    i13 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o3).right;
                    i13 = i13 - i9;
                    i14 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o3).bottom;
                    i14 = i14 - i10;
                    i15 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o4).right;
                    i15 = i15 - i11;
                    i16 = i13;
                    i13 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o4).bottom;
                    i13 = i13 - i12;
                    i17 = i14;
                    i14 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o3).alpha);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).alpha);
                    i18 = i7;
                    i7 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o3).visibility;
                    i19 = 0x40000000;
                    i3 = 8;
                    if (i7 != i3) { block = 4; continue; }
                case 1:
                    i7 = Float.floatToRawIntBits((float) i9);
                    i9 = Float.floatToRawIntBits((float) i15);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i19));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i9));
                    i9 = (int) Float.intBitsToFloat(i7);
                    i7 = Float.floatToRawIntBits((float) i10);
                    i10 = Float.floatToRawIntBits((float) i13);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i19));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i10));
                    i10 = (int) Float.intBitsToFloat(i7);
                    i7 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i14));
                    i17 = i9;
                    if (i7 == 0) { block = 3; continue; }
                case 2:
                    i14 = i13;
                    i7 = i15;
                    i16 = 0;
                    o16 = null;
                    block = 5; continue;
                case 3:
                    i16 = i14;
                    i7 = i15;
                    i14 = i13;
                    block = 5; continue;
                case 4:
                    i7 = i16;
                    i16 = i14;
                    i14 = i17;
                    i17 = i9;
                case 5:
                    i9 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o4).visibility;
                    if (i9 != i3) { block = 8; continue; }
                case 6:
                    i3 = Float.floatToRawIntBits((float) i11);
                    i9 = Float.floatToRawIntBits((float) i7);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i19));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i9));
                    i11 = (int) Float.intBitsToFloat(i3);
                    i3 = Float.floatToRawIntBits((float) i12);
                    i9 = Float.floatToRawIntBits((float) i14);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i19));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i9));
                    i12 = (int) Float.intBitsToFloat(i3);
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    i15 = i7;
                    i13 = i14;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i6 = 0;
                    o6 = null;
                case 8:
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i16));
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    i3 = 0x3f800000;
                    block = 12; continue;
                case 11:
                    i3 = i16;
                case 12:
                    i16 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i3));
                    if (i16 != 0) { block = 15; continue; }
                case 13:
                    i16 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i16 == 0) { block = 15; continue; }
                case 14:
                    i6 = 0x3f800000;
                case 15:
                    o9 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).widget;
                    if (o9 == null) { block = 27; continue; }
                case 16:
                    i9 = ((api.androidx.constraintlayout.core.state.Transition) arg6).hasPositionKeyframes();
                    if (i9 == 0) { block = 27; continue; }
                case 17:
                    o9 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).widget;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).stringId;
                    o9 = ((api.androidx.constraintlayout.core.state.Transition) o5).findPreviousPosition(o9, i8);
                    i19 = i10;
                    o10 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).widget;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).stringId;
                    o5 = ((api.androidx.constraintlayout.core.state.Transition) o5).findNextPosition(o10, i8);
                    if (o9 != o5) { block = 19; continue; }
                case 18:
                    i5 = 0;
                    o5 = null;
                case 19:
                    if (o9 == null) { block = 21; continue; }
                case 20:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o9).x);
                    i10 = Float.floatToRawIntBits((float) i0);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i10));
                    i8 = (int) Float.intBitsToFloat(i8);
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o9).y);
                    i17 = i8;
                    i8 = Float.floatToRawIntBits((float) i1);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i8));
                    i10 = (int) Float.intBitsToFloat(i10);
                    i8 = ((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o9).frame;
                    i9 = i17;
                    block = 22; continue;
                case 21:
                    i8 = 0;
                    o8 = null;
                    i9 = i17;
                    i10 = i19;
                case 22:
                    if (o5 == null) { block = 24; continue; }
                case 23:
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o5).x);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i0));
                    i11 = (int) Float.intBitsToFloat(i11);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o5).y);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i12 = (int) Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o5).frame;
                    block = 25; continue;
                case 24:
                    i0 = 100;
                case 25:
                    i1 = Float.floatToRawIntBits((float) i8);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i18) - Float.intBitsToFloat(i1));
                    i0 = i0 - i8;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    o0 = arg4;
                case 26:
                    i5 = 0;
                    o5 = null;
                    block = 28; continue;
                case 27:
                    i19 = i10;
                    o0 = arg4;
                    i1 = bits6;
                    i9 = i17;
                    i10 = i19;
                    block = 26; continue;
                case 28:
                    o8 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).widget;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).widget = o8;
                    i8 = Float.floatToRawIntBits((float) i9);
                    i11 = i11 - i9;
                    i9 = Float.floatToRawIntBits((float) i11);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i1));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i9));
                    i8 = (int) Float.intBitsToFloat(i8);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).left = i8;
                    i9 = Float.floatToRawIntBits((float) i10);
                    i12 = i12 - i10;
                    i10 = Float.floatToRawIntBits((float) i12);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i10));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i9);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).top = i1;
                    i9 = bits6;
                    i10 = 0x3f800000;
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i9));
                    i7 = Float.floatToRawIntBits((float) i7);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i11));
                    i10 = Float.floatToRawIntBits((float) i15);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i9));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i10));
                    i7 = (int) Float.intBitsToFloat(i7);
                    i10 = Float.floatToRawIntBits((float) i14);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i10));
                    i10 = Float.floatToRawIntBits((float) i13);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i9));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i10));
                    i10 = (int) Float.intBitsToFloat(i11);
                    i8 = i8 + i7;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).right = i8;
                    i1 = i1 + i10;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).bottom = i1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).pivotX);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).pivotX);
                    i8 = 0x3f000000;
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).pivotX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).pivotY);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).pivotY);
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).pivotY = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationX);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).rotationX);
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i5), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).rotationX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationY);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).rotationY);
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i5), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).rotationY = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationZ);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).rotationZ);
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i5), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).rotationZ = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).scaleX);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).scaleX);
                    i8 = 0x3f800000;
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).scaleX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).scaleY);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).scaleY);
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).scaleY = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationX);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).translationX);
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i5), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).translationX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationY);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).translationY);
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i5), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).translationY = Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationZ);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o4).translationZ);
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i5), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).translationZ = Float.intBitsToFloat(i0);
                    i0 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.interpolate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i6), Float.intBitsToFloat(i0), Float.intBitsToFloat(i9)));
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).alpha = Float.intBitsToFloat(i0);
                    return;
            }
        }
    }

    /** addCustomColor(Ljava/lang/String;I)V */
    public static void addCustomColor(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 902;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).setCustomAttribute(arg1, i0, arg2);
        return;
    }

    /** addCustomFloat(Ljava/lang/String;F)V */
    public static void addCustomFloat(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        i0 = 901;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) self).setCustomAttribute(arg1, i0, Float.intBitsToFloat(bits2));
        return;
    }

    /** centerX()F */
    public static float centerX(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left;
        i1 = Float.floatToRawIntBits((float) i0);
        i2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right;
        i2 = i2 - i0;
        i0 = Float.floatToRawIntBits((float) i2);
        i2 = 0x40000000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i1);
    }

    /** centerY()F */
    public static float centerY(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top;
        i1 = Float.floatToRawIntBits((float) i0);
        i2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom;
        i2 = i2 - i0;
        i0 = Float.floatToRawIntBits((float) i2);
        i2 = 0x40000000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i1);
    }

    /** getCustomAttribute(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/CustomVariable; */
    public static Object getCustomAttribute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.CustomVariable.class);
        return arg1;
    }

    /** getCustomAttributeNames()Ljava/util/Set; */
    public static Object getCustomAttributeNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
        o0 = ((api.java.util.HashMap) o0).keySet();
        return o0;
    }

    /** getCustomColor(Ljava/lang/String;)I */
    public static int getCustomColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).getColorValue();
                    return iA1;
                case 2:
                    iA1 = -21880;
                    return iA1;
            }
        }
    }

    /** getCustomFloat(Ljava/lang/String;)F */
    public static float getCustomFloat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).getFloatValue());
                    return Float.intBitsToFloat(iA1);
                case 2:
                    iA1 = 0x7fc00000;
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** height()I */
    public static int height(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom;
        i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top;
        i0 = i0 - i1;
        i1 = 0;
        o1 = null;
        i0 = api.java.lang.Math.max(i1, i0);
        return i0;
    }

    /** isDefaultTransform()Z */
    public static int isDefaultTransform(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).alpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    return i0;
            }
        }
    }

    /** logv(Ljava/lang/String;)V */
    public static void logv(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i1 = 1;
                    o0 = ((Object[]) o0)[i1];
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ".(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ":";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ") ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.java.lang.StackTraceElement) o0).getMethodName();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i2 = ((api.java.lang.Object) self).$hashCode();
                    i2 = i2 % 1000;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "/";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i1 = i1 % 1000;
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 3; continue;
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "/NULL";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 3:
                    o2 = api.java.lang.System.out;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.PrintStream) o2).println(arg1);
                    return;
            }
        }
    }

    /** parseCustom(Landroidx/constraintlayout/core/parser/CLElement;)V */
    public static void parseCustom(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.parser.CLObject.class);
                    i0 = ((api.androidx.constraintlayout.core.parser.CLContainer) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.parser.CLContainer) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.parser.CLKey.class);
                    ((api.androidx.constraintlayout.core.parser.CLElement) o2).content();
                    o3 = ((api.androidx.constraintlayout.core.parser.CLKey) o2).getValue();
                    o4 = ((api.androidx.constraintlayout.core.parser.CLElement) o3).content();
                    o5 = "#[0-9a-fA-F]+";
                    i5 = ((api.java.lang.String) o4).matches(o5);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i3 = 1;
                    o3 = ((api.java.lang.String) o4).substring(i3);
                    i4 = 16;
                    i3 = api.java.lang.Integer.parseInt(o3, i4);
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) o2).content();
                    i4 = 902;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).setCustomAttribute(o2, i4, i3);
                    block = 7; continue;
                case 4:
                    i5 = (o3 instanceof api.androidx.constraintlayout.core.parser.CLNumber ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) o2).content();
                    i4 = 901;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) o3).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).setCustomAttribute(o2, i4, Float.intBitsToFloat(i3));
                    block = 7; continue;
                case 6:
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) o2).content();
                    i3 = 903;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).setCustomAttribute(o2, i3, o4);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** printCustomAttributes()V */
    public static void printCustomAttributes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i1 = 1;
                    o0 = ((Object[]) o0)[i1];
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ".(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ":";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ") ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.java.lang.StackTraceElement) o0).getMethodName();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i2 = ((api.java.lang.Object) self).$hashCode();
                    i2 = i2 % 1000;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "/";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i1 = i1 % 1000;
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "/NULL ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.java.lang.System.out;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    o2 = ((api.java.util.HashMap) o5).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    o2 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).$toString();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.io.PrintStream) o3).println(o2);
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** serialize(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).serialize(arg1, i0);
        return arg1;
    }

    /** serialize(Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder; */
    public static Object serialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "{\n";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "left";
                    i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left;
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, i1);
                    o0 = "top";
                    i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top;
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, i1);
                    o0 = "right";
                    i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right;
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, i1);
                    o0 = "bottom";
                    i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom;
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, i1);
                    o0 = "pivotX";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotX);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "pivotY";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotY);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "rotationX";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationX);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "rotationY";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationY);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "rotationZ";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationZ);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "translationX";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationX);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "translationY";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationY);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "translationZ";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationZ);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "scaleX";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleX);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "scaleY";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleY);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "alpha";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).alpha);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "visibility";
                    i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left;
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, i1);
                    o0 = "interpolatedPos";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) self).interpolatedPos);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                    o0 = "phone_orientation";
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.phone_orientation);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(i1));
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.state.WidgetFrame.phone_orientation);
                    api.androidx.constraintlayout.core.state.WidgetFrame.add(arg1, o0, Float.intBitsToFloat(arg2));
                case 4:
                    oA2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    arg2 = ((api.java.util.HashMap) oA2).size();
                    o0 = "}\n";
                    if (arg2 == 0) { block = 15; continue; }
                case 5:
                    oA2 = "custom : {\n";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    oA2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    oA2 = ((api.java.util.HashMap) oA2).keySet();
                    oA2 = ((api.java.util.Set) oA2).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) oA2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    o2 = ((api.java.util.HashMap) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).getType();
                    o3 = ",\n";
                    o4 = "\',\n";
                    o5 = "\'";
                    switch (i1) {
                        case 900: block = 13; continue;
                        case 901: block = 12; continue;
                        case 902: block = 11; continue;
                        case 903: block = 10; continue;
                        case 904: block = 9; continue;
                        case 905: block = 12; continue;
                    }
                case 8:
                    block = 6; continue;
                case 9:
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).getBooleanValue();
                    ((api.java.lang.StringBuilder) arg1).append$2(i1);
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    block = 6; continue;
                case 10:
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).getStringValue();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    block = 6; continue;
                case 11:
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).getIntegerValue();
                    o1 = api.androidx.constraintlayout.core.motion.CustomVariable.colorString(i1);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    block = 6; continue;
                case 12:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) o2).getFloatValue());
                    ((api.java.lang.StringBuilder) arg1).append(Float.intBitsToFloat(i1));
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    block = 6; continue;
                case 13:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).getIntegerValue();
                    ((api.java.lang.StringBuilder) arg1).append(i1);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    block = 6; continue;
                case 14:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 15:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
            }
        }
    }

    /** setCustomAttribute(Ljava/lang/String;IF)V */
    public static void setCustomAttribute(Object self, Object arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    arg1 = ((api.java.util.HashMap) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).setFloatValue(Float.intBitsToFloat(bits3));
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    o1 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).$init(arg1, arg2, Float.intBitsToFloat(bits3));
                    ((api.java.util.HashMap) o0).put(arg1, o1);
                case 3:
                    return;
            }
        }
    }

    /** setCustomAttribute(Ljava/lang/String;II)V */
    public static void setCustomAttribute$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    arg1 = ((api.java.util.HashMap) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).setIntValue(arg3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    o1 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).$init(arg1, arg2, arg3);
                    ((api.java.util.HashMap) o0).put(arg1, o1);
                case 3:
                    return;
            }
        }
    }

    /** setCustomAttribute(Ljava/lang/String;ILjava/lang/String;)V */
    public static void setCustomAttribute$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    arg1 = ((api.java.util.HashMap) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).setStringValue(arg3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    o1 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).$init(arg1, arg2, arg3);
                    ((api.java.util.HashMap) o0).put(arg1, o1);
                case 3:
                    return;
            }
        }
    }

    /** setCustomAttribute(Ljava/lang/String;IZ)V */
    public static void setCustomAttribute$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    arg1 = ((api.java.util.HashMap) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).setBooleanValue(arg3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    o1 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).$init$2(arg1, arg2, arg3);
                    ((api.java.util.HashMap) o0).put(arg1, o1);
                case 3:
                    return;
            }
        }
    }

    /** setValue(Ljava/lang/String;Landroidx/constraintlayout/core/parser/CLElement;)Z */
    public static int setValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    switch (i0) {
                        case -1881940865: block = 53; continue;
                        case -1383228885: block = 50; continue;
                        case -1349088399: block = 47; continue;
                        case -1249320806: block = 44; continue;
                        case -1249320805: block = 41; continue;
                        case -1249320804: block = 38; continue;
                        case -1225497657: block = 35; continue;
                        case -1225497656: block = 32; continue;
                        case -1225497655: block = 29; continue;
                        case -987906986: block = 26; continue;
                        case -987906985: block = 23; continue;
                        case -908189618: block = 20; continue;
                        case -908189617: block = 17; continue;
                        case 115029: block = 14; continue;
                        case 3317767: block = 11; continue;
                        case 92909918: block = 8; continue;
                        case 108511772: block = 5; continue;
                        case 642850769: block = 2; continue;
                    }
                case 1:
                    block = 56; continue;
                case 2:
                    o0 = "interpolatedPos";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 56; continue;
                case 4:
                    i3 = 17;
                    block = 56; continue;
                case 5:
                    o0 = "right";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 56; continue;
                case 7:
                    i3 = 16;
                    block = 56; continue;
                case 8:
                    o0 = "alpha";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 56; continue;
                case 10:
                    i3 = 15;
                    block = 56; continue;
                case 11:
                    o0 = "left";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 56; continue;
                case 13:
                    i3 = 14;
                    block = 56; continue;
                case 14:
                    o0 = "top";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 56; continue;
                case 16:
                    i3 = 13;
                    block = 56; continue;
                case 17:
                    o0 = "scaleY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 56; continue;
                case 19:
                    i3 = 12;
                    block = 56; continue;
                case 20:
                    o0 = "scaleX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 56; continue;
                case 22:
                    i3 = 11;
                    block = 56; continue;
                case 23:
                    o0 = "pivotY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 56; continue;
                case 25:
                    i3 = 10;
                    block = 56; continue;
                case 26:
                    o0 = "pivotX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    block = 56; continue;
                case 28:
                    i3 = 9;
                    block = 56; continue;
                case 29:
                    o0 = "translationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    block = 56; continue;
                case 31:
                    i3 = 8;
                    block = 56; continue;
                case 32:
                    o0 = "translationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 34; continue; }
                case 33:
                    block = 56; continue;
                case 34:
                    i3 = 7;
                    block = 56; continue;
                case 35:
                    o0 = "translationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    block = 56; continue;
                case 37:
                    i3 = 6;
                    block = 56; continue;
                case 38:
                    o0 = "rotationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 40; continue; }
                case 39:
                    block = 56; continue;
                case 40:
                    i3 = 5;
                    block = 56; continue;
                case 41:
                    o0 = "rotationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 43; continue; }
                case 42:
                    block = 56; continue;
                case 43:
                    i3 = 4;
                    block = 56; continue;
                case 44:
                    o0 = "rotationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 46; continue; }
                case 45:
                    block = 56; continue;
                case 46:
                    i3 = 3;
                    block = 56; continue;
                case 47:
                    o0 = "custom";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 49; continue; }
                case 48:
                    block = 56; continue;
                case 49:
                    i3 = 2;
                    block = 56; continue;
                case 50:
                    o0 = "bottom";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 52; continue; }
                case 51:
                    block = 56; continue;
                case 52:
                    i3 = i1;
                    block = 56; continue;
                case 53:
                    o0 = "phone_orientation";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 55; continue; }
                case 54:
                    block = 56; continue;
                case 55:
                    i3 = i2;
                case 56:
                    switch (i3) {
                        case 0: block = 75; continue;
                        case 1: block = 74; continue;
                        case 2: block = 73; continue;
                        case 3: block = 72; continue;
                        case 4: block = 71; continue;
                        case 5: block = 70; continue;
                        case 6: block = 69; continue;
                        case 7: block = 68; continue;
                        case 8: block = 67; continue;
                        case 9: block = 66; continue;
                        case 10: block = 65; continue;
                        case 11: block = 64; continue;
                        case 12: block = 63; continue;
                        case 13: block = 62; continue;
                        case 14: block = 61; continue;
                        case 15: block = 60; continue;
                        case 16: block = 59; continue;
                        case 17: block = 58; continue;
                    }
                case 57:
                    return i2;
                case 58:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).interpolatedPos = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 59:
                    iA1 = ((api.androidx.constraintlayout.core.parser.CLElement) arg2).getInt();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right = iA1;
                    block = 76; continue;
                case 60:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).alpha = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 61:
                    iA1 = ((api.androidx.constraintlayout.core.parser.CLElement) arg2).getInt();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left = iA1;
                    block = 76; continue;
                case 62:
                    iA1 = ((api.androidx.constraintlayout.core.parser.CLElement) arg2).getInt();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top = iA1;
                    block = 76; continue;
                case 63:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleY = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 64:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleX = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 65:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotY = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 66:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotX = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 67:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationZ = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 68:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationY = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 69:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationX = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 70:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationZ = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 71:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationY = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 72:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationX = Float.intBitsToFloat(iA1);
                    block = 76; continue;
                case 73:
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).parseCustom(arg2);
                    block = 76; continue;
                case 74:
                    iA1 = ((api.androidx.constraintlayout.core.parser.CLElement) arg2).getInt();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom = iA1;
                    block = 76; continue;
                case 75:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg2).getFloat());
                    api.androidx.constraintlayout.core.state.WidgetFrame.phone_orientation = Float.intBitsToFloat(iA1);
                case 76:
                    return i1;
            }
        }
    }

    /** update()Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object update(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getLeft();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left = i0;
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getTop();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).top = i0;
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getRight();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right = i0;
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getBottom();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).bottom = i0;
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).frame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).updateAttributes(o0);
                case 2:
                    return self;
            }
        }
    }

    /** update(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object update$2(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).widget = arg1;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).update();
                    return self;
            }
        }
    }

    /** updateAttributes(Landroidx/constraintlayout/core/state/WidgetFrame;)V */
    public static void updateAttributes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).pivotX);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).pivotY);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).pivotY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).rotationX);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).rotationY);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).rotationZ);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).rotationZ = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).translationX);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).translationY);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).translationZ);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).translationZ = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).scaleX);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).scaleY);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).scaleY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).alpha);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).alpha = Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).visibility;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) self).visibility = i0;
                    o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    ((api.java.util.HashMap) o0).clear();
                    arg1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).mCustom;
                    arg1 = ((api.java.util.HashMap) arg1).values();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    o1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).mCustom;
                    o2 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o0).getName();
                    o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o0).copy();
                    ((api.java.util.HashMap) o1).put(o2, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** width()I */
    public static int width(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).right;
        i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) self).left;
        i0 = i0 - i1;
        i1 = 0;
        o1 = null;
        i0 = api.java.lang.Math.max(i1, i0);
        return i0;
    }
}
