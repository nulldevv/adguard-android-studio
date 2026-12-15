package androidx.constraintlayout.utils.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/** MotionButton.java */
class MotionButton$2 extends ViewOutlineProvider {
    final MotionButton this$0;

    public MotionButton$2(MotionButton this$0) {
        this.this$0 = this$0;
    }

    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, this.this$0.getWidth(), this.this$0.getHeight(), MotionButton.access$100(this.this$0));
    }
}
