package androidx.constraintlayout.core.motion.utils;

/** TypedValues.java */
public interface TypedValues$Position {
    String[] KEY_WORDS = new String[]{"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};
    String S_DRAWPATH = "drawPath";
    String S_PERCENT_HEIGHT = "percentHeight";
    String S_PERCENT_WIDTH = "percentWidth";
    String S_PERCENT_X = "percentX";
    String S_PERCENT_Y = "percentY";
    String S_SIZE_PERCENT = "sizePercent";
    String S_TRANSITION_EASING = "transitionEasing";
    int TYPE_CURVE_FIT = 508;
    int TYPE_DRAWPATH = 502;
    int TYPE_PATH_MOTION_ARC = 509;
    int TYPE_PERCENT_HEIGHT = 504;
    int TYPE_PERCENT_WIDTH = 503;
    int TYPE_PERCENT_X = 506;
    int TYPE_PERCENT_Y = 507;
    int TYPE_POSITION_TYPE = 510;
    int TYPE_SIZE_PERCENT = 505;
    int TYPE_TRANSITION_EASING = 501;

    static int getId(String text) {
        byte octet;
        label47: {
            text.hashCode();
            switch (text.hashCode()) {
                case -1812823328:
                    if (text.equals("transitionEasing")) {
                        octet = 0;
                        break label47;
                    }
                    break;
                case -1127236479:
                    if (text.equals("percentWidth")) {
                        octet = 1;
                        break label47;
                    }
                    break;
                case -1017587252:
                    if (text.equals("percentHeight")) {
                        octet = 2;
                        break label47;
                    }
                    break;
                case -827014263:
                    if (text.equals("drawPath")) {
                        octet = 3;
                        break label47;
                    }
                    break;
                case -200259324:
                    if (text.equals("sizePercent")) {
                        octet = 4;
                        break label47;
                    }
                    break;
                case 428090547:
                    if (text.equals("percentX")) {
                        octet = 5;
                        break label47;
                    }
                    break;
                case 428090548:
                    if (text.equals("percentY")) {
                        octet = 6;
                        break label47;
                    }
            }

            octet = -1;
        }

        switch (octet) {
            case 0:
                return 501;
            case 1:
                return 503;
            case 2:
                return 504;
            case 3:
                return 502;
            case 4:
                return 505;
            case 5:
                return 506;
            case 6:
                return 507;
            default:
                return -1;
        }
    }
}
