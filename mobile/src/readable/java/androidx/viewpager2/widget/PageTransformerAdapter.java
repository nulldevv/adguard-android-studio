package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import androidx.viewpager2.widget.ViewPager2$PageTransformer;
import java.util.Locale;

final class PageTransformerAdapter extends ViewPager2$OnPageChangeCallback {
    private final LinearLayoutManager mLayoutManager;
    private ViewPager2$PageTransformer mPageTransformer;

    public PageTransformerAdapter(LinearLayoutManager mLayoutManager) {
        this.mLayoutManager = mLayoutManager;
    }

    public ViewPager2$PageTransformer getPageTransformer() {
        return this.mPageTransformer;
    }

    public void onPageScrollStateChanged(int number) {
    }

    public void onPageScrolled(int number, float position, int number2) {
        if (this.mPageTransformer != null) {
            float amount = -position;

            for (int index = 0; index < this.mLayoutManager.getChildCount(); index++) {
                View childAt = this.mLayoutManager.getChildAt(index);
                if (childAt == null) {
                    throw new IllegalStateException(
                        String.format(
                            Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", index, this.mLayoutManager.getChildCount()
                        )
                    );
                }

                position = this.mLayoutManager.getPosition(childAt) - number;
                this.mPageTransformer.transformPage(childAt, position + amount);
            }
        }
    }

    public void onPageSelected(int number) {
    }

    public void setPageTransformer(ViewPager2$PageTransformer mPageTransformer) {
        this.mPageTransformer = mPageTransformer;
    }
}
