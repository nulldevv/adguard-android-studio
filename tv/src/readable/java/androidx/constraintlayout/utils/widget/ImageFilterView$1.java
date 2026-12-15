package androidx.constraintlayout.utils.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/** ImageFilterView.java */
class ImageFilterView$1 extends ViewOutlineProvider {
    final ImageFilterView this$0;

    public ImageFilterView$1(ImageFilterView this$0) {
        this.this$0 = this$0;
    }

    public void getOutline(View view, Outline outline) {
        int width = this.this$0.getWidth();
        int height = this.this$0.getHeight();
        outline.setRoundRect(0, 0, width, height, Math.min(width, height) * ImageFilterView.access$000(this.this$0) / 2.0F);
    }
}
