package androidx.constraintlayout.utils.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/** ImageFilterButton.java */
class ImageFilterButton$2 extends ViewOutlineProvider {
    final ImageFilterButton this$0;

    public ImageFilterButton$2(ImageFilterButton this$0) {
        this.this$0 = this$0;
    }

    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, this.this$0.getWidth(), this.this$0.getHeight(), ImageFilterButton.access$100(this.this$0));
    }
}
