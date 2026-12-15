package androidx.core.accessibilityservice;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.pm.PackageManager;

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

    private AccessibilityServiceInfoCompat() {
    }

    public static String capabilityToString(int number) {
        if (number != 1) {
            if (number != 2) {
                if (number != 4) {
                    return number != 8 ? "UNKNOWN" : "CAPABILITY_CAN_FILTER_KEY_EVENTS";
                } else {
                    return "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
                }
            } else {
                return "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION";
            }
        } else {
            return "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT";
        }
    }

    public static String feedbackTypeToString(int number) {
        StringBuilder builder = new StringBuilder();
        builder.append("[");

        while (number > 0) {
            int number2 = 1 << Integer.numberOfTrailingZeros(number);
            number &= ~number2;
            if (builder.length() > 1) {
                builder.append(", ");
            }

            if (number2 != 1) {
                if (number2 != 2) {
                    if (number2 != 4) {
                        if (number2 != 8) {
                            if (number2 == 16) {
                                builder.append("FEEDBACK_GENERIC");
                            }
                        } else {
                            builder.append("FEEDBACK_VISUAL");
                        }
                    } else {
                        builder.append("FEEDBACK_AUDIBLE");
                    }
                } else {
                    builder.append("FEEDBACK_HAPTIC");
                }
            } else {
                builder.append("FEEDBACK_SPOKEN");
            }
        }

        builder.append("]");
        return builder.toString();
    }

    public static String flagToString(int number) {
        if (number != 1) {
            if (number != 2) {
                if (number != 4) {
                    if (number != 8) {
                        if (number != 16) {
                            return number != 32 ? null : "FLAG_REQUEST_FILTER_KEY_EVENTS";
                        } else {
                            return "FLAG_REPORT_VIEW_IDS";
                        }
                    } else {
                        return "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
                    }
                } else {
                    return "FLAG_REQUEST_TOUCH_EXPLORATION_MODE";
                }
            } else {
                return "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS";
            }
        } else {
            return "DEFAULT";
        }
    }

    public static int getCapabilities(AccessibilityServiceInfo accessibilityServiceInfo) {
        return accessibilityServiceInfo.getCapabilities();
    }

    public static String loadDescription(AccessibilityServiceInfo accessibilityServiceInfo, PackageManager packageManager) {
        return accessibilityServiceInfo.loadDescription(packageManager);
    }
}
