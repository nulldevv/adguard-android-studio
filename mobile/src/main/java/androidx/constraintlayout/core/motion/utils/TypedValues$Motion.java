package androidx.constraintlayout.core.motion.utils;

/** TypedValues.java */
public interface TypedValues$Motion {
    String[] KEY_WORDS = new String[]{
        "Stagger",
        "PathRotate",
        "QuantizeMotionPhase",
        "TransitionEasing",
        "QuantizeInterpolator",
        "AnimateRelativeTo",
        "AnimateCircleAngleTo",
        "PathMotionArc",
        "DrawPath",
        "PolarRelativeTo",
        "QuantizeMotionSteps",
        "QuantizeInterpolatorType",
        "QuantizeInterpolatorID"
    };
    String S_ANIMATE_CIRCLEANGLE_TO = "AnimateCircleAngleTo";
    String S_ANIMATE_RELATIVE_TO = "AnimateRelativeTo";
    String S_DRAW_PATH = "DrawPath";
    String S_EASING = "TransitionEasing";
    String S_PATHMOTION_ARC = "PathMotionArc";
    String S_PATH_ROTATE = "PathRotate";
    String S_POLAR_RELATIVETO = "PolarRelativeTo";
    String S_QUANTIZE_INTERPOLATOR = "QuantizeInterpolator";
    String S_QUANTIZE_INTERPOLATOR_ID = "QuantizeInterpolatorID";
    String S_QUANTIZE_INTERPOLATOR_TYPE = "QuantizeInterpolatorType";
    String S_QUANTIZE_MOTIONSTEPS = "QuantizeMotionSteps";
    String S_QUANTIZE_MOTION_PHASE = "QuantizeMotionPhase";
    String S_STAGGER = "Stagger";
    int TYPE_ANIMATE_CIRCLEANGLE_TO = 606;
    int TYPE_ANIMATE_RELATIVE_TO = 605;
    int TYPE_DRAW_PATH = 608;
    int TYPE_EASING = 603;
    int TYPE_PATHMOTION_ARC = 607;
    int TYPE_PATH_ROTATE = 601;
    int TYPE_POLAR_RELATIVETO = 609;
    int TYPE_QUANTIZE_INTERPOLATOR = 604;
    int TYPE_QUANTIZE_INTERPOLATOR_ID = 612;
    int TYPE_QUANTIZE_INTERPOLATOR_TYPE = 611;
    int TYPE_QUANTIZE_MOTIONSTEPS = 610;
    int TYPE_QUANTIZE_MOTION_PHASE = 602;
    int TYPE_STAGGER = 600;

    static int getId(String text) {
        byte octet;
        label77: {
            text.hashCode();
            switch (text.hashCode()) {
                case -2033446275:
                    if (text.equals("AnimateCircleAngleTo")) {
                        octet = 0;
                        break label77;
                    }
                    break;
                case -1532277420:
                    if (text.equals("QuantizeMotionPhase")) {
                        octet = 1;
                        break label77;
                    }
                    break;
                case -1529145600:
                    if (text.equals("QuantizeMotionSteps")) {
                        octet = 2;
                        break label77;
                    }
                    break;
                case -1498310144:
                    if (text.equals("PathRotate")) {
                        octet = 3;
                        break label77;
                    }
                    break;
                case -1030753096:
                    if (text.equals("QuantizeInterpolator")) {
                        octet = 4;
                        break label77;
                    }
                    break;
                case -762370135:
                    if (text.equals("DrawPath")) {
                        octet = 5;
                        break label77;
                    }
                    break;
                case -232872051:
                    if (text.equals("Stagger")) {
                        octet = 6;
                        break label77;
                    }
                    break;
                case 1138491429:
                    if (text.equals("PolarRelativeTo")) {
                        octet = 7;
                        break label77;
                    }
                    break;
                case 1539234834:
                    if (text.equals("QuantizeInterpolatorType")) {
                        octet = 8;
                        break label77;
                    }
                    break;
                case 1583722451:
                    if (text.equals("QuantizeInterpolatorID")) {
                        octet = 9;
                        break label77;
                    }
                    break;
                case 1639368448:
                    if (text.equals("TransitionEasing")) {
                        octet = 10;
                        break label77;
                    }
                    break;
                case 1900899336:
                    if (text.equals("AnimateRelativeTo")) {
                        octet = 11;
                        break label77;
                    }
                    break;
                case 2109694967:
                    if (text.equals("PathMotionArc")) {
                        octet = 12;
                        break label77;
                    }
            }

            octet = -1;
        }

        switch (octet) {
            case 0:
                return 606;
            case 1:
                return 602;
            case 2:
                return 610;
            case 3:
                return 601;
            case 4:
                return 604;
            case 5:
                return 608;
            case 6:
                return 600;
            case 7:
                return 609;
            case 8:
                return 611;
            case 9:
                return 612;
            case 10:
                return 603;
            case 11:
                return 605;
            case 12:
                return 607;
            default:
                return -1;
        }
    }
}
