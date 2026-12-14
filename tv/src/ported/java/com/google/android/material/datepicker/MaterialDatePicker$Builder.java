package com.google.android.material.datepicker;

/** MaterialDatePicker.java */
public final class MaterialDatePicker$Builder {
    com.google.android.material.datepicker.CalendarConstraints calendarConstraints;
    final com.google.android.material.datepicker.DateSelector dateSelector;
    com.google.android.material.datepicker.DayViewDecorator dayViewDecorator;
    int inputMode;
    CharSequence negativeButtonText;
    int negativeButtonTextResId;
    int overrideThemeResId;
    CharSequence positiveButtonText;
    int positiveButtonTextResId;
    Object selection;
    CharSequence titleText;
    int titleTextResId;

    private MaterialDatePicker$Builder(com.google.android.material.datepicker.DateSelector dateSelector) {
        this.overrideThemeResId = 0;
        this.titleTextResId = 0;
        this.titleText = null;
        this.positiveButtonTextResId = 0;
        this.positiveButtonText = null;
        this.negativeButtonTextResId = 0;
        this.negativeButtonText = null;
        this.selection = null;
        this.inputMode = 0;
        this.dateSelector = dateSelector;
    }

    private com.google.android.material.datepicker.Month createDefaultOpenAt() {
        com.google.android.material.datepicker.DateSelector dateSelector2 = this.dateSelector;
        java.util.Collection collection = dateSelector2.getSelectedDays();
        boolean flag = collection.isEmpty();
        if (flag) {
            com.google.android.material.datepicker.Month month = com.google.android.material.datepicker.Month.current();
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints2 = this.calendarConstraints;
            boolean flag2 = com.google.android.material.datepicker.MaterialDatePicker$Builder.monthInValidRange(month, calendarConstraints2);
            if (!flag2) {
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints3 = this.calendarConstraints;
                return calendarConstraints3.getStart();
            }
            return month;
        }
        com.google.android.material.datepicker.DateSelector dateSelector3 = this.dateSelector;
        java.util.Collection collection2 = dateSelector3.getSelectedDays();
        java.util.Iterator iterator = collection2.iterator();
        Object object = iterator.next();
        Long item = (Long) object;
        long value = item.longValue();
        com.google.android.material.datepicker.Month month2 = com.google.android.material.datepicker.Month.create(value);
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints4 = this.calendarConstraints;
        boolean flag3 = com.google.android.material.datepicker.MaterialDatePicker$Builder.monthInValidRange(month2, calendarConstraints4);
        if (!flag3) {
            com.google.android.material.datepicker.Month month3 = com.google.android.material.datepicker.Month.current();
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints5 = this.calendarConstraints;
            boolean flag4 = com.google.android.material.datepicker.MaterialDatePicker$Builder.monthInValidRange(month3, calendarConstraints5);
            if (!flag4) {
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints6 = this.calendarConstraints;
                return calendarConstraints6.getStart();
            }
            return month3;
        }
        return month2;
    }

    public static com.google.android.material.datepicker.MaterialDatePicker$Builder customDatePicker(com.google.android.material.datepicker.DateSelector dateSelector) {
        return new com.google.android.material.datepicker.MaterialDatePicker$Builder(dateSelector);
    }

    public static com.google.android.material.datepicker.MaterialDatePicker$Builder datePicker() {
        com.google.android.material.datepicker.SingleDateSelector singleDateSelector = new com.google.android.material.datepicker.SingleDateSelector();
        return new com.google.android.material.datepicker.MaterialDatePicker$Builder((com.google.android.material.datepicker.DateSelector) singleDateSelector);
    }

    public static com.google.android.material.datepicker.MaterialDatePicker$Builder dateRangePicker() {
        com.google.android.material.datepicker.RangeDateSelector rangeDateSelector = new com.google.android.material.datepicker.RangeDateSelector();
        return new com.google.android.material.datepicker.MaterialDatePicker$Builder((com.google.android.material.datepicker.DateSelector) rangeDateSelector);
    }

    private static boolean monthInValidRange(com.google.android.material.datepicker.Month month, com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        com.google.android.material.datepicker.Month month2 = calendarConstraints.getStart();
        int value = month.compareTo(month2);
        if (value < 0) {
            return false;
        }
        com.google.android.material.datepicker.Month month3 = calendarConstraints.getEnd();
        int value2 = month.compareTo(month3);
        if (value2 > 0) {
            return false;
        }
        return true;
    }

