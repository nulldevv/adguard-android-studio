package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;

/** CarouselLayoutManager.java */
class CarouselLayoutManager$1 extends LinearSmoothScroller {
    final CarouselLayoutManager this$0;

    public CarouselLayoutManager$1(CarouselLayoutManager this$0, Context context) {
        super(context);
        this.this$0 = this$0;
    }

    public int calculateDxToMakeVisible(View view, int number) {
        CarouselLayoutManager carouselLayoutManager = this.this$0;
        float amount = CarouselLayoutManager.access$100(carouselLayoutManager, CarouselLayoutManager.access$000(carouselLayoutManager).getDefaultState(), this.this$0.getPosition(view));
        return (int)(CarouselLayoutManager.access$200(this.this$0) - amount);
    }

    public PointF computeScrollVectorForPosition(int number) {
        if (CarouselLayoutManager.access$000(this.this$0) == null) {
            return null;
        } else {
            CarouselLayoutManager carouselLayoutManager = this.this$0;
            return new PointF(
                (float)CarouselLayoutManager.access$100(carouselLayoutManager, CarouselLayoutManager.access$000(carouselLayoutManager).getDefaultState(), number)
                    - CarouselLayoutManager.access$200(this.this$0),
                0.0F
            );
        }
    }
}
