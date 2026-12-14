package com.google.android.material.datepicker;

/** DateStrings.java */
class DateStrings {
    private DateStrings() {}

    public static androidx.core.util.Pair getDateRangeString(Long item, Long item2) {
        return com.google.android.material.datepicker.DateStrings.getDateRangeString(item, item2, (java.text.SimpleDateFormat) null);
    }

    public static androidx.core.util.Pair getDateRangeString(Long item, Long item2, java.text.SimpleDateFormat simpleDateFormat) {
        if (item != null) {
            if (item != null) {
                if (item2 != null) {
                    java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getTodayCalendar();
                    java.util.Calendar calendar2 = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
                    long value = item.longValue();
                    calendar2.setTimeInMillis(value);
                    java.util.Calendar calendar3 = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
                    long value2 = item2.longValue();
                    calendar3.setTimeInMillis(value2);
                    if (simpleDateFormat == null) {
                        int value3 = calendar2.get(1);
                        int value4 = calendar3.get(1);
                        if (value3 != value4) {
                            long value5 = item.longValue();
                            java.util.Locale locale = java.util.Locale.getDefault();
                            String text = com.google.android.material.datepicker.DateStrings.getYearMonthDay(value5, locale);
                            long value6 = item2.longValue();
                            java.util.Locale locale2 = java.util.Locale.getDefault();
                            String text2 = com.google.android.material.datepicker.DateStrings.getYearMonthDay(value6, locale2);
                            return androidx.core.util.Pair.create((Object) text, (Object) text2);
                        }
                        int value7 = calendar2.get(1);
                        int value8 = calendar.get(1);
                        if (value7 != value8) {
                            long value9 = item.longValue();
                            java.util.Locale locale3 = java.util.Locale.getDefault();
                            String text3 = com.google.android.material.datepicker.DateStrings.getMonthDay(value9, locale3);
                            long value10 = item2.longValue();
                            java.util.Locale locale4 = java.util.Locale.getDefault();
                            String text4 = com.google.android.material.datepicker.DateStrings.getYearMonthDay(value10, locale4);
                            return androidx.core.util.Pair.create((Object) text3, (Object) text4);
                        }
                        long value11 = item.longValue();
                        java.util.Locale locale5 = java.util.Locale.getDefault();
                        String text5 = com.google.android.material.datepicker.DateStrings.getMonthDay(value11, locale5);
                        long value12 = item2.longValue();
                        java.util.Locale locale6 = java.util.Locale.getDefault();
                        String text6 = com.google.android.material.datepicker.DateStrings.getMonthDay(value12, locale6);
                        return androidx.core.util.Pair.create((Object) text5, (Object) text6);
                    }
                    long value13 = item.longValue();
                    java.util.Date date = new java.util.Date(value13);
                    long value14 = item2.longValue();
                    java.util.Date date2 = new java.util.Date(value14);
                    String text7 = ((java.text.DateFormat) simpleDateFormat).format(date);
                    String text8 = ((java.text.DateFormat) simpleDateFormat).format(date2);
                    return androidx.core.util.Pair.create((Object) text7, (Object) text8);
                }
                long value15 = item.longValue();
                String text9 = com.google.android.material.datepicker.DateStrings.getDateString(value15, simpleDateFormat);
                return androidx.core.util.Pair.create((Object) text9, (Object) null);
            }
            long value16 = item2.longValue();
            String text10 = com.google.android.material.datepicker.DateStrings.getDateString(value16, simpleDateFormat);
            return androidx.core.util.Pair.create((Object) null, (Object) text10);
        }
        if (item2 != null) {
            if (item != null) {
                if (item2 != null) {
                    java.util.Calendar calendar4 = com.google.android.material.datepicker.UtcDates.getTodayCalendar();
                    java.util.Calendar calendar5 = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
                    long value17 = item.longValue();
                    calendar5.setTimeInMillis(value17);
                    java.util.Calendar calendar6 = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
                    long value18 = item2.longValue();
                    calendar6.setTimeInMillis(value18);
                    if (simpleDateFormat == null) {
                        int value19 = calendar5.get(1);
                        int value20 = calendar6.get(1);
                        if (value19 != value20) {
                            long value21 = item.longValue();
                            java.util.Locale locale7 = java.util.Locale.getDefault();
                            String text11 = com.google.android.material.datepicker.DateStrings.getYearMonthDay(value21, locale7);
                            long value22 = item2.longValue();
                            java.util.Locale locale8 = java.util.Locale.getDefault();
                            String text12 = com.google.android.material.datepicker.DateStrings.getYearMonthDay(value22, locale8);
                            return androidx.core.util.Pair.create((Object) text11, (Object) text12);
                        }
                        int value23 = calendar5.get(1);
                        int value24 = calendar4.get(1);
                        if (value23 != value24) {
                            long value25 = item.longValue();
                            java.util.Locale locale9 = java.util.Locale.getDefault();
                            String text13 = com.google.android.material.datepicker.DateStrings.getMonthDay(value25, locale9);
                            long value26 = item2.longValue();
                            java.util.Locale locale10 = java.util.Locale.getDefault();
                            String text14 = com.google.android.material.datepicker.DateStrings.getYearMonthDay(value26, locale10);
                            return androidx.core.util.Pair.create((Object) text13, (Object) text14);
                        }
                        long value27 = item.longValue();
                        java.util.Locale locale11 = java.util.Locale.getDefault();
                        String text15 = com.google.android.material.datepicker.DateStrings.getMonthDay(value27, locale11);
                        long value28 = item2.longValue();
                        java.util.Locale locale12 = java.util.Locale.getDefault();
                        String text16 = com.google.android.material.datepicker.DateStrings.getMonthDay(value28, locale12);
                        return androidx.core.util.Pair.create((Object) text15, (Object) text16);
                    }
                    long value29 = item.longValue();
                    java.util.Date date3 = new java.util.Date(value29);
                    long value30 = item2.longValue();
                    java.util.Date date4 = new java.util.Date(value30);
                    String text17 = ((java.text.DateFormat) simpleDateFormat).format(date3);
                    String text18 = ((java.text.DateFormat) simpleDateFormat).format(date4);
                    return androidx.core.util.Pair.create((Object) text17, (Object) text18);
                }
                long value31 = item.longValue();
                String text19 = com.google.android.material.datepicker.DateStrings.getDateString(value31, simpleDateFormat);
                return androidx.core.util.Pair.create((Object) text19, (Object) null);
            }
            long value32 = item2.longValue();
            String text20 = com.google.android.material.datepicker.DateStrings.getDateString(value32, simpleDateFormat);
            return androidx.core.util.Pair.create((Object) null, (Object) text20);
        }
        return androidx.core.util.Pair.create((Object) null, (Object) null);
    }

