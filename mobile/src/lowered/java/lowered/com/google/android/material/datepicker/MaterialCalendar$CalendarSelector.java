package lowered.com.google.android.material.datepicker;

/** MaterialCalendar.java (com.google.android.material.datepicker.MaterialCalendar$CalendarSelector) */
public final class MaterialCalendar$CalendarSelector {
    /** [Lcom/google/android/material/datepicker/MaterialCalendar$CalendarSelector; */
    public static Object[] $VALUES;
    /** Lcom/google/android/material/datepicker/MaterialCalendar$CalendarSelector; */
    public static Object DAY;
    /** Lcom/google/android/material/datepicker/MaterialCalendar$CalendarSelector; */
    public static Object YEAR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.$allocate();
        o1 = "DAY";
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector) o0).$init(o1, i2);
        api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.DAY = o0;
        o1 = api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.$allocate();
        o2 = "YEAR";
        i3 = 1;
        ((api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector) o1).$init(o2, i3);
        api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.YEAR = o1;
        o0 = new api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector[] {(api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector) o0, (api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector) o1};
        api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/android/material/datepicker/MaterialCalendar$CalendarSelector; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.class);
        return arg1;
    }

    /** values()[Lcom/google/android/material/datepicker/MaterialCalendar$CalendarSelector; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.$VALUES;
        o0 = ((api.arrays.api_com_google_android_material_datepicker_MaterialCalendar$CalendarSelector$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.MaterialCalendar$CalendarSelector[].class);
        return o0;
    }
}
