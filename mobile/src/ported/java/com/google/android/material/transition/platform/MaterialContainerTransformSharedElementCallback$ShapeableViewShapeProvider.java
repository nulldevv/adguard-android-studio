package com.google.android.material.transition.platform;

/** MaterialContainerTransformSharedElementCallback.java */
public class MaterialContainerTransformSharedElementCallback$ShapeableViewShapeProvider implements com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$ShapeProvider {
    public MaterialContainerTransformSharedElementCallback$ShapeableViewShapeProvider() {}

    public com.google.android.material.shape.ShapeAppearanceModel provideShape(android.view.View view) {
        boolean flag = view instanceof com.google.android.material.shape.Shapeable;
        if (!flag) {
            return null;
        }
        com.google.android.material.shape.Shapeable shapeable = (com.google.android.material.shape.Shapeable) view;
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel = shapeable.getShapeAppearanceModel();
        return shapeAppearanceModel;
    }
}
