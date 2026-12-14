package lowered.androidx.constraintlayout.core.state.helpers;

/** androidx.constraintlayout.core.state.helpers.BarrierReference$1 */
public final class BarrierReference$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$constraintlayout$core$state$State$Direction;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.state.State$Direction.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.constraintlayout.core.state.helpers.BarrierReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Direction = o0;
                case 1:
                    try {
                        o1 = api.androidx.constraintlayout.core.state.State$Direction.LEFT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.helpers.BarrierReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Direction;
                        o1 = api.androidx.constraintlayout.core.state.State$Direction.START;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.helpers.BarrierReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Direction;
                        o1 = api.androidx.constraintlayout.core.state.State$Direction.RIGHT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.helpers.BarrierReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Direction;
                        o1 = api.androidx.constraintlayout.core.state.State$Direction.END;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.helpers.BarrierReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Direction;
                        o1 = api.androidx.constraintlayout.core.state.State$Direction.TOP;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.helpers.BarrierReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Direction;
                        o1 = api.androidx.constraintlayout.core.state.State$Direction.BOTTOM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    return;
            }
        }
    }
}
