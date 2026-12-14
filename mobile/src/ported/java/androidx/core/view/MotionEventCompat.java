package androidx.core.view;

/** MotionEventCompat.java */
public final class MotionEventCompat {
    public static final int ACTION_HOVER_ENTER = 9;
    public static final int ACTION_HOVER_EXIT = 10;
    public static final int ACTION_HOVER_MOVE = 7;
    public static final int ACTION_MASK = 255;
    public static final int ACTION_POINTER_DOWN = 5;
    public static final int ACTION_POINTER_INDEX_MASK = 65280;
    public static final int ACTION_POINTER_INDEX_SHIFT = 8;
    public static final int ACTION_POINTER_UP = 6;
    public static final int ACTION_SCROLL = 8;
    public static final int AXIS_BRAKE = 23;
    public static final int AXIS_DISTANCE = 24;
    public static final int AXIS_GAS = 22;
    public static final int AXIS_GENERIC_1 = 32;
    public static final int AXIS_GENERIC_10 = 41;
    public static final int AXIS_GENERIC_11 = 42;
    public static final int AXIS_GENERIC_12 = 43;
    public static final int AXIS_GENERIC_13 = 44;
    public static final int AXIS_GENERIC_14 = 45;
    public static final int AXIS_GENERIC_15 = 46;
    public static final int AXIS_GENERIC_16 = 47;
    public static final int AXIS_GENERIC_2 = 33;
    public static final int AXIS_GENERIC_3 = 34;
    public static final int AXIS_GENERIC_4 = 35;
    public static final int AXIS_GENERIC_5 = 36;
    public static final int AXIS_GENERIC_6 = 37;
    public static final int AXIS_GENERIC_7 = 38;
    public static final int AXIS_GENERIC_8 = 39;
    public static final int AXIS_GENERIC_9 = 40;
    public static final int AXIS_HAT_X = 15;
    public static final int AXIS_HAT_Y = 16;
    public static final int AXIS_HSCROLL = 10;
    public static final int AXIS_LTRIGGER = 17;
    public static final int AXIS_ORIENTATION = 8;
    public static final int AXIS_PRESSURE = 2;
    public static final int AXIS_RELATIVE_X = 27;
    public static final int AXIS_RELATIVE_Y = 28;
    public static final int AXIS_RTRIGGER = 18;
    public static final int AXIS_RUDDER = 20;
    public static final int AXIS_RX = 12;
    public static final int AXIS_RY = 13;
    public static final int AXIS_RZ = 14;
    public static final int AXIS_SCROLL = 26;
    public static final int AXIS_SIZE = 3;
    public static final int AXIS_THROTTLE = 19;
    public static final int AXIS_TILT = 25;
    public static final int AXIS_TOOL_MAJOR = 6;
    public static final int AXIS_TOOL_MINOR = 7;
    public static final int AXIS_TOUCH_MAJOR = 4;
    public static final int AXIS_TOUCH_MINOR = 5;
    public static final int AXIS_VSCROLL = 9;
    public static final int AXIS_WHEEL = 21;
    public static final int AXIS_X = 0;
    public static final int AXIS_Y = 1;
    public static final int AXIS_Z = 11;
    public static final int BUTTON_PRIMARY = 1;

    private MotionEventCompat() {}

    public static int findPointerIndex(android.view.MotionEvent motionEvent, int value) {
        return motionEvent.findPointerIndex(value);
    }

    public static int getActionIndex(android.view.MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    public static int getActionMasked(android.view.MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    public static float getAxisValue(android.view.MotionEvent motionEvent, int value) {
        return motionEvent.getAxisValue(value);
    }

    public static float getAxisValue(android.view.MotionEvent motionEvent, int value, int value2) {
        return motionEvent.getAxisValue(value, value2);
    }

    public static int getButtonState(android.view.MotionEvent motionEvent) {
        return motionEvent.getButtonState();
    }

    public static int getPointerCount(android.view.MotionEvent motionEvent) {
        return motionEvent.getPointerCount();
    }

    public static int getPointerId(android.view.MotionEvent motionEvent, int value) {
        return motionEvent.getPointerId(value);
    }

    public static int getSource(android.view.MotionEvent motionEvent) {
        return motionEvent.getSource();
    }

    public static float getX(android.view.MotionEvent motionEvent, int value) {
        return motionEvent.getX(value);
    }

    public static float getY(android.view.MotionEvent motionEvent, int value) {
        return motionEvent.getY(value);
    }

    public static boolean isFromSource(android.view.MotionEvent motionEvent, int value) {
        int value2 = motionEvent.getSource();
        int value3 = (value2 & value);
        if (value3 != value) {
            return false;
        }
        return true;
    }
}
