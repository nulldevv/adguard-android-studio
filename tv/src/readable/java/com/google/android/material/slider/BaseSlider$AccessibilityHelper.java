package com.google.android.material.slider;

import android.graphics.Rect;
import android.os.Bundle;
import android.widget.SeekBar;
import androidx.core.math.MathUtils;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.R.string;
import java.util.List;
import java.util.Locale;

/** BaseSlider.java */
class BaseSlider$AccessibilityHelper extends ExploreByTouchHelper {
    private final BaseSlider slider;
    final Rect virtualViewBounds = new Rect();

    public BaseSlider$AccessibilityHelper(BaseSlider slider) {
        super(slider);
        this.slider = slider;
    }

    private String startOrEndDescription(int number) {
        if (number == this.slider.getValues().size() - 1) {
            return this.slider.getContext().getString(string.material_slider_range_end);
        } else {
            return number == 0 ? this.slider.getContext().getString(string.material_slider_range_start) : "";
        }
    }

    public int getVirtualViewAt(float amount, float amount2) {
        for (int index = 0; index < this.slider.getValues().size(); index++) {
            this.slider.updateBoundsForVirtualViewId(index, this.virtualViewBounds);
            if (this.virtualViewBounds.contains((int)amount, (int)amount2)) {
                return index;
            }
        }

        return -1;
    }

    public void getVisibleVirtualViews(List list) {
        for (int index = 0; index < this.slider.getValues().size(); index++) {
            list.add(index);
        }
    }

    public boolean onPerformActionForVirtualView(int number, int number2, Bundle bundle) {
        if (!this.slider.isEnabled()) {
            return false;
        } else if (number2 == 4096 || number2 == 8192) {
            float amount = BaseSlider.access$700(this.slider, 20);
            float amount2 = amount;
            if (number2 == 8192) {
                amount2 = -amount;
            }

            amount = amount2;
            if (this.slider.isRtl()) {
                amount = -amount2;
            }

            amount2 = MathUtils.clamp((Float)this.slider.getValues().get(number) + amount, this.slider.getValueFrom(), this.slider.getValueTo());
            if (BaseSlider.access$500(this.slider, number, amount2)) {
                BaseSlider.access$600(this.slider);
                this.slider.postInvalidate();
                this.invalidateVirtualView(number);
                return true;
            } else {
                return false;
            }
        } else if (number2 != 16908349) {
            return false;
        } else {
            if (bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                float amount3 = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
                if (BaseSlider.access$500(this.slider, number, amount3)) {
                    BaseSlider.access$600(this.slider);
                    this.slider.postInvalidate();
                    this.invalidateVirtualView(number);
                    return true;
                }
            }

            return false;
        }
    }

    public void onPopulateNodeForVirtualView(int number, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SET_PROGRESS);
        List values = this.slider.getValues();
        float amount = (Float)values.get(number);
        float valueFrom = this.slider.getValueFrom();
        float valueTo = this.slider.getValueTo();
        if (this.slider.isEnabled()) {
            if (amount > valueFrom) {
                accessibilityNodeInfoCompat.addAction(8192);
            }

            if (amount < valueTo) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
        }

        accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat$RangeInfoCompat.obtain(1, valueFrom, valueTo, amount));
        accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
        StringBuilder builder = new StringBuilder();
        if (this.slider.getContentDescription() != null) {
            builder.append(this.slider.getContentDescription());
            builder.append(",");
        }

        String text = BaseSlider.access$400(this.slider, amount);
        String context = this.slider.getContext().getString(string.material_slider_value);
        if (values.size() > 1) {
            context = this.startOrEndDescription(number);
        }

        builder.append(String.format(Locale.US, "%s, %s", context, text));
        accessibilityNodeInfoCompat.setContentDescription(builder.toString());
        this.slider.updateBoundsForVirtualViewId(number, this.virtualViewBounds);
        accessibilityNodeInfoCompat.setBoundsInParent(this.virtualViewBounds);
    }
}
