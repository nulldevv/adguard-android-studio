package androidx.viewpager.widget;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager$OnAdapterChangeListener;
import androidx.viewpager.widget.ViewPager$OnPageChangeListener;

/** PagerTitleStrip.java */
class PagerTitleStrip$PageListener extends DataSetObserver implements ViewPager$OnPageChangeListener, ViewPager$OnAdapterChangeListener {
    private int mScrollState;
    final PagerTitleStrip this$0;

    public PagerTitleStrip$PageListener(PagerTitleStrip this$0) {
        this.this$0 = this$0;
    }

    public void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        this.this$0.updateAdapter(pagerAdapter, pagerAdapter2);
    }

    public void onChanged() {
        PagerTitleStrip pagerTitleStrip = this.this$0;
        pagerTitleStrip.updateText(pagerTitleStrip.mPager.getCurrentItem(), this.this$0.mPager.getAdapter());
        pagerTitleStrip = this.this$0;
        float amount = pagerTitleStrip.mLastKnownPositionOffset;
        if (!(amount >= 0.0F)) {
            amount = 0.0F;
        }

        pagerTitleStrip.updateTextPositions(pagerTitleStrip.mPager.getCurrentItem(), amount, true);
    }

    public void onPageScrollStateChanged(int mScrollState) {
        this.mScrollState = mScrollState;
    }

    public void onPageScrolled(int number, float amount, int number2) {
        number2 = number;
        if (amount > 0.5F) {
            number2 = number + 1;
        }

        this.this$0.updateTextPositions(number2, amount, false);
    }

    public void onPageSelected(int number) {
        if (this.mScrollState == 0) {
            PagerTitleStrip pagerTitleStrip = this.this$0;
            pagerTitleStrip.updateText(pagerTitleStrip.mPager.getCurrentItem(), this.this$0.mPager.getAdapter());
            pagerTitleStrip = this.this$0;
            float amount = pagerTitleStrip.mLastKnownPositionOffset;
            if (!(amount >= 0.0F)) {
                amount = 0.0F;
            }

            pagerTitleStrip.updateTextPositions(pagerTitleStrip.mPager.getCurrentItem(), amount, true);
        }
    }
}
