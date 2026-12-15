package com.google.android.material.imageview;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.shape.MaterialShapeDrawable;

/** ShapeableImageView.java */
class ShapeableImageView$OutlineProvider extends ViewOutlineProvider {
    private final Rect rect;
    final ShapeableImageView this$0;

    public ShapeableImageView$OutlineProvider(ShapeableImageView this$0) {
        this.this$0 = this$0;
        this.rect = new Rect();
    }

    public void getOutline(View view, Outline outline) {
        if (ShapeableImageView.access$000(this.this$0) != null) {
            if (ShapeableImageView.access$100(this.this$0) == null) {
                ShapeableImageView.access$102(this.this$0, new MaterialShapeDrawable(ShapeableImageView.access$000(this.this$0)));
            }

            ShapeableImageView.access$200(this.this$0).round(this.rect);
            ShapeableImageView.access$100(this.this$0).setBounds(this.rect);
            ShapeableImageView.access$100(this.this$0).getOutline(outline);
        }
    }
}