    public com.google.android.material.datepicker.MaterialDatePicker build() {
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints2 = this.calendarConstraints;
        if (calendarConstraints2 != null) {
            int value = this.titleTextResId;
            if (value != 0) {
                Object object = this.selection;
                if (object == null) {
                    com.google.android.material.datepicker.CalendarConstraints calendarConstraints3 = this.calendarConstraints;
                    com.google.android.material.datepicker.Month month = calendarConstraints3.getOpenAt();
                    if (month != null) {
                        return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
                    }
                    com.google.android.material.datepicker.CalendarConstraints calendarConstraints4 = this.calendarConstraints;
                    com.google.android.material.datepicker.Month month2 = this.createDefaultOpenAt();
                    calendarConstraints4.setOpenAt(month2);
                    return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
                }
                com.google.android.material.datepicker.DateSelector dateSelector2 = this.dateSelector;
                dateSelector2.setSelection(object);
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints5 = this.calendarConstraints;
                com.google.android.material.datepicker.Month month3 = calendarConstraints5.getOpenAt();
                if (month3 != null) {
                    return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
                }
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints6 = this.calendarConstraints;
                com.google.android.material.datepicker.Month month4 = this.createDefaultOpenAt();
                calendarConstraints6.setOpenAt(month4);
                return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
            }
            com.google.android.material.datepicker.DateSelector dateSelector3 = this.dateSelector;
            int value2 = dateSelector3.getDefaultTitleResId();
            this.titleTextResId = value2;
            Object object2 = this.selection;
            if (object2 == null) {
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints7 = this.calendarConstraints;
                com.google.android.material.datepicker.Month month5 = calendarConstraints7.getOpenAt();
                if (month5 != null) {
                    return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
                }
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints8 = this.calendarConstraints;
                com.google.android.material.datepicker.Month month6 = this.createDefaultOpenAt();
                calendarConstraints8.setOpenAt(month6);
                return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
            }
            com.google.android.material.datepicker.DateSelector dateSelector4 = this.dateSelector;
            dateSelector4.setSelection(object2);
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints9 = this.calendarConstraints;
            com.google.android.material.datepicker.Month month7 = calendarConstraints9.getOpenAt();
            if (month7 != null) {
                return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
            }
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints10 = this.calendarConstraints;
            com.google.android.material.datepicker.Month month8 = this.createDefaultOpenAt();
            calendarConstraints10.setOpenAt(month8);
            return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
        }
        com.google.android.material.datepicker.CalendarConstraints$Builder builder = new com.google.android.material.datepicker.CalendarConstraints$Builder();
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints11 = builder.build();
        this.calendarConstraints = calendarConstraints11;
        int value3 = this.titleTextResId;
        if (value3 != 0) {
            Object object3 = this.selection;
            if (object3 == null) {
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints12 = this.calendarConstraints;
                com.google.android.material.datepicker.Month month9 = calendarConstraints12.getOpenAt();
                if (month9 != null) {
                    return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
                }
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints13 = this.calendarConstraints;
                com.google.android.material.datepicker.Month month10 = this.createDefaultOpenAt();
                calendarConstraints13.setOpenAt(month10);
                return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
            }
            com.google.android.material.datepicker.DateSelector dateSelector5 = this.dateSelector;
            dateSelector5.setSelection(object3);
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints14 = this.calendarConstraints;
            com.google.android.material.datepicker.Month month11 = calendarConstraints14.getOpenAt();
            if (month11 != null) {
                return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
            }
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints15 = this.calendarConstraints;
            com.google.android.material.datepicker.Month month12 = this.createDefaultOpenAt();
            calendarConstraints15.setOpenAt(month12);
            return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
        }
        com.google.android.material.datepicker.DateSelector dateSelector6 = this.dateSelector;
        int value4 = dateSelector6.getDefaultTitleResId();
        this.titleTextResId = value4;
        Object object4 = this.selection;
        if (object4 == null) {
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints16 = this.calendarConstraints;
            com.google.android.material.datepicker.Month month13 = calendarConstraints16.getOpenAt();
            if (month13 != null) {
                return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
            }
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints17 = this.calendarConstraints;
            com.google.android.material.datepicker.Month month14 = this.createDefaultOpenAt();
            calendarConstraints17.setOpenAt(month14);
            return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
        }
        com.google.android.material.datepicker.DateSelector dateSelector7 = this.dateSelector;
        dateSelector7.setSelection(object4);
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints18 = this.calendarConstraints;
        com.google.android.material.datepicker.Month month15 = calendarConstraints18.getOpenAt();
        if (month15 != null) {
            return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
        }
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints19 = this.calendarConstraints;
        com.google.android.material.datepicker.Month month16 = this.createDefaultOpenAt();
        calendarConstraints19.setOpenAt(month16);
        return com.google.android.material.datepicker.MaterialDatePicker.newInstance(this);
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setCalendarConstraints(com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        this.calendarConstraints = calendarConstraints;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setDayViewDecorator(com.google.android.material.datepicker.DayViewDecorator dayViewDecorator) {
        this.dayViewDecorator = dayViewDecorator;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setInputMode(int value) {
        this.inputMode = value;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setNegativeButtonText(int value) {
        this.negativeButtonTextResId = value;
        this.negativeButtonText = null;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setNegativeButtonText(CharSequence charSequence) {
        this.negativeButtonText = charSequence;
        this.negativeButtonTextResId = 0;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setPositiveButtonText(int value) {
        this.positiveButtonTextResId = value;
        this.positiveButtonText = null;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setPositiveButtonText(CharSequence charSequence) {
        this.positiveButtonText = charSequence;
        this.positiveButtonTextResId = 0;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setSelection(Object object) {
        this.selection = object;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setTextInputFormat(java.text.SimpleDateFormat simpleDateFormat) {
        com.google.android.material.datepicker.DateSelector dateSelector2 = this.dateSelector;
        dateSelector2.setTextInputFormat(simpleDateFormat);
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setTheme(int value) {
        this.overrideThemeResId = value;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setTitleText(int value) {
        this.titleTextResId = value;
        this.titleText = null;
        return this;
    }

    public com.google.android.material.datepicker.MaterialDatePicker$Builder setTitleText(CharSequence charSequence) {
        this.titleText = charSequence;
        this.titleTextResId = 0;
        return this;
    }
}
