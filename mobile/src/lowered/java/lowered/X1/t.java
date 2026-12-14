package lowered.X1;

/** X1.t */
public final class t {
    /** LX1/t; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X1.t.$allocate();
        ((api.X1.t) o0).$init();
        api.X1.t.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterIds";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o1 = api.java.lang.String.valueOf(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = "ids";
                    arg1 = ((api.X1.t) self).b(arg1, o0);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg2 = api.f7.q.M0(arg2);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ":\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg1 = "\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o1 = "\",\"";
                    o2 = "[\"";
                    o3 = "\"]";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = arg2;
                    arg2 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ":";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Lo2/D0;Ljava/lang/String;)Z */
    public static int c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.X1.t) self).d(arg2);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.X1.t$b) o0).a();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toLowerCase(o2);
                    o2 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = "group";
                    i2 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.X1.t$a$a.a;
                    block = 9; continue;
                case 6:
                    o2 = "ids";
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.X1.t$a$b.a;
                    block = 9; continue;
                case 8:
                    o1 = api.X1.t$a$c.a;
                case 9:
                    iA1 = ((api.X1.t$a) o1).a(arg1, arg2, o0);
                    return iA1;
            }
        }
    }

    /** d(Ljava/lang/String;)LX1/t$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = api.N8.k.$allocate();
                    o2 = "(\\w+):\\s*(\\[.*?\\]|\".*?\")";
                    ((api.N8.k) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.N8.k.c(o1, arg1, i2, i3, o4);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o4;
                case 2:
                    o1 = ((api.N8.i) arg1).b();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    arg1 = ((api.N8.i) arg1).b();
                    arg1 = ((api.java.util.List) arg1).get(i3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o5 = "[";
                    i3 = api.N8.o.K(arg1, o5, i2, i3, o4);
                    i4 = 34;
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    arg1 = api.N8.o.h1(arg1, i0);
                    o5 = api.N8.o.i1(arg1, i0);
                    arg1 = "\",\"";
                    o6 = new api.java.lang.String[] {(api.java.lang.String) arg1};
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    arg1 = api.N8.o.D0(o5, o6, i7, i8, i9, o10);
                    o3 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(arg1, i5);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) arg1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = new char[i0];
                    ((char[]) o6)[i2] = (char) i4;
                    o5 = api.N8.o.d1(o5, o6);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 4; continue;
                case 6:
                    o0 = new char[i0];
                    ((char[]) o0)[i2] = (char) i4;
                    arg1 = api.N8.o.d1(arg1, o0);
                    o3 = api.f7.q.e(arg1);
                case 7:
                    arg1 = api.X1.t$b.$allocate();
                    ((api.X1.t$b) arg1).$init(o1, o3);
                    return arg1;
            }
        }
    }
}
