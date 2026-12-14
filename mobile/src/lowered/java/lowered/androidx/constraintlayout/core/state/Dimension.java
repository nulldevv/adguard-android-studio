package lowered.androidx.constraintlayout.core.state;

/** androidx.constraintlayout.core.state.Dimension */
public final class Dimension {
    /** Ljava/lang/Object; */
    public static Object FIXED_DIMENSION;
    /** Ljava/lang/Object; */
    public static Object PARENT_DIMENSION;
    /** Ljava/lang/Object; */
    public static Object PERCENT_DIMENSION;
    /** Ljava/lang/Object; */
    public static Object RATIO_DIMENSION;
    /** Ljava/lang/Object; */
    public static Object SPREAD_DIMENSION;
    /** Ljava/lang/Object; */
    public static Object WRAP_DIMENSION;
    public int WRAP_CONTENT;
    /** Ljava/lang/Object; */
    public Object mInitialValue;
    public boolean mIsSuggested;
    public int mMax;
    public int mMin;
    public float mPercent;
    public String mRatioString;
    public int mValue;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.constraintlayout.core.state.Dimension.FIXED_DIMENSION = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.constraintlayout.core.state.Dimension.SPREAD_DIMENSION = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.constraintlayout.core.state.Dimension.PARENT_DIMENSION = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.constraintlayout.core.state.Dimension.PERCENT_DIMENSION = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.constraintlayout.core.state.Dimension.RATIO_DIMENSION = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2;
        ((api.androidx.constraintlayout.core.state.Dimension) self).WRAP_CONTENT = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mMin = i0;
        i1 = 0x7fffffff;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mMax = i1;
        i1 = 0x3f800000;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mPercent = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.state.Dimension) self).mValue = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mRatioString = o1;
        o1 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue = o1;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mIsSuggested = i0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2;
        ((api.androidx.constraintlayout.core.state.Dimension) self).WRAP_CONTENT = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mMin = i0;
        i1 = 0x7fffffff;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mMax = i1;
        i1 = 0x3f800000;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mPercent = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.state.Dimension) self).mValue = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mRatioString = o1;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mIsSuggested = i0;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue = arg1;
        return;
    }

    /** Fixed(I)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Fixed(int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        o1 = api.androidx.constraintlayout.core.state.Dimension.FIXED_DIMENSION;
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init(o1);
        ((api.androidx.constraintlayout.core.state.Dimension) o0).fixed(arg1);
        return o0;
    }

    /** Fixed(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Fixed$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        o1 = api.androidx.constraintlayout.core.state.Dimension.FIXED_DIMENSION;
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init(o1);
        ((api.androidx.constraintlayout.core.state.Dimension) o0).fixed(arg1);
        return o0;
    }

    /** Parent()Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Parent() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        o1 = api.androidx.constraintlayout.core.state.Dimension.PARENT_DIMENSION;
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init(o1);
        return o0;
    }

    /** Percent(Ljava/lang/Object;F)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Percent(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        o1 = api.androidx.constraintlayout.core.state.Dimension.PERCENT_DIMENSION;
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init(o1);
        ((api.androidx.constraintlayout.core.state.Dimension) o0).percent(arg1, Float.intBitsToFloat(bits1));
        return o0;
    }

    /** Ratio(Ljava/lang/String;)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Ratio(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        o1 = api.androidx.constraintlayout.core.state.Dimension.RATIO_DIMENSION;
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init(o1);
        ((api.androidx.constraintlayout.core.state.Dimension) o0).ratio(arg1);
        return o0;
    }

    /** Spread()Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Spread() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        o1 = api.androidx.constraintlayout.core.state.Dimension.SPREAD_DIMENSION;
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init(o1);
        return o0;
    }

    /** Suggested(I)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Suggested(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init();
        ((api.androidx.constraintlayout.core.state.Dimension) o0).suggested(arg1);
        return o0;
    }

    /** Suggested(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Suggested$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init();
        ((api.androidx.constraintlayout.core.state.Dimension) o0).suggested(arg1);
        return o0;
    }

    /** Wrap()Landroidx/constraintlayout/core/state/Dimension; */
    public static Object Wrap() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension.$allocate();
        o1 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
        ((api.androidx.constraintlayout.core.state.Dimension) o0).$init(o1);
        return o0;
    }

    /** apply(Landroidx/constraintlayout/core/state/State;Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)V */
    public static void apply(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mRatioString;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setDimensionRatio(arg1);
                case 2:
                    iA1 = 0x7fffffff;
                    i0 = 2;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg3 != 0) { block = 20; continue; }
                case 3:
                    arg3 = ((api.androidx.constraintlayout.core.state.Dimension) self).mIsSuggested;
                    if (arg3 == 0) { block = 10; continue; }
                case 4:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHorizontalDimensionBehaviour(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue;
                    oA3 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
                    if (arg1 != oA3) { block = 6; continue; }
                case 5:
                    i0 = i1;
                    block = 9; continue;
                case 6:
                    oA3 = api.androidx.constraintlayout.core.state.Dimension.PERCENT_DIMENSION;
                    if (arg1 != oA3) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i2;
                case 9:
                    iA1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMin;
                    arg3 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMax;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.Dimension) self).mPercent);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHorizontalMatchStyle(i0, iA1, arg3, Float.intBitsToFloat(i1));
                    block = 37; continue;
                case 10:
                    arg3 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMin;
                    if (arg3 <= 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setMinWidth(arg3);
                case 12:
                    arg3 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMax;
                    if (arg3 >= iA1) { block = 14; continue; }
                case 13:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setMaxWidth(arg3);
                case 14:
                    arg1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue;
                    oA3 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
                    if (arg1 != oA3) { block = 16; continue; }
                case 15:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHorizontalDimensionBehaviour(arg1);
                    block = 37; continue;
                case 16:
                    oA3 = api.androidx.constraintlayout.core.state.Dimension.PARENT_DIMENSION;
                    if (arg1 != oA3) { block = 18; continue; }
                case 17:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHorizontalDimensionBehaviour(arg1);
                    block = 37; continue;
                case 18:
                    if (arg1 != null) { block = 37; continue; }
                case 19:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHorizontalDimensionBehaviour(arg1);
                    iA1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mValue;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setWidth(iA1);
                    block = 37; continue;
                case 20:
                    arg3 = ((api.androidx.constraintlayout.core.state.Dimension) self).mIsSuggested;
                    if (arg3 == 0) { block = 27; continue; }
                case 21:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setVerticalDimensionBehaviour(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue;
                    oA3 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
                    if (arg1 != oA3) { block = 23; continue; }
                case 22:
                    i0 = i1;
                    block = 26; continue;
                case 23:
                    oA3 = api.androidx.constraintlayout.core.state.Dimension.PERCENT_DIMENSION;
                    if (arg1 != oA3) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i0 = i2;
                case 26:
                    iA1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMin;
                    arg3 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMax;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.Dimension) self).mPercent);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setVerticalMatchStyle(i0, iA1, arg3, Float.intBitsToFloat(i1));
                    block = 37; continue;
                case 27:
                    arg3 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMin;
                    if (arg3 <= 0) { block = 29; continue; }
                case 28:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setMinHeight(arg3);
                case 29:
                    arg3 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMax;
                    if (arg3 >= iA1) { block = 31; continue; }
                case 30:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setMaxHeight(arg3);
                case 31:
                    arg1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue;
                    oA3 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
                    if (arg1 != oA3) { block = 33; continue; }
                case 32:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setVerticalDimensionBehaviour(arg1);
                    block = 37; continue;
                case 33:
                    oA3 = api.androidx.constraintlayout.core.state.Dimension.PARENT_DIMENSION;
                    if (arg1 != oA3) { block = 35; continue; }
                case 34:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setVerticalDimensionBehaviour(arg1);
                    block = 37; continue;
                case 35:
                    if (arg1 != null) { block = 37; continue; }
                case 36:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setVerticalDimensionBehaviour(arg1);
                    iA1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mValue;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHeight(iA1);
                case 37:
                    return;
            }
        }
    }

    /** equalsFixedValue(I)Z */
    public static int equalsFixedValue(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.state.Dimension) self).mValue;
                    if (i0 != arg1) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    return arg1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** fixed(I)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object fixed(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue = o0;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mValue = arg1;
        return self;
    }

    /** fixed(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object fixed$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue = arg1;
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.androidx.constraintlayout.core.state.Dimension) self).mValue = iA1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** getValue()I */
    public static int getValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.state.Dimension) self).mValue;
        return i0;
    }

    /** max(I)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object max(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.state.Dimension) self).mMax;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.state.Dimension) self).mMax = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** max(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object max$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.constraintlayout.core.state.Dimension) self).mIsSuggested;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue = o0;
                    iA1 = 0x7fffffff;
                    ((api.androidx.constraintlayout.core.state.Dimension) self).mMax = iA1;
                case 3:
                    return self;
            }
        }
    }

    /** min(I)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object min(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.state.Dimension) self).mMin = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** min(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object min$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = -2;
                    ((api.androidx.constraintlayout.core.state.Dimension) self).mMin = iA1;
                case 2:
                    return self;
            }
        }
    }

    /** percent(Ljava/lang/Object;F)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object percent(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.core.state.Dimension) self).mPercent = Float.intBitsToFloat(bits2);
        return self;
    }

    /** ratio(Ljava/lang/String;)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object ratio(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.Dimension) self).mRatioString = arg1;
        return self;
    }

    /** setValue(I)V */
    public static void setValue(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mIsSuggested = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue = o0;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mValue = arg1;
        return;
    }

    /** suggested(I)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object suggested(Object self, int arg1) throws Throwable {
        arg1 = 1;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mIsSuggested = arg1;
        return self;
    }

    /** suggested(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/Dimension; */
    public static Object suggested$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mInitialValue = arg1;
        iA1 = 1;
        ((api.androidx.constraintlayout.core.state.Dimension) self).mIsSuggested = iA1;
        return self;
    }
}
