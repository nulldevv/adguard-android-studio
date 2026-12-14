package androidx.core.view;

/** HapticFeedbackConstantsCompat.java */
public final class HapticFeedbackConstantsCompat {
    public static final int CLOCK_TICK = 4;
    public static final int CONFIRM = 16;
    public static final int CONTEXT_CLICK = 6;
    public static final int DRAG_START = 25;
    static final int FIRST_CONSTANT_INT = 0;
    public static final int FLAG_IGNORE_VIEW_SETTING = 1;
    public static final int GESTURE_END = 13;
    public static final int GESTURE_START = 12;
    public static final int GESTURE_THRESHOLD_ACTIVATE = 23;
    public static final int GESTURE_THRESHOLD_DEACTIVATE = 24;
    public static final int KEYBOARD_PRESS = 3;
    public static final int KEYBOARD_RELEASE = 7;
    public static final int KEYBOARD_TAP = 3;
    static final int LAST_CONSTANT_INT = 27;
    public static final int LONG_PRESS = 0;
    public static final int NO_HAPTICS = -1;
    public static final int REJECT = 17;
    public static final int SEGMENT_FREQUENT_TICK = 27;
    public static final int SEGMENT_TICK = 26;
    public static final int TEXT_HANDLE_MOVE = 9;
    public static final int TOGGLE_OFF = 22;
    public static final int TOGGLE_ON = 21;
    public static final int VIRTUAL_KEY = 1;
    public static final int VIRTUAL_KEY_RELEASE = 8;

    private HapticFeedbackConstantsCompat() {}

    public static int getFeedbackConstantOrFallback(int value) {
        if (value == NO_HAPTICS) return NO_HAPTICS;
        int sdk = android.os.Build.VERSION.SDK_INT;
        if (sdk < 34) {
            switch (value) {
                case TOGGLE_ON:
                case GESTURE_THRESHOLD_ACTIVATE:
                case SEGMENT_TICK:
                    return CONTEXT_CLICK;
                case TOGGLE_OFF:
                case GESTURE_THRESHOLD_DEACTIVATE:
                case SEGMENT_FREQUENT_TICK:
                    return CLOCK_TICK;
                case DRAG_START:
                    return LONG_PRESS;
            }
        }
        if (sdk < 30) {
            switch (value) {
                case GESTURE_START:
                case CONFIRM:
                    return VIRTUAL_KEY;
                case GESTURE_END:
                    return CONTEXT_CLICK;
                case REJECT:
                    return LONG_PRESS;
            }
        }
        return value;
    }
}
