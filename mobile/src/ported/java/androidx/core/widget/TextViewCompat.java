package androidx.core.widget;

/** TextViewCompat.java */
public final class TextViewCompat {
    public static final int AUTO_SIZE_TEXT_TYPE_NONE = 0;
    public static final int AUTO_SIZE_TEXT_TYPE_UNIFORM = 1;

    private TextViewCompat() {}

    public static int getAutoSizeMaxTextSize(android.widget.TextView textView) {
        return androidx.core.widget.TextViewCompat$Api26Impl.getAutoSizeMaxTextSize(textView);
    }

    public static int getAutoSizeMinTextSize(android.widget.TextView textView) {
        return androidx.core.widget.TextViewCompat$Api26Impl.getAutoSizeMinTextSize(textView);
    }

    public static int getAutoSizeStepGranularity(android.widget.TextView textView) {
        return androidx.core.widget.TextViewCompat$Api26Impl.getAutoSizeStepGranularity(textView);
    }

    public static int[] getAutoSizeTextAvailableSizes(android.widget.TextView textView) {
        return androidx.core.widget.TextViewCompat$Api26Impl.getAutoSizeTextAvailableSizes(textView);
    }

    public static int getAutoSizeTextType(android.widget.TextView textView) {
        return androidx.core.widget.TextViewCompat$Api26Impl.getAutoSizeTextType(textView);
    }

    public static android.content.res.ColorStateList getCompoundDrawableTintList(android.widget.TextView textView) {
        androidx.core.util.Preconditions.checkNotNull((Object) textView);
        return androidx.core.widget.TextViewCompat$Api23Impl.getCompoundDrawableTintList(textView);
    }

    public static android.graphics.PorterDuff.Mode getCompoundDrawableTintMode(android.widget.TextView textView) {
        androidx.core.util.Preconditions.checkNotNull((Object) textView);
        return androidx.core.widget.TextViewCompat$Api23Impl.getCompoundDrawableTintMode(textView);
    }

    public static android.graphics.drawable.Drawable[] getCompoundDrawablesRelative(android.widget.TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    public static int getFirstBaselineToTopHeight(android.widget.TextView textView) {
        int value = ((android.view.View) textView).getPaddingTop();
        android.text.TextPaint textPaint = textView.getPaint();
        android.graphics.Paint.FontMetricsInt fontMetricsInt = ((android.graphics.Paint) textPaint).getFontMetricsInt();
        int value2 = fontMetricsInt.top;
        return (value - value2);
    }

    public static int getLastBaselineToBottomHeight(android.widget.TextView textView) {
        int value = ((android.view.View) textView).getPaddingBottom();
        android.text.TextPaint textPaint = textView.getPaint();
        android.graphics.Paint.FontMetricsInt fontMetricsInt = ((android.graphics.Paint) textPaint).getFontMetricsInt();
        int value2 = fontMetricsInt.bottom;
        return (value + value2);
    }

    public static int getMaxLines(android.widget.TextView textView) {
        return textView.getMaxLines();
    }

    public static int getMinLines(android.widget.TextView textView) {
        return textView.getMinLines();
    }

    private static int getTextDirection(android.text.TextDirectionHeuristic textDirectionHeuristic) {
        android.text.TextDirectionHeuristic textDirectionHeuristic2 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic != textDirectionHeuristic2) {
            android.text.TextDirectionHeuristic textDirectionHeuristic3 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
            if (textDirectionHeuristic != textDirectionHeuristic3) {
                android.text.TextDirectionHeuristic textDirectionHeuristic4 = android.text.TextDirectionHeuristics.ANYRTL_LTR;
                if (textDirectionHeuristic != textDirectionHeuristic4) {
                    android.text.TextDirectionHeuristic textDirectionHeuristic5 = android.text.TextDirectionHeuristics.LTR;
                    if (textDirectionHeuristic != textDirectionHeuristic5) {
                        android.text.TextDirectionHeuristic textDirectionHeuristic6 = android.text.TextDirectionHeuristics.RTL;
                        if (textDirectionHeuristic != textDirectionHeuristic6) {
                            android.text.TextDirectionHeuristic textDirectionHeuristic7 = android.text.TextDirectionHeuristics.LOCALE;
                            if (textDirectionHeuristic != textDirectionHeuristic7) {
                                if (textDirectionHeuristic != textDirectionHeuristic3) {
                                    if (textDirectionHeuristic != textDirectionHeuristic2) {
                                        return 1;
                                    }
                                    return 7;
                                }
                                return 6;
                            }
                            return 5;
                        }
                        return 4;
                    }
                    return 3;
                }
                return 2;
            }
            return 1;
        }
        return 1;
    }

