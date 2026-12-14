package lowered.androidx.constraintlayout.core.state.helpers;

/** androidx.constraintlayout.core.state.helpers.BarrierReference */
public final class BarrierReference {
    /** Landroidx/constraintlayout/core/widgets/Barrier; */
    public Object mBarrierWidget;
    /** Landroidx/constraintlayout/core/state/State$Direction; */
    public Object mDirection;
    public int mMargin;

    /** <init>(Landroidx/constraintlayout/core/state/State;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Helper.BARRIER;
        ((api.androidx.constraintlayout.core.state.HelperReference) self).$init(arg1, o0);
        return;
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).getHelperWidget();
                    o0 = api.androidx.constraintlayout.core.state.helpers.BarrierReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Direction;
                    o1 = ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mDirection;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i2 = 4;
                    if (i0 == i2) { block = 6; continue; }
                case 2:
                    i2 = 5;
                    if (i0 == i2) { block = 5; continue; }
                case 3:
                    i2 = 6;
                    if (i0 == i2) { block = 7; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    block = 7; continue;
                case 5:
                    i1 = 2;
                    block = 7; continue;
                case 6:
                    i1 = 1;
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mBarrierWidget;
                    ((api.androidx.constraintlayout.core.widgets.Barrier) o0).setBarrierType(i1);
                    o0 = ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mBarrierWidget;
                    i1 = ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mMargin;
                    ((api.androidx.constraintlayout.core.widgets.Barrier) o0).setMargin(i1);
                    return;
            }
        }
    }

    /** getHelperWidget()Landroidx/constraintlayout/core/widgets/HelperWidget; */
    public static Object getHelperWidget(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mBarrierWidget;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.widgets.Barrier.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.Barrier) o0).$init();
                    ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mBarrierWidget = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mBarrierWidget;
                    return o0;
            }
        }
    }

    /** margin(I)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object margin(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mMargin = arg1;
        return self;
    }

    /** margin(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object margin$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.core.state.HelperReference) self).mState;
        iA1 = ((api.androidx.constraintlayout.core.state.State) o0).convertDimension(arg1);
        ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).margin(iA1);
        return self;
    }

    /** setBarrierDirection(Landroidx/constraintlayout/core/state/State$Direction;)V */
    public static void setBarrierDirection(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) self).mDirection = arg1;
        return;
    }
}
