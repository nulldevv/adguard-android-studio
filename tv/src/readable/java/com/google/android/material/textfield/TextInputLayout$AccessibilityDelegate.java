package com.google.android.material.textfield;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** TextInputLayout.java */
public class TextInputLayout$AccessibilityDelegate extends AccessibilityDelegateCompat {
    private final TextInputLayout layout;

    public TextInputLayout$AccessibilityDelegate(TextInputLayout layout) {
        this.layout = layout;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        EditText editText = this.layout.getEditText();
        Editable text;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }

        CharSequence hint = this.layout.getHint();
        CharSequence error = this.layout.getError();
        CharSequence placeholderText = this.layout.getPlaceholderText();
        int counterMaxLength = this.layout.getCounterMaxLength();
        CharSequence counterOverflowDescription = this.layout.getCounterOverflowDescription();
        boolean flag = TextUtils.isEmpty(text);
        boolean flag2 = TextUtils.isEmpty(hint);
        boolean flag3 = true;
        boolean flag4 = this.layout.isHintExpanded();
        boolean flag5 = TextUtils.isEmpty(error) ^ true;
        boolean flag6 = flag3;
        if (!flag5) {
            if (!TextUtils.isEmpty(counterOverflowDescription)) {
                flag6 = flag3;
            } else {
                flag6 = false;
            }
        }

        String text2;
        if (flag2 ^ true) {
            text2 = hint.toString();
        } else {
            text2 = "";
        }

        TextInputLayout.access$400(this.layout).setupAccessibilityNodeInfo(accessibilityNodeInfoCompat);
        if (flag ^ true) {
            accessibilityNodeInfoCompat.setText(text);
        } else if (!TextUtils.isEmpty(text2)) {
            accessibilityNodeInfoCompat.setText(text2);
            if (flag4 ^ true && placeholderText != null) {
                StringBuilder builder = new StringBuilder();
                builder.append(text2);
                builder.append(", ");
                builder.append((Object)placeholderText);
                accessibilityNodeInfoCompat.setText(builder.toString());
            }
        } else if (placeholderText != null) {
            accessibilityNodeInfoCompat.setText(placeholderText);
        }

        if (!TextUtils.isEmpty(text2)) {
            accessibilityNodeInfoCompat.setHintText(text2);
            accessibilityNodeInfoCompat.setShowingHintText(flag);
        }

        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }

        accessibilityNodeInfoCompat.setMaxTextLength(counterMaxLength);
        if (flag6) {
            CharSequence charSequence;
            if (flag5) {
                charSequence = error;
            } else {
                charSequence = counterOverflowDescription;
            }

            accessibilityNodeInfoCompat.setError(charSequence);
        }

        View view2 = TextInputLayout.access$500(this.layout).getHelperTextView();
        if (view2 != null) {
            accessibilityNodeInfoCompat.setLabelFor(view2);
        }

        TextInputLayout.access$300(this.layout).getEndIconDelegate().onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        TextInputLayout.access$300(this.layout).getEndIconDelegate().onPopulateAccessibilityEvent(view, accessibilityEvent);
    }
}
