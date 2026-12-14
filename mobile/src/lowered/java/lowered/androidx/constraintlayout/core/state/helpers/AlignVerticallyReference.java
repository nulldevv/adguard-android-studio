package lowered.androidx.constraintlayout.core.state.helpers;

/** androidx.constraintlayout.core.state.helpers.AlignVerticallyReference */
public final class AlignVerticallyReference {
    public float mBias;

    /** <init>(Landroidx/constraintlayout/core/state/State;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.constraintlayout.core.state.State$Helper.ALIGN_VERTICALLY;
        ((api.androidx.constraintlayout.core.state.HelperReference) self).$init(arg1, o0);
        iA1 = 0x3f000000;
        ((api.androidx.constraintlayout.core.state.helpers.AlignVerticallyReference) self).mBias = Float.intBitsToFloat(iA1);
        return;
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.HelperReference) self).mReferences;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = ((api.androidx.constraintlayout.core.state.HelperReference) self).mState;
                    o1 = ((api.androidx.constraintlayout.core.state.State) o2).constraints(o1);
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).clearVertical();
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).topToTop(o2);
                    block = 7; continue;
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToBottom;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).topToBottom(o2);
                    block = 7; continue;
                case 6:
                    o2 = api.androidx.constraintlayout.core.state.State.PARENT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).topToTop(o2);
                case 7:
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop;
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).bottomToTop(o2);
                    block = 12; continue;
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom;
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).bottomToBottom(o2);
                    block = 12; continue;
                case 11:
                    o2 = api.androidx.constraintlayout.core.state.State.PARENT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).bottomToBottom(o2);
                case 12:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.helpers.AlignVerticallyReference) self).mBias);
                    i3 = 0x3f000000;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i3 == 0) { block = 1; continue; }
                case 13:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o1).verticalBias(Float.intBitsToFloat(i2));
                    block = 1; continue;
                case 14:
                    return;
            }
        }
    }
}
