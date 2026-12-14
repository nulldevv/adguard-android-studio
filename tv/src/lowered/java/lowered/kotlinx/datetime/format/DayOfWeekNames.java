package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.DayOfWeekNames */
public final class DayOfWeekNames {
    /** Lkotlinx/datetime/format/DayOfWeekNames$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/format/DayOfWeekNames; */
    public static Object ENGLISH_ABBREVIATED;
    /** Lkotlinx/datetime/format/DayOfWeekNames; */
    public static Object ENGLISH_FULL;
    /** Ljava/util/List; */
    public Object names;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.format.DayOfWeekNames$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.format.DayOfWeekNames$Companion) o0).$init(o1);
        api.kotlinx.datetime.format.DayOfWeekNames.Companion = o0;
        o0 = api.kotlinx.datetime.format.DayOfWeekNames.$allocate();
        o6 = "Saturday";
        o7 = "Sunday";
        o1 = "Monday";
        o2 = "Tuesday";
        o3 = "Wednesday";
        o4 = "Thursday";
        o5 = "Friday";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o1 = api.n6.q.p(o1);
        ((api.kotlinx.datetime.format.DayOfWeekNames) o0).$init(o1);
        api.kotlinx.datetime.format.DayOfWeekNames.ENGLISH_FULL = o0;
        o0 = api.kotlinx.datetime.format.DayOfWeekNames.$allocate();
        o6 = "Sat";
        o7 = "Sun";
        o1 = "Mon";
        o2 = "Tue";
        o3 = "Wed";
        o4 = "Thu";
        o5 = "Fri";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o1 = api.n6.q.p(o1);
        ((api.kotlinx.datetime.format.DayOfWeekNames) o0).$init(o1);
        api.kotlinx.datetime.format.DayOfWeekNames.ENGLISH_ABBREVIATED = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "monday";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "tuesday";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "wednesday";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "thursday";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "friday";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "saturday";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "sunday";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1, (api.java.lang.String) arg2, (api.java.lang.String) arg3, (api.java.lang.String) arg4, (api.java.lang.String) arg5, (api.java.lang.String) arg6, (api.java.lang.String) arg7};
        arg1 = api.n6.q.p(arg1);
        ((api.kotlinx.datetime.format.DayOfWeekNames) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "names";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.format.DayOfWeekNames) self).names = arg1;
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 7;
                    if (i0 != i1) { block = 11; continue; }
                case 1:
                    arg1 = api.n6.q.n(arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.n6.I.class);
                    i0 = ((api.n6.I) o0).nextInt();
                    o1 = ((api.kotlinx.datetime.format.DayOfWeekNames) self).names;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.CharSequence.class);
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    if (i1 <= 0) { block = 9; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 2; continue; }
                case 6:
                    o2 = ((api.kotlinx.datetime.format.DayOfWeekNames) self).names;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o3 = ((api.kotlinx.datetime.format.DayOfWeekNames) self).names;
                    o3 = ((api.java.util.List) o3).get(i1);
                    i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Day-of-week names must be unique, but \'";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = ((api.kotlinx.datetime.format.DayOfWeekNames) self).names;
                    o0 = ((api.java.util.List) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "\' was repeated";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "A day-of-week name can not be empty";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    return;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Day of week names must contain exactly 7 elements";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** access$getENGLISH_ABBREVIATED$cp()Lkotlinx/datetime/format/DayOfWeekNames; */
    public static Object access$getENGLISH_ABBREVIATED$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DayOfWeekNames.ENGLISH_ABBREVIATED;
        return o0;
    }

    /** access$getENGLISH_FULL$cp()Lkotlinx/datetime/format/DayOfWeekNames; */
    public static Object access$getENGLISH_FULL$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DayOfWeekNames.ENGLISH_FULL;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.DayOfWeekNames ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.DayOfWeekNames) self).names;
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DayOfWeekNames.class);
                    arg1 = ((api.kotlinx.datetime.format.DayOfWeekNames) arg1).names;
                    iA1 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** getNames()Ljava/util/List; */
    public static Object getNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DayOfWeekNames) self).names;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.format.DayOfWeekNames) self).names;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        o0 = ((api.kotlinx.datetime.format.DayOfWeekNames) self).names;
        o6 = api.kotlinx.datetime.format.DayOfWeekNames$toString$1.INSTANCE;
        i7 = 24;
        i8 = 0;
        o8 = null;
        o1 = ", ";
        o2 = "DayOfWeekNames(";
        o3 = ")";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = api.n6.q.v0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
        return o0;
    }
}
