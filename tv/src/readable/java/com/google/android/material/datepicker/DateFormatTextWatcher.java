package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.R.string;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

abstract class DateFormatTextWatcher extends TextWatcherAdapter {
    private static final int VALIDATION_DELAY = 1000;
    private final CalendarConstraints constraints;
    private final DateFormat dateFormat;
    private final String outOfRange;
    private final Runnable setErrorCallback;
    private Runnable setRangeErrorCallback;
    private final TextInputLayout textInputLayout;

    public DateFormatTextWatcher(String text, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints constraints) {
        this.dateFormat = dateFormat;
        this.textInputLayout = textInputLayout;
        this.constraints = constraints;
        this.outOfRange = textInputLayout.getContext().getString(string.mtrl_picker_out_of_range);
        this.setErrorCallback = new a(this, text);
    }

    public static void a(DateFormatTextWatcher dateFormatTextWatcher, long number) {
        dateFormatTextWatcher.lambda$createRangeErrorCallback$1(number);
    }

    public static void b(DateFormatTextWatcher dateFormatTextWatcher, String text) {
        dateFormatTextWatcher.lambda$new$0(text);
    }

    private Runnable createRangeErrorCallback(long number) {
        return new b(this, number);
    }

    private void lambda$createRangeErrorCallback$1(long number) {
        String dateString = DateStrings.getDateString(number);
        this.textInputLayout.setError(String.format(this.outOfRange, this.sanitizeDateString(dateString)));
        this.onInvalidDate();
    }

    private void lambda$new$0(String text) {
        TextInputLayout textInputLayout = this.textInputLayout;
        DateFormat dateFormat = this.dateFormat;
        Context context = textInputLayout.getContext();
        String string2 = context.getString(string.mtrl_picker_invalid_format);
        text = String.format(context.getString(string.mtrl_picker_invalid_format_use), this.sanitizeDateString(text));
        String text2 = String.format(
            context.getString(string.mtrl_picker_invalid_format_example),
            this.sanitizeDateString(dateFormat.format(new Date(UtcDates.getTodayCalendar().getTimeInMillis())))
        );
        StringBuilder builder = new StringBuilder();
        builder.append(string2);
        builder.append("\n");
        builder.append(text);
        builder.append("\n");
        builder.append(text2);
        textInputLayout.setError(builder.toString());
        this.onInvalidDate();
    }

    private String sanitizeDateString(String text) {
        return text.replace(' ', ' ');
    }

    public void onInvalidDate() {
    }

    public void onTextChanged(CharSequence charSequence, int number, int number2, int number3) {
        this.textInputLayout.removeCallbacks(this.setErrorCallback);
        this.textInputLayout.removeCallbacks(this.setRangeErrorCallback);
        this.textInputLayout.setError(null);
        this.onValidDate(null);
        if (!TextUtils.isEmpty(charSequence)) {
            try {
                Date date = this.dateFormat.parse(charSequence.toString());
                this.textInputLayout.setError(null);
                long time = date.getTime();
                if (this.constraints.getDateValidator().isValid(time) && this.constraints.isWithinBounds(time)) {
                    this.onValidDate(date.getTime());
                    return;
                }

                Runnable runnable = this.createRangeErrorCallback(time);
                this.setRangeErrorCallback = runnable;
                this.runValidation(this.textInputLayout, runnable);
            } catch (ParseException parseException) {
                this.runValidation(this.textInputLayout, this.setErrorCallback);
            }
        }
    }

    public abstract void onValidDate(Long value);

    public void runValidation(View view, Runnable runnable) {
        view.postDelayed(runnable, 1000L);
    }
}
