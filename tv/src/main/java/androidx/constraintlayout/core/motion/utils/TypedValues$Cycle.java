package androidx.constraintlayout.core.motion.utils;

/** TypedValues.java */
public interface TypedValues$Cycle {
    String[] KEY_WORDS = new String[]{
        "curveFit",
        "visibility",
        "alpha",
        "translationX",
        "translationY",
        "translationZ",
        "elevation",
        "rotationX",
        "rotationY",
        "rotationZ",
        "scaleX",
        "scaleY",
        "pivotX",
        "pivotY",
        "progress",
        "pathRotate",
        "easing",
        "waveShape",
        "customWave",
        "period",
        "offset",
        "phase"
    };
    String S_ALPHA = "alpha";
    String S_CURVE_FIT = "curveFit";
    String S_CUSTOM_WAVE_SHAPE = "customWave";
    String S_EASING = "easing";
    String S_ELEVATION = "elevation";
    String S_PATH_ROTATE = "pathRotate";
    String S_PIVOT_X = "pivotX";
    String S_PIVOT_Y = "pivotY";
    String S_PROGRESS = "progress";
    String S_ROTATION_X = "rotationX";
    String S_ROTATION_Y = "rotationY";
    String S_ROTATION_Z = "rotationZ";
    String S_SCALE_X = "scaleX";
    String S_SCALE_Y = "scaleY";
    String S_TRANSLATION_X = "translationX";
    String S_TRANSLATION_Y = "translationY";
    String S_TRANSLATION_Z = "translationZ";
    String S_VISIBILITY = "visibility";
    String S_WAVE_OFFSET = "offset";
    String S_WAVE_PERIOD = "period";
    String S_WAVE_PHASE = "phase";
    String S_WAVE_SHAPE = "waveShape";
    int TYPE_ALPHA = 403;
    int TYPE_CURVE_FIT = 401;
    int TYPE_CUSTOM_WAVE_SHAPE = 422;
    int TYPE_EASING = 420;
    int TYPE_ELEVATION = 307;
    int TYPE_PATH_ROTATE = 416;
    int TYPE_PIVOT_X = 313;
    int TYPE_PIVOT_Y = 314;
    int TYPE_PROGRESS = 315;
    int TYPE_ROTATION_X = 308;
    int TYPE_ROTATION_Y = 309;
    int TYPE_ROTATION_Z = 310;
    int TYPE_SCALE_X = 311;
    int TYPE_SCALE_Y = 312;
    int TYPE_TRANSLATION_X = 304;
    int TYPE_TRANSLATION_Y = 305;
    int TYPE_TRANSLATION_Z = 306;
    int TYPE_VISIBILITY = 402;
    int TYPE_WAVE_OFFSET = 424;
    int TYPE_WAVE_PERIOD = 423;
    int TYPE_WAVE_PHASE = 425;
    int TYPE_WAVE_SHAPE = 421;

    static int getId(String text) {
        byte octet;
        label92: {
            text.hashCode();
            switch (text.hashCode()) {
                case -1310311125:
                    if (text.equals("easing")) {
                        octet = 0;
                        break label92;
                    }
                    break;
                case -1249320806:
                    if (text.equals("rotationX")) {
                        octet = 1;
                        break label92;
                    }
                    break;
                case -1249320805:
                    if (text.equals("rotationY")) {
                        octet = 2;
                        break label92;
                    }
                    break;
                case -1249320804:
                    if (text.equals("rotationZ")) {
                        octet = 3;
                        break label92;
                    }
                    break;
                case -1225497657:
                    if (text.equals("translationX")) {
                        octet = 4;
                        break label92;
                    }
                    break;
                case -1225497656:
                    if (text.equals("translationY")) {
                        octet = 5;
                        break label92;
                    }
                    break;
                case -1225497655:
                    if (text.equals("translationZ")) {
                        octet = 6;
                        break label92;
                    }
                    break;
                case -1001078227:
                    if (text.equals("progress")) {
                        octet = 7;
                        break label92;
                    }
                    break;
                case -987906986:
                    if (text.equals("pivotX")) {
                        octet = 8;
                        break label92;
                    }
                    break;
                case -987906985:
                    if (text.equals("pivotY")) {
                        octet = 9;
                        break label92;
                    }
                    break;
                case -908189618:
                    if (text.equals("scaleX")) {
                        octet = 10;
                        break label92;
                    }
                    break;
                case -908189617:
                    if (text.equals("scaleY")) {
                        octet = 11;
                        break label92;
                    }
                    break;
                case 92909918:
                    if (text.equals("alpha")) {
                        octet = 12;
                        break label92;
                    }
                    break;
                case 579057826:
                    if (text.equals("curveFit")) {
                        octet = 13;
                        break label92;
                    }
                    break;
                case 803192288:
                    if (text.equals("pathRotate")) {
                        octet = 14;
                        break label92;
                    }
                    break;
                case 1941332754:
                    if (text.equals("visibility")) {
                        octet = 15;
                        break label92;
                    }
            }

            octet = -1;
        }

        switch (octet) {
            case 0:
                return 420;
            case 1:
                return 308;
            case 2:
                return 309;
            case 3:
                return 310;
            case 4:
                return 304;
            case 5:
                return 305;
            case 6:
                return 306;
            case 7:
                return 315;
            case 8:
                return 313;
            case 9:
                return 314;
            case 10:
                return 311;
            case 11:
                return 312;
            case 12:
                return 403;
            case 13:
                return 401;
            case 14:
                return 416;
            case 15:
                return 402;
            default:
                return -1;
        }
    }
}
