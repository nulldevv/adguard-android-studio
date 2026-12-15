package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** HorizontalWidgetRun.java (androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) */
public final class HorizontalWidgetRun {
    /** [I */
    public static int[] tempDimensions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 2;
        o0 = new int[i0];
        api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions = o0;
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).$init(arg1);
        arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.LEFT;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).type = o0;
        arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.RIGHT;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).type = o0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation = iA1;
        return;
    }

    /** computeInsetRatio([IIIIIFI)V */
    public static void computeInsetRatio(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, float arg6, int arg7) throws Throwable {
        int bits6 = Float.floatToRawIntBits(arg6);
        Object oA4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 - arg2;
                    arg5 = arg5 - arg4;
                    arg2 = -1;
                    arg4 = 0;
                    oA4 = null;
                    i0 = 0x3f000000;
                    i1 = 1;
                    if (arg7 == arg2) { block = 6; continue; }
                case 1:
                    if (arg7 == 0) { block = 5; continue; }
                case 2:
                    if (arg7 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    arg2 = Float.floatToRawIntBits((float) arg3);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(bits6));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i0));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    ((int[]) arg1)[arg4] = arg3;
                    ((int[]) arg1)[i1] = arg2;
                    block = 10; continue;
                case 5:
                    arg2 = Float.floatToRawIntBits((float) arg5);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(bits6));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i0));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    ((int[]) arg1)[arg4] = arg2;
                    ((int[]) arg1)[i1] = arg5;
                    block = 10; continue;
                case 6:
                    arg2 = Float.floatToRawIntBits((float) arg5);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(bits6));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i0));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    arg7 = Float.floatToRawIntBits((float) arg3);
                    arg7 = Float.floatToRawIntBits(Float.intBitsToFloat(arg7) / Float.intBitsToFloat(bits6));
                    arg7 = Float.floatToRawIntBits(Float.intBitsToFloat(arg7) + Float.intBitsToFloat(i0));
                    bits6 = (int) Float.intBitsToFloat(arg7);
                    if (arg2 > arg3) { block = 8; continue; }
                case 7:
                    ((int[]) arg1)[arg4] = arg2;
                    ((int[]) arg1)[i1] = arg5;
                    block = 10; continue;
                case 8:
                    if (bits6 > arg5) { block = 10; continue; }
                case 9:
                    ((int[]) arg1)[arg4] = arg3;
                    ((int[]) arg1)[i1] = bits6;
                case 10:
                    return;
            }
        }
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).measured;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o1).resolve(i0);
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHorizontalDimensionBehaviour();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior = o0;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 == o1) { block = 16; continue; }
                case 4:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o0 != o1) { block = 9; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHorizontalDimensionBehaviour();
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o2 == o3) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHorizontalDimensionBehaviour();
                    if (o2 != o1) { block = 9; continue; }
                case 8:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getWidth();
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mLeft;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i1 = i1 - i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mRight;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i1 = i1 - i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).start;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mLeft;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o2, o3, i4);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mRight;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i3 = -i3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o2, o0, i3);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    return;
                case 9:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o0 != o1) { block = 16; continue; }
                case 10:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    block = 16; continue;
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o0 != o1) { block = 16; continue; }
                case 12:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHorizontalDimensionBehaviour();
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o2 == o3) { block = 15; continue; }
                case 14:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHorizontalDimensionBehaviour();
                    if (o2 != o1) { block = 16; continue; }
                case 15:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).start;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mLeft;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o2, i3);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mRight;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    return;
                case 16:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 37; continue; }
                case 17:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).measured;
                    if (i4 == 0) { block = 37; continue; }
                case 18:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o4 = ((Object[]) o0)[i2];
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mTarget;
                    if (o5 == null) { block = 27; continue; }
                case 19:
                    o6 = ((Object[]) o0)[i3];
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o6 == null) { block = 27; continue; }
                case 20:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).isInHorizontalChain();
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i2];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i3];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i1 = -i1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    block = 69; continue;
                case 22:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o0 = ((Object[]) o0)[i2];
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mListAnchors;
                    o2 = ((Object[]) o4)[i2];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                case 24:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o0 = ((Object[]) o0)[i3];
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0);
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i3];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                case 26:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i3;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i3;
                    block = 69; continue;
                case 27:
                    if (o5 == null) { block = 30; continue; }
                case 28:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o4);
                    if (o0 == null) { block = 69; continue; }
                case 29:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mListAnchors;
                    o2 = ((Object[]) o3)[i2];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    block = 69; continue;
                case 30:
                    o0 = ((Object[]) o0)[i3];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o2 == null) { block = 33; continue; }
                case 31:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0);
                    if (o0 == null) { block = 69; continue; }
                case 32:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i3];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    block = 69; continue;
                case 33:
                    i0 = (o1 instanceof api.androidx.constraintlayout.core.widgets.Helper ? 1 : 0);
                    if (i0 != 0) { block = 69; continue; }
                case 34:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getParent();
                    if (o0 == null) { block = 69; continue; }
                case 35:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o0 != null) { block = 69; continue; }
                case 36:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getX();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    block = 69; continue;
                case 37:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o1 != o4) { block = 51; continue; }
                case 38:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintDefaultWidth;
                    i5 = 2;
                    if (i4 == i5) { block = 48; continue; }
                case 39:
                    i5 = 3;
                    if (i4 == i5) { block = 41; continue; }
                case 40:
                    block = 51; continue;
                case 41:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintDefaultHeight;
                    if (i4 != i5) { block = 47; continue; }
                case 42:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).updateDelegate = self;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).updateDelegate = self;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).updateDelegate = self;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).updateDelegate = self;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).updateDelegate = self;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).isInVerticalChain();
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).updateDelegate = self;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    ((api.java.util.List) o1).add(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    block = 51; continue;
                case 44:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).isInHorizontalChain();
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    ((api.java.util.List) o0).add(o1);
                    block = 51; continue;
                case 46:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    block = 51; continue;
                case 47:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i3;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    block = 51; continue;
                case 48:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getParent();
                    if (o0 != null) { block = 50; continue; }
                case 49:
                    block = 51; continue;
                case 50:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    ((api.java.util.List) o1).add(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i3;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.java.util.List) o0).add(o1);
                case 51:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o4 = ((Object[]) o1)[i2];
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mTarget;
                    if (o5 == null) { block = 60; continue; }
                case 52:
                    o6 = ((Object[]) o1)[i3];
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o6 == null) { block = 60; continue; }
                case 53:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).isInHorizontalChain();
                    if (i0 == 0) { block = 55; continue; }
                case 54:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i2];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i3];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i1 = -i1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    block = 69; continue;
                case 55:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o0 = ((Object[]) o0)[i2];
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i3];
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o1);
                    if (o0 == null) { block = 57; continue; }
                case 56:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).addDependency(self);
                case 57:
                    if (o1 == null) { block = 59; continue; }
                case 58:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).addDependency(self);
                case 59:
                    o0 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.CENTER;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).mRunType = o0;
                    block = 69; continue;
                case 60:
                    if (o5 == null) { block = 63; continue; }
                case 61:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o4);
                    if (o0 == null) { block = 69; continue; }
                case 62:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mListAnchors;
                    o2 = ((Object[]) o4)[i2];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i3, o2);
                    block = 69; continue;
                case 63:
                    o1 = ((Object[]) o1)[i3];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o2 == null) { block = 66; continue; }
                case 64:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o1);
                    if (o0 == null) { block = 69; continue; }
                case 65:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i3];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    i2 = -1;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2, o3);
                    block = 69; continue;
                case 66:
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Helper ? 1 : 0);
                    if (i1 != 0) { block = 69; continue; }
                case 67:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    if (o0 == null) { block = 69; continue; }
                case 68:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getX();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i3, o2);
                case 69:
                    return;
            }
        }
    }

    /** applyToWidget()V */
    public static void applyToWidget(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setX(i0);
                case 2:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).runGroup = o0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).clear();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).resolved = i0;
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).resolved = i0;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).clear();
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).clear();
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
        return;
    }

    /** supportsWrapComputation()Z */
    public static int supportsWrapComputation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    i2 = 1;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultWidth;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    return i2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "HorizontalRun ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getDebugName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** update(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void update(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o10 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o0 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun$1.$SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).mRunType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 2;
                    i2 = 3;
                    i9 = 1;
                    i10 = 0;
                    o10 = null;
                    if (i0 == i9) { block = 6; continue; }
                case 1:
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLeft;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o3 = arg1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).updateRunCenter(o3, o1, o0, i10);
                    return;
                case 5:
                    o3 = arg1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).updateRunEnd(arg1);
                    block = 7; continue;
                case 6:
                    o3 = arg1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).updateRunStart(arg1);
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    i11 = 0x3f000000;
                    if (i0 != 0) { block = 97; continue; }
                case 8:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimensionBehavior;
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o3) { block = 97; continue; }
                case 9:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultWidth;
                    if (i3 == i1) { block = 94; continue; }
                case 10:
                    if (i3 == i2) { block = 12; continue; }
                case 11:
                    block = 97; continue;
                case 12:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultHeight;
                    i3 = -1;
                    if (i1 == 0) { block = 25; continue; }
                case 13:
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    block = 25; continue;
                case 15:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatioSide();
                    if (i0 == i3) { block = 23; continue; }
                case 16:
                    if (i0 == 0) { block = 22; continue; }
                case 17:
                    if (i0 == i9) { block = 19; continue; }
                case 18:
                    i0 = i10;
                    block = 24; continue;
                case 19:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                case 20:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                case 21:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i11));
                    i0 = (int) Float.intBitsToFloat(i1);
                    block = 24; continue;
                case 22:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    block = 21; continue;
                case 23:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    block = 20; continue;
                case 24:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o1).resolve(i0);
                    block = 97; continue;
                case 25:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o12 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    o13 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLeft;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    i1 = i9;
                    block = 28; continue;
                case 27:
                    i1 = i10;
                case 28:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mTop;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 == null) { block = 30; continue; }
                case 29:
                    i2 = i9;
                    block = 31; continue;
                case 30:
                    i2 = i10;
                case 31:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mTarget;
                    if (o4 == null) { block = 33; continue; }
                case 32:
                    i4 = i9;
                    block = 34; continue;
                case 33:
                    i4 = i10;
                case 34:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    if (o5 == null) { block = 36; continue; }
                case 35:
                    i5 = i9;
                    block = 37; continue;
                case 36:
                    i5 = i10;
                case 37:
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatioSide();
                    if (i1 == 0) { block = 62; continue; }
                case 38:
                    if (i2 == 0) { block = 62; continue; }
                case 39:
                    if (i4 == 0) { block = 62; continue; }
                case 40:
                    if (i5 == 0) { block = 62; continue; }
                case 41:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).resolved;
                    if (i0 == 0) { block = 48; continue; }
                case 42:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).resolved;
                    if (i0 == 0) { block = 48; continue; }
                case 43:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).readyToSolve;
                    if (i1 == 0) { block = 47; continue; }
                case 44:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).readyToSolve;
                    if (i1 != 0) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i2 = i0 + i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i3 = i0 - i1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).value;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).margin;
                    i4 = i0 + i1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).value;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).margin;
                    i5 = i0 - i1;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    o0 = self;
                    i6 = i15;
                    i7 = i14;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o0).computeInsetRatio(o1, i2, i3, i4, i5, Float.intBitsToFloat(i6), i7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    i1 = ((int[]) o1)[i10];
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    i1 = ((int[]) o1)[i9];
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                case 47:
                    return;
                case 48:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i1 == 0) { block = 55; continue; }
                case 49:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i2 == 0) { block = 55; continue; }
                case 50:
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).readyToSolve;
                    if (i2 == 0) { block = 54; continue; }
                case 51:
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).readyToSolve;
                    if (i2 != 0) { block = 53; continue; }
                case 52:
                    block = 54; continue;
                case 53:
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin;
                    i2 = i2 + i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i3 = i0 - i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).margin;
                    i4 = i0 + i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).margin;
                    i5 = i0 - i1;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    o0 = self;
                    i6 = i15;
                    i7 = i14;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o0).computeInsetRatio(o1, i2, i3, i4, i5, Float.intBitsToFloat(i6), i7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    i1 = ((int[]) o1)[i10];
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    i1 = ((int[]) o1)[i9];
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    block = 55; continue;
                case 54:
                    return;
                case 55:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).readyToSolve;
                    if (i1 == 0) { block = 61; continue; }
                case 56:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).readyToSolve;
                    if (i1 == 0) { block = 61; continue; }
                case 57:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).readyToSolve;
                    if (i1 == 0) { block = 61; continue; }
                case 58:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).readyToSolve;
                    if (i1 != 0) { block = 60; continue; }
                case 59:
                    block = 61; continue;
                case 60:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i2 = i0 + i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i3 = i0 - i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).margin;
                    i4 = i0 + i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).margin;
                    i5 = i0 - i1;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    o0 = self;
                    i6 = i15;
                    i7 = i14;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o0).computeInsetRatio(o1, i2, i3, i4, i5, Float.intBitsToFloat(i6), i7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    i1 = ((int[]) o1)[i10];
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.tempDimensions;
                    i1 = ((int[]) o1)[i9];
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    block = 97; continue;
                case 61:
                    return;
                case 62:
                    if (i1 == 0) { block = 78; continue; }
                case 63:
                    if (i4 == 0) { block = 78; continue; }
                case 64:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).readyToSolve;
                    if (i0 == 0) { block = 77; continue; }
                case 65:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).readyToSolve;
                    if (i0 != 0) { block = 67; continue; }
                case 66:
                    block = 77; continue;
                case 67:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    o1 = ((api.java.util.List) o1).get(i10);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    i1 = i1 + i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).targets;
                    o2 = ((api.java.util.List) o2).get(i10);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).margin;
                    i2 = i2 - i4;
                    if (i14 == i3) { block = 74; continue; }
                case 68:
                    if (i14 == 0) { block = 74; continue; }
                case 69:
                    if (i14 == i9) { block = 71; continue; }
                case 70:
                    block = 97; continue;
                case 71:
                    i2 = i2 - i1;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).getLimitedDimension(i2, i10);
                    i2 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i11));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).getLimitedDimension(i2, i9);
                    if (i2 == i3) { block = 73; continue; }
                case 72:
                    i1 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i11));
                    i1 = (int) Float.intBitsToFloat(i1);
                case 73:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i3);
                    block = 97; continue;
                case 74:
                    i2 = i2 - i1;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).getLimitedDimension(i2, i10);
                    i2 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i11));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).getLimitedDimension(i2, i9);
                    if (i2 == i3) { block = 76; continue; }
                case 75:
                    i1 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i11));
                    i1 = (int) Float.intBitsToFloat(i1);
                case 76:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i3);
                    block = 97; continue;
                case 77:
                    return;
                case 78:
                    if (i2 == 0) { block = 97; continue; }
                case 79:
                    if (i5 == 0) { block = 97; continue; }
                case 80:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).readyToSolve;
                    if (i0 == 0) { block = 93; continue; }
                case 81:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).readyToSolve;
                    if (i0 != 0) { block = 83; continue; }
                case 82:
                    block = 93; continue;
                case 83:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).targets;
                    o1 = ((api.java.util.List) o1).get(i10);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).margin;
                    i1 = i1 + i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).targets;
                    o2 = ((api.java.util.List) o2).get(i10);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o13).margin;
                    i2 = i2 - i4;
                    if (i14 == i3) { block = 90; continue; }
                case 84:
                    if (i14 == 0) { block = 87; continue; }
                case 85:
                    if (i14 == i9) { block = 90; continue; }
                case 86:
                    block = 97; continue;
                case 87:
                    i2 = i2 - i1;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).getLimitedDimension(i2, i9);
                    i2 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i11));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).getLimitedDimension(i2, i10);
                    if (i2 == i3) { block = 89; continue; }
                case 88:
                    i1 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i11));
                    i1 = (int) Float.intBitsToFloat(i1);
                case 89:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i3);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    block = 97; continue;
                case 90:
                    i2 = i2 - i1;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).getLimitedDimension(i2, i9);
                    i2 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i11));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).getLimitedDimension(i2, i10);
                    if (i2 == i3) { block = 92; continue; }
                case 91:
                    i1 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i11));
                    i1 = (int) Float.intBitsToFloat(i1);
                case 92:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i3);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    block = 97; continue;
                case 93:
                    return;
                case 94:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    if (o0 == null) { block = 97; continue; }
                case 95:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i1 == 0) { block = 97; continue; }
                case 96:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintPercentWidth);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i11));
                    i0 = (int) Float.intBitsToFloat(i0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o1).resolve(i0);
                case 97:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).readyToSolve;
                    if (i1 == 0) { block = 122; continue; }
                case 98:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).readyToSolve;
                    if (i2 != 0) { block = 100; continue; }
                case 99:
                    block = 122; continue;
                case 100:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 == 0) { block = 104; continue; }
                case 101:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i0 == 0) { block = 104; continue; }
                case 102:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 == 0) { block = 104; continue; }
                case 103:
                    return;
                case 104:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 != 0) { block = 109; continue; }
                case 105:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o1) { block = 109; continue; }
                case 106:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultWidth;
                    if (i1 != 0) { block = 109; continue; }
                case 107:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).isInHorizontalChain();
                    if (i0 != 0) { block = 109; continue; }
                case 108:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    o1 = ((api.java.util.List) o1).get(i10);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    i0 = i0 + i3;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).margin;
                    i1 = i1 + i3;
                    i3 = i1 - i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolve(i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolve(i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i3);
                    return;
                case 109:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 != 0) { block = 117; continue; }
                case 110:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o1) { block = 117; continue; }
                case 111:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).matchConstraintsType;
                    if (i0 != i9) { block = 117; continue; }
                case 112:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 117; continue; }
                case 113:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 117; continue; }
                case 114:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    o1 = ((api.java.util.List) o1).get(i10);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    i0 = i0 + i2;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    i1 = i1 + i2;
                    i1 = i1 - i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).wrapValue;
                    i0 = api.java.lang.Math.min(i1, i0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintMaxWidth;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintMinWidth;
                    i0 = api.java.lang.Math.max(i1, i0);
                    if (i2 <= 0) { block = 116; continue; }
                case 115:
                    i0 = api.java.lang.Math.min(i2, i0);
                case 116:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o1).resolve(i0);
                case 117:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 != 0) { block = 119; continue; }
                case 118:
                    return;
                case 119:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    o1 = ((api.java.util.List) o1).get(i10);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).margin;
                    i2 = i2 + i3;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).margin;
                    i3 = i3 + i4;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getHorizontalBiasPercent());
                    if (o0 != o1) { block = 121; continue; }
                case 120:
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    i4 = i11;
                case 121:
                    i3 = i3 - i2;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i3 = i3 - i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i1 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i11));
                    i2 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolve(i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    i1 = i1 + i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolve(i1);
                case 122:
                    return;
            }
        }
    }
}
