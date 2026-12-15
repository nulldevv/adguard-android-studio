package lowered.androidx.constraintlayout.core.motion.utils;

/** TypedValues.java (androidx.constraintlayout.core.motion.utils.TypedValues$Attributes) */
public final class TypedValues$Attributes {
    /** [Ljava/lang/String; */
    public static String[] KEY_WORDS;
    public static final String S_ALPHA = "alpha";
    public static final String S_CURVE_FIT = "curveFit";
    public static final String S_CUSTOM = "CUSTOM";
    public static final String S_EASING = "easing";
    public static final String S_ELEVATION = "elevation";
    public static final String S_FRAME = "frame";
    public static final String S_PATH_ROTATE = "pathRotate";
    public static final String S_PIVOT_TARGET = "pivotTarget";
    public static final String S_PIVOT_X = "pivotX";
    public static final String S_PIVOT_Y = "pivotY";
    public static final String S_PROGRESS = "progress";
    public static final String S_ROTATION_X = "rotationX";
    public static final String S_ROTATION_Y = "rotationY";
    public static final String S_ROTATION_Z = "rotationZ";
    public static final String S_SCALE_X = "scaleX";
    public static final String S_SCALE_Y = "scaleY";
    public static final String S_TARGET = "target";
    public static final String S_TRANSLATION_X = "translationX";
    public static final String S_TRANSLATION_Y = "translationY";
    public static final String S_TRANSLATION_Z = "translationZ";
    public static final String S_VISIBILITY = "visibility";
    public static final int TYPE_ALPHA = 303;
    public static final int TYPE_CURVE_FIT = 301;
    public static final int TYPE_EASING = 317;
    public static final int TYPE_ELEVATION = 307;
    public static final int TYPE_PATH_ROTATE = 316;
    public static final int TYPE_PIVOT_TARGET = 318;
    public static final int TYPE_PIVOT_X = 313;
    public static final int TYPE_PIVOT_Y = 314;
    public static final int TYPE_PROGRESS = 315;
    public static final int TYPE_ROTATION_X = 308;
    public static final int TYPE_ROTATION_Y = 309;
    public static final int TYPE_ROTATION_Z = 310;
    public static final int TYPE_SCALE_X = 311;
    public static final int TYPE_SCALE_Y = 312;
    public static final int TYPE_TRANSLATION_X = 304;
    public static final int TYPE_TRANSLATION_Y = 305;
    public static final int TYPE_TRANSLATION_Z = 306;
    public static final int TYPE_VISIBILITY = 302;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        o19 = "target";
        o20 = "pivotTarget";
        o0 = "curveFit";
        o1 = "visibility";
        o2 = "alpha";
        o3 = "translationX";
        o4 = "translationY";
        o5 = "translationZ";
        o6 = "elevation";
        o7 = "rotationX";
        o8 = "rotationY";
        o9 = "rotationZ";
        o10 = "scaleX";
        o11 = "scaleY";
        o12 = "pivotX";
        o13 = "pivotY";
        o14 = "progress";
        o15 = "pathRotate";
        o16 = "easing";
        o17 = "CUSTOM";
        o18 = "frame";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20};
        api.androidx.constraintlayout.core.motion.utils.TypedValues$Attributes.KEY_WORDS = o0;
        return;
    }

    /** getId(Ljava/lang/String;)I */
    public static int getId(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1310311125: block = 59; continue;
                        case -1249320806: block = 56; continue;
                        case -1249320805: block = 53; continue;
                        case -1249320804: block = 50; continue;
                        case -1225497657: block = 47; continue;
                        case -1225497656: block = 44; continue;
                        case -1225497655: block = 41; continue;
                        case -1001078227: block = 38; continue;
                        case -987906986: block = 35; continue;
                        case -987906985: block = 32; continue;
                        case -908189618: block = 29; continue;
                        case -908189617: block = 26; continue;
                        case -880905839: block = 23; continue;
                        case -4379043: block = 20; continue;
                        case 92909918: block = 17; continue;
                        case 97692013: block = 14; continue;
                        case 579057826: block = 11; continue;
                        case 803192288: block = 8; continue;
                        case 1167159411: block = 5; continue;
                        case 1941332754: block = 2; continue;
                    }
                case 1:
                    iA0 = i1;
                    block = 62; continue;
                case 2:
                    o0 = "visibility";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    iA0 = 19;
                    block = 62; continue;
                case 5:
                    o0 = "pivotTarget";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    iA0 = 18;
                    block = 62; continue;
                case 8:
                    o0 = "pathRotate";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    iA0 = 17;
                    block = 62; continue;
                case 11:
                    o0 = "curveFit";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    iA0 = 16;
                    block = 62; continue;
                case 14:
                    o0 = "frame";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    block = 1; continue;
                case 16:
                    iA0 = 15;
                    block = 62; continue;
                case 17:
                    o0 = "alpha";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    iA0 = 14;
                    block = 62; continue;
                case 20:
                    o0 = "elevation";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 22; continue; }
                case 21:
                    block = 1; continue;
                case 22:
                    iA0 = 13;
                    block = 62; continue;
                case 23:
                    o0 = "target";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 25; continue; }
                case 24:
                    block = 1; continue;
                case 25:
                    iA0 = 12;
                    block = 62; continue;
                case 26:
                    o0 = "scaleY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 28; continue; }
                case 27:
                    block = 1; continue;
                case 28:
                    iA0 = 11;
                    block = 62; continue;
                case 29:
                    o0 = "scaleX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 31; continue; }
                case 30:
                    block = 1; continue;
                case 31:
                    iA0 = 10;
                    block = 62; continue;
                case 32:
                    o0 = "pivotY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 34; continue; }
                case 33:
                    block = 1; continue;
                case 34:
                    iA0 = 9;
                    block = 62; continue;
                case 35:
                    o0 = "pivotX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 37; continue; }
                case 36:
                    block = 1; continue;
                case 37:
                    iA0 = 8;
                    block = 62; continue;
                case 38:
                    o0 = "progress";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 40; continue; }
                case 39:
                    block = 1; continue;
                case 40:
                    iA0 = 7;
                    block = 62; continue;
                case 41:
                    o0 = "translationZ";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 43; continue; }
                case 42:
                    block = 1; continue;
                case 43:
                    iA0 = 6;
                    block = 62; continue;
                case 44:
                    o0 = "translationY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 46; continue; }
                case 45:
                    block = 1; continue;
                case 46:
                    iA0 = 5;
                    block = 62; continue;
                case 47:
                    o0 = "translationX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 49; continue; }
                case 48:
                    block = 1; continue;
                case 49:
                    iA0 = 4;
                    block = 62; continue;
                case 50:
                    o0 = "rotationZ";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 52; continue; }
                case 51:
                    block = 1; continue;
                case 52:
                    iA0 = 3;
                    block = 62; continue;
                case 53:
                    o0 = "rotationY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 55; continue; }
                case 54:
                    block = 1; continue;
                case 55:
                    iA0 = 2;
                    block = 62; continue;
                case 56:
                    o0 = "rotationX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 58; continue; }
                case 57:
                    block = 1; continue;
                case 58:
                    iA0 = 1;
                    block = 62; continue;
                case 59:
                    o0 = "easing";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 61; continue; }
                case 60:
                    block = 1; continue;
                case 61:
                    iA0 = 0;
                    arg1 = null;
                case 62:
                    switch (iA0) {
                        case 0: block = 83; continue;
                        case 1: block = 82; continue;
                        case 2: block = 81; continue;
                        case 3: block = 80; continue;
                        case 4: block = 79; continue;
                        case 5: block = 78; continue;
                        case 6: block = 77; continue;
                        case 7: block = 76; continue;
                        case 8: block = 75; continue;
                        case 9: block = 74; continue;
                        case 10: block = 73; continue;
                        case 11: block = 72; continue;
                        case 12: block = 71; continue;
                        case 13: block = 70; continue;
                        case 14: block = 69; continue;
                        case 15: block = 68; continue;
                        case 16: block = 67; continue;
                        case 17: block = 66; continue;
                        case 18: block = 65; continue;
                        case 19: block = 64; continue;
                    }
                case 63:
                    return i1;
                case 64:
                    iA0 = 302;
                    return iA0;
                case 65:
                    iA0 = 318;
                    return iA0;
                case 66:
                    iA0 = 316;
                    return iA0;
                case 67:
                    iA0 = 301;
                    return iA0;
                case 68:
                    iA0 = 100;
                    return iA0;
                case 69:
                    iA0 = 303;
                    return iA0;
                case 70:
                    iA0 = 307;
                    return iA0;
                case 71:
                    iA0 = 101;
                    return iA0;
                case 72:
                    iA0 = 312;
                    return iA0;
                case 73:
                    iA0 = 311;
                    return iA0;
                case 74:
                    iA0 = 314;
                    return iA0;
                case 75:
                    iA0 = 313;
                    return iA0;
                case 76:
                    iA0 = 315;
                    return iA0;
                case 77:
                    iA0 = 306;
                    return iA0;
                case 78:
                    iA0 = 305;
                    return iA0;
                case 79:
                    iA0 = 304;
                    return iA0;
                case 80:
                    iA0 = 310;
                    return iA0;
                case 81:
                    iA0 = 309;
                    return iA0;
                case 82:
                    iA0 = 308;
                    return iA0;
                case 83:
                    iA0 = 317;
                    return iA0;
            }
        }
    }

    /** getType(I)I */
    public static int getType(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 100;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 101;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    switch (arg1) {
                        case 301: block = 6; continue;
                        case 302: block = 6; continue;
                        case 303: block = 4; continue;
                        case 304: block = 4; continue;
                        case 305: block = 4; continue;
                        case 306: block = 4; continue;
                        case 307: block = 4; continue;
                        case 308: block = 4; continue;
                        case 309: block = 4; continue;
                        case 310: block = 4; continue;
                        case 311: block = 4; continue;
                        case 312: block = 4; continue;
                        case 313: block = 4; continue;
                        case 314: block = 4; continue;
                        case 315: block = 4; continue;
                        case 316: block = 4; continue;
                        case 317: block = 5; continue;
                        case 318: block = 5; continue;
                    }
                case 3:
                    arg1 = -1;
                    return arg1;
                case 4:
                    arg1 = 4;
                    return arg1;
                case 5:
                    arg1 = 8;
                    return arg1;
                case 6:
                    arg1 = 2;
                    return arg1;
            }
        }
    }
}
