package com.google.android.material.floatingactionbutton;

/** FloatingActionButton.java */
class FloatingActionButton$TransformationCallbackWrapper implements com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalTransformationCallback {
    private final com.google.android.material.animation.TransformationCallback listener;
    final com.google.android.material.floatingactionbutton.FloatingActionButton this$0;

    public FloatingActionButton$TransformationCallbackWrapper(com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton, com.google.android.material.animation.TransformationCallback transformationCallback) {
        this.this$0 = floatingActionButton;
        this.listener = transformationCallback;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof com.google.android.material.floatingactionbutton.FloatingActionButton$TransformationCallbackWrapper;
        if (!flag) {
            return false;
        }
        com.google.android.material.floatingactionbutton.FloatingActionButton$TransformationCallbackWrapper transformationCallbackWrapper = (com.google.android.material.floatingactionbutton.FloatingActionButton$TransformationCallbackWrapper) object;
        com.google.android.material.animation.TransformationCallback transformationCallback = transformationCallbackWrapper.listener;
        com.google.android.material.animation.TransformationCallback transformationCallback2 = this.listener;
        boolean flag2 = transformationCallback.equals((Object) transformationCallback2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        com.google.android.material.animation.TransformationCallback transformationCallback = this.listener;
        return transformationCallback.hashCode();
    }

    public void onScaleChanged() {
        com.google.android.material.animation.TransformationCallback transformationCallback = this.listener;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.this$0;
        transformationCallback.onScaleChanged((android.view.View) floatingActionButton);
    }

    public void onTranslationChanged() {
        com.google.android.material.animation.TransformationCallback transformationCallback = this.listener;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.this$0;
        transformationCallback.onTranslationChanged((android.view.View) floatingActionButton);
    }
}
