package lowered.u3;

/** ZippableValidator.kt (u3.i) */
public final class ZippableValidator {
    /** Lu3/i; */
    public static Object a;
    /** LF2/n; */
    public static Object log;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.u3.ZippableValidator.$allocate();
        ((api.u3.ZippableValidator) o0).$init();
        api.u3.ZippableValidator.a = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.u3.ZippableValidator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.u3.ZippableValidator.log = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "path";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    i2 = 1;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = api.V7.o.y(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = 47;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = api.V7.o.J0(arg1, i1, i0, i3, o4);
                    if (i5 != 0) { block = 32; continue; }
                case 5:
                    i5 = 92;
                    i6 = api.V7.o.J0(arg1, i5, i0, i3, o4);
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    block = 32; continue;
                case 7:
                    i5 = api.V7.o.O(arg1, i5, i0, i3, o4);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.u3.ZippableValidator.log;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Skipping path with backslashes: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).warn(arg1);
                    return i0;
                case 9:
                    i5 = i0;
                case 10:
                    i6 = ((api.java.lang.CharSequence) arg1).length();
                    if (i5 >= i6) { block = 15; continue; }
                case 11:
                    i6 = ((api.java.lang.CharSequence) arg1).charAt(i5);
                    i7 = 32;
                    i7 = api.kotlin.jvm.internal.Intrinsics.h(i6, i7);
                    if (i7 >= 0) { block = 14; continue; }
                case 12:
                    i7 = 9;
                    if (i6 == i7) { block = 14; continue; }
                case 13:
                    o1 = api.u3.ZippableValidator.log;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Skipping path with control characters: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).warn(arg1);
                    return i0;
                case 14:
                    i5 = i5 + i2;
                    block = 10; continue;
                case 15:
                    o5 = "../";
                    i5 = api.V7.o.P(arg1, o5, i0, i3, o4);
                    if (i5 != 0) { block = 31; continue; }
                case 16:
                    o5 = "..\\";
                    i5 = api.V7.o.P(arg1, o5, i0, i3, o4);
                    if (i5 != 0) { block = 31; continue; }
                case 17:
                    o5 = "/..";
                    i3 = api.V7.o.w(arg1, o5, i0, i3, o4);
                    if (i3 != 0) { block = 31; continue; }
                case 18:
                    o3 = "..";
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o3);
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    block = 31; continue;
                case 20:
                    o6 = new char[i2];
                    ((char[]) o6)[i0] = (char) i1;
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = arg1;
                    o1 = api.V7.o.C0(o5, o6, i7, i8, i9, o10);
                    i4 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i4 == 0) { block = 23; continue; }
                case 21:
                    i4 = ((api.java.util.Collection) o1).isEmpty();
                    if (i4 == 0) { block = 23; continue; }
                case 22:
                    i0 = i2;
                    block = 28; continue;
                case 23:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 24:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 22; continue; }
                case 25:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.V7.o.u(o4);
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i6 = 255;
                    if (i5 > i6) { block = 28; continue; }
                case 26:
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o3);
                    if (i4 != 0) { block = 28; continue; }
                case 27:
                    block = 24; continue;
                case 28:
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    o1 = api.u3.ZippableValidator.log;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Skipping path with unsafe components: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).warn(arg1);
                case 30:
                    return i0;
                case 31:
                    o1 = api.u3.ZippableValidator.log;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Skipping path with path traversal attempts: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).warn(arg1);
                    return i0;
                case 32:
                    o1 = api.u3.ZippableValidator.log;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Skipping absolute path: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).warn(arg1);
                    return i0;
            }
        }
    }
}
