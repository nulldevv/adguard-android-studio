package com.google.android.material.datepicker;

import com.google.android.material.datepicker.CalendarConstraints$DateValidator;
import com.google.android.material.datepicker.CompositeDateValidator$Operator;
import java.util.List;

/** CompositeDateValidator.java */
class CompositeDateValidator$2 implements CompositeDateValidator$Operator {
    public CompositeDateValidator$2() {
    }

    public int getId() {
        return 2;
    }

    public boolean isValid(List list, long number) {
        for (Object elementOfvar5 : list) {
            CalendarConstraints$DateValidator dateValidator = (CalendarConstraints$DateValidator) elementOfvar5;
            if (dateValidator != null && !dateValidator.isValid(number)) {
                return false;
            }
        }

        return true;
    }
}
