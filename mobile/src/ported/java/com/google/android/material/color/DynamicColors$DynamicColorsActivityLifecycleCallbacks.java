package com.google.android.material.color;

/** DynamicColors.java */
class DynamicColors$DynamicColorsActivityLifecycleCallbacks implements android.app.Application.ActivityLifecycleCallbacks {
    private final com.google.android.material.color.DynamicColorsOptions dynamicColorsOptions;

    public DynamicColors$DynamicColorsActivityLifecycleCallbacks(com.google.android.material.color.DynamicColorsOptions dynamicColorsOptions) {
        this.dynamicColorsOptions = dynamicColorsOptions;
    }

    public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {

    }

    public void onActivityDestroyed(android.app.Activity activity) {

    }

    public void onActivityPaused(android.app.Activity activity) {

    }

    public void onActivityPreCreated(android.app.Activity activity, android.os.Bundle bundle) {
        com.google.android.material.color.DynamicColorsOptions dynamicColorsOptions2 = this.dynamicColorsOptions;
        com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(activity, dynamicColorsOptions2);
    }

    public void onActivityResumed(android.app.Activity activity) {

    }

    public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {

    }

    public void onActivityStarted(android.app.Activity activity) {

    }

    public void onActivityStopped(android.app.Activity activity) {

    }
}
