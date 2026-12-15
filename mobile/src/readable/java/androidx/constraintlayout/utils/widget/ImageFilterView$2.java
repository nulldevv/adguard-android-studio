package androidx.constraintlayout.utils.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/** ImageFilterView.java */
class ImageFilterView$2 extends ViewOutlineProvider {
    final ImageFilterView this$0;

    public ImageFilterView$2(ImageFilterView this$0) {
        this.this$0 = this$0;
    }

    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, this.this$0.getWidth(), this.this$0.getHeight(), ImageFilterView.access$100(this.this$0));
    }
}
