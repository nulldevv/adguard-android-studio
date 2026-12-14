package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.TypedValues$Trigger */
public final class TypedValues$Trigger {
    public static final String CROSS = "CROSS";
    /** [Ljava/lang/String; */
    public static String[] KEY_WORDS;
    public static final String NEGATIVE_CROSS = "negativeCross";
    public static final String POSITIVE_CROSS = "positiveCross";
    public static final String POST_LAYOUT = "postLayout";
    public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
    public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
    public static final String TRIGGER_ID = "triggerID";
    public static final String TRIGGER_RECEIVER = "triggerReceiver";
    public static final String TRIGGER_SLACK = "triggerSlack";
    public static final int TYPE_CROSS = 312;
    public static final int TYPE_NEGATIVE_CROSS = 310;
    public static final int TYPE_POSITIVE_CROSS = 309;
    public static final int TYPE_POST_LAYOUT = 304;
    public static final int TYPE_TRIGGER_COLLISION_ID = 307;
    public static final int TYPE_TRIGGER_COLLISION_VIEW = 306;
    public static final int TYPE_TRIGGER_ID = 308;
    public static final int TYPE_TRIGGER_RECEIVER = 311;
    public static final int TYPE_TRIGGER_SLACK = 305;
    public static final int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
    public static final int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
    public static final int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
    public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        o10 = "triggerReceiver";
        o11 = "CROSS";
        o0 = "viewTransitionOnCross";
        o1 = "viewTransitionOnPositiveCross";
        o2 = "viewTransitionOnNegativeCross";
        o3 = "postLayout";
        o4 = "triggerSlack";
        o5 = "triggerCollisionView";
        o6 = "triggerCollisionId";
        o7 = "triggerID";
        o8 = "positiveCross";
        o9 = "negativeCross";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11};
        api.androidx.constraintlayout.core.motion.utils.TypedValues$Trigger.KEY_WORDS = o0;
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
                        case -1594793529: block = 35; continue;
                        case -966421266: block = 32; continue;
                        case -786670827: block = 29; continue;
                        case -648752941: block = 26; continue;
                        case -638126837: block = 23; continue;
                        case -76025313: block = 20; continue;
                        case -9754574: block = 17; continue;
                        case 64397344: block = 14; continue;
                        case 364489912: block = 11; continue;
                        case 1301930599: block = 8; continue;
                        case 1401391082: block = 5; continue;
                        case 1535404999: block = 2; continue;
                    }
                case 1:
                    iA0 = i1;
                    block = 38; continue;
                case 2:
                    o0 = "triggerReceiver";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    iA0 = 11;
                    block = 38; continue;
                case 5:
                    o0 = "postLayout";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    iA0 = 10;
                    block = 38; continue;
                case 8:
                    o0 = "viewTransitionOnCross";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    iA0 = 9;
                    block = 38; continue;
                case 11:
                    o0 = "triggerSlack";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    iA0 = 8;
                    block = 38; continue;
                case 14:
                    o0 = "CROSS";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    block = 1; continue;
                case 16:
                    iA0 = 7;
                    block = 38; continue;
                case 17:
                    o0 = "viewTransitionOnNegativeCross";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    iA0 = 6;
                    block = 38; continue;
                case 20:
                    o0 = "triggerCollisionView";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 22; continue; }
                case 21:
                    block = 1; continue;
                case 22:
                    iA0 = 5;
                    block = 38; continue;
                case 23:
                    o0 = "negativeCross";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 25; continue; }
                case 24:
                    block = 1; continue;
                case 25:
                    iA0 = 4;
                    block = 38; continue;
                case 26:
                    o0 = "triggerID";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 28; continue; }
                case 27:
                    block = 1; continue;
                case 28:
                    iA0 = 3;
                    block = 38; continue;
                case 29:
                    o0 = "triggerCollisionId";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 31; continue; }
                case 30:
                    block = 1; continue;
                case 31:
                    iA0 = 2;
                    block = 38; continue;
                case 32:
                    o0 = "viewTransitionOnPositiveCross";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 34; continue; }
                case 33:
                    block = 1; continue;
                case 34:
                    iA0 = 1;
                    block = 38; continue;
                case 35:
                    o0 = "positiveCross";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 37; continue; }
                case 36:
                    block = 1; continue;
                case 37:
                    iA0 = 0;
                    arg1 = null;
                case 38:
                    switch (iA0) {
                        case 0: block = 51; continue;
                        case 1: block = 50; continue;
                        case 2: block = 49; continue;
                        case 3: block = 48; continue;
                        case 4: block = 47; continue;
                        case 5: block = 46; continue;
                        case 6: block = 45; continue;
                        case 7: block = 44; continue;
                        case 8: block = 43; continue;
                        case 9: block = 42; continue;
                        case 10: block = 41; continue;
                        case 11: block = 40; continue;
                    }
                case 39:
                    return i1;
                case 40:
                    iA0 = 311;
                    return iA0;
                case 41:
                    iA0 = 304;
                    return iA0;
                case 42:
                    iA0 = 301;
                    return iA0;
                case 43:
                    iA0 = 305;
                    return iA0;
                case 44:
                    iA0 = 312;
                    return iA0;
                case 45:
                    iA0 = 303;
                    return iA0;
                case 46:
                    iA0 = 306;
                    return iA0;
                case 47:
                    iA0 = 310;
                    return iA0;
                case 48:
                    iA0 = 308;
                    return iA0;
                case 49:
                    iA0 = 307;
                    return iA0;
                case 50:
                    iA0 = 302;
                    return iA0;
                case 51:
                    iA0 = 309;
                    return iA0;
            }
        }
    }
}