    public static String getDateString(long value) {
        return com.google.android.material.datepicker.DateStrings.getDateString(value, (java.text.SimpleDateFormat) null);
    }

    public static String getDateString(long value, java.text.SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat == null) {
            boolean flag = com.google.android.material.datepicker.DateStrings.isDateWithinCurrentYear(value);
            if (!flag) {
                return com.google.android.material.datepicker.DateStrings.getYearMonthDay(value);
            }
            return com.google.android.material.datepicker.DateStrings.getMonthDay(value);
        }
        java.util.Date date = new java.util.Date(value);
        return ((java.text.DateFormat) simpleDateFormat).format(date);
    }

    public static String getDayContentDescription(android.content.Context context, long value, boolean flag, boolean flag2, boolean flag3) {
        String text = com.google.android.material.datepicker.DateStrings.getOptionalYearMonthDayOfWeekDay(value);
        if (!flag) {
            if (!flag2) {
                if (!flag3) {
                    return text;
                }
                int value2 = com.google.android.material.R.string.mtrl_picker_end_date_description;
                String text2 = context.getString(value2);
                Object[] array = new Object[] {text};
                return String.format(text2, array);
            }
            int value3 = com.google.android.material.R.string.mtrl_picker_start_date_description;
            String text3 = context.getString(value3);
            Object[] array2 = new Object[] {text};
            return String.format(text3, array2);
        }
        int value4 = com.google.android.material.R.string.mtrl_picker_today_description;
        String text4 = context.getString(value4);
        Object[] array3 = new Object[] {text};
        String text5 = String.format(text4, array3);
        if (!flag2) {
            if (!flag3) {
                return text5;
            }
            int value5 = com.google.android.material.R.string.mtrl_picker_end_date_description;
            String text6 = context.getString(value5);
            Object[] array4 = new Object[] {text5};
            return String.format(text6, array4);
        }
        int value6 = com.google.android.material.R.string.mtrl_picker_start_date_description;
        String text7 = context.getString(value6);
        Object[] array5 = new Object[] {text5};
        return String.format(text7, array5);
    }

    public static String getMonthDay(long value) {
        java.util.Locale locale = java.util.Locale.getDefault();
        return com.google.android.material.datepicker.DateStrings.getMonthDay(value, locale);
    }

    public static String getMonthDay(long value, java.util.Locale locale) {
        android.icu.text.DateFormat dateFormat = com.google.android.material.datepicker.UtcDates.getAbbrMonthDayFormat(locale);
        java.util.Date date = new java.util.Date(value);
        return dateFormat.format(date);
    }

    public static String getMonthDayOfWeekDay(long value) {
        java.util.Locale locale = java.util.Locale.getDefault();
        return com.google.android.material.datepicker.DateStrings.getMonthDayOfWeekDay(value, locale);
    }

    public static String getMonthDayOfWeekDay(long value, java.util.Locale locale) {
        android.icu.text.DateFormat dateFormat = com.google.android.material.datepicker.UtcDates.getAbbrMonthWeekdayDayFormat(locale);
        java.util.Date date = new java.util.Date(value);
        return dateFormat.format(date);
    }

    public static String getOptionalYearMonthDayOfWeekDay(long value) {
        boolean flag = com.google.android.material.datepicker.DateStrings.isDateWithinCurrentYear(value);
        if (!flag) {
            return com.google.android.material.datepicker.DateStrings.getYearMonthDayOfWeekDay(value);
        }
        return com.google.android.material.datepicker.DateStrings.getMonthDayOfWeekDay(value);
    }

    public static String getYearContentDescription(android.content.Context context, int value) {
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getTodayCalendar();
        int value2 = calendar.get(1);
        if (value2 != value) {
            int value3 = com.google.android.material.R.string.mtrl_picker_navigate_to_year_description;
            String text = context.getString(value3);
            Integer integer = Integer.valueOf(value);
            Object[] array = new Object[] {integer};
            return String.format(text, array);
        }
        int value4 = com.google.android.material.R.string.mtrl_picker_navigate_to_current_year_description;
        String text2 = context.getString(value4);
        Integer integer2 = Integer.valueOf(value);
        Object[] array2 = new Object[] {integer2};
        return String.format(text2, array2);
    }

    public static String getYearMonth(long value) {
        java.util.Locale locale = java.util.Locale.getDefault();
        android.icu.text.DateFormat dateFormat = com.google.android.material.datepicker.UtcDates.getYearMonthFormat(locale);
        java.util.Date date = new java.util.Date(value);
        return dateFormat.format(date);
    }

    public static String getYearMonthDay(long value) {
        java.util.Locale locale = java.util.Locale.getDefault();
        return com.google.android.material.datepicker.DateStrings.getYearMonthDay(value, locale);
    }

    public static String getYearMonthDay(long value, java.util.Locale locale) {
        android.icu.text.DateFormat dateFormat = com.google.android.material.datepicker.UtcDates.getYearAbbrMonthDayFormat(locale);
        java.util.Date date = new java.util.Date(value);
        return dateFormat.format(date);
    }

    public static String getYearMonthDayOfWeekDay(long value) {
        java.util.Locale locale = java.util.Locale.getDefault();
        return com.google.android.material.datepicker.DateStrings.getYearMonthDayOfWeekDay(value, locale);
    }

    public static String getYearMonthDayOfWeekDay(long value, java.util.Locale locale) {
        android.icu.text.DateFormat dateFormat = com.google.android.material.datepicker.UtcDates.getYearAbbrMonthWeekdayDayFormat(locale);
        java.util.Date date = new java.util.Date(value);
        return dateFormat.format(date);
    }

    private static boolean isDateWithinCurrentYear(long value) {
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getTodayCalendar();
        java.util.Calendar calendar2 = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        calendar2.setTimeInMillis(value);
        int value2 = calendar.get(1);
        int value3 = calendar2.get(1);
        if (value2 != value3) {
            return false;
        }
        return true;
    }
}
