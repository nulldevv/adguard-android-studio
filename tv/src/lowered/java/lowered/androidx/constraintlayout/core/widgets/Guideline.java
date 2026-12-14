package lowered.androidx.constraintlayout.core.widgets;

/** androidx.constraintlayout.core.widgets.Guideline */
public final class Guideline {
    public static final int HORIZONTAL = 0;
    public static final int RELATIVE_BEGIN = 1;
    public static final int RELATIVE_END = 2;
    public static final int RELATIVE_PERCENT = 0;
    public static final int RELATIVE_UNKNOWN = -1;
    public static final int VERTICAL = 1;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mAnchor;
    public int mMinimumPosition;
    public int mOrientation;
    public int mRelativeBegin;
    public int mRelativeEnd;
    public float mRelativePercent;
    public boolean resolved;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$init();
                    i0 = -1082130432;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent = Float.intBitsToFloat(i0);
                    i0 = -1;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin = i0;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd = i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation = i0;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mMinimumPosition = i0;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    ((api.java.util.ArrayList) o1).clear();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    o2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    ((api.java.util.ArrayList) o1).add(o2);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors;
                    i1 = java.lang.reflect.Array.getLength(o1);
                case 1:
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors;
                    o3 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    ((Object[]) o2)[i0] = o3;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** addToSolver(Landroidx/constraintlayout/core/LinearSystem;Z)V */
    public static void addToSolver(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).getAnchor(o0);
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).getAnchor(o1);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListDimensionBehaviors;
                    o2 = ((Object[]) o2)[i4];
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o2 != o5) { block = 5; continue; }
                case 4:
                    i2 = i3;
                    block = 6; continue;
                case 5:
                    i2 = i4;
                case 6:
                    i5 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    if (i5 != 0) { block = 12; continue; }
                case 7:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).getAnchor(o0);
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).getAnchor(o1);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    if (oA2 == null) { block = 10; continue; }
                case 8:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).mListDimensionBehaviors;
                    oA2 = ((Object[]) oA2)[i3];
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (oA2 != o2) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i3 = i4;
                case 11:
                    i2 = i3;
                case 12:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).resolved;
                    i3 = -1;
                    i5 = 5;
                    if (arg2 == 0) { block = 21; continue; }
                case 13:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).hasFinalValue();
                    if (arg2 == 0) { block = 21; continue; }
                case 14:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    oA2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(oA2);
                    o6 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).getFinalValue();
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, i6);
                    i6 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin;
                    if (i6 == i3) { block = 17; continue; }
                case 15:
                    if (i2 == 0) { block = 20; continue; }
                case 16:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o1);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addGreaterThan(o0, oA2, i4, i5);
                    block = 20; continue;
                case 17:
                    i6 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd;
                    if (i6 == i3) { block = 20; continue; }
                case 18:
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o1);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addGreaterThan(oA2, o0, i4, i5);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addGreaterThan(o1, oA2, i4, i5);
                case 20:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).resolved = i4;
                    return;
                case 21:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin;
                    i6 = 8;
                    if (arg2 == i3) { block = 24; continue; }
                case 22:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    oA2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(oA2);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                    i3 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i3, i6);
                    if (i2 == 0) { block = 29; continue; }
                case 23:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o1);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addGreaterThan(o0, oA2, i4, i5);
                    block = 29; continue;
                case 24:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd;
                    if (arg2 == i3) { block = 27; continue; }
                case 25:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    oA2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(oA2);
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o1);
                    i3 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd;
                    i3 = -i3;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o1, i3, i6);
                    if (i2 == 0) { block = 29; continue; }
                case 26:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addGreaterThan(oA2, o0, i4, i5);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addGreaterThan(o1, oA2, i4, i5);
                    block = 29; continue;
                case 27:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent);
                    i0 = -1082130432;
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i0));
                    if (arg2 == 0) { block = 29; continue; }
                case 28:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    oA2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(oA2);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent);
                    oA2 = api.androidx.constraintlayout.core.LinearSystem.createRowDimensionPercent(arg1, oA2, o0, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addConstraint(oA2);
                case 29:
                    return;
            }
        }
    }

    /** allowedInBarrier()Z */
    public static int allowedInBarrier(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** copy(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Ljava/util/HashMap;)V */
    public static void copy(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$parent$copy(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.Guideline.class);
        iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) arg1).mRelativePercent);
        ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent = Float.intBitsToFloat(iA2);
        iA2 = ((api.androidx.constraintlayout.core.widgets.Guideline) arg1).mRelativeBegin;
        ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Guideline) arg1).mRelativeEnd;
        ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd = iA2;
        iA1 = ((api.androidx.constraintlayout.core.widgets.Guideline) arg1).mOrientation;
        ((api.androidx.constraintlayout.core.widgets.Guideline) self).setOrientation(iA1);
        return;
    }

    /** cyclePosition()V */
    public static void cyclePosition(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).inferRelativePercentPosition();
                    block = 6; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent);
                    i2 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).inferRelativeEndPosition();
                    block = 6; continue;
                case 4:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).inferRelativeBeginPosition();
                case 6:
                    return;
            }
        }
    }

    /** getAnchor()Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public static Object getAnchor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
        return o0;
    }

    /** getAnchor(Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public static Object getAnchor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.Guideline$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 5; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    if (iA1 != 0) { block = 9; continue; }
                case 6:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    return arg1;
                case 7:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    if (iA1 != i0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    return arg1;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
        return i0;
    }

    /** getRelativeBegin()I */
    public static int getRelativeBegin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin;
        return i0;
    }

    /** getRelativeBehaviour()I */
    public static int getRelativeBehaviour(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent);
                    i1 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin;
                    i1 = -1;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    return i0;
                case 6:
                    return i1;
            }
        }
    }

    /** getRelativeEnd()I */
    public static int getRelativeEnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd;
        return i0;
    }

    /** getRelativePercent()F */
    public static float getRelativePercent(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent);
        return Float.intBitsToFloat(i0);
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Guideline";
        return o0;
    }

    /** inferRelativeBeginPosition()V */
    public static void inferRelativeBeginPosition(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getX();
                    i1 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getY();
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).setGuideBegin(i0);
                    return;
            }
        }
    }

    /** inferRelativeEndPosition()V */
    public static void inferRelativeEndPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getWidth();
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getX();
                    i0 = i0 - i1;
                    i1 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHeight();
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getY();
                    i0 = i0 - i1;
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).setGuideEnd(i0);
                    return;
            }
        }
    }

    /** inferRelativePercentPosition()V */
    public static void inferRelativePercentPosition(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getX();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i1 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getY();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getHeight();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).setGuidePercent(Float.intBitsToFloat(i0));
                    return;
            }
        }
    }

    /** isPercent()Z */
    public static int isPercent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent);
                    i1 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin;
                    i1 = -1;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** isResolvedHorizontally()Z */
    public static int isResolvedHorizontally(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).resolved;
        return i0;
    }

    /** isResolvedVertically()Z */
    public static int isResolvedVertically(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).resolved;
        return i0;
    }

    /** setFinalValue(I)V */
    public static void setFinalValue(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(arg1);
        arg1 = 1;
        ((api.androidx.constraintlayout.core.widgets.Guideline) self).resolved = arg1;
        return;
    }

    /** setGuideBegin(I)V */
    public static void setGuideBegin(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    i1 = -1082130432;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin = arg1;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd = i0;
                case 2:
                    return;
            }
        }
    }

    /** setGuideEnd(I)V */
    public static void setGuideEnd(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    i1 = -1082130432;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin = i0;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setGuidePercent(F)V */
    public static void setGuidePercent(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativePercent = Float.intBitsToFloat(bits1);
                    bits1 = -1;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeBegin = bits1;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mRelativeEnd = bits1;
                case 2:
                    return;
            }
        }
    }

    /** setGuidePercent(I)V */
    public static void setGuidePercent$2(Object self, int arg1) throws Throwable {
        int i0 = 0;
        arg1 = Float.floatToRawIntBits((float) arg1);
        i0 = 0x42c80000;
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
        ((api.androidx.constraintlayout.core.widgets.Guideline) self).setGuidePercent(Float.intBitsToFloat(arg1));
        return;
    }

    /** setMinimumPosition(I)V */
    public static void setMinimumPosition(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Guideline) self).mMinimumPosition = arg1;
        return;
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation = arg1;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    ((api.java.util.ArrayList) oA1).clear();
                    arg1 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    i0 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor = oA1;
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor = oA1;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    o0 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    ((api.java.util.ArrayList) oA1).add(o0);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors;
                    arg1 = java.lang.reflect.Array.getLength(oA1);
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (i0 >= arg1) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors;
                    o2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    ((Object[]) o1)[i0] = o2;
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** updateFromSolver(Landroidx/constraintlayout/core/LinearSystem;Z)V */
    public static void updateFromSolver(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mAnchor;
                    iA1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(oA2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.Guideline) self).mOrientation;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setX(iA1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setY(i1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setHeight(iA1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setWidth(i1);
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setX(i1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setY(iA1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setWidth(iA1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setHeight(i1);
                case 5:
                    return;
            }
        }
    }
}
