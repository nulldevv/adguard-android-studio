package androidx.constraintlayout.utils.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/** MotionLabel.java */
class MotionLabel$2 extends ViewOutlineProvider {
    final MotionLabel this$0;

    public MotionLabel$2(MotionLabel this$0) {
        this.this$0 = this$0;
    }

    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, this.this$0.getWidth(), this.this$0.getHeight(), MotionLabel.access$100(this.this$0));
    }
}
