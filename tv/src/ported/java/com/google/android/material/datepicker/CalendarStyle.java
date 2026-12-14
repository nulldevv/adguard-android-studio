package com.google.android.material.datepicker;

/** CalendarStyle.java */
final class CalendarStyle {
    final com.google.android.material.datepicker.CalendarItemStyle day;
    final com.google.android.material.datepicker.CalendarItemStyle invalidDay;
    final android.graphics.Paint rangeFill;
    final com.google.android.material.datepicker.CalendarItemStyle selectedDay;
    final com.google.android.material.datepicker.CalendarItemStyle selectedYear;
    final com.google.android.material.datepicker.CalendarItemStyle todayDay;
    final com.google.android.material.datepicker.CalendarItemStyle todayYear;
    final com.google.android.material.datepicker.CalendarItemStyle year;

    public CalendarStyle(android.content.Context context) {
        int value = com.google.android.material.R.attr.materialCalendarStyle;
        Class type = com.google.android.material.datepicker.MaterialCalendar.class;
        String text = type.getCanonicalName();
        int value2 = com.google.android.material.resources.MaterialAttributes.resolveOrThrow(context, value, text);
        int[] array = com.google.android.material.R.styleable.MaterialCalendar;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(value2, array);
        int value3 = com.google.android.material.R.styleable.MaterialCalendar_dayStyle;
        int value4 = typedArray.getResourceId(value3, 0);
        com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle = com.google.android.material.datepicker.CalendarItemStyle.create(context, value4);
        this.day = calendarItemStyle;
        int value5 = com.google.android.material.R.styleable.MaterialCalendar_dayInvalidStyle;
        int value6 = typedArray.getResourceId(value5, 0);
        com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle2 = com.google.android.material.datepicker.CalendarItemStyle.create(context, value6);
        this.invalidDay = calendarItemStyle2;
        int value7 = com.google.android.material.R.styleable.MaterialCalendar_daySelectedStyle;
        int value8 = typedArray.getResourceId(value7, 0);
        com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle3 = com.google.android.material.datepicker.CalendarItemStyle.create(context, value8);
        this.selectedDay = calendarItemStyle3;
        int value9 = com.google.android.material.R.styleable.MaterialCalendar_dayTodayStyle;
        int value10 = typedArray.getResourceId(value9, 0);
        com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle4 = com.google.android.material.datepicker.CalendarItemStyle.create(context, value10);
        this.todayDay = calendarItemStyle4;
        int value11 = com.google.android.material.R.styleable.MaterialCalendar_rangeFillColor;
        android.content.res.ColorStateList colorStateList = com.google.android.material.resources.MaterialResources.getColorStateList(context, typedArray, value11);
        int value12 = com.google.android.material.R.styleable.MaterialCalendar_yearStyle;
        int value13 = typedArray.getResourceId(value12, 0);
        com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle5 = com.google.android.material.datepicker.CalendarItemStyle.create(context, value13);
        this.year = calendarItemStyle5;
        int value14 = com.google.android.material.R.styleable.MaterialCalendar_yearSelectedStyle;
        int value15 = typedArray.getResourceId(value14, 0);
        com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle6 = com.google.android.material.datepicker.CalendarItemStyle.create(context, value15);
        this.selectedYear = calendarItemStyle6;
        int value16 = com.google.android.material.R.styleable.MaterialCalendar_yearTodayStyle;
        int value17 = typedArray.getResourceId(value16, 0);
        com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle7 = com.google.android.material.datepicker.CalendarItemStyle.create(context, value17);
        this.todayYear = calendarItemStyle7;
        android.graphics.Paint paint = new android.graphics.Paint();
        this.rangeFill = paint;
        int value18 = colorStateList.getDefaultColor();
        paint.setColor(value18);
        typedArray.recycle();
    }
}
