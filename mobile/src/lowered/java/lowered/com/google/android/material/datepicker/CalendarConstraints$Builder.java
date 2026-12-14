package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.CalendarConstraints$Builder */
public final class CalendarConstraints$Builder {
    public static final String DEEP_COPY_VALIDATOR_KEY = "DEEP_COPY_VALIDATOR_KEY";
    public static long DEFAULT_END;
    public static long DEFAULT_START;
    public long end;
    public int firstDayOfWeek;
    /** Ljava/lang/Long; */
    public Object openAt;
    public long start;
    /** Lcom/google/android/material/datepicker/CalendarConstraints$DateValidator; */
    public Object validator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        i0 = 1900;
        i1 = 0;
        o1 = null;
        o0 = api.com.google.android.material.datepicker.Month.create(i0, i1);
        l0 = ((api.com.google.android.material.datepicker.Month) o0).timeInMillis;
        l0 = api.com.google.android.material.datepicker.UtcDates.canonicalYearMonthDay(l0);
        api.com.google.android.material.datepicker.CalendarConstraints$Builder.DEFAULT_START = l0;
        i0 = 2100;
        i1 = 11;
        o0 = api.com.google.android.material.datepicker.Month.create(i0, i1);
        l0 = ((api.com.google.android.material.datepicker.Month) o0).timeInMillis;
        l0 = api.com.google.android.material.datepicker.UtcDates.canonicalYearMonthDay(l0);
        api.com.google.android.material.datepicker.CalendarConstraints$Builder.DEFAULT_END = l0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = api.com.google.android.material.datepicker.CalendarConstraints$Builder.DEFAULT_START;
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).start = l0;
        l0 = api.com.google.android.material.datepicker.CalendarConstraints$Builder.DEFAULT_END;
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).end = l0;
        l0 = -9223372036854775808L;
        o0 = api.com.google.android.material.datepicker.DateValidatorPointForward.from(l0);
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).validator = o0;
        return;
    }

    /** <init>(Lcom/google/android/material/datepicker/CalendarConstraints;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = api.com.google.android.material.datepicker.CalendarConstraints$Builder.DEFAULT_START;
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).start = l0;
        l0 = api.com.google.android.material.datepicker.CalendarConstraints$Builder.DEFAULT_END;
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).end = l0;
        l0 = -9223372036854775808L;
        o0 = api.com.google.android.material.datepicker.DateValidatorPointForward.from(l0);
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).validator = o0;
        o0 = api.com.google.android.material.datepicker.CalendarConstraints.access$100(arg1);
        l0 = ((api.com.google.android.material.datepicker.Month) o0).timeInMillis;
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).start = l0;
        o0 = api.com.google.android.material.datepicker.CalendarConstraints.access$200(arg1);
        l0 = ((api.com.google.android.material.datepicker.Month) o0).timeInMillis;
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).end = l0;
        o0 = api.com.google.android.material.datepicker.CalendarConstraints.access$300(arg1);
        l0 = ((api.com.google.android.material.datepicker.Month) o0).timeInMillis;
        o0 = api.java.lang.Long.valueOf(l0);
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).openAt = o0;
        i0 = api.com.google.android.material.datepicker.CalendarConstraints.access$400(arg1);
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).firstDayOfWeek = i0;
        arg1 = api.com.google.android.material.datepicker.CalendarConstraints.access$500(arg1);
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).validator = arg1;
        return;
    }

    /** build()Lcom/google/android/material/datepicker/CalendarConstraints; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i8 = 0, i9 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).validator;
                    o2 = "DEEP_COPY_VALIDATOR_KEY";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                    o1 = api.com.google.android.material.datepicker.CalendarConstraints.$allocate();
                    l3 = ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).start;
                    o4 = api.com.google.android.material.datepicker.Month.create(l3);
                    l5 = ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).end;
                    o5 = api.com.google.android.material.datepicker.Month.create(l5);
                    o0 = ((api.android.os.Bundle) o0).getParcelable(o2);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.com.google.android.material.datepicker.CalendarConstraints$DateValidator.class);
                    o0 = ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).openAt;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o7 = o0;
                    block = 4; continue;
                case 3:
                    l2 = ((api.java.lang.Long) o0).longValue();
                    o0 = api.com.google.android.material.datepicker.Month.create(l2);
                    block = 2; continue;
                case 4:
                    i8 = ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).firstDayOfWeek;
                    i9 = 0;
                    o9 = null;
                    o3 = o1;
                    ((api.com.google.android.material.datepicker.CalendarConstraints) o3).$init(o4, o5, o6, o7, i8, o9);
                    return o1;
            }
        }
    }

    /** setEnd(J)Lcom/google/android/material/datepicker/CalendarConstraints$Builder; */
    public static Object setEnd(Object self, long arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).end = arg1;
        return self;
    }

    /** setFirstDayOfWeek(I)Lcom/google/android/material/datepicker/CalendarConstraints$Builder; */
    public static Object setFirstDayOfWeek(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).firstDayOfWeek = arg1;
        return self;
    }

    /** setOpenAt(J)Lcom/google/android/material/datepicker/CalendarConstraints$Builder; */
    public static Object setOpenAt(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).openAt = oA1;
        return self;
    }

    /** setStart(J)Lcom/google/android/material/datepicker/CalendarConstraints$Builder; */
    public static Object setStart(Object self, long arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).start = arg1;
        return self;
    }

    /** setValidator(Lcom/google/android/material/datepicker/CalendarConstraints$DateValidator;)Lcom/google/android/material/datepicker/CalendarConstraints$Builder; */
    public static Object setValidator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "validator cannot be null";
        api.java.util.Objects.requireNonNull(arg1, o0);
        ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) self).validator = arg1;
        return self;
    }
}
