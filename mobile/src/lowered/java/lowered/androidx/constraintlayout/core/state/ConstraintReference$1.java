package lowered.androidx.constraintlayout.core.state;

/** androidx.constraintlayout.core.state.ConstraintReference$1 */
public final class ConstraintReference$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$constraintlayout$core$state$State$Constraint;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint = o0;
                case 1:
                    try {
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.LEFT_TO_LEFT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.LEFT_TO_RIGHT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.RIGHT_TO_LEFT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.RIGHT_TO_RIGHT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.START_TO_START;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.START_TO_END;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.END_TO_START;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.END_TO_END;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.TOP_TO_TOP;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.TOP_TO_BOTTOM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 10;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.BOTTOM_TO_TOP;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 11;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.BOTTOM_TO_BOTTOM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 12;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.BASELINE_TO_BASELINE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 13;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.CIRCULAR_CONSTRAINT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 14;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.CENTER_HORIZONTALLY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 15;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                        o1 = api.androidx.constraintlayout.core.state.State$Constraint.CENTER_VERTICALLY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 16;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    return;
            }
        }
    }
}
