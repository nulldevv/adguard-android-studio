package com.google.android.material.color;

/** ColorResourcesOverride.java */
public interface ColorResourcesOverride {
    static com.google.android.material.color.ColorResourcesOverride getInstance() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (30 > value) {
            boolean flag = androidx.core.os.BuildCompat.isAtLeastU();
            if (!flag) {
                return null;
            }
            return com.google.android.material.color.ResourcesLoaderColorResourcesOverride.getInstance();
        }
        if (value > 33) {
            boolean flag2 = androidx.core.os.BuildCompat.isAtLeastU();
            if (!flag2) {
                return null;
            }
            return com.google.android.material.color.ResourcesLoaderColorResourcesOverride.getInstance();
        }
        return com.google.android.material.color.ResourcesLoaderColorResourcesOverride.getInstance();
    }

    boolean applyIfPossible(android.content.Context context, java.util.Map map);

    android.content.Context wrapContextIfPossible(android.content.Context context, java.util.Map map);
}
