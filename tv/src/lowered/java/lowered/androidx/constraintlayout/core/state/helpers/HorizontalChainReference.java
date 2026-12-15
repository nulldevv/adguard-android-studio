package lowered.androidx.constraintlayout.core.state.helpers;

/** HorizontalChainReference.java (androidx.constraintlayout.core.state.helpers.HorizontalChainReference) */
public final class HorizontalChainReference {

    /** <init>(Landroidx/constraintlayout/core/state/State;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Helper.HORIZONTAL_CHAIN;
        ((api.androidx.constraintlayout.core.state.helpers.ChainReference) self).$init(arg1, o0);
        return;
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.HelperReference) self).mReferences;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = ((api.androidx.constraintlayout.core.state.HelperReference) self).mState;
                    o1 = ((api.androidx.constraintlayout.core.state.State) o2).constraints(o1);
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).clearHorizontal();
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.state.HelperReference) self).mReferences;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 4:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = ((api.androidx.constraintlayout.core.state.HelperReference) self).mState;
                    o3 = ((api.androidx.constraintlayout.core.state.State) o4).constraints(o3);
                    if (o2 != null) { block = 12; continue; }
                case 6:
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o3).startToStart(o2);
                    i4 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o2).margin(i4);
                    block = 11; continue;
                case 8:
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o3).startToEnd(o2);
                    i4 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o2).margin(i4);
                    block = 11; continue;
                case 10:
                    o2 = api.androidx.constraintlayout.core.state.State.PARENT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o3).startToStart(o2);
                case 11:
                    o2 = o3;
                case 12:
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o4 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o3).getKey();
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).endToStart(o4);
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).getKey();
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o3).startToEnd(o1);
                case 14:
                    o1 = o3;
                    block = 4; continue;
                case 15:
                    if (o1 == null) { block = 21; continue; }
                case 16:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).endToStart(o0);
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).margin(i1);
                    block = 21; continue;
                case 18:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).endToEnd(o0);
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).margin(i1);
                    block = 21; continue;
                case 20:
                    o0 = api.androidx.constraintlayout.core.state.State.PARENT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).endToEnd(o0);
                case 21:
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    return;
                case 23:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.helpers.ChainReference) self).mBias);
                    i1 = 0x3f000000;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o2).horizontalBias(Float.intBitsToFloat(i0));
                case 25:
                    o0 = api.androidx.constraintlayout.core.state.helpers.HorizontalChainReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Chain;
                    o1 = ((api.androidx.constraintlayout.core.state.helpers.ChainReference) self).mStyle;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 31; continue; }
                case 26:
                    i3 = 2;
                    if (i0 == i3) { block = 30; continue; }
                case 27:
                    i1 = 3;
                    if (i0 == i1) { block = 29; continue; }
                case 28:
                    block = 32; continue;
                case 29:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o2).setHorizontalChainStyle(i3);
                    block = 32; continue;
                case 30:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o2).setHorizontalChainStyle(i1);
                    block = 32; continue;
                case 31:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o2).setHorizontalChainStyle(i0);
                case 32:
                    return;
            }
        }
    }
}
