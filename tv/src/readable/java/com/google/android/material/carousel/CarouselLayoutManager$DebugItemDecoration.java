package com.google.android.material.carousel;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$ItemDecoration;
import androidx.recyclerview.widget.RecyclerView$State;
import com.google.android.material.R.dimen;
import com.google.android.material.carousel.KeylineState$Keyline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** CarouselLayoutManager.java */
class CarouselLayoutManager$DebugItemDecoration extends RecyclerView$ItemDecoration {
    private List keylines;
    private final Paint linePaint;

    public CarouselLayoutManager$DebugItemDecoration() {
        Paint paint = new Paint();
        this.linePaint = paint;
        this.keylines = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0F);
        paint.setColor(-65281);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView$State state) {
        super.onDrawOver(canvas, recyclerView, state);
        this.linePaint.setStrokeWidth(recyclerView.getResources().getDimension(dimen.m3_carousel_debug_keyline_width));

        for (Object elementOfvar4 : this.keylines) {
            KeylineState$Keyline keyline = (KeylineState$Keyline) elementOfvar4;
            this.linePaint.setColor(ColorUtils.blendARGB(-65281, -16776961, keyline.mask));
            canvas.drawLine(
                keyline.locOffset,
                CarouselLayoutManager.access$300((CarouselLayoutManager)recyclerView.getLayoutManager()),
                keyline.locOffset,
                CarouselLayoutManager.access$400((CarouselLayoutManager)recyclerView.getLayoutManager()),
                this.linePaint
            );
        }
    }

    public void setKeylines(List list) {
        this.keylines = Collections.unmodifiableList(list);
    }
}
