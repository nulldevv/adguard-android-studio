package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.Switch;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.R.attr;
import androidx.preference.R.styleable;
import androidx.preference.SwitchPreference$Listener;

public class SwitchPreference extends TwoStatePreference {
    private final SwitchPreference$Listener mListener = new SwitchPreference$Listener(this);
    private CharSequence mSwitchOff;
    private CharSequence mSwitchOn;

    public SwitchPreference(Context context) {
        this(context, null);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.getAttr(context, attr.switchPreferenceStyle, 16843629));
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int number) {
        this(context, attributeSet, number, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number, number2);
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.SwitchPreference, number, number2);
        this.setSummaryOn(TypedArrayUtils.getString(typedArray, styleable.SwitchPreference_summaryOn, styleable.SwitchPreference_android_summaryOn));
        this.setSummaryOff(TypedArrayUtils.getString(typedArray, styleable.SwitchPreference_summaryOff, styleable.SwitchPreference_android_summaryOff));
        this.setSwitchTextOn(TypedArrayUtils.getString(typedArray, styleable.SwitchPreference_switchTextOn, styleable.SwitchPreference_android_switchTextOn));
        this.setSwitchTextOff(TypedArrayUtils.getString(typedArray, styleable.SwitchPreference_switchTextOff, styleable.SwitchPreference_android_switchTextOff));
        this.setDisableDependentsState(
            TypedArrayUtils.getBoolean(
                typedArray, styleable.SwitchPreference_disableDependentsState, styleable.SwitchPreference_android_disableDependentsState, false
            )
        );
        typedArray.recycle();
    }

    private void syncSwitchView(View view) {
        boolean flag = view instanceof Switch;
        if (flag) {
            ((Switch)view).setOnCheckedChangeListener(null);
        }

        if (view instanceof Checkable) {
            ((Checkable)view).setChecked(super.mChecked);
        }

        if (flag) {
            Switch value = (Switch)view;
            value.setTextOn(this.mSwitchOn);
            value.setTextOff(this.mSwitchOff);
            value.setOnCheckedChangeListener(this.mListener);
        }
    }

    private void syncViewIfAccessibilityEnabled(View view) {
        if (((AccessibilityManager)this.getContext().getSystemService("accessibility")).isEnabled()) {
            this.syncSwitchView(view.findViewById(16908352));
            this.syncSummaryView(view.findViewById(16908304));
        }
    }

    public CharSequence getSwitchTextOff() {
        return this.mSwitchOff;
    }

    public CharSequence getSwitchTextOn() {
        return this.mSwitchOn;
    }

    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        this.syncSwitchView(preferenceViewHolder.findViewById(16908352));
        this.syncSummaryView(preferenceViewHolder);
    }

    public void performClick(View view) {
        super.performClick(view);
        this.syncViewIfAccessibilityEnabled(view);
    }

    public void setSwitchTextOff(int number) {
        this.setSwitchTextOff(this.getContext().getString(number));
    }

    public void setSwitchTextOff(CharSequence mSwitchOff) {
        this.mSwitchOff = mSwitchOff;
        this.notifyChanged();
    }

    public void setSwitchTextOn(int number) {
        this.setSwitchTextOn(this.getContext().getString(number));
    }

    public void setSwitchTextOn(CharSequence mSwitchOn) {
        this.mSwitchOn = mSwitchOn;
        this.notifyChanged();
    }
}
