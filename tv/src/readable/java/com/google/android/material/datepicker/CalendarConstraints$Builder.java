package com.google.android.material.datepicker;

import android.os.Bundle;
import com.google.android.material.datepicker.CalendarConstraints$DateValidator;
import java.util.Objects;

/** CalendarConstraints.java */
public final class CalendarConstraints$Builder {
    private static final String DEEP_COPY_VALIDATOR_KEY = "DEEP_COPY_VALIDATOR_KEY";
    static final long DEFAULT_END = UtcDates.canonicalYearMonthDay(Month.create(2100, 11).timeInMillis);
    static final long DEFAULT_START = UtcDates.canonicalYearMonthDay(Month.create(1900, 0).timeInMillis);
    private long end;
    private int firstDayOfWeek;
    private Long openAt;
    private long start = DEFAULT_START;
    private CalendarConstraints$DateValidator validator;

    public CalendarConstraints$Builder() {
        this.end = DEFAULT_END;
        this.validator = DateValidatorPointForward.from(Long.MIN_VALUE);
    }

    public CalendarConstraints$Builder(CalendarConstraints calendarConstraints) {
        this.end = DEFAULT_END;
        this.validator = DateValidatorPointForward.from(Long.MIN_VALUE);
        this.start = CalendarConstraints.access$100(calendarConstraints).timeInMillis;
        this.end = CalendarConstraints.access$200(calendarConstraints).timeInMillis;
        this.openAt = CalendarConstraints.access$300(calendarConstraints).timeInMillis;
        this.firstDayOfWeek = CalendarConstraints.access$400(calendarConstraints);
        this.validator = CalendarConstraints.access$500(calendarConstraints);
    }

    public CalendarConstraints build() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.validator);
        Month month = Month.create(this.start);
        Month month2 = Month.create(this.end);
        CalendarConstraints$DateValidator dateValidator = (CalendarConstraints$DateValidator)bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long openAt = this.openAt;
        Month month3;
        if (openAt == null) {
            month3 = null;
        } else {
            month3 = Month.create(openAt);
        }

        return new CalendarConstraints(month, month2, dateValidator, month3, this.firstDayOfWeek, null);
    }

    public CalendarConstraints$Builder setEnd(long end) {
        this.end = end;
        return this;
    }

    public CalendarConstraints$Builder setFirstDayOfWeek(int firstDayOfWeek) {
        this.firstDayOfWeek = firstDayOfWeek;
        return this;
    }

    public CalendarConstraints$Builder setOpenAt(long openAt) {
        this.openAt = openAt;
        return this;
    }

    public CalendarConstraints$Builder setStart(long start) {
        this.start = start;
        return this;
    }

    public CalendarConstraints$Builder setValidator(CalendarConstraints$DateValidator validator2) {
        Objects.requireNonNull(validator2, "validator cannot be null");
        this.validator = validator2;
        return this;
    }
}
