package androidx.core.view;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.Display.Mode;
import androidx.core.view.DisplayCompat$ModeCompat;

/** DisplayCompat.java */
class DisplayCompat$Api23Impl {
    private DisplayCompat$Api23Impl() {
    }

    public static DisplayCompat$ModeCompat getMode(Context context, Display display) {
        Mode mode = display.getMode();
        Point currentDisplaySizeFromWorkarounds = DisplayCompat.getCurrentDisplaySizeFromWorkarounds(context, display);
        DisplayCompat$ModeCompat modeCompat;
        if (currentDisplaySizeFromWorkarounds != null && !physicalSizeEquals(mode, currentDisplaySizeFromWorkarounds)) {
            modeCompat = new DisplayCompat$ModeCompat(mode, currentDisplaySizeFromWorkarounds);
        } else {
            modeCompat = new DisplayCompat$ModeCompat(mode, true);
        }

        return modeCompat;
    }

    public static DisplayCompat$ModeCompat[] getSupportedModes(Context context, Display display) {
        Mode[] supportedModes = display.getSupportedModes();
        DisplayCompat$ModeCompat[] values = new DisplayCompat$ModeCompat[supportedModes.length];
        Mode mode = display.getMode();
        Point currentDisplaySizeFromWorkarounds = DisplayCompat.getCurrentDisplaySizeFromWorkarounds(context, display);
        byte octet = 0;
        int number = octet;
        if (currentDisplaySizeFromWorkarounds != null) {
            if (!physicalSizeEquals(mode, currentDisplaySizeFromWorkarounds)) {
                for (int index = 0; index < supportedModes.length; index++) {
                    DisplayCompat$ModeCompat modeCompat;
                    if (physicalSizeEquals(supportedModes[index], mode)) {
                        modeCompat = new DisplayCompat$ModeCompat(supportedModes[index], currentDisplaySizeFromWorkarounds);
                    } else {
                        modeCompat = new DisplayCompat$ModeCompat(supportedModes[index], false);
                    }

                    values[index] = modeCompat;
                }

                return values;
            }

            number = octet;
        }

        while (number < supportedModes.length) {
            boolean flag = physicalSizeEquals(supportedModes[number], mode);
            values[number] = new DisplayCompat$ModeCompat(supportedModes[number], flag);
            number++;
        }

        return values;
    }

    public static boolean isCurrentModeTheLargestMode(Display display) {
        Mode mode = display.getMode();

        for (Object elementOfvar5 : display.getSupportedModes()) {
            Mode mode2 = (Mode) elementOfvar5;
            if (mode.getPhysicalHeight() < mode2.getPhysicalHeight() || mode.getPhysicalWidth() < mode2.getPhysicalWidth()) {
                return false;
            }
        }

        return true;
    }

    public static boolean physicalSizeEquals(Mode mode, Point point) {
        boolean flag;
        if ((mode.getPhysicalWidth() != point.x || mode.getPhysicalHeight() != point.y)
            && (mode.getPhysicalWidth() != point.y || mode.getPhysicalHeight() != point.x)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public static boolean physicalSizeEquals(Mode mode, Mode mode2) {
        boolean flag = mode.getPhysicalWidth() == mode2.getPhysicalWidth() && mode.getPhysicalHeight() == mode2.getPhysicalHeight();

        return flag;
    }
}
