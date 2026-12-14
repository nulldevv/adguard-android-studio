package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.TypedValues$Position */
public final class TypedValues$Position {
    /** [Ljava/lang/String; */
    public static String[] KEY_WORDS;
    public static final String S_DRAWPATH = "drawPath";
    public static final String S_PERCENT_HEIGHT = "percentHeight";
    public static final String S_PERCENT_WIDTH = "percentWidth";
    public static final String S_PERCENT_X = "percentX";
    public static final String S_PERCENT_Y = "percentY";
    public static final String S_SIZE_PERCENT = "sizePercent";
    public static final String S_TRANSITION_EASING = "transitionEasing";
    public static final int TYPE_CURVE_FIT = 508;
    public static final int TYPE_DRAWPATH = 502;
    public static final int TYPE_PATH_MOTION_ARC = 509;
    public static final int TYPE_PERCENT_HEIGHT = 504;
    public static final int TYPE_PERCENT_WIDTH = 503;
    public static final int TYPE_PERCENT_X = 506;
    public static final int TYPE_PERCENT_Y = 507;
    public static final int TYPE_POSITION_TYPE = 510;
    public static final int TYPE_SIZE_PERCENT = 505;
    public static final int TYPE_TRANSITION_EASING = 501;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o5 = "percentX";
        o6 = "percentY";
        o0 = "transitionEasing";
        o1 = "drawPath";
        o2 = "percentWidth";
        o3 = "percentHeight";
        o4 = "sizePercent";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6};
        api.androidx.constraintlayout.core.motion.utils.TypedValues$Position.KEY_WORDS = o0;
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
                        case -1812823328: block = 20; continue;
                        case -1127236479: block = 17; continue;
                        case -1017587252: block = 14; continue;
                        case -827014263: block = 11; continue;
                        case -200259324: block = 8; continue;
                        case 428090547: block = 5; continue;
                        case 428090548: block = 2; continue;
                    }
                case 1:
                    iA0 = i1;
                    block = 23; continue;
                case 2:
                    o0 = "percentY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    iA0 = 6;
                    block = 23; continue;
                case 5:
                    o0 = "percentX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    iA0 = 5;
                    block = 23; continue;
                case 8:
                    o0 = "sizePercent";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    iA0 = 4;
                    block = 23; continue;
                case 11:
                    o0 = "drawPath";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    iA0 = 3;
                    block = 23; continue;
                case 14:
                    o0 = "percentHeight";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    block = 1; continue;
                case 16:
                    iA0 = 2;
                    block = 23; continue;
                case 17:
                    o0 = "percentWidth";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    iA0 = 1;
                    block = 23; continue;
                case 20:
                    o0 = "transitionEasing";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 22; continue; }
                case 21:
                    block = 1; continue;
                case 22:
                    iA0 = 0;
                    arg1 = null;
                case 23:
                    switch (iA0) {
                        case 0: block = 31; continue;
                        case 1: block = 30; continue;
                        case 2: block = 29; continue;
                        case 3: block = 28; continue;
                        case 4: block = 27; continue;
                        case 5: block = 26; continue;
                        case 6: block = 25; continue;
                    }
                case 24:
                    return i1;
                case 25:
                    iA0 = 507;
                    return iA0;
                case 26:
                    iA0 = 506;
                    return iA0;
                case 27:
                    iA0 = 505;
                    return iA0;
                case 28:
                    iA0 = 502;
                    return iA0;
                case 29:
                    iA0 = 504;
                    return iA0;
                case 30:
                    iA0 = 503;
                    return iA0;
                case 31:
                    iA0 = 501;
                    return iA0;
            }
        }
    }
}
