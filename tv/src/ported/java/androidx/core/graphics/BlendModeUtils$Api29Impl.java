package androidx.core.graphics;

/** BlendModeUtils.java */
class BlendModeUtils$Api29Impl {
    private BlendModeUtils$Api29Impl() {}

    public static Object obtainBlendModeFromCompat(androidx.core.graphics.BlendModeCompat blendModeCompat) {
        int[] array = androidx.core.graphics.BlendModeUtils$1.$SwitchMap$androidx$core$graphics$BlendModeCompat;
        int value = ((Enum) blendModeCompat).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                android.graphics.BlendMode blendMode = android.graphics.BlendMode.CLEAR;
                return blendMode;
            }
            case 2:
            {
                android.graphics.BlendMode blendMode2 = android.graphics.BlendMode.SRC;
                return blendMode2;
            }
            case 3:
            {
                android.graphics.BlendMode blendMode3 = android.graphics.BlendMode.DST;
                return blendMode3;
            }
            case 4:
            {
                android.graphics.BlendMode blendMode4 = android.graphics.BlendMode.SRC_OVER;
                return blendMode4;
            }
            case 5:
            {
                android.graphics.BlendMode blendMode5 = android.graphics.BlendMode.DST_OVER;
                return blendMode5;
            }
            case 6:
            {
                android.graphics.BlendMode blendMode6 = android.graphics.BlendMode.SRC_IN;
                return blendMode6;
            }
            case 7:
            {
                android.graphics.BlendMode blendMode7 = android.graphics.BlendMode.DST_IN;
                return blendMode7;
            }
            case 8:
            {
                android.graphics.BlendMode blendMode8 = android.graphics.BlendMode.SRC_OUT;
                return blendMode8;
            }
            case 9:
            {
                android.graphics.BlendMode blendMode9 = android.graphics.BlendMode.DST_OUT;
                return blendMode9;
            }
            case 10:
            {
                android.graphics.BlendMode blendMode10 = android.graphics.BlendMode.SRC_ATOP;
                return blendMode10;
            }
            case 11:
            {
                android.graphics.BlendMode blendMode11 = android.graphics.BlendMode.DST_ATOP;
                return blendMode11;
            }
            case 12:
            {
                android.graphics.BlendMode blendMode12 = android.graphics.BlendMode.XOR;
                return blendMode12;
            }
            case 13:
            {
                android.graphics.BlendMode blendMode13 = android.graphics.BlendMode.PLUS;
                return blendMode13;
            }
            case 14:
            {
                android.graphics.BlendMode blendMode14 = android.graphics.BlendMode.MODULATE;
                return blendMode14;
            }
            case 15:
            {
                android.graphics.BlendMode blendMode15 = android.graphics.BlendMode.SCREEN;
                return blendMode15;
            }
            case 16:
            {
                android.graphics.BlendMode blendMode16 = android.graphics.BlendMode.OVERLAY;
                return blendMode16;
            }
            case 17:
            {
                android.graphics.BlendMode blendMode17 = android.graphics.BlendMode.DARKEN;
                return blendMode17;
            }
            case 18:
            {
                android.graphics.BlendMode blendMode18 = android.graphics.BlendMode.LIGHTEN;
                return blendMode18;
            }
            case 19:
            {
                android.graphics.BlendMode blendMode19 = android.graphics.BlendMode.COLOR_DODGE;
                return blendMode19;
            }
            case 20:
            {
                android.graphics.BlendMode blendMode20 = android.graphics.BlendMode.COLOR_BURN;
                return blendMode20;
            }
            case 21:
            {
                android.graphics.BlendMode blendMode21 = android.graphics.BlendMode.HARD_LIGHT;
                return blendMode21;
            }
            case 22:
            {
                android.graphics.BlendMode blendMode22 = android.graphics.BlendMode.SOFT_LIGHT;
                return blendMode22;
            }
            case 23:
            {
                android.graphics.BlendMode blendMode23 = android.graphics.BlendMode.DIFFERENCE;
                return blendMode23;
            }
            case 24:
            {
                android.graphics.BlendMode blendMode24 = android.graphics.BlendMode.EXCLUSION;
                return blendMode24;
            }
            case 25:
            {
                android.graphics.BlendMode blendMode25 = android.graphics.BlendMode.MULTIPLY;
                return blendMode25;
            }
            case 26:
            {
                android.graphics.BlendMode blendMode26 = android.graphics.BlendMode.HUE;
                return blendMode26;
            }
            case 27:
            {
                android.graphics.BlendMode blendMode27 = android.graphics.BlendMode.SATURATION;
                return blendMode27;
            }
            case 28:
            {
                android.graphics.BlendMode blendMode28 = android.graphics.BlendMode.COLOR;
                return blendMode28;
            }
            case 29:
            {
                android.graphics.BlendMode blendMode29 = android.graphics.BlendMode.LUMINOSITY;
                return blendMode29;
            }
        }
        return null;
    }
}
