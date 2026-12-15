package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R.id;
import com.google.android.material.R.layout;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter;
import java.util.Arrays;

class ChipTextInputComboView extends FrameLayout implements Checkable {
    private final Chip chip;
    private final EditText editText;
    private TextView label;
    private final TextInputLayout textInputLayout;
    private TextWatcher watcher;

    public ChipTextInputComboView(Context context) {
        this(context, null);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        LayoutInflater layoutInflater = LayoutInflater.from(context);
        Chip chip = (Chip)layoutInflater.inflate(layout.material_time_chip, this, false);
        this.chip = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout)layoutInflater.inflate(layout.material_time_input, this, false);
        this.textInputLayout = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.editText = editText;
        editText.setVisibility(4);
        ChipTextInputComboView$TextFormatter textFormatter = new ChipTextInputComboView$TextFormatter(this, null);
        this.watcher = textFormatter;
        editText.addTextChangedListener(textFormatter);
        this.updateHintLocales();
        this.addView(chip);
        this.addView(textInputLayout);
        this.label = (TextView)this.findViewById(id.material_label);
        editText.setId(ViewCompat.generateViewId());
        ViewCompat.setLabelFor(this.label, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }

    public static String access$100(ChipTextInputComboView chipTextInputComboView, CharSequence charSequence) {
        return chipTextInputComboView.formatText(charSequence);
    }

    public static Chip access$200(ChipTextInputComboView chipTextInputComboView) {
        return chipTextInputComboView.chip;
    }

    private String formatText(CharSequence charSequence) {
        return TimeModel.formatText(this.getResources(), charSequence);
    }

    private void updateHintLocales() {
        LocaleList context = this.getContext().getResources().getConfiguration().getLocales();
        this.editText.setImeHintLocales(context);
    }

    public void addInputFilter(InputFilter inputFilter) {
        InputFilter[] filters = this.editText.getFilters();
        InputFilter[] values = (InputFilter[])Arrays.copyOf((Object[])filters, filters.length + 1);
        values[filters.length] = inputFilter;
        this.editText.setFilters(values);
    }

    public CharSequence getChipText() {
        return this.chip.getText();
    }

    public TextInputLayout getTextInput() {
        return this.textInputLayout;
    }

    public boolean isChecked() {
        return this.chip.isChecked();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.updateHintLocales();
    }

    public void setChecked(boolean flag) {
        this.chip.setChecked(flag);
        EditText editText = this.editText;
        byte octet = 0;
        byte octet2;
        if (flag) {
            octet2 = 0;
        } else {
            octet2 = 4;
        }

        editText.setVisibility(octet2);
        Chip chip = this.chip;
        octet2 = octet;
        if (flag) {
            octet2 = 8;
        }

        chip.setVisibility(octet2);
        if (this.isChecked()) {
            ViewUtils.requestFocusAndShowKeyboard(this.editText);
        }
    }

    public void setChipDelegate(AccessibilityDelegateCompat accessibilityDelegateCompat) {
        ViewCompat.setAccessibilityDelegate(this.chip, accessibilityDelegateCompat);
    }

    public void setCursorVisible(boolean flag) {
        this.editText.setCursorVisible(flag);
    }

    public void setHelperText(CharSequence charSequence) {
        this.label.setText(charSequence);
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.chip.setOnClickListener(onClickListener);
    }

    public void setTag(int number, Object value) {
        this.chip.setTag(number, value);
    }

    public void setText(CharSequence charSequence) {
        String text = this.formatText(charSequence);
        this.chip.setText(text);
        if (!TextUtils.isEmpty(text)) {
            this.editText.removeTextChangedListener(this.watcher);
            this.editText.setText(text);
            this.editText.addTextChangedListener(this.watcher);
        }
    }

    public void toggle() {
        this.chip.toggle();
    }
}
