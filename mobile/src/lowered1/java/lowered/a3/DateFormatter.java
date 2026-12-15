package lowered.a3;

/** DateFormatter.kt (a3.c) */
public final class DateFormatter {
    /** La3/c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.a3.DateFormatter.$allocate();
        ((api.a3.DateFormatter) o0).$init();
        api.a3.DateFormatter.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c(La3/c;Ljava/util/Date;LC3/n;LF5/f;La3/b;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = api.a3.DateFormatStrategy.Full;
                case 2:
                    arg1 = ((api.a3.DateFormatter) arg1).b(arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/String;)Ljava/util/Locale; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o2 = new char[i0];
                    i1 = 45;
                    i7 = 0;
                    o7 = null;
                    ((char[]) o2)[i7] = (char) i1;
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    arg1 = api.N8.o.C0(o1, o2, i3, i4, i5, o6);
                    arg1 = api.x3.CollectionExtensions.b(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 2;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.Locale.$allocate();
                    arg1 = ((api.java.util.List) arg1).get(i7);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.java.util.Locale) o0).$init(arg1);
                    block = 5; continue;
                case 3:
                    o1 = api.java.util.Locale.$allocate();
                    o2 = ((api.java.util.List) arg1).get(i7);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.java.util.Locale) o1).$init(o2, arg1);
                    o0 = o1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** b(Ljava/util/Date;LC3/n;LF5/f;La3/b;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "log";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "localization";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "strategy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = ((api.F5.Localization) arg3).a();
                    o0 = ((api.F5.LocaleInfo) o0).c();
                    o1 = ((api.F5.Localization) arg3).a();
                    o1 = ((api.F5.LocaleInfo) o1).a();
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
                    o0 = api.f7.q.p(o0);
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.F5.LocalizationExtensions.getAsianLocales();
                    i3 = ((api.java.util.List) o4).contains(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o0 = api.f7.q.l0(o0);
                    o1 = api.a3.GeneralDatePrettyPrinter.$allocate();
                    ((api.a3.GeneralDatePrettyPrinter) o1).$init();
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    block = 8; continue;
                case 7:
                    o0 = api.a3.AsianDatePrettyPrinter.$allocate();
                    ((api.a3.AsianDatePrettyPrinter) o0).$init();
                    o0 = api.e7.Tuples$t.a(o2, o0);
                case 8:
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.a3.DatePrettyPrinter.class);
                    o1 = ((api.a3.DateFormatter) self).a(o1);
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    arg3 = ((api.F5.Localization) arg3).a();
                    arg3 = ((api.F5.LocaleInfo) arg3).b();
                    o1 = ((api.F5.Locale) arg3).a();
                case 10:
                    arg1 = ((api.a3.DatePrettyPrinter) o0).a(arg1, arg2, o1, arg4);
                    return arg1;
            }
        }
    }
}
