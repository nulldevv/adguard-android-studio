package lowered.androidx.constraintlayout.core.motion;

/** androidx.constraintlayout.core.motion.CustomAttribute$1 */
public final class CustomAttribute$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType = o0;
                case 1:
                    try {
                        o1 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.REFERENCE_TYPE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o1 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.BOOLEAN_TYPE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o1 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.STRING_TYPE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o1 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.COLOR_TYPE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o1 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.COLOR_DRAWABLE_TYPE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o1 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.INT_TYPE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o1 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.FLOAT_TYPE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o1 = api.androidx.constraintlayout.core.motion.CustomAttribute$AttributeType.DIMENSION_TYPE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    return;
            }
        }
    }
}
