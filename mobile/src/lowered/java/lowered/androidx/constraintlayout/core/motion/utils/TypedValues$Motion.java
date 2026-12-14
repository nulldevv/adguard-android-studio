package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.TypedValues$Motion */
public final class TypedValues$Motion {
    /** [Ljava/lang/String; */
    public static String[] KEY_WORDS;
    public static final String S_ANIMATE_CIRCLEANGLE_TO = "AnimateCircleAngleTo";
    public static final String S_ANIMATE_RELATIVE_TO = "AnimateRelativeTo";
    public static final String S_DRAW_PATH = "DrawPath";
    public static final String S_EASING = "TransitionEasing";
    public static final String S_PATHMOTION_ARC = "PathMotionArc";
    public static final String S_PATH_ROTATE = "PathRotate";
    public static final String S_POLAR_RELATIVETO = "PolarRelativeTo";
    public static final String S_QUANTIZE_INTERPOLATOR = "QuantizeInterpolator";
    public static final String S_QUANTIZE_INTERPOLATOR_ID = "QuantizeInterpolatorID";
    public static final String S_QUANTIZE_INTERPOLATOR_TYPE = "QuantizeInterpolatorType";
    public static final String S_QUANTIZE_MOTIONSTEPS = "QuantizeMotionSteps";
    public static final String S_QUANTIZE_MOTION_PHASE = "QuantizeMotionPhase";
    public static final String S_STAGGER = "Stagger";
    public static final int TYPE_ANIMATE_CIRCLEANGLE_TO = 606;
    public static final int TYPE_ANIMATE_RELATIVE_TO = 605;
    public static final int TYPE_DRAW_PATH = 608;
    public static final int TYPE_EASING = 603;
    public static final int TYPE_PATHMOTION_ARC = 607;
    public static final int TYPE_PATH_ROTATE = 601;
    public static final int TYPE_POLAR_RELATIVETO = 609;
    public static final int TYPE_QUANTIZE_INTERPOLATOR = 604;
    public static final int TYPE_QUANTIZE_INTERPOLATOR_ID = 612;
    public static final int TYPE_QUANTIZE_INTERPOLATOR_TYPE = 611;
    public static final int TYPE_QUANTIZE_MOTIONSTEPS = 610;
    public static final int TYPE_QUANTIZE_MOTION_PHASE = 602;
    public static final int TYPE_STAGGER = 600;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o11 = "QuantizeInterpolatorType";
        o12 = "QuantizeInterpolatorID";
        o0 = "Stagger";
        o1 = "PathRotate";
        o2 = "QuantizeMotionPhase";
        o3 = "TransitionEasing";
        o4 = "QuantizeInterpolator";
        o5 = "AnimateRelativeTo";
        o6 = "AnimateCircleAngleTo";
        o7 = "PathMotionArc";
        o8 = "DrawPath";
        o9 = "PolarRelativeTo";
        o10 = "QuantizeMotionSteps";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12};
        api.androidx.constraintlayout.core.motion.utils.TypedValues$Motion.KEY_WORDS = o0;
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
                        case -2033446275: block = 38; continue;
                        case -1532277420: block = 35; continue;
                        case -1529145600: block = 32; continue;
                        case -1498310144: block = 29; continue;
                        case -1030753096: block = 26; continue;
                        case -762370135: block = 23; continue;
                        case -232872051: block = 20; continue;
                        case 1138491429: block = 17; continue;
                        case 1539234834: block = 14; continue;
                        case 1583722451: block = 11; continue;
                        case 1639368448: block = 8; continue;
                        case 1900899336: block = 5; continue;
                        case 2109694967: block = 2; continue;
                    }
                case 1:
                    iA0 = i1;
                    block = 41; continue;
                case 2:
                    o0 = "PathMotionArc";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    iA0 = 12;
                    block = 41; continue;
                case 5:
                    o0 = "AnimateRelativeTo";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    iA0 = 11;
                    block = 41; continue;
                case 8:
                    o0 = "TransitionEasing";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    iA0 = 10;
                    block = 41; continue;
                case 11:
                    o0 = "QuantizeInterpolatorID";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    iA0 = 9;
                    block = 41; continue;
                case 14:
                    o0 = "QuantizeInterpolatorType";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    block = 1; continue;
                case 16:
                    iA0 = 8;
                    block = 41; continue;
                case 17:
                    o0 = "PolarRelativeTo";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    iA0 = 7;
                    block = 41; continue;
                case 20:
                    o0 = "Stagger";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 22; continue; }
                case 21:
                    block = 1; continue;
                case 22:
                    iA0 = 6;
                    block = 41; continue;
                case 23:
                    o0 = "DrawPath";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 25; continue; }
                case 24:
                    block = 1; continue;
                case 25:
                    iA0 = 5;
                    block = 41; continue;
                case 26:
                    o0 = "QuantizeInterpolator";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 28; continue; }
                case 27:
                    block = 1; continue;
                case 28:
                    iA0 = 4;
                    block = 41; continue;
                case 29:
                    o0 = "PathRotate";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 31; continue; }
                case 30:
                    block = 1; continue;
                case 31:
                    iA0 = 3;
                    block = 41; continue;
                case 32:
                    o0 = "QuantizeMotionSteps";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 34; continue; }
                case 33:
                    block = 1; continue;
                case 34:
                    iA0 = 2;
                    block = 41; continue;
                case 35:
                    o0 = "QuantizeMotionPhase";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 37; continue; }
                case 36:
                    block = 1; continue;
                case 37:
                    iA0 = 1;
                    block = 41; continue;
                case 38:
                    o0 = "AnimateCircleAngleTo";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 40; continue; }
                case 39:
                    block = 1; continue;
                case 40:
                    iA0 = 0;
                    arg1 = null;
                case 41:
                    switch (iA0) {
                        case 0: block = 55; continue;
                        case 1: block = 54; continue;
                        case 2: block = 53; continue;
                        case 3: block = 52; continue;
                        case 4: block = 51; continue;
                        case 5: block = 50; continue;
                        case 6: block = 49; continue;
                        case 7: block = 48; continue;
                        case 8: block = 47; continue;
                        case 9: block = 46; continue;
                        case 10: block = 45; continue;
                        case 11: block = 44; continue;
                        case 12: block = 43; continue;
                    }
                case 42:
                    return i1;
                case 43:
                    iA0 = 607;
                    return iA0;
                case 44:
                    iA0 = 605;
                    return iA0;
                case 45:
                    iA0 = 603;
                    return iA0;
                case 46:
                    iA0 = 612;
                    return iA0;
                case 47:
                    iA0 = 611;
                    return iA0;
                case 48:
                    iA0 = 609;
                    return iA0;
                case 49:
                    iA0 = 600;
                    return iA0;
                case 50:
                    iA0 = 608;
                    return iA0;
                case 51:
                    iA0 = 604;
                    return iA0;
                case 52:
                    iA0 = 601;
                    return iA0;
                case 53:
                    iA0 = 610;
                    return iA0;
                case 54:
                    iA0 = 602;
                    return iA0;
                case 55:
                    iA0 = 606;
                    return iA0;
            }
        }
    }
}