    private static android.text.TextDirectionHeuristic getTextDirectionHeuristic(android.widget.TextView textView) {
        android.text.method.TransformationMethod transformationMethod = textView.getTransformationMethod();
        boolean flag = transformationMethod instanceof android.text.method.PasswordTransformationMethod;
        if (!flag) {
            int value = textView.getInputType();
            int value2 = (value & 15);
            if (value2 != 3) {
                int value3 = ((android.view.View) textView).getLayoutDirection();
                if (value3 != 1) {
                    int value4 = ((android.view.View) textView).getTextDirection();
                    switch (value4) {
                        case 2:
                        {
                            return android.text.TextDirectionHeuristics.ANYRTL_LTR;
                        }
                        case 3:
                        {
                            return android.text.TextDirectionHeuristics.LTR;
                        }
                        case 4:
                        {
                            return android.text.TextDirectionHeuristics.RTL;
                        }
                        case 5:
                        {
                            return android.text.TextDirectionHeuristics.LOCALE;
                        }
                        case 6:
                        {
                            return android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
                        }
                        case 7:
                        {
                            return android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        }
                    }
                    if (0 == 0) {
                        return android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
                    }
                    android.text.TextDirectionHeuristic textDirectionHeuristic = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    return textDirectionHeuristic;
                }
                int value5 = ((android.view.View) textView).getTextDirection();
                switch (value5) {
                    case 2:
                    {
                        return android.text.TextDirectionHeuristics.ANYRTL_LTR;
                    }
                    case 3:
                    {
                        return android.text.TextDirectionHeuristics.LTR;
                    }
                    case 4:
                    {
                        return android.text.TextDirectionHeuristics.RTL;
                    }
                    case 5:
                    {
                        return android.text.TextDirectionHeuristics.LOCALE;
                    }
                    case 6:
                    {
                        return android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
                    }
                    case 7:
                    {
                        return android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                }
                if (1 == 0) {
                    return android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
                }
                android.text.TextDirectionHeuristic textDirectionHeuristic2 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL;
                return textDirectionHeuristic2;
            }
            java.util.Locale locale = textView.getTextLocale();
            android.icu.text.DecimalFormatSymbols decimalFormatSymbols = androidx.core.widget.TextViewCompat$Api24Impl.getInstance(locale);
            String[] array = androidx.core.widget.TextViewCompat$Api28Impl.getDigitStrings(decimalFormatSymbols);
            String text = array[0];
            int value6 = text.codePointAt(0);
            byte value7 = Character.getDirectionality(value6);
            if ((int) value7 == 1) {
                return android.text.TextDirectionHeuristics.RTL;
            }
            if ((int) value7 != 2) {
                return android.text.TextDirectionHeuristics.LTR;
            }
            return android.text.TextDirectionHeuristics.RTL;
        }
        return android.text.TextDirectionHeuristics.LTR;
    }

    public static androidx.core.text.PrecomputedTextCompat$Params getTextMetricsParams(android.widget.TextView textView) {
        android.text.PrecomputedText.Params params = androidx.core.widget.TextViewCompat$Api28Impl.getTextMetricsParams(textView);
        return new androidx.core.text.PrecomputedTextCompat$Params(params);
    }

    public static void setAutoSizeTextTypeUniformWithConfiguration(android.widget.TextView textView, int value, int value2, int value3, int value4) {
        androidx.core.widget.TextViewCompat$Api26Impl.setAutoSizeTextTypeUniformWithConfiguration(textView, value, value2, value3, value4);
    }

    public static void setAutoSizeTextTypeUniformWithPresetSizes(android.widget.TextView textView, int[] array, int value) {
        androidx.core.widget.TextViewCompat$Api26Impl.setAutoSizeTextTypeUniformWithPresetSizes(textView, array, value);
    }

    public static void setAutoSizeTextTypeWithDefaults(android.widget.TextView textView, int value) {
        androidx.core.widget.TextViewCompat$Api26Impl.setAutoSizeTextTypeWithDefaults(textView, value);
    }

    public static void setCompoundDrawableTintList(android.widget.TextView textView, android.content.res.ColorStateList colorStateList) {
        androidx.core.util.Preconditions.checkNotNull((Object) textView);
        androidx.core.widget.TextViewCompat$Api23Impl.setCompoundDrawableTintList(textView, colorStateList);
    }

    public static void setCompoundDrawableTintMode(android.widget.TextView textView, android.graphics.PorterDuff.Mode mode) {
        androidx.core.util.Preconditions.checkNotNull((Object) textView);
        androidx.core.widget.TextViewCompat$Api23Impl.setCompoundDrawableTintMode(textView, mode);
    }

    public static void setCompoundDrawablesRelative(android.widget.TextView textView, android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, android.graphics.drawable.Drawable drawable3, android.graphics.drawable.Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(android.widget.TextView textView, int value, int value2, int value3, int value4) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(value, value2, value3, value4);
    }

    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(android.widget.TextView textView, android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, android.graphics.drawable.Drawable drawable3, android.graphics.drawable.Drawable drawable4) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public static void setCustomSelectionActionModeCallback(android.widget.TextView textView, android.view.ActionMode.Callback callback) {
        android.view.ActionMode.Callback callback2 = androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(textView, callback);
        textView.setCustomSelectionActionModeCallback(callback2);
    }

    public static void setFirstBaselineToTopHeight(android.widget.TextView textView, int value) {
        androidx.core.util.Preconditions.checkArgumentNonnegative(value);
        androidx.core.widget.TextViewCompat$Api28Impl.setFirstBaselineToTopHeight(textView, value);
    }

    public static void setLastBaselineToBottomHeight(android.widget.TextView textView, int value) {
        androidx.core.util.Preconditions.checkArgumentNonnegative(value);
        android.text.TextPaint textPaint = textView.getPaint();
        android.graphics.Paint.FontMetricsInt fontMetricsInt = ((android.graphics.Paint) textPaint).getFontMetricsInt();
        boolean flag = textView.getIncludeFontPadding();
        if (!flag) {
            int value2 = fontMetricsInt.descent;
            int value3 = Math.abs(value2);
            if (value <= value3) {
                return;
            }
            int value4 = (value - value2);
            int value5 = ((android.view.View) textView).getPaddingLeft();
            int value6 = ((android.view.View) textView).getPaddingTop();
            int value7 = ((android.view.View) textView).getPaddingRight();
            textView.setPadding(value5, value6, value7, value4);
            return;
        }
        int value8 = fontMetricsInt.bottom;
        int value9 = Math.abs(value8);
        if (value <= value9) {
            return;
        }
        int value10 = (value - value8);
        int value11 = ((android.view.View) textView).getPaddingLeft();
        int value12 = ((android.view.View) textView).getPaddingTop();
        int value13 = ((android.view.View) textView).getPaddingRight();
        textView.setPadding(value11, value12, value13, value10);
    }

    public static void setLineHeight(android.widget.TextView textView, int value) {
        androidx.core.util.Preconditions.checkArgumentNonnegative(value);
        android.text.TextPaint textPaint = textView.getPaint();
        int value2 = ((android.graphics.Paint) textPaint).getFontMetricsInt((android.graphics.Paint.FontMetricsInt) null);
        if (value == value2) {
            return;
        }
        int value3 = (value - value2);
        float value4 = (float) value3;
        textView.setLineSpacing(value4, 1.0f);
    }

    public static void setLineHeight(android.widget.TextView textView, int value, float value2) {
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 34) {
            android.content.res.Resources resources = ((android.view.View) textView).getResources();
            android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            float value4 = android.util.TypedValue.applyDimension(value, value2, displayMetrics);
            int value5 = Math.round(value4);
            androidx.core.widget.TextViewCompat.setLineHeight(textView, value5);
            return;
        }
        androidx.core.widget.TextViewCompat$Api34Impl.setLineHeight(textView, value, value2);
    }

