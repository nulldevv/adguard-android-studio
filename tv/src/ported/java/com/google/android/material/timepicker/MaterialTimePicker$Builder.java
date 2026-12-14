package com.google.android.material.timepicker;

/** MaterialTimePicker.java */
public final class MaterialTimePicker$Builder {
    private Integer inputMode;
    private CharSequence negativeButtonText;
    private int negativeButtonTextResId;
    private int overrideThemeResId;
    private CharSequence positiveButtonText;
    private int positiveButtonTextResId;
    private com.google.android.material.timepicker.TimeModel time;
    private CharSequence titleText;
    private int titleTextResId;

    public MaterialTimePicker$Builder() {
        com.google.android.material.timepicker.TimeModel timeModel = new com.google.android.material.timepicker.TimeModel();
        this.time = timeModel;
        this.titleTextResId = 0;
        this.positiveButtonTextResId = 0;
        this.negativeButtonTextResId = 0;
        this.overrideThemeResId = 0;
    }

    public static com.google.android.material.timepicker.TimeModel access$000(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.time;
    }

    public static Integer access$100(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.inputMode;
    }

    public static int access$200(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.titleTextResId;
    }

    public static CharSequence access$300(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.titleText;
    }

    public static int access$400(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.positiveButtonTextResId;
    }

    public static CharSequence access$500(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.positiveButtonText;
    }

    public static int access$600(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.negativeButtonTextResId;
    }

    public static CharSequence access$700(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.negativeButtonText;
    }

    public static int access$800(com.google.android.material.timepicker.MaterialTimePicker$Builder builder) {
        return builder.overrideThemeResId;
    }

    public com.google.android.material.timepicker.MaterialTimePicker build() {
        return com.google.android.material.timepicker.MaterialTimePicker.access$1400(this);
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setHour(int value) {
        com.google.android.material.timepicker.TimeModel timeModel = this.time;
        timeModel.setHourOfDay(value);
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setInputMode(int value) {
        Integer integer = Integer.valueOf(value);
        this.inputMode = integer;
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setMinute(int value) {
        com.google.android.material.timepicker.TimeModel timeModel = this.time;
        timeModel.setMinute(value);
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setNegativeButtonText(int value) {
        this.negativeButtonTextResId = value;
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setNegativeButtonText(CharSequence charSequence) {
        this.negativeButtonText = charSequence;
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setPositiveButtonText(int value) {
        this.positiveButtonTextResId = value;
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setPositiveButtonText(CharSequence charSequence) {
        this.positiveButtonText = charSequence;
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setTheme(int value) {
        this.overrideThemeResId = value;
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setTimeFormat(int value) {
        com.google.android.material.timepicker.TimeModel timeModel = this.time;
        int value2 = timeModel.hour;
        int value3 = timeModel.minute;
        com.google.android.material.timepicker.TimeModel timeModel2 = new com.google.android.material.timepicker.TimeModel(value);
        this.time = timeModel2;
        timeModel2.setMinute(value3);
        com.google.android.material.timepicker.TimeModel timeModel3 = this.time;
        timeModel3.setHourOfDay(value2);
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setTitleText(int value) {
        this.titleTextResId = value;
        return this;
    }

    public com.google.android.material.timepicker.MaterialTimePicker$Builder setTitleText(CharSequence charSequence) {
        this.titleText = charSequence;
        return this;
    }
}
