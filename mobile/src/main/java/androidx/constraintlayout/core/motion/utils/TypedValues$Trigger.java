package androidx.constraintlayout.core.motion.utils;

/** TypedValues.java */
public interface TypedValues$Trigger {
    String CROSS = "CROSS";
    String[] KEY_WORDS = new String[]{
        "viewTransitionOnCross",
        "viewTransitionOnPositiveCross",
        "viewTransitionOnNegativeCross",
        "postLayout",
        "triggerSlack",
        "triggerCollisionView",
        "triggerCollisionId",
        "triggerID",
        "positiveCross",
        "negativeCross",
        "triggerReceiver",
        "CROSS"
    };
    String NEGATIVE_CROSS = "negativeCross";
    String POSITIVE_CROSS = "positiveCross";
    String POST_LAYOUT = "postLayout";
    String TRIGGER_COLLISION_ID = "triggerCollisionId";
    String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
    String TRIGGER_ID = "triggerID";
    String TRIGGER_RECEIVER = "triggerReceiver";
    String TRIGGER_SLACK = "triggerSlack";
    int TYPE_CROSS = 312;
    int TYPE_NEGATIVE_CROSS = 310;
    int TYPE_POSITIVE_CROSS = 309;
    int TYPE_POST_LAYOUT = 304;
    int TYPE_TRIGGER_COLLISION_ID = 307;
    int TYPE_TRIGGER_COLLISION_VIEW = 306;
    int TYPE_TRIGGER_ID = 308;
    int TYPE_TRIGGER_RECEIVER = 311;
    int TYPE_TRIGGER_SLACK = 305;
    int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
    int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
    int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
    String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";

    static int getId(String text) {
        byte octet;
        label72: {
            text.hashCode();
            switch (text.hashCode()) {
                case -1594793529:
                    if (text.equals("positiveCross")) {
                        octet = 0;
                        break label72;
                    }
                    break;
                case -966421266:
                    if (text.equals("viewTransitionOnPositiveCross")) {
                        octet = 1;
                        break label72;
                    }
                    break;
                case -786670827:
                    if (text.equals("triggerCollisionId")) {
                        octet = 2;
                        break label72;
                    }
                    break;
                case -648752941:
                    if (text.equals("triggerID")) {
                        octet = 3;
                        break label72;
                    }
                    break;
                case -638126837:
                    if (text.equals("negativeCross")) {
                        octet = 4;
                        break label72;
                    }
                    break;
                case -76025313:
                    if (text.equals("triggerCollisionView")) {
                        octet = 5;
                        break label72;
                    }
                    break;
                case -9754574:
                    if (text.equals("viewTransitionOnNegativeCross")) {
                        octet = 6;
                        break label72;
                    }
                    break;
                case 64397344:
                    if (text.equals("CROSS")) {
                        octet = 7;
                        break label72;
                    }
                    break;
                case 364489912:
                    if (text.equals("triggerSlack")) {
                        octet = 8;
                        break label72;
                    }
                    break;
                case 1301930599:
                    if (text.equals("viewTransitionOnCross")) {
                        octet = 9;
                        break label72;
                    }
                    break;
                case 1401391082:
                    if (text.equals("postLayout")) {
                        octet = 10;
                        break label72;
                    }
                    break;
                case 1535404999:
                    if (text.equals("triggerReceiver")) {
                        octet = 11;
                        break label72;
                    }
            }

            octet = -1;
        }

        switch (octet) {
            case 0:
                return 309;
            case 1:
                return 302;
            case 2:
                return 307;
            case 3:
                return 308;
            case 4:
                return 310;
            case 5:
                return 306;
            case 6:
                return 303;
            case 7:
                return 312;
            case 8:
                return 305;
            case 9:
                return 301;
            case 10:
                return 304;
            case 11:
                return 311;
            default:
                return -1;
        }
    }
}
