package lowered.kotlinx.datetime.format;

/** LocalDateFormat.kt (kotlinx.datetime.format.MonthNames) */
public final class MonthNames {
    /** Lkotlinx/datetime/format/MonthNames$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/format/MonthNames; */
    public static Object ENGLISH_ABBREVIATED;
    /** Lkotlinx/datetime/format/MonthNames; */
    public static Object ENGLISH_FULL;
    /** Ljava/util/List; */
    public Object names;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.format.MonthNames$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.format.MonthNames$Companion) o0).$init(o1);
        api.kotlinx.datetime.format.MonthNames.Companion = o0;
        o0 = api.kotlinx.datetime.format.MonthNames.$allocate();
        o11 = "November";
        o12 = "December";
        o1 = "January";
        o2 = "February";
        o3 = "March";
        o4 = "April";
        o5 = "May";
        o6 = "June";
        o7 = "July";
        o8 = "August";
        o9 = "September";
        o10 = "October";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12};
        o1 = api.n6.q.p(o1);
        ((api.kotlinx.datetime.format.MonthNames) o0).$init(o1);
        api.kotlinx.datetime.format.MonthNames.ENGLISH_FULL = o0;
        o0 = api.kotlinx.datetime.format.MonthNames.$allocate();
        o11 = "Nov";
        o12 = "Dec";
        o1 = "Jan";
        o2 = "Feb";
        o3 = "Mar";
        o4 = "Apr";
        o5 = "May";
        o6 = "Jun";
        o7 = "Jul";
        o8 = "Aug";
        o9 = "Sep";
        o10 = "Oct";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12};
        o1 = api.n6.q.p(o1);
        ((api.kotlinx.datetime.format.MonthNames) o0).$init(o1);
        api.kotlinx.datetime.format.MonthNames.ENGLISH_ABBREVIATED = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object january, Object february, Object march, Object april, Object may, Object june, Object july, Object august, Object september, Object october, Object november, Object december) throws Throwable {
        Object o0 = null;
        o0 = "january";
        api.kotlin.jvm.internal.Intrinsics.f(january, o0);
        o0 = "february";
        api.kotlin.jvm.internal.Intrinsics.f(february, o0);
        o0 = "march";
        api.kotlin.jvm.internal.Intrinsics.f(march, o0);
        o0 = "april";
        api.kotlin.jvm.internal.Intrinsics.f(april, o0);
        o0 = "may";
        api.kotlin.jvm.internal.Intrinsics.f(may, o0);
        o0 = "june";
        api.kotlin.jvm.internal.Intrinsics.f(june, o0);
        o0 = "july";
        api.kotlin.jvm.internal.Intrinsics.f(july, o0);
        o0 = "august";
        api.kotlin.jvm.internal.Intrinsics.f(august, o0);
        o0 = "september";
        api.kotlin.jvm.internal.Intrinsics.f(september, o0);
        o0 = "october";
        api.kotlin.jvm.internal.Intrinsics.f(october, o0);
        o0 = "november";
        api.kotlin.jvm.internal.Intrinsics.f(november, o0);
        o0 = "december";
        api.kotlin.jvm.internal.Intrinsics.f(december, o0);
        january = new api.java.lang.String[] {(api.java.lang.String) january, (api.java.lang.String) february, (api.java.lang.String) march, (api.java.lang.String) april, (api.java.lang.String) may, (api.java.lang.String) june, (api.java.lang.String) july, (api.java.lang.String) august, (api.java.lang.String) september, (api.java.lang.String) october, (api.java.lang.String) november, (api.java.lang.String) december};
        january = api.n6.q.p(january);
        ((api.kotlinx.datetime.format.MonthNames) self).$init(january);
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
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.format.MonthNames) self).names = arg1;
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 12;
                    if (i0 != i1) { block = 11; continue; }
                case 1:
                    arg1 = api.n6.q.n(arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.n6.PrimitiveIterators$I.class);
                    i0 = ((api.n6.PrimitiveIterators$I) o0).nextInt();
                    o1 = ((api.kotlinx.datetime.format.MonthNames) self).names;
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
                    o2 = ((api.kotlinx.datetime.format.MonthNames) self).names;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o3 = ((api.kotlinx.datetime.format.MonthNames) self).names;
                    o3 = ((api.java.util.List) o3).get(i1);
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Month names must be unique, but \'";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = ((api.kotlinx.datetime.format.MonthNames) self).names;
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
                    o0 = "A month name can not be empty";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    return;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Month names must contain exactly 12 elements";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** access$getENGLISH_ABBREVIATED$cp()Lkotlinx/datetime/format/MonthNames; */
    public static Object access$getENGLISH_ABBREVIATED$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.MonthNames.ENGLISH_ABBREVIATED;
        return o0;
    }

    /** access$getENGLISH_FULL$cp()Lkotlinx/datetime/format/MonthNames; */
    public static Object access$getENGLISH_FULL$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.MonthNames.ENGLISH_FULL;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.MonthNames ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.MonthNames) self).names;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.MonthNames.class);
                    other = ((api.kotlinx.datetime.format.MonthNames) other).names;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** getNames()Ljava/util/List; */
    public static Object getNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.MonthNames) self).names;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.format.MonthNames) self).names;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        o0 = ((api.kotlinx.datetime.format.MonthNames) self).names;
        o6 = api.kotlinx.datetime.format.MonthNames$toString$1.INSTANCE;
        i7 = 24;
        i8 = 0;
        o8 = null;
        o1 = ", ";
        o2 = "MonthNames(";
        o3 = ")";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = api.n6.q.v0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
        return o0;
    }
}
