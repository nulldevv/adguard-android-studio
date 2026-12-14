package lowered.androidx.constraintlayout.core.state;

/** androidx.constraintlayout.core.state.State$1 */
public final class State$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$constraintlayout$core$state$State$Helper;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.state.State$Helper.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.constraintlayout.core.state.State$1.$SwitchMap$androidx$constraintlayout$core$state$State$Helper = o0;
                case 1:
                    try {
                        o1 = api.androidx.constraintlayout.core.state.State$Helper.HORIZONTAL_CHAIN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.State$1.$SwitchMap$androidx$constraintlayout$core$state$State$Helper;
                        o1 = api.androidx.constraintlayout.core.state.State$Helper.VERTICAL_CHAIN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.State$1.$SwitchMap$androidx$constraintlayout$core$state$State$Helper;
                        o1 = api.androidx.constraintlayout.core.state.State$Helper.ALIGN_HORIZONTALLY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.State$1.$SwitchMap$androidx$constraintlayout$core$state$State$Helper;
                        o1 = api.androidx.constraintlayout.core.state.State$Helper.ALIGN_VERTICALLY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.constraintlayout.core.state.State$1.$SwitchMap$androidx$constraintlayout$core$state$State$Helper;
                        o1 = api.androidx.constraintlayout.core.state.State$Helper.BARRIER;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    return;
            }
        }
    }
}
