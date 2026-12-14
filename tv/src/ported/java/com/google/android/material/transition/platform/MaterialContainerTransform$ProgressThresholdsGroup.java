package com.google.android.material.transition.platform;

/** MaterialContainerTransform.java */
class MaterialContainerTransform$ProgressThresholdsGroup {
    private final com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds fade;
    private final com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds scale;
    private final com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds scaleMask;
    private final com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds shapeMask;

    private MaterialContainerTransform$ProgressThresholdsGroup(com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds, com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds2, com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds3, com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds4) {
        this.fade = progressThresholds;
        this.scale = progressThresholds2;
        this.scaleMask = progressThresholds3;
        this.shapeMask = progressThresholds4;
    }

    public MaterialContainerTransform$ProgressThresholdsGroup(com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds, com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds2, com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds3, com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds4, com.google.android.material.transition.platform.MaterialContainerTransform$1 item) {
        this(progressThresholds, progressThresholds2, progressThresholds3, progressThresholds4);
    }

    public static com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds access$400(com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup progressThresholdsGroup) {
        return progressThresholdsGroup.fade;
    }

    public static com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds access$500(com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup progressThresholdsGroup) {
        return progressThresholdsGroup.scale;
    }

    public static com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds access$600(com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup progressThresholdsGroup) {
        return progressThresholdsGroup.scaleMask;
    }

    public static com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds access$700(com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup progressThresholdsGroup) {
        return progressThresholdsGroup.shapeMask;
    }
}
