package com.google.android.material.color;

/** ResourcesLoaderColorResourcesOverride.java */
class ResourcesLoaderColorResourcesOverride implements com.google.android.material.color.ColorResourcesOverride {
    private ResourcesLoaderColorResourcesOverride() {}

    public ResourcesLoaderColorResourcesOverride(com.google.android.material.color.ResourcesLoaderColorResourcesOverride$1 item) {
        this();
    }

    public static com.google.android.material.color.ColorResourcesOverride getInstance() {
        com.google.android.material.color.ResourcesLoaderColorResourcesOverride resourcesLoaderColorResourcesOverride = com.google.android.material.color.ResourcesLoaderColorResourcesOverride$ResourcesLoaderColorResourcesOverrideSingleton.access$000();
        return resourcesLoaderColorResourcesOverride;
    }

    public boolean applyIfPossible(android.content.Context context, java.util.Map map) {
        boolean flag = com.google.android.material.color.ResourcesLoaderUtils.addResourcesLoaderToContext(context, map);
        if (!flag) {
            return false;
        }
        int value = com.google.android.material.R.style.ThemeOverlay_Material3_PersonalizedColors;
        com.google.android.material.color.ThemeUtils.applyThemeOverlay(context, value);
        return true;
    }

    public android.content.Context wrapContextIfPossible(android.content.Context context, java.util.Map map) {
        int value = com.google.android.material.R.style.ThemeOverlay_Material3_PersonalizedColors;
        android.view.ContextThemeWrapper contextThemeWrapper = new android.view.ContextThemeWrapper(context, value);
        android.content.res.Configuration configuration = new android.content.res.Configuration();
        contextThemeWrapper.applyOverrideConfiguration(configuration);
        boolean flag = com.google.android.material.color.ResourcesLoaderUtils.addResourcesLoaderToContext((android.content.Context) contextThemeWrapper, map);
        if (!flag) {
            return context;
        }
        return contextThemeWrapper;
    }
}
