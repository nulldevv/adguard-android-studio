package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.CompositeDateValidator$2 */
public final class CompositeDateValidator$2 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        return i0;
    }

    /** isValid(Ljava/util/List;J)Z */
    public static int isValid(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.CalendarConstraints$DateValidator.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i0 = ((api.com.google.android.material.datepicker.CalendarConstraints$DateValidator) o0).isValid(arg2);
                    if (i0 != 0) { block = 1; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 6:
                    iA1 = 1;
                    return iA1;
            }
        }
    }
}
