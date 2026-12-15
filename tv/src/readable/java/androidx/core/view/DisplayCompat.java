package androidx.core.view;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import androidx.core.view.DisplayCompat$Api23Impl;
import androidx.core.view.DisplayCompat$ModeCompat;

public final class DisplayCompat {
    private static final int DISPLAY_SIZE_4K_HEIGHT = 2160;
    private static final int DISPLAY_SIZE_4K_WIDTH = 3840;

    private DisplayCompat() {
    }

    public static Point getCurrentDisplaySizeFromWorkarounds(Context context, Display display) {
        Point point = parsePhysicalDisplaySizeFromSystemProperties("vendor.display-size", display);
        if (point != null) {
            return point;
        } else {
            boolean flag = isSonyBravia4kTv(context);
            Object value = null;
            Point point2 = (Point)value;
            if (flag) {
                point2 = (Point)value;
                if (isCurrentModeTheLargestMode(display)) {
                    point2 = new Point(3840, 2160);
                }
            }

            return point2;
        }
    }

    private static Point getDisplaySize(Context context, Display display) {
        Point point = getCurrentDisplaySizeFromWorkarounds(context, display);
        if (point != null) {
            return point;
        } else {
            Point point2 = new Point();
            display.getRealSize(point2);
            return point2;
        }
    }

    public static DisplayCompat$ModeCompat getMode(Context context, Display display) {
        return DisplayCompat$Api23Impl.getMode(context, display);
    }

    public static DisplayCompat$ModeCompat[] getSupportedModes(Context context, Display display) {
        return DisplayCompat$Api23Impl.getSupportedModes(context, display);
    }

    private static String getSystemProperty(String text) {
        try {
            Class type = Class.forName("android.os.SystemProperties");
            return (String)type.getMethod("get", String.class).invoke(type, text);
        } catch (Exception error) {
            return null;
        }
    }

    public static boolean isCurrentModeTheLargestMode(Display display) {
        return DisplayCompat$Api23Impl.isCurrentModeTheLargestMode(display);
    }

    private static boolean isSonyBravia4kTv(Context context) {
        boolean flag;
        if (isTv(context)
            && "Sony".equals(Build.MANUFACTURER)
            && Build.MODEL.startsWith("BRAVIA")
            && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
            flag = true;
        } else {
            flag = false;
        }

        return flag;
    }

    private static boolean isTv(Context context) {
        UiModeManager uiModeManager = (UiModeManager)context.getSystemService("uimode");
        boolean flag = uiModeManager != null && uiModeManager.getCurrentModeType() == 4;

        return flag;
    }

    private static Point parseDisplaySize(String text) {
        String[] strings = text.trim().split("x", -1);
        if (strings.length == 2) {
            int number = Integer.parseInt(strings[0]);
            int number2 = Integer.parseInt(strings[1]);
            if (number > 0 && number2 > 0) {
                return new Point(number, number2);
            }
        }

        throw new NumberFormatException();
    }

    private static Point parsePhysicalDisplaySizeFromSystemProperties(String text, Display display) {
        if (display.getDisplayId() != 0) {
            return null;
        } else {
            text = getSystemProperty(text);
            if (!TextUtils.isEmpty(text) && text != null) {
                try {
                    return parseDisplaySize(text);
                } catch (NumberFormatException numberFormatException) {
                }
            }

            return null;
        }
    }
}
