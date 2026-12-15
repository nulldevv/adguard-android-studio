package lowered.x3;

/** StringExtensions.kt (x3.v) */
public final class StringExtensions {

    /** a(Ljava/lang/String;Ljava/lang/String;)I */
    public static int a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    if (arg2 == null) { block = 9; continue; }
                case 4:
                    i1 = ((api.java.lang.CharSequence) arg2).length();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i4 = i0;
                case 7:
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    o3 = arg2;
                    i1 = api.N8.o.c0(o2, o3, i4, i5, i6, o7);
                    i2 = -1;
                    if (i1 == i2) { block = 9; continue; }
                case 8:
                    i0 = i0 + 1;
                    i2 = ((api.java.lang.String) arg2).length();
                    i4 = i1 + i2;
                    block = 7; continue;
                case 9:
                    return i0;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getCapitalizedWord(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i1 = ((api.java.lang.String) arg1).charAt(i1);
                    i2 = api.java.lang.Character.isLowerCase(i1);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.N8.a.e(i1);
                    block = 4; continue;
                case 3:
                    o1 = api.java.lang.String.valueOf$2(i1);
                case 4:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    i1 = 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    o1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 5:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "delimiter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o2 = new api.java.lang.String[] {(api.java.lang.String) arg2};
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o0 = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (i3 != 0) { block = 7; continue; }
                case 5:
                    i3 = 2;
                    i6 = 0;
                    o6 = null;
                    i3 = api.N8.o.P(arg1, arg2, i2, i3, o6);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = api.java.util.Locale.ROOT;
                    o4 = ((api.java.lang.String) o4).toLowerCase(o3);
                    o3 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                case 7:
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i5;
                    block = 1; continue;
                case 8:
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = arg2;
                    arg1 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.N8.o.y(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                case 2:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.N8.Regex$k.$allocate();
                    o1 = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
                    ((api.N8.Regex$k) o0).$init(o1);
                    i0 = ((api.N8.Regex$k) o0).e(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i3 = 64;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    i0 = api.N8.o.b0(o2, i3, i4, i5, i6, o7);
                    i2 = 1;
                    if (i0 < i2) { block = 15; continue; }
                case 3:
                    i3 = api.N8.o.W(arg1);
                    if (i0 != i3) { block = 5; continue; }
                case 4:
                    block = 15; continue;
                case 5:
                    o3 = ((api.java.lang.String) arg1).substring(i1, i0);
                    o4 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o5 = "..";
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i5 = api.N8.o.P(o3, o5, i1, i6, o7);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    o5 = ".";
                    i8 = api.N8.o.K(o3, o5, i1, i6, o7);
                    if (i8 != 0) { block = 15; continue; }
                case 8:
                    i3 = api.N8.o.w(o3, o5, i1, i6, o7);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    i0 = i0 + i2;
                    o0 = ((api.java.lang.String) arg1).substring(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o3 = api.N8.Regex$k.$allocate();
                    o4 = "^[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)*\\.[A-Za-z]{2,}";
                    ((api.N8.Regex$k) o3).$init(o4);
                    i0 = ((api.N8.Regex$k) o3).e(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o0 = "/";
                    iA0 = api.N8.o.P(arg1, o0, i1, i6, o7);
                    if (iA0 == 0) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    return i2;
                case 15:
                    return i1;
            }
        }
    }
}
