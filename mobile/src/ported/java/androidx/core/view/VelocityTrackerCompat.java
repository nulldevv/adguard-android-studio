package androidx.core.view;

/** VelocityTrackerCompat.java */
public final class VelocityTrackerCompat {
    private static java.util.Map sFallbackTrackers;

    static {
        java.util.WeakHashMap weakHashMap = new java.util.WeakHashMap();
        java.util.Map map = java.util.Collections.synchronizedMap((java.util.Map) weakHashMap);
        sFallbackTrackers = map;
    }

    private VelocityTrackerCompat() {}

    public static void addMovement(android.view.VelocityTracker velocityTracker, android.view.MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            int value2 = motionEvent.getSource();
            if (value2 != 0x400000) {
                return;
            }
            java.util.Map map = androidx.core.view.VelocityTrackerCompat.sFallbackTrackers;
            boolean flag = map.containsKey((Object) velocityTracker);
            if (flag) {
                java.util.Map map2 = androidx.core.view.VelocityTrackerCompat.sFallbackTrackers;
                Object object = map2.get((Object) velocityTracker);
                androidx.core.view.VelocityTrackerFallback velocityTrackerFallback = (androidx.core.view.VelocityTrackerFallback) object;
                velocityTrackerFallback.addMovement(motionEvent);
                return;
            }
            java.util.Map map3 = androidx.core.view.VelocityTrackerCompat.sFallbackTrackers;
            androidx.core.view.VelocityTrackerFallback velocityTrackerFallback2 = new androidx.core.view.VelocityTrackerFallback();
            map3.put((Object) velocityTracker, (Object) velocityTrackerFallback2);
            java.util.Map map4 = androidx.core.view.VelocityTrackerCompat.sFallbackTrackers;
            Object object2 = map4.get((Object) velocityTracker);
            androidx.core.view.VelocityTrackerFallback velocityTrackerFallback3 = (androidx.core.view.VelocityTrackerFallback) object2;
            velocityTrackerFallback3.addMovement(motionEvent);
            return;
        }
    }

    public static void clear(android.view.VelocityTracker velocityTracker) {
        velocityTracker.clear();
        androidx.core.view.VelocityTrackerCompat.removeFallbackForTracker(velocityTracker);
    }

    public static void computeCurrentVelocity(android.view.VelocityTracker velocityTracker, int value) {
        androidx.core.view.VelocityTrackerCompat.computeCurrentVelocity(velocityTracker, value, 3.4028234663852886e+38f);
    }

    public static void computeCurrentVelocity(android.view.VelocityTracker velocityTracker, int value, float value2) {
        velocityTracker.computeCurrentVelocity(value, value2);
        androidx.core.view.VelocityTrackerFallback velocityTrackerFallback = androidx.core.view.VelocityTrackerCompat.getFallbackTrackerOrNull(velocityTracker);
        if (velocityTrackerFallback == null) {
            return;
        }
        velocityTrackerFallback.computeCurrentVelocity(value, value2);
    }

    public static float getAxisVelocity(android.view.VelocityTracker velocityTracker, int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 34) {
            if (value != 0) {
                if (value != 1) {
                    androidx.core.view.VelocityTrackerFallback velocityTrackerFallback = androidx.core.view.VelocityTrackerCompat.getFallbackTrackerOrNull(velocityTracker);
                    if (velocityTrackerFallback == null) {
                        return 0.0f;
                    }
                    return velocityTrackerFallback.getAxisVelocity(value);
                }
                return velocityTracker.getYVelocity();
            }
            return velocityTracker.getXVelocity();
        }
        return androidx.core.view.VelocityTrackerCompat$Api34Impl.getAxisVelocity(velocityTracker, value);
    }

    public static float getAxisVelocity(android.view.VelocityTracker velocityTracker, int value, int value2) {
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 34) {
            if (value != 0) {
                if (value != 1) {
                    return 0.0f;
                }
                return velocityTracker.getYVelocity(value2);
            }
            return velocityTracker.getXVelocity(value2);
        }
        return androidx.core.view.VelocityTrackerCompat$Api34Impl.getAxisVelocity(velocityTracker, value, value2);
    }

    private static androidx.core.view.VelocityTrackerFallback getFallbackTrackerOrNull(android.view.VelocityTracker velocityTracker) {
        java.util.Map map = androidx.core.view.VelocityTrackerCompat.sFallbackTrackers;
        Object object = map.get((Object) velocityTracker);
        return (androidx.core.view.VelocityTrackerFallback) object;
    }

    public static float getXVelocity(android.view.VelocityTracker velocityTracker, int value) {
        return velocityTracker.getXVelocity(value);
    }

    public static float getYVelocity(android.view.VelocityTracker velocityTracker, int value) {
        return velocityTracker.getYVelocity(value);
    }

    public static boolean isAxisSupported(android.view.VelocityTracker velocityTracker, int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 34) {
            if (value == 26) {
                return true;
            }
            if (value == 0) {
                return true;
            }
            if (value != 1) {
                return false;
            }
            return true;
        }
        return androidx.core.view.VelocityTrackerCompat$Api34Impl.isAxisSupported(velocityTracker, value);
    }

    public static void recycle(android.view.VelocityTracker velocityTracker) {
        velocityTracker.recycle();
        androidx.core.view.VelocityTrackerCompat.removeFallbackForTracker(velocityTracker);
    }

    private static void removeFallbackForTracker(android.view.VelocityTracker velocityTracker) {
        java.util.Map map = androidx.core.view.VelocityTrackerCompat.sFallbackTrackers;
        map.remove((Object) velocityTracker);
    }
}