    public static void setPrecomputedText(android.widget.TextView textView, androidx.core.text.PrecomputedTextCompat precomputedTextCompat) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            androidx.core.text.PrecomputedTextCompat$Params params = androidx.core.widget.TextViewCompat.getTextMetricsParams(textView);
            androidx.core.text.PrecomputedTextCompat$Params params2 = precomputedTextCompat.getParams();
            boolean flag = params.equalsWithoutTextDirection(params2);
            if (!flag) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Given text can not be applied to TextView.");
                throw illegalArgumentException;
            }
            textView.setText((CharSequence) precomputedTextCompat);
            return;
        }
        android.text.PrecomputedText precomputedText = precomputedTextCompat.getPrecomputedText();
        CharSequence charSequence = androidx.core.widget.TextViewCompat$Api28Impl.castToCharSequence(precomputedText);
        textView.setText(charSequence);
    }

    public static void setTextAppearance(android.widget.TextView textView, int value) {
        textView.setTextAppearance(value);
    }

    public static void setTextMetricsParams(android.widget.TextView textView, androidx.core.text.PrecomputedTextCompat$Params params) {
        android.text.TextDirectionHeuristic textDirectionHeuristic = params.getTextDirection();
        int value = androidx.core.widget.TextViewCompat.getTextDirection(textDirectionHeuristic);
        ((android.view.View) textView).setTextDirection(value);
        android.text.TextPaint textPaint = textView.getPaint();
        android.text.TextPaint textPaint2 = params.getTextPaint();
        textPaint.set(textPaint2);
        int value2 = params.getBreakStrategy();
        androidx.core.widget.TextViewCompat$Api23Impl.setBreakStrategy(textView, value2);
        int value3 = params.getHyphenationFrequency();
        androidx.core.widget.TextViewCompat$Api23Impl.setHyphenationFrequency(textView, value3);
    }

    public static android.view.ActionMode.Callback unwrapCustomSelectionActionModeCallback(android.view.ActionMode.Callback callback) {
        boolean flag = callback instanceof androidx.core.widget.TextViewCompat$OreoCallback;
        if (!flag) {
            return callback;
        }
        androidx.core.widget.TextViewCompat$OreoCallback oreoCallback = (androidx.core.widget.TextViewCompat$OreoCallback) callback;
        return oreoCallback.getWrappedCallback();
    }

    public static android.view.ActionMode.Callback wrapCustomSelectionActionModeCallback(android.widget.TextView textView, android.view.ActionMode.Callback callback) {
        return callback;
    }
}
