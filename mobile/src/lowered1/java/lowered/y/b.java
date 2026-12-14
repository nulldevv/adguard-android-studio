package lowered.y;

/** y.b */
public final class b {
    /** Ly/b$a; */
    public static Object h;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public int g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y.b$a) o0).$init(o1);
        api.y.b.h = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o15 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    o3 = "content";
                    api.kotlin.jvm.internal.p.g(o1, o3);
                    o3 = "url";
                    api.kotlin.jvm.internal.p.g(o2, o3);
                    ((api.java.lang.Object) self).$init();
                    ((api.y.b) o0).a = o1;
                    ((api.y.b) o0).b = o2;
                    o9 = "";
                    ((api.y.b) o0).c = o9;
                    ((api.y.b) o0).d = o9;
                    ((api.y.b) o0).e = o9;
                    ((api.y.b) o0).f = o9;
                    o2 = "\r\n";
                    o3 = "\r";
                    o4 = "\n";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o2, (api.java.lang.String) o3};
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 20;
                    o1 = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o10 = o3;
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    o11 = new char[i8];
                    i3 = 58;
                    ((char[]) o11)[i7] = (char) i3;
                    i14 = 2;
                    i15 = 0;
                    o15 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 2;
                    o3 = api.N8.o.C0(o10, o11, i12, i13, i14, o15);
                    i4 = ((api.java.util.List) o3).size();
                    i5 = 2;
                    if (i4 == i5) { block = 4; continue; }
                case 3:
                    i3 = 0;
                    o3 = null;
                    block = 5; continue;
                case 4:
                    o4 = api.e7.n.$allocate();
                    o5 = ((api.java.util.List) o3).get(i7);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o5 = api.N8.o.c1(o5);
                    o5 = ((api.java.lang.Object) o5).$toString();
                    o3 = ((api.java.util.List) o3).get(i8);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.N8.o.c1(o3);
                    o3 = ((api.java.lang.Object) o3).$toString();
                    ((api.e7.n) o4).$init(o5, o3);
                    o3 = o4;
                case 5:
                    if (o3 == null) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 7:
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                    o2 = o9;
                    o3 = o2;
                    o4 = o3;
                case 8:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 23; continue; }
                case 9:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.e7.n.class);
                    o6 = ((api.e7.n) o5).a();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o5 = ((api.e7.n) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    i10 = ((api.java.lang.String) o6).$hashCode();
                    switch (i10) {
                        case -1859805255: block = 20; continue;
                        case -1313362339: block = 17; continue;
                        case -319706835: block = 14; continue;
                        case 219801977: block = 11; continue;
                    }
                case 10:
                    block = 8; continue;
                case 11:
                    o10 = "! Title";
                    i6 = ((api.java.lang.String) o6).$equals(o10);
                    if (i6 != 0) { block = 13; continue; }
                case 12:
                    block = 8; continue;
                case 13:
                    o9 = o5;
                    block = 8; continue;
                case 14:
                    o10 = "! Homepage";
                    i6 = ((api.java.lang.String) o6).$equals(o10);
                    if (i6 != 0) { block = 16; continue; }
                case 15:
                    block = 8; continue;
                case 16:
                    o3 = o5;
                    block = 8; continue;
                case 17:
                    o10 = "! Description";
                    i6 = ((api.java.lang.String) o6).$equals(o10);
                    if (i6 != 0) { block = 19; continue; }
                case 18:
                    block = 8; continue;
                case 19:
                    o4 = o5;
                    block = 8; continue;
                case 20:
                    o10 = "! Version";
                    i6 = ((api.java.lang.String) o6).$equals(o10);
                    if (i6 != 0) { block = 22; continue; }
                case 21:
                    block = 8; continue;
                case 22:
                    o2 = o5;
                    block = 8; continue;
                case 23:
                    o1 = api.e7.E.a;
                    o1 = ((api.y.b) o0).a;
                    i5 = i7;
                case 24:
                    i6 = ((api.java.lang.CharSequence) o1).length();
                    if (i7 >= i6) { block = 28; continue; }
                case 25:
                    i6 = ((api.java.lang.CharSequence) o1).charAt(i7);
                    i10 = 10;
                    if (i6 != i10) { block = 27; continue; }
                case 26:
                    i5 = i5 + i8;
                case 27:
                    i7 = i7 + i8;
                    block = 24; continue;
                case 28:
                    ((api.y.b) o0).g = i5;
                    if (arg3 != null) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    o9 = arg3;
                case 31:
                    ((api.y.b) o0).c = o9;
                    if (arg5 != null) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    o2 = arg5;
                case 34:
                    ((api.y.b) o0).e = o2;
                    if (arg6 != null) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    o3 = arg6;
                case 37:
                    ((api.y.b) o0).d = o3;
                    if (arg4 != null) { block = 39; continue; }
                case 38:
                    block = 40; continue;
                case 39:
                    o4 = arg4;
                case 40:
                    ((api.y.b) o0).f = o4;
                    return;
            }
        }
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.b) self).a;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.b) self).f;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.b) self).c;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.b) self).b;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.y.a;
                    o1 = ((api.y.b) self).b;
                    i0 = ((api.x5.y) o0).h(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.y.b) self).b;
                case 3:
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/String;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.y.b) self).c = arg1;
        return;
    }
}
