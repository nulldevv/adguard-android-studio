package com.adguard.mobile.multikit.common.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import com.adguard.android.R;
import kotlin.jvm.internal.h;

public class ConstructRadioButton extends ConstructCheckBox {
    public ConstructRadioButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 4, null);
    }

    // Matches the Kotlin constructor used by existing callers with default arguments.
    public ConstructRadioButton(Context context, AttributeSet attrs, int style, int defaults, h marker) {
        this(context, (defaults & 2) != 0 ? null : attrs,
                (defaults & 4) != 0 ? R.attr.checkboxStyle : style);
    }

    public ConstructRadioButton(Context context, AttributeSet attrs, int style) {
        super(context, attrs, style);
        java.util.Objects.requireNonNull(context, "context");
    }
    @Override
    public boolean performClick() {
        return isChecked() || super.performClick();
    }
}
