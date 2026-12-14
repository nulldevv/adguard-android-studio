package com.google.android.material.datepicker;

/** CompositeDateValidator.java */
public final class CompositeDateValidator implements com.google.android.material.datepicker.CalendarConstraints$DateValidator {
    private static final com.google.android.material.datepicker.CompositeDateValidator$Operator ALL_OPERATOR;
    private static final com.google.android.material.datepicker.CompositeDateValidator$Operator ANY_OPERATOR;
    private static final int COMPARATOR_ALL_ID = 2;
    private static final int COMPARATOR_ANY_ID = 1;
    public static final android.os.Parcelable.Creator CREATOR;
    private final com.google.android.material.datepicker.CompositeDateValidator$Operator operator;
    private final java.util.List validators;

    static {
        com.google.android.material.datepicker.CompositeDateValidator$1 item = new com.google.android.material.datepicker.CompositeDateValidator$1();
        ANY_OPERATOR = item;
        com.google.android.material.datepicker.CompositeDateValidator$2 item2 = new com.google.android.material.datepicker.CompositeDateValidator$2();
        ALL_OPERATOR = item2;
        com.google.android.material.datepicker.CompositeDateValidator$3 item3 = new com.google.android.material.datepicker.CompositeDateValidator$3();
        CREATOR = item3;
    }

    private CompositeDateValidator(java.util.List list, com.google.android.material.datepicker.CompositeDateValidator$Operator operator) {
        this.validators = list;
        this.operator = operator;
    }

    public CompositeDateValidator(java.util.List list, com.google.android.material.datepicker.CompositeDateValidator$Operator operator, com.google.android.material.datepicker.CompositeDateValidator$1 item) {
        this(list, operator);
    }

    public static com.google.android.material.datepicker.CompositeDateValidator$Operator access$000() {
        return com.google.android.material.datepicker.CompositeDateValidator.ALL_OPERATOR;
    }

    public static com.google.android.material.datepicker.CompositeDateValidator$Operator access$100() {
        return com.google.android.material.datepicker.CompositeDateValidator.ANY_OPERATOR;
    }

    public static com.google.android.material.datepicker.CalendarConstraints$DateValidator allOf(java.util.List list) {
        com.google.android.material.datepicker.CompositeDateValidator$Operator operator = com.google.android.material.datepicker.CompositeDateValidator.ALL_OPERATOR;
        com.google.android.material.datepicker.CompositeDateValidator compositeDateValidator = new com.google.android.material.datepicker.CompositeDateValidator(list, operator);
        return compositeDateValidator;
    }

    public static com.google.android.material.datepicker.CalendarConstraints$DateValidator anyOf(java.util.List list) {
        com.google.android.material.datepicker.CompositeDateValidator$Operator operator = com.google.android.material.datepicker.CompositeDateValidator.ANY_OPERATOR;
        com.google.android.material.datepicker.CompositeDateValidator compositeDateValidator = new com.google.android.material.datepicker.CompositeDateValidator(list, operator);
        return compositeDateValidator;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.google.android.material.datepicker.CompositeDateValidator;
            if (flag) {
                com.google.android.material.datepicker.CompositeDateValidator compositeDateValidator = (com.google.android.material.datepicker.CompositeDateValidator) object;
                java.util.List list = this.validators;
                java.util.List list2 = compositeDateValidator.validators;
                boolean flag2 = list.equals((Object) list2);
                if (!flag2) {
                    return false;
                }
                com.google.android.material.datepicker.CompositeDateValidator$Operator operator2 = this.operator;
                int value = operator2.getId();
                com.google.android.material.datepicker.CompositeDateValidator$Operator operator3 = compositeDateValidator.operator;
                int value2 = operator3.getId();
                if (value != value2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.List list = this.validators;
        return list.hashCode();
    }

    public boolean isValid(long value) {
        com.google.android.material.datepicker.CompositeDateValidator$Operator operator2 = this.operator;
        java.util.List list = this.validators;
        return operator2.isValid(list, value);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        java.util.List list = this.validators;
        parcel.writeList(list);
        com.google.android.material.datepicker.CompositeDateValidator$Operator operator2 = this.operator;
        int value2 = operator2.getId();
        parcel.writeInt(value2);
    }
}
