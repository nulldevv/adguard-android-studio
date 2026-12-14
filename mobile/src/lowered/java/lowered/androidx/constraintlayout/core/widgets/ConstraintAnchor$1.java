package lowered.androidx.constraintlayout.core.widgets;

/** androidx.constraintlayout.core.widgets.ConstraintAnchor$1 */
public final class ConstraintAnchor$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = o0;
                case 1:
                    try {
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.NONE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    return;
            }
        }
    }
}
