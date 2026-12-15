package com.google.android.material.slider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.google.android.material.R.attr;

public class Slider extends BaseSlider {
    public Slider(Context context) {
        this(context, null);
    }

    public Slider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, attr.sliderStyle);
    }

    public Slider(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, new int[]{16842788});
        if (typedArray.hasValue(0)) {
            this.setValue(typedArray.getFloat(0, 0.0F));
        }

        typedArray.recycle();
    }

    public void addOnChangeListener(BaseOnChangeListener baseOnChangeListener) {
        super.addOnChangeListener(baseOnChangeListener);
    }

    public void addOnSliderTouchListener(BaseOnSliderTouchListener baseOnSliderTouchListener) {
        super.addOnSliderTouchListener(baseOnSliderTouchListener);
    }

    public void clearOnChangeListeners() {
        super.clearOnChangeListeners();
    }

    public void clearOnSliderTouchListeners() {
        super.clearOnSliderTouchListeners();
    }

    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public CharSequence getAccessibilityClassName() {
        return super.getAccessibilityClassName();
    }

    public int getActiveThumbIndex() {
        return super.getActiveThumbIndex();
    }

    public int getFocusedThumbIndex() {
        return super.getFocusedThumbIndex();
    }

    public int getHaloRadius() {
        return super.getHaloRadius();
    }

    public ColorStateList getHaloTintList() {
        return super.getHaloTintList();
    }

    public int getLabelBehavior() {
        return super.getLabelBehavior();
    }

    public float getStepSize() {
        return super.getStepSize();
    }

    public float getThumbElevation() {
        return super.getThumbElevation();
    }

    public int getThumbRadius() {
        return super.getThumbRadius();
    }

    public ColorStateList getThumbStrokeColor() {
        return super.getThumbStrokeColor();
    }

    public float getThumbStrokeWidth() {
        return super.getThumbStrokeWidth();
    }

    public ColorStateList getThumbTintList() {
        return super.getThumbTintList();
    }

    public int getTickActiveRadius() {
        return super.getTickActiveRadius();
    }

    public ColorStateList getTickActiveTintList() {
        return super.getTickActiveTintList();
    }

    public int getTickInactiveRadius() {
        return super.getTickInactiveRadius();
    }

    public ColorStateList getTickInactiveTintList() {
        return super.getTickInactiveTintList();
    }

    public ColorStateList getTickTintList() {
        return super.getTickTintList();
    }

    public ColorStateList getTrackActiveTintList() {
        return super.getTrackActiveTintList();
    }

    public int getTrackHeight() {
        return super.getTrackHeight();
    }

    public ColorStateList getTrackInactiveTintList() {
        return super.getTrackInactiveTintList();
    }

    public int getTrackSidePadding() {
        return super.getTrackSidePadding();
    }

    public ColorStateList getTrackTintList() {
        return super.getTrackTintList();
    }

    public int getTrackWidth() {
        return super.getTrackWidth();
    }

    public float getValue() {
        return (Float)this.getValues().get(0);
    }

    public float getValueFrom() {
        return super.getValueFrom();
    }

    public float getValueTo() {
        return super.getValueTo();
    }

    public boolean hasLabelFormatter() {
        return super.hasLabelFormatter();
    }

    public boolean isTickVisible() {
        return super.isTickVisible();
    }

    public boolean onKeyDown(int number, KeyEvent keyEvent) {
        return super.onKeyDown(number, keyEvent);
    }

    public boolean onKeyUp(int number, KeyEvent keyEvent) {
        return super.onKeyUp(number, keyEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public boolean pickActiveThumb() {
        if (this.getActiveThumbIndex() != -1) {
            return true;
        } else {
            this.setActiveThumbIndex(0);
            return true;
        }
    }

    public void removeOnChangeListener(BaseOnChangeListener baseOnChangeListener) {
        super.removeOnChangeListener(baseOnChangeListener);
    }

    public void removeOnSliderTouchListener(BaseOnSliderTouchListener baseOnSliderTouchListener) {
        super.removeOnSliderTouchListener(baseOnSliderTouchListener);
    }

    public void setCustomThumbDrawable(int number) {
        super.setCustomThumbDrawable(number);
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        super.setCustomThumbDrawable(drawable);
    }

    public void setEnabled(boolean flag) {
        super.setEnabled(flag);
    }

    public void setFocusedThumbIndex(int number) {
        super.setFocusedThumbIndex(number);
    }

    public void setHaloRadius(int number) {
        super.setHaloRadius(number);
    }

    public void setHaloRadiusResource(int number) {
        super.setHaloRadiusResource(number);
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        super.setHaloTintList(colorStateList);
    }

    public void setLabelBehavior(int number) {
        super.setLabelBehavior(number);
    }

    public void setLabelFormatter(LabelFormatter labelFormatter) {
        super.setLabelFormatter(labelFormatter);
    }

    public void setStepSize(float amount) {
        super.setStepSize(amount);
    }

    public void setThumbElevation(float amount) {
        super.setThumbElevation(amount);
    }

    public void setThumbElevationResource(int number) {
        super.setThumbElevationResource(number);
    }

    public void setThumbRadius(int number) {
        super.setThumbRadius(number);
    }

    public void setThumbRadiusResource(int number) {
        super.setThumbRadiusResource(number);
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        super.setThumbStrokeColor(colorStateList);
    }

    public void setThumbStrokeColorResource(int number) {
        super.setThumbStrokeColorResource(number);
    }

    public void setThumbStrokeWidth(float amount) {
        super.setThumbStrokeWidth(amount);
    }

    public void setThumbStrokeWidthResource(int number) {
        super.setThumbStrokeWidthResource(number);
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        super.setThumbTintList(colorStateList);
    }

    public void setTickActiveRadius(int number) {
        super.setTickActiveRadius(number);
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        super.setTickActiveTintList(colorStateList);
    }

    public void setTickInactiveRadius(int number) {
        super.setTickInactiveRadius(number);
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        super.setTickInactiveTintList(colorStateList);
    }

    public void setTickTintList(ColorStateList colorStateList) {
        super.setTickTintList(colorStateList);
    }

    public void setTickVisible(boolean flag) {
        super.setTickVisible(flag);
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        super.setTrackActiveTintList(colorStateList);
    }

    public void setTrackHeight(int number) {
        super.setTrackHeight(number);
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        super.setTrackInactiveTintList(colorStateList);
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        super.setTrackTintList(colorStateList);
    }

    public void setValue(float amount) {
        this.setValues(new Float[]{amount});
    }

    public void setValueFrom(float amount) {
        super.setValueFrom(amount);
    }

    public void setValueTo(float amount) {
        super.setValueTo(amount);
    }
}
