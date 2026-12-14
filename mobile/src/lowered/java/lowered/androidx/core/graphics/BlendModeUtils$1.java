package lowered.androidx.core.graphics;

/** androidx.core.graphics.BlendModeUtils$1 */
public final class BlendModeUtils$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$core$graphics$BlendModeCompat;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.BlendModeCompat.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat = o0;
                case 1:
                    try {
                        o1 = api.androidx.core.graphics.BlendModeCompat.CLEAR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.SRC;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.DST;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.SRC_OVER;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.DST_OVER;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.SRC_IN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.DST_IN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.SRC_OUT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.DST_OUT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.SRC_ATOP;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 10;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.DST_ATOP;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 11;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.XOR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 12;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.PLUS;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 13;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.MODULATE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 14;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.SCREEN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 15;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.OVERLAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 16;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.DARKEN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 17;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.LIGHTEN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 18;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.COLOR_DODGE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 19;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.COLOR_BURN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 20;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.HARD_LIGHT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 21;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.SOFT_LIGHT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 22;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.DIFFERENCE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 23;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.EXCLUSION;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 24;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.MULTIPLY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 25;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.HUE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 26;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.SATURATION;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 27;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.COLOR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 28;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    try {
                        o0 = api.androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
                        o1 = api.androidx.core.graphics.BlendModeCompat.LUMINOSITY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 29;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    return;
            }
        }
    }
}
