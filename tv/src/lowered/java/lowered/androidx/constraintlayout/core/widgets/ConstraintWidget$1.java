package lowered.androidx.constraintlayout.core.widgets;

/** androidx.constraintlayout.core.widgets.ConstraintWidget$1 */
public final class ConstraintWidget$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
    /** [I */
    public static int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i0 = 2;
                case 3:
                    try {
                        o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;
                        o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o2)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i2 = 3;
                case 5:
                    try {
                        o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;
                        o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i3 = 4;
                case 7:
                    try {
                        o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;
                        o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.values();
                    i4 = java.lang.reflect.Array.getLength(o4);
                    o4 = new int[i4];
                    api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = o4;
                case 9:
                    try {
                        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o1)[i4] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                        o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.NONE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    return;
            }
        }
    }
}
