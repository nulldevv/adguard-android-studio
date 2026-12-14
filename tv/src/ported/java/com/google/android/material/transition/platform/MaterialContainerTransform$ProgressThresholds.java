package com.google.android.material.transition.platform;

/** MaterialContainerTransform.java */
public class MaterialContainerTransform$ProgressThresholds {
    private final float end;
    private final float start;

    public MaterialContainerTransform$ProgressThresholds(float value, float value2) {
        this.start = value;
        this.end = value2;
    }

    public static float access$1000(com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds) {
        return progressThresholds.start;
    }

    public static float access$1100(com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds) {
        return progressThresholds.end;
    }

    public float getEnd() {
        return this.end;
    }

    public float getStart() {
        return this.start;
    }
}
