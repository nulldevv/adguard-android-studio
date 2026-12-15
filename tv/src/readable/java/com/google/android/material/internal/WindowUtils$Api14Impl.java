package com.google.android.material.internal;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.WindowManager;
import io.sentry.android.core.w0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/** WindowUtils.java */
class WindowUtils$Api14Impl {
    private WindowUtils$Api14Impl() {
    }

    public static Rect getCurrentWindowBounds(WindowManager windowManager) {
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = getRealSizeForDisplay(defaultDisplay);
        Rect rect = new Rect();
        int number = point.x;
        if (number != 0) {
            int number2 = point.y;
            if (number2 != 0) {
                rect.right = number;
                rect.bottom = number2;
                return rect;
            }
        }

        defaultDisplay.getRectSize(rect);
        return rect;
    }

    private static Point getRealSizeForDisplay(Display display) {
        Point point = new Point();

        try {
            Method declaredMethod = Display.class.getDeclaredMethod("getRealSize", Point.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, point);
        } catch (NoSuchMethodException noSuchMethodException) {
            w0.h(WindowUtils.access$000(), noSuchMethodException);
        } catch (IllegalAccessException illegalAccessException) {
            w0.h(WindowUtils.access$000(), illegalAccessException);
        } catch (InvocationTargetException invocationTargetException) {
            w0.h(WindowUtils.access$000(), invocationTargetException);
        }

        return point;
    }
}
