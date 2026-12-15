package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.R.attr;
import androidx.preference.R.id;
import androidx.preference.R.styleable;
import androidx.preference.SwitchPreferenceCompat$Listener;

public class SwitchPreferenceCompat extends TwoStatePreference {
    private final SwitchPreferenceCompat$Listener mListener = new SwitchPreferenceCompat$Listener(this);
    private CharSequence mSwitchOff;
    private CharSequence mSwitchOn;

    public SwitchPreferenceCompat(Context context) {
        this(context, null);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, attr.switchPreferenceCompatStyle);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int number) {
        this(context, attributeSet, number, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number, number2);
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.SwitchPreferenceCompat, number, number2);
        this.setSummaryOn(TypedArrayUtils.getString(typedArray, styleable.SwitchPreferenceCompat_summaryOn, styleable.SwitchPreferenceCompat_android_summaryOn));
        this.setSummaryOff(TypedArrayUtils.getString(typedArray, styleable.SwitchPreferenceCompat_summaryOff, styleable.SwitchPreferenceCompat_android_summaryOff));
        this.setSwitchTextOn(
            TypedArrayUtils.getString(typedArray, styleable.SwitchPreferenceCompat_switchTextOn, styleable.SwitchPreferenceCompat_android_switchTextOn)
        );
        this.setSwitchTextOff(
            TypedArrayUtils.getString(typedArray, styleable.SwitchPreferenceCompat_switchTextOff, styleable.SwitchPreferenceCompat_android_switchTextOff)
        );
        this.setDisableDependentsState(
            TypedArrayUtils.getBoolean(
                typedArray, styleable.SwitchPreferenceCompat_disableDependentsState, styleable.SwitchPreferenceCompat_android_disableDependentsState, false
            )
        );
        typedArray.recycle();
    }

    private void syncSwitchView(View view) {
        boolean flag = view instanceof SwitchCompat;
        if (flag) {
            ((SwitchCompat)view).setOnCheckedChangeListener(null);
        }

        if (view instanceof Checkable) {
            ((Checkable)view).setChecked(super.mChecked);
        }

        if (flag) {
            SwitchCompat switchCompat = (SwitchCompat)view;
            switchCompat.setTextOn(this.mSwitchOn);
            switchCompat.setTextOff(this.mSwitchOff);
            switchCompat.setOnCheckedChangeListener(this.mListener);
        }
    }

    private void syncViewIfAccessibilityEnabled(View view) {
        if (((AccessibilityManager)this.getContext().getSystemService("accessibility")).isEnabled()) {
            this.syncSwitchView(view.findViewById(id.switchWidget));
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
        this.syncSwitchView(preferenceViewHolder.findViewById(id.switchWidget));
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
