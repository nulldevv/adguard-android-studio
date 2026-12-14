package com.google.android.material.button;

/** MaterialButtonToggleGroup.java */
class MaterialButtonToggleGroup$CornerData {
    private static final com.google.android.material.shape.CornerSize noCorner;
    com.google.android.material.shape.CornerSize bottomLeft;
    com.google.android.material.shape.CornerSize bottomRight;
    com.google.android.material.shape.CornerSize topLeft;
    com.google.android.material.shape.CornerSize topRight;

    static {
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        noCorner = absoluteCornerSize;
    }

    public MaterialButtonToggleGroup$CornerData(com.google.android.material.shape.CornerSize cornerSize, com.google.android.material.shape.CornerSize cornerSize2, com.google.android.material.shape.CornerSize cornerSize3, com.google.android.material.shape.CornerSize cornerSize4) {
        this.topLeft = cornerSize;
        this.topRight = cornerSize3;
        this.bottomRight = cornerSize4;
        this.bottomLeft = cornerSize2;
    }

    public static com.google.android.material.button.MaterialButtonToggleGroup$CornerData bottom(com.google.android.material.button.MaterialButtonToggleGroup$CornerData cornerData) {
        com.google.android.material.shape.CornerSize cornerSize = com.google.android.material.button.MaterialButtonToggleGroup$CornerData.noCorner;
        com.google.android.material.shape.CornerSize cornerSize2 = cornerData.bottomLeft;
        com.google.android.material.shape.CornerSize cornerSize3 = cornerData.bottomRight;
        return new com.google.android.material.button.MaterialButtonToggleGroup$CornerData(cornerSize, cornerSize2, cornerSize, cornerSize3);
    }

    public static com.google.android.material.button.MaterialButtonToggleGroup$CornerData end(com.google.android.material.button.MaterialButtonToggleGroup$CornerData cornerData, android.view.View view) {
        boolean flag = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
        if (!flag) {
            return com.google.android.material.button.MaterialButtonToggleGroup$CornerData.right(cornerData);
        }
        com.google.android.material.button.MaterialButtonToggleGroup$CornerData cornerData2 = com.google.android.material.button.MaterialButtonToggleGroup$CornerData.left(cornerData);
        return cornerData2;
    }

    public static com.google.android.material.button.MaterialButtonToggleGroup$CornerData left(com.google.android.material.button.MaterialButtonToggleGroup$CornerData cornerData) {
        com.google.android.material.shape.CornerSize cornerSize = cornerData.topLeft;
        com.google.android.material.shape.CornerSize cornerSize2 = cornerData.bottomLeft;
        com.google.android.material.shape.CornerSize cornerSize3 = com.google.android.material.button.MaterialButtonToggleGroup$CornerData.noCorner;
        return new com.google.android.material.button.MaterialButtonToggleGroup$CornerData(cornerSize, cornerSize2, cornerSize3, cornerSize3);
    }

    public static com.google.android.material.button.MaterialButtonToggleGroup$CornerData right(com.google.android.material.button.MaterialButtonToggleGroup$CornerData cornerData) {
        com.google.android.material.shape.CornerSize cornerSize = com.google.android.material.button.MaterialButtonToggleGroup$CornerData.noCorner;
        com.google.android.material.shape.CornerSize cornerSize2 = cornerData.topRight;
        com.google.android.material.shape.CornerSize cornerSize3 = cornerData.bottomRight;
        return new com.google.android.material.button.MaterialButtonToggleGroup$CornerData(cornerSize, cornerSize, cornerSize2, cornerSize3);
    }

    public static com.google.android.material.button.MaterialButtonToggleGroup$CornerData start(com.google.android.material.button.MaterialButtonToggleGroup$CornerData cornerData, android.view.View view) {
        boolean flag = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
        if (!flag) {
            return com.google.android.material.button.MaterialButtonToggleGroup$CornerData.left(cornerData);
        }
        com.google.android.material.button.MaterialButtonToggleGroup$CornerData cornerData2 = com.google.android.material.button.MaterialButtonToggleGroup$CornerData.right(cornerData);
        return cornerData2;
    }

    public static com.google.android.material.button.MaterialButtonToggleGroup$CornerData top(com.google.android.material.button.MaterialButtonToggleGroup$CornerData cornerData) {
        com.google.android.material.shape.CornerSize cornerSize = cornerData.topLeft;
        com.google.android.material.shape.CornerSize cornerSize2 = com.google.android.material.button.MaterialButtonToggleGroup$CornerData.noCorner;
        com.google.android.material.shape.CornerSize cornerSize3 = cornerData.topRight;
        return new com.google.android.material.button.MaterialButtonToggleGroup$CornerData(cornerSize, cornerSize2, cornerSize3, cornerSize2);
    }
}
