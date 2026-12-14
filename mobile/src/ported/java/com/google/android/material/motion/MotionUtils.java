package com.google.android.material.motion;

/** MotionUtils.java */
public class MotionUtils {
    private static final String EASING_TYPE_CUBIC_BEZIER = "cubic-bezier";
    private static final String EASING_TYPE_FORMAT_END = ")";
    private static final String EASING_TYPE_FORMAT_START = "(";
    private static final String EASING_TYPE_PATH = "path";

    private MotionUtils() {}

    private static float getLegacyControlPoint(String[] array, int value) {
        String text = array[value];
        float value2 = Float.parseFloat(text);
        int value3 = (value2 == 0.0f ? 0 : value2 < 0.0f ? -1 : 1);
        if (value3 < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Motion easing control point value must be between 0 and 1; instead got: ");
            stringBuilder.append(value2);
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        int value4 = (value2 == 1.0f ? 0 : value2 > 1.0f ? 1 : -1);
        if (value4 > 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Motion easing control point value must be between 0 and 1; instead got: ");
            stringBuilder2.append(value2);
            String text3 = stringBuilder2.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text3);
            throw illegalArgumentException2;
        }
        return value2;
    }

    private static String getLegacyEasingContent(String text, String text2) {
        int value = text2.length();
        int value2 = (value + 1);
        int value3 = text.length();
        int value4 = (value3 + -1);
        return text.substring(value2, value4);
    }

    private static android.animation.TimeInterpolator getLegacyThemeInterpolator(String text) {
        boolean flag = com.google.android.material.motion.MotionUtils.isLegacyEasingType(text, "cubic-bezier");
        if (!flag) {
            boolean flag2 = com.google.android.material.motion.MotionUtils.isLegacyEasingType(text, "path");
            if (!flag2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid motion easing type: ");
                stringBuilder.append(text);
                String text2 = stringBuilder.toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
                throw illegalArgumentException;
            }
            String text3 = com.google.android.material.motion.MotionUtils.getLegacyEasingContent(text, "path");
            android.graphics.Path path = androidx.core.graphics.PathParser.createPathFromPathData(text3);
            android.view.animation.Interpolator interpolator = androidx.core.view.animation.PathInterpolatorCompat.create(path);
            return interpolator;
        }
        String text4 = com.google.android.material.motion.MotionUtils.getLegacyEasingContent(text, "cubic-bezier");
        String[] array = text4.split(",");
        int length = array.length;
        if (length != 4) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
            int length2 = array.length;
            stringBuilder2.append(length2);
            String text5 = stringBuilder2.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text5);
            throw illegalArgumentException2;
        }
        float value = com.google.android.material.motion.MotionUtils.getLegacyControlPoint(array, 0);
        float value2 = com.google.android.material.motion.MotionUtils.getLegacyControlPoint(array, 1);
        float value3 = com.google.android.material.motion.MotionUtils.getLegacyControlPoint(array, 2);
        float value4 = com.google.android.material.motion.MotionUtils.getLegacyControlPoint(array, 3);
        android.view.animation.Interpolator interpolator2 = androidx.core.view.animation.PathInterpolatorCompat.create(value, value2, value3, value4);
        return interpolator2;
    }

    private static boolean isLegacyEasingAttribute(String text) {
        boolean flag = com.google.android.material.motion.MotionUtils.isLegacyEasingType(text, "cubic-bezier");
        if (flag) {
            return true;
        }
        boolean flag2 = com.google.android.material.motion.MotionUtils.isLegacyEasingType(text, "path");
        if (!flag2) {
            return false;
        }
        return true;
    }

    private static boolean isLegacyEasingType(String text, String text2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text2);
        stringBuilder.append("(");
        String text3 = stringBuilder.toString();
        boolean flag = text.startsWith(text3);
        if (!flag) {
            return false;
        }
        boolean flag2 = text.endsWith(")");
        if (!flag2) {
            return false;
        }
        return true;
    }

    public static int resolveThemeDuration(android.content.Context context, int value, int value2) {
        return com.google.android.material.resources.MaterialAttributes.resolveInteger(context, value, value2);
    }

    public static android.animation.TimeInterpolator resolveThemeInterpolator(android.content.Context context, int value, android.animation.TimeInterpolator timeInterpolator) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        android.content.res.Resources.Theme theme = context.getTheme();
        boolean flag = theme.resolveAttribute(value, typedValue, true);
        if (flag) {
            int value2 = typedValue.type;
            if (value2 != 3) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
                throw illegalArgumentException;
            }
            CharSequence charSequence = typedValue.string;
            String text = String.valueOf((Object) charSequence);
            boolean flag2 = com.google.android.material.motion.MotionUtils.isLegacyEasingAttribute(text);
            if (!flag2) {
                int value3 = typedValue.resourceId;
                android.view.animation.Interpolator interpolator = android.view.animation.AnimationUtils.loadInterpolator(context, value3);
                return interpolator;
            }
            return com.google.android.material.motion.MotionUtils.getLegacyThemeInterpolator(text);
        }
        return timeInterpolator;
    }
}
