package lowered.androidx.constraintlayout.motion.widget;

/** MotionLayout.java (androidx.constraintlayout.motion.widget.MotionLayout$Model) */
public final class MotionLayout$Model {
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object mEnd;
    public int mEndId;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public Object mLayoutEnd;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public Object mLayoutStart;
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object mStart;
    public int mStartId;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object this$0;

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart = arg1;
        arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mStart = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mEnd = arg1;
        return;
    }

    /** debugLayout(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void debugLayout(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getCompanionWidget();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o0 = api.androidx.constraintlayout.motion.widget.Debug.getName(o0);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "  ========= ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "MotionLayout";
                    api.android.util.Log.v(o2, o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg2).getChildren();
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 16; continue; }
                case 2:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = "[";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o5 = "] ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o5 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg2).getChildren();
                    o5 = ((api.java.util.ArrayList) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mTop;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    o8 = "_";
                    if (o7 == null) { block = 4; continue; }
                case 3:
                    o7 = "T";
                    block = 5; continue;
                case 4:
                    o7 = o8;
                case 5:
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mBottom;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o6 == null) { block = 7; continue; }
                case 6:
                    o6 = "B";
                    block = 8; continue;
                case 7:
                    o6 = o8;
                case 8:
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mLeft;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o6 == null) { block = 10; continue; }
                case 9:
                    o6 = "L";
                    block = 11; continue;
                case 10:
                    o6 = o8;
                case 11:
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mRight;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o6 == null) { block = 13; continue; }
                case 12:
                    o8 = "R";
                case 13:
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getCompanionWidget();
                    o7 = bridge.Runtime.cast(o7, api.android.view.View.class);
                    o8 = api.androidx.constraintlayout.motion.widget.Debug.getName(o7);
                    i9 = (o7 instanceof api.android.widget.TextView ? 1 : 0);
                    if (i9 == 0) { block = 15; continue; }
                case 14:
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = "(";
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o7 = bridge.Runtime.cast(o7, api.android.widget.TextView.class);
                    o7 = ((api.android.widget.TextView) o7).getText();
                    ((api.java.lang.StringBuilder) o9).append$2(o7);
                    o7 = ")";
                    ((api.java.lang.StringBuilder) o9).append(o7);
                    o8 = ((api.java.lang.StringBuilder) o9).$toString();
                case 15:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o4 = "  ";
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(arg1);
                    ((api.java.lang.StringBuilder) o7).append$2(o5);
                    ((api.java.lang.StringBuilder) o7).append(arg1);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o4 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.android.util.Log.v(o2, o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 16:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = " done. ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.android.util.Log.v(o2, arg1);
                    return;
            }
        }
    }

    /** debugLayoutParam(Ljava/lang/String;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;)V */
    public static void debugLayoutParam(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = " ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).startToStart;
                    i2 = -1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    o1 = "SS";
                    block = 3; continue;
                case 2:
                    o1 = "__";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).startToEnd;
                    o3 = "|__";
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    o0 = "|SE";
                    block = 6; continue;
                case 5:
                    o0 = o3;
                case 6:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).endToStart;
                    if (i0 == i2) { block = 8; continue; }
                case 7:
                    o0 = "|ES";
                    block = 9; continue;
                case 8:
                    o0 = o3;
                case 9:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).endToEnd;
                    if (i0 == i2) { block = 11; continue; }
                case 10:
                    o0 = "|EE";
                    block = 12; continue;
                case 11:
                    o0 = o3;
                case 12:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).leftToLeft;
                    if (i0 == i2) { block = 14; continue; }
                case 13:
                    o0 = "|LL";
                    block = 15; continue;
                case 14:
                    o0 = o3;
                case 15:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).leftToRight;
                    if (i0 == i2) { block = 17; continue; }
                case 16:
                    o0 = "|LR";
                    block = 18; continue;
                case 17:
                    o0 = o3;
                case 18:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).rightToLeft;
                    if (i0 == i2) { block = 20; continue; }
                case 19:
                    o0 = "|RL";
                    block = 21; continue;
                case 20:
                    o0 = o3;
                case 21:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).rightToRight;
                    if (i0 == i2) { block = 23; continue; }
                case 22:
                    o0 = "|RR";
                    block = 24; continue;
                case 23:
                    o0 = o3;
                case 24:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).topToTop;
                    if (i0 == i2) { block = 26; continue; }
                case 25:
                    o0 = "|TT";
                    block = 27; continue;
                case 26:
                    o0 = o3;
                case 27:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).topToBottom;
                    if (i0 == i2) { block = 29; continue; }
                case 28:
                    o0 = "|TB";
                    block = 30; continue;
                case 29:
                    o0 = o3;
                case 30:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).bottomToTop;
                    if (i0 == i2) { block = 32; continue; }
                case 31:
                    o0 = "|BT";
                    block = 33; continue;
                case 32:
                    o0 = o3;
                case 33:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    iA2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).bottomToBottom;
                    if (iA2 == i2) { block = 35; continue; }
                case 34:
                    o3 = "|BB";
                case 35:
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = "MotionLayout";
                    api.android.util.Log.v(arg2, arg1);
                    return;
            }
        }
    }

    /** debugWidget(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void debugWidget(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = " ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mTop;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    o2 = "B";
                    o3 = "T";
                    o4 = "__";
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mTop;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mType;
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    if (o5 != o6) { block = 3; continue; }
                case 2:
                    o5 = o3;
                    block = 4; continue;
                case 3:
                    o5 = o2;
                case 4:
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 6; continue;
                case 5:
                    o1 = o4;
                case 6:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mBottom;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mType;
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    if (o5 != o6) { block = 9; continue; }
                case 8:
                    o2 = o3;
                case 9:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 11; continue;
                case 10:
                    o0 = o4;
                case 11:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mLeft;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    o2 = "R";
                    o3 = "L";
                    if (o0 == null) { block = 16; continue; }
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mLeft;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mType;
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    if (o5 != o6) { block = 14; continue; }
                case 13:
                    o5 = o3;
                    block = 15; continue;
                case 14:
                    o5 = o2;
                case 15:
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 17; continue;
                case 16:
                    o0 = o4;
                case 17:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mRight;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o0 == null) { block = 21; continue; }
                case 18:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mRight;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mTarget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mType;
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    if (o4 != o5) { block = 20; continue; }
                case 19:
                    o2 = o3;
                case 20:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o4 = ((api.java.lang.StringBuilder) o0).$toString();
                case 21:
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg1 = " ---  ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg2 = "MotionLayout";
                    api.android.util.Log.v(arg2, arg1);
                    return;
            }
        }
    }

    /** setupConstraintWidget(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/widget/ConstraintSet;)V */
    public static void setupConstraintWidget(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o6).$init();
                    o7 = api.androidx.constraintlayout.widget.Constraints$LayoutParams.$allocate();
                    i0 = -2;
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) o7).$init(i0, i0);
                    ((api.android.util.SparseArray) o6).clear();
                    i0 = 0;
                    o0 = null;
                    ((api.android.util.SparseArray) o6).put(i0, arg1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    i0 = ((api.android.view.View) o0).getId();
                    ((api.android.util.SparseArray) o6).put(i0, arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).mRotate;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).getOptimizationLevel();
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    i3 = ((api.android.view.View) o3).getHeight();
                    i4 = 0x40000000;
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i4);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    i5 = ((api.android.view.View) o5).getWidth();
                    i4 = api.android.view.View$MeasureSpec.makeMeasureSpec(i5, i4);
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$1000(o0, o1, i2, i3, i4);
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).getChildren();
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getCompanionWidget();
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    i2 = ((api.android.view.View) o2).getId();
                    ((api.android.util.SparseArray) o6).put(i2, o1);
                    block = 4; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).getChildren();
                    o8 = ((api.java.util.ArrayList) o0).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) o8).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) o8).next();
                    o9 = o0;
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).getCompanionWidget();
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.android.view.View.class);
                    i0 = ((api.android.view.View) o10).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).applyToLayoutParams(i0, o7);
                    i0 = ((api.android.view.View) o10).getId();
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getWidth(i0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).setWidth(i0);
                    i0 = ((api.android.view.View) o10).getId();
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getHeight(i0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).setHeight(i0);
                    i0 = (o10 instanceof api.androidx.constraintlayout.widget.ConstraintHelper ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = o10;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintHelper.class);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).applyToHelper(o0, o9, o7, o6);
                    i0 = (o10 instanceof api.androidx.constraintlayout.widget.Barrier ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = o10;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.Barrier.class);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) o0).validateParams();
                case 11:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    i0 = ((api.android.view.View) o0).getLayoutDirection();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolveLayoutDirection(i0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    i1 = 0;
                    o1 = null;
                    o2 = o10;
                    o3 = o9;
                    o4 = o7;
                    o5 = o6;
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$1100(o0, i1, o2, o3, o4, o5);
                    i0 = ((api.android.view.View) o10).getId();
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getVisibilityMode(i0);
                    i1 = 1;
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    i0 = ((api.android.view.View) o10).getVisibility();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).setVisibility(i0);
                    block = 7; continue;
                case 13:
                    i0 = ((api.android.view.View) o10).getId();
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getVisibility(i0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).setVisibility(i0);
                    block = 7; continue;
                case 14:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).getChildren();
                    arg2 = ((api.java.util.ArrayList) arg2).iterator();
                case 15:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 17:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getCompanionWidget();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.widget.ConstraintHelper.class);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Helper.class);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) o1).updatePreLayout(arg1, o0, o6);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.VirtualLayout.class);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o0).captureWidgets();
                    block = 15; continue;
                case 18:
                    return;
            }
        }
    }

    /** build()V */
    public static void build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i1 = ((api.android.view.ViewGroup) o1).getChildCount();
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o2).mFrameArrayList;
                    ((api.java.util.HashMap) o2).clear();
                    o2 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o2).$init();
                    o3 = new int[i1];
                    i5 = 0;
                    o5 = null;
                case 1:
                    if (i5 >= i1) { block = 3; continue; }
                case 2:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o6 = ((api.android.view.ViewGroup) o6).getChildAt(i5);
                    o7 = api.androidx.constraintlayout.motion.widget.MotionController.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o7).$init(o6);
                    i8 = ((api.android.view.View) o6).getId();
                    ((int[]) o3)[i5] = i8;
                    ((api.android.util.SparseArray) o2).put(i8, o7);
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o8).mFrameArrayList;
                    ((api.java.util.HashMap) o8).put(o6, o7);
                    i5 = i5 + 1;
                    block = 1; continue;
                case 3:
                    i5 = 0;
                    o5 = null;
                case 4:
                    if (i5 >= i1) { block = 21; continue; }
                case 5:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o6 = ((api.android.view.ViewGroup) o6).getChildAt(i5);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o7).mFrameArrayList;
                    o7 = ((api.java.util.HashMap) o7).get(o6);
                    o13 = o7;
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o13 != null) { block = 7; continue; }
                case 6:
                    o16 = o2;
                    block = 20; continue;
                case 7:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mStart;
                    o14 = ")";
                    o15 = " (";
                    o12 = "no widget for  ";
                    o11 = "MotionLayout";
                    if (o7 == null) { block = 13; continue; }
                case 8:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).getWidget(o7, o6);
                    if (o7 == null) { block = 10; continue; }
                case 9:
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o7 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$2400(o8, o7);
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mStart;
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i9 = ((api.android.view.View) o9).getWidth();
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i10 = ((api.android.view.View) o10).getHeight();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o13).setStartState(o7, o8, i9, i10);
                    block = 12; continue;
                case 10:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o7).mDebugPath;
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = api.androidx.constraintlayout.motion.widget.Debug.getLocation();
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o12);
                    o8 = api.androidx.constraintlayout.motion.widget.Debug.getName(o6);
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o15);
                    o8 = ((api.java.lang.Object) o6).$getClass();
                    o8 = ((api.java.lang.Class) o8).getName();
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o14);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o11, o7);
                case 12:
                    o16 = o2;
                    o4 = o11;
                    o2 = o12;
                    block = 15; continue;
                case 13:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i7 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$300(o7);
                    if (i7 == 0) { block = 12; continue; }
                case 14:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o7).mPreRotate;
                    o7 = ((api.java.util.HashMap) o7).get(o6);
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.utils.ViewState.class);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i10 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o7).mRotatMode;
                    i16 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$2500(o7);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i17 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$2600(o7);
                    o7 = o13;
                    o9 = o6;
                    o4 = o11;
                    i11 = i16;
                    o16 = o2;
                    o2 = o12;
                    i12 = i17;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o7).setStartState(o8, o9, i10, i11, i12);
                case 15:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mEnd;
                    if (o7 == null) { block = 20; continue; }
                case 16:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).getWidget(o7, o6);
                    if (o7 == null) { block = 18; continue; }
                case 17:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o2 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$2400(o2, o7);
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mEnd;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i6 = ((api.android.view.View) o6).getWidth();
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i7 = ((api.android.view.View) o7).getHeight();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o13).setEndState(o2, o4, i6, i7);
                    block = 20; continue;
                case 18:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o7).mDebugPath;
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = api.androidx.constraintlayout.motion.widget.Debug.getLocation();
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    o2 = api.androidx.constraintlayout.motion.widget.Debug.getName(o6);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o15);
                    o2 = ((api.java.lang.Object) o6).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o14);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o4, o2);
                case 20:
                    i5 = i5 + 1;
                    o2 = o16;
                    block = 4; continue;
                case 21:
                    o16 = o2;
                    i4 = 0;
                    o4 = null;
                case 22:
                    if (i4 >= i1) { block = 26; continue; }
                case 23:
                    i2 = ((int[]) o3)[i4];
                    o5 = o16;
                    o2 = ((api.android.util.SparseArray) o5).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o2).getAnimateRelativeTo();
                    i7 = -1;
                    if (i6 == i7) { block = 25; continue; }
                case 24:
                    o6 = ((api.android.util.SparseArray) o5).get(i6);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o2).setupRelative(o6);
                case 25:
                    i4 = i4 + 1;
                    o16 = o5;
                    block = 22; continue;
                case 26:
                    return;
            }
        }
    }

    /** copy(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void copy(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).getChildren();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.java.util.HashMap) o1).put(arg1, arg2);
                    o2 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg2).getChildren();
                    ((api.java.util.ArrayList) o2).clear();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).copy(arg1, o1);
                    arg1 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = api.androidx.constraintlayout.core.widgets.Barrier.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.Barrier) o3).$init();
                    block = 11; continue;
                case 4:
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = api.androidx.constraintlayout.core.widgets.Guideline.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o3).$init();
                    block = 11; continue;
                case 6:
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.Flow ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = api.androidx.constraintlayout.core.widgets.Flow.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.Flow) o3).$init();
                    block = 11; continue;
                case 8:
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.Helper ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = api.androidx.constraintlayout.core.widgets.HelperWidget.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) o3).$init();
                    block = 11; continue;
                case 10:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).$init();
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg2).add(o3);
                    ((api.java.util.HashMap) o1).put(o2, o3);
                    block = 1; continue;
                case 12:
                    arg1 = ((api.java.util.ArrayList) o0).iterator();
                case 13:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o0 = ((api.java.util.HashMap) o1).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).copy(arg2, o1);
                    block = 13; continue;
                case 15:
                    return;
            }
        }
    }

    /** getWidget(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroid/view/View;)Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getWidget(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getCompanionWidget();
                    if (o0 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).getChildren();
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.ArrayList) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getCompanionWidget();
                    if (o3 != arg2) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** initFrom(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/widget/ConstraintSet;Landroidx/constraintlayout/widget/ConstraintSet;)V */
    public static void initFrom(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0, iA3 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mStart = arg2;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mEnd = arg3;
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart = arg1;
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd = arg1;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$400(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).getMeasurer();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).setMeasurer(o0);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$500(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).getMeasurer();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).setMeasurer(o0);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).removeAllChildren();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).removeAllChildren();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$600(arg1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).copy(arg1, o0);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$700(arg1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).copy(arg1, o0);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mTransitionLastPosition);
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    l2 = 4602678819172646912L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (iA1 <= 0) { block = 4; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).setupConstraintWidget(arg1, arg2);
                case 3:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).setupConstraintWidget(arg1, arg3);
                    block = 6; continue;
                case 4:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).setupConstraintWidget(arg1, arg3);
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).setupConstraintWidget(arg1, arg2);
                case 6:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    iA2 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$800(arg2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).setRtl(iA2);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).updateHierarchy();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    iA2 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$900(arg2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).setRtl(iA2);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).updateHierarchy();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    if (arg1 == null) { block = 11; continue; }
                case 7:
                    iA2 = ((api.android.view.ViewGroup$LayoutParams) arg1).width;
                    iA3 = -2;
                    if (iA2 != iA3) { block = 9; continue; }
                case 8:
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHorizontalDimensionBehaviour(o0);
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHorizontalDimensionBehaviour(o0);
                case 9:
                    iA1 = ((api.android.view.ViewGroup$LayoutParams) arg1).height;
                    if (iA1 != iA3) { block = 11; continue; }
                case 10:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutStart;
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setVerticalDimensionBehaviour(arg2);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mLayoutEnd;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setVerticalDimensionBehaviour(arg2);
                case 11:
                    return;
            }
        }
    }

    /** isNotConfiguredWith(II)Z */
    public static int isNotConfiguredWith(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mStartId;
                    if (arg1 != i0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mEndId;
                    if (arg2 == arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** measure(II)V */
    public static void measure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i2 = api.android.view.View$MeasureSpec.getMode(arg2);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o3).mWidthMeasureMode = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o3).mHeightMeasureMode = i2;
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o3).getOptimizationLevel();
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o4).mCurrentState;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o4).getStartState();
                    if (i5 != i4) { block = 19; continue; }
                case 1:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mEnd;
                    if (o6 == null) { block = 5; continue; }
                case 2:
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet) o6).mRotate;
                    if (i7 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i7 = arg2;
                    block = 6; continue;
                case 5:
                    i7 = arg1;
                case 6:
                    if (o6 == null) { block = 10; continue; }
                case 7:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintSet) o6).mRotate;
                    if (i6 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i6 = arg1;
                    block = 11; continue;
                case 10:
                    i6 = arg2;
                case 11:
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$1500(o4, o5, i3, i7, i6);
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mStart;
                    if (o4 == null) { block = 38; continue; }
                case 12:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet) o4).mRotate;
                    if (i4 != 0) { block = 14; continue; }
                case 13:
                    i7 = arg1;
                    block = 15; continue;
                case 14:
                    i7 = arg2;
                case 15:
                    if (i4 != 0) { block = 17; continue; }
                case 16:
                    i4 = arg2;
                    block = 18; continue;
                case 17:
                    i4 = arg1;
                case 18:
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$1600(o5, o6, i3, i7, i4);
                    block = 38; continue;
                case 19:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mStart;
                    if (o4 == null) { block = 27; continue; }
                case 20:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet) o4).mRotate;
                    if (i4 != 0) { block = 22; continue; }
                case 21:
                    i7 = arg1;
                    block = 23; continue;
                case 22:
                    i7 = arg2;
                case 23:
                    if (i4 != 0) { block = 25; continue; }
                case 24:
                    i4 = arg2;
                    block = 26; continue;
                case 25:
                    i4 = arg1;
                case 26:
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$1700(o5, o6, i3, i7, i4);
                case 27:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mEnd;
                    if (o6 == null) { block = 31; continue; }
                case 28:
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet) o6).mRotate;
                    if (i7 != 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i7 = arg2;
                    block = 32; continue;
                case 31:
                    i7 = arg1;
                case 32:
                    if (o6 == null) { block = 36; continue; }
                case 33:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintSet) o6).mRotate;
                    if (i6 != 0) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    i6 = arg1;
                    block = 37; continue;
                case 36:
                    i6 = arg2;
                case 37:
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$1800(o4, o5, i3, i7, i6);
                case 38:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o4 = ((api.android.view.View) o4).getParent();
                    i4 = (o4 instanceof api.androidx.constraintlayout.motion.widget.MotionLayout ? 1 : 0);
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    if (i4 == 0) { block = 42; continue; }
                case 39:
                    i4 = 0x40000000;
                    if (i1 != i4) { block = 42; continue; }
                case 40:
                    if (i2 != i4) { block = 42; continue; }
                case 41:
                    block = 78; continue;
                case 42:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o4).mWidthMeasureMode = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o4).mHeightMeasureMode = i2;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o4).mCurrentState;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o4).getStartState();
                    if (i1 != i2) { block = 57; continue; }
                case 43:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mEnd;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet) o4).mRotate;
                    if (i4 != 0) { block = 45; continue; }
                case 44:
                    i7 = arg1;
                    block = 46; continue;
                case 45:
                    i7 = arg2;
                case 46:
                    if (i4 != 0) { block = 48; continue; }
                case 47:
                    i4 = arg2;
                    block = 49; continue;
                case 48:
                    i4 = arg1;
                case 49:
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$1900(o1, o2, i3, i7, i4);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mStart;
                    if (o1 == null) { block = 72; continue; }
                case 50:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet) o1).mRotate;
                    if (i1 != 0) { block = 52; continue; }
                case 51:
                    i7 = arg1;
                    block = 53; continue;
                case 52:
                    i7 = arg2;
                case 53:
                    if (i1 != 0) { block = 55; continue; }
                case 54:
                    i1 = arg2;
                    block = 56; continue;
                case 55:
                    i1 = arg1;
                case 56:
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$2000(o2, o4, i3, i7, i1);
                    block = 72; continue;
                case 57:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mStart;
                    if (o1 == null) { block = 65; continue; }
                case 58:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet) o1).mRotate;
                    if (i1 != 0) { block = 60; continue; }
                case 59:
                    i7 = arg1;
                    block = 61; continue;
                case 60:
                    i7 = arg2;
                case 61:
                    if (i1 != 0) { block = 63; continue; }
                case 62:
                    i1 = arg2;
                    block = 64; continue;
                case 63:
                    i1 = arg1;
                case 64:
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$2100(o2, o4, i3, i7, i1);
                case 65:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mEnd;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet) o4).mRotate;
                    if (i4 != 0) { block = 67; continue; }
                case 66:
                    i7 = arg1;
                    block = 68; continue;
                case 67:
                    i7 = arg2;
                case 68:
                    if (i4 != 0) { block = 70; continue; }
                case 69:
                    i4 = arg2;
                    block = 71; continue;
                case 70:
                    i4 = arg1;
                case 71:
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$2200(o1, o2, i3, i7, i4);
                case 72:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mStartWrapWidth = i2;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mStartWrapHeight = i2;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mEndWrapWidth = i2;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mEndWrapHeight = i2;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mStartWrapWidth;
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mEndWrapWidth;
                    if (i2 != i3) { block = 76; continue; }
                case 73:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mStartWrapHeight;
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mEndWrapHeight;
                    if (i2 == i3) { block = 75; continue; }
                case 74:
                    block = 76; continue;
                case 75:
                    i2 = i6;
                    block = 77; continue;
                case 76:
                    i2 = i5;
                case 77:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mMeasureDuringTransition = i2;
                case 78:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mStartWrapWidth;
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mStartWrapHeight;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mWidthMeasureMode;
                    i7 = -2147483648;
                    if (i4 == i7) { block = 82; continue; }
                case 79:
                    if (i4 != 0) { block = 81; continue; }
                case 80:
                    block = 82; continue;
                case 81:
                    i11 = i2;
                    block = 83; continue;
                case 82:
                    i4 = Float.floatToRawIntBits((float) i2);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mPostInterpolationPosition);
                    i9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mEndWrapWidth;
                    i9 = i9 - i2;
                    i2 = Float.floatToRawIntBits((float) i9);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i8));
                    i2 = (int) Float.intBitsToFloat(i4);
                    block = 81; continue;
                case 83:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mHeightMeasureMode;
                    if (i2 == i7) { block = 87; continue; }
                case 84:
                    if (i2 != 0) { block = 86; continue; }
                case 85:
                    block = 87; continue;
                case 86:
                    i12 = i3;
                    block = 88; continue;
                case 87:
                    i2 = Float.floatToRawIntBits((float) i3);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mPostInterpolationPosition);
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mEndWrapHeight;
                    i1 = i1 - i3;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    i3 = (int) Float.intBitsToFloat(i2);
                    block = 86; continue;
                case 88:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).isWidthMeasuredTooSmall();
                    if (i1 != 0) { block = 92; continue; }
                case 89:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).isWidthMeasuredTooSmall();
                    if (i1 == 0) { block = 91; continue; }
                case 90:
                    block = 92; continue;
                case 91:
                    i13 = i6;
                    block = 93; continue;
                case 92:
                    i13 = i5;
                case 93:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutStart;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).isHeightMeasuredTooSmall();
                    if (i1 != 0) { block = 97; continue; }
                case 94:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).mLayoutEnd;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).isHeightMeasuredTooSmall();
                    if (i1 == 0) { block = 96; continue; }
                case 95:
                    block = 97; continue;
                case 96:
                    i14 = i6;
                    block = 98; continue;
                case 97:
                    i14 = i5;
                case 98:
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).this$0;
                    i9 = arg1;
                    i10 = arg2;
                    api.androidx.constraintlayout.motion.widget.MotionLayout.access$2300(o8, i9, i10, i11, i12, i13, i14);
                    return;
            }
        }
    }

    /** reEvaluateState()V */
    public static void reEvaluateState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
        i0 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$1200(o0);
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
        i1 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$1300(o1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).measure(i0, i1);
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).this$0;
        api.androidx.constraintlayout.motion.widget.MotionLayout.access$1400(o0);
        return;
    }

    /** setMeasuredId(II)V */
    public static void setMeasuredId(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mStartId = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) self).mEndId = arg2;
        return;
    }
}
