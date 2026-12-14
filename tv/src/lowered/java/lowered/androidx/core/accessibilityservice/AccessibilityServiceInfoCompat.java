package lowered.androidx.core.accessibilityservice;

/** androidx.core.accessibilityservice.AccessibilityServiceInfoCompat */
public final class AccessibilityServiceInfoCompat {
    public static final int CAPABILITY_CAN_FILTER_KEY_EVENTS = 8;
    public static final int CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY = 4;
    public static final int CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION = 2;
    public static final int CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT = 1;
    public static final int FEEDBACK_ALL_MASK = -1;
    public static final int FEEDBACK_BRAILLE = 32;
    public static final int FLAG_INCLUDE_NOT_IMPORTANT_VIEWS = 2;
    public static final int FLAG_REPORT_VIEW_IDS = 16;
    public static final int FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY = 8;
    public static final int FLAG_REQUEST_FILTER_KEY_EVENTS = 32;
    public static final int FLAG_REQUEST_TOUCH_EXPLORATION_MODE = 4;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** capabilityToString(I)Ljava/lang/String; */
    public static Object capabilityToString(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 4;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 8;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    oA0 = "UNKNOWN";
                    return oA0;
                case 5:
                    oA0 = "CAPABILITY_CAN_FILTER_KEY_EVENTS";
                    return oA0;
                case 6:
                    oA0 = "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
                    return oA0;
                case 7:
                    oA0 = "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION";
                    return oA0;
                case 8:
                    oA0 = "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT";
                    return oA0;
            }
        }
    }

    /** feedbackTypeToString(I)Ljava/lang/String; */
    public static Object feedbackTypeToString(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 1:
                    if (arg1 <= 0) { block = 15; continue; }
                case 2:
                    i1 = api.java.lang.Integer.numberOfTrailingZeros(arg1);
                    i2 = 1;
                    i1 = i2 << i1;
                    i3 = ~i1;
                    arg1 = arg1 & i3;
                    i3 = ((api.java.lang.StringBuilder) o0).length();
                    if (i3 <= i2) { block = 4; continue; }
                case 3:
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 4:
                    if (i1 == i2) { block = 14; continue; }
                case 5:
                    i2 = 2;
                    if (i1 == i2) { block = 13; continue; }
                case 6:
                    i2 = 4;
                    if (i1 == i2) { block = 12; continue; }
                case 7:
                    i2 = 8;
                    if (i1 == i2) { block = 11; continue; }
                case 8:
                    i2 = 16;
                    if (i1 == i2) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    o1 = "FEEDBACK_GENERIC";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 11:
                    o1 = "FEEDBACK_VISUAL";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 12:
                    o1 = "FEEDBACK_AUDIBLE";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 13:
                    o1 = "FEEDBACK_HAPTIC";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 14:
                    o1 = "FEEDBACK_SPOKEN";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 15:
                    oA0 = "]";
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
            }
        }
    }

    /** flagToString(I)Ljava/lang/String; */
    public static Object flagToString(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 12; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 11; continue; }
                case 2:
                    i0 = 4;
                    if (arg1 == i0) { block = 10; continue; }
                case 3:
                    i0 = 8;
                    if (arg1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 16;
                    if (arg1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 32;
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
                case 7:
                    oA0 = "FLAG_REQUEST_FILTER_KEY_EVENTS";
                    return oA0;
                case 8:
                    oA0 = "FLAG_REPORT_VIEW_IDS";
                    return oA0;
                case 9:
                    oA0 = "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
                    return oA0;
                case 10:
                    oA0 = "FLAG_REQUEST_TOUCH_EXPLORATION_MODE";
                    return oA0;
                case 11:
                    oA0 = "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS";
                    return oA0;
                case 12:
                    oA0 = "DEFAULT";
                    return oA0;
            }
        }
    }

    /** getCapabilities(Landroid/accessibilityservice/AccessibilityServiceInfo;)I */
    public static int getCapabilities(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.accessibilityservice.AccessibilityServiceInfo) arg1).getCapabilities();
        return iA0;
    }

    /** loadDescription(Landroid/accessibilityservice/AccessibilityServiceInfo;Landroid/content/pm/PackageManager;)Ljava/lang/String; */
    public static Object loadDescription(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.accessibilityservice.AccessibilityServiceInfo) arg1).loadDescription(arg2);
        return arg1;
    }
}
