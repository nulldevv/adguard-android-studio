package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.CheckBoxPreference$Listener;
import androidx.preference.R.attr;
import androidx.preference.R.styleable;

public class CheckBoxPreference extends TwoStatePreference {
    private final CheckBoxPreference$Listener mListener = new CheckBoxPreference$Listener(this);

    public CheckBoxPreference(Context context) {
        this(context, null);
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.getAttr(context, attr.checkBoxPreferenceStyle, 16842895));
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int number) {
        this(context, attributeSet, number, 0);
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number, number2);
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.CheckBoxPreference, number, number2);
        this.setSummaryOn(TypedArrayUtils.getString(typedArray, styleable.CheckBoxPreference_summaryOn, styleable.CheckBoxPreference_android_summaryOn));
        this.setSummaryOff(TypedArrayUtils.getString(typedArray, styleable.CheckBoxPreference_summaryOff, styleable.CheckBoxPreference_android_summaryOff));
        this.setDisableDependentsState(
            TypedArrayUtils.getBoolean(
                typedArray, styleable.CheckBoxPreference_disableDependentsState, styleable.CheckBoxPreference_android_disableDependentsState, false
            )
        );
        typedArray.recycle();
    }

    private void syncCheckboxView(View view) {
        boolean flag = view instanceof CompoundButton;
        if (flag) {
            ((CompoundButton)view).setOnCheckedChangeListener(null);
        }

        if (view instanceof Checkable) {
            ((Checkable)view).setChecked(super.mChecked);
        }

        if (flag) {
            ((CompoundButton)view).setOnCheckedChangeListener(this.mListener);
        }
    }

    private void syncViewIfAccessibilityEnabled(View view) {
        if (((AccessibilityManager)this.getContext().getSystemService("accessibility")).isEnabled()) {
            this.syncCheckboxView(view.findViewById(16908289));
            this.syncSummaryView(view.findViewById(16908304));
        }
    }

    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        this.syncCheckboxView(preferenceViewHolder.findViewById(16908289));
        this.syncSummaryView(preferenceViewHolder);
    }

    public void performClick(View view) {
        super.performClick(view);
        this.syncViewIfAccessibilityEnabled(view);
    }
}
