package lowered.a2;

/** a2.a */
public final class a {
    public String a;
    /** Ljava/util/Map; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;

    /** <init>(Ljava/lang/String;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "iconsLink";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "domainsWithCompanies";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.a2.a) self).a = arg1;
                    ((api.a2.a) self).b = arg2;
                    arg1 = ((api.java.util.Map) arg2).values();
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.n6.q.x(arg1, i0);
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.k1.c.class);
                    o1 = ((api.k1.c) o0).c();
                    o0 = api.m6.t.a(o1, o0);
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 1; continue;
                case 3:
                    arg1 = api.n6.L.s(arg2);
                    ((api.a2.a) self).c = arg1;
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Lm6/n; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.a2.a) self).b(arg1);
                    if (o1 == null) { block = 12; continue; }
                case 1:
                    iA1 = 1;
                    o2 = new char[iA1];
                    iA1 = 46;
                    ((char[]) o2)[i0] = (char) iA1;
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.V7.o.C0(o1, o2, i3, i4, i5, o6);
                    if (arg1 == null) { block = 12; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.java.util.List) arg1).isEmpty();
                    if (i2 != 0) { block = 8; continue; }
                case 3:
                    i2 = ((api.java.util.List) arg1).size();
                    arg1 = ((api.java.util.List) arg1).listIterator(i2);
                case 4:
                    i2 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.ListIterator) arg1).previous();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.n6.q.o0(o1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ".";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.ArrayList) o1).add(i0, o2);
                    block = 4; continue;
                case 7:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 4; continue;
                case 8:
                    arg1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.a2.a) self).b;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.k1.c.class);
                    if (o1 == null) { block = 9; continue; }
                case 11:
                    arg1 = api.m6.t.a(o0, o1);
                    return arg1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    o1 = api.C4.e.n;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i1 = api.C4.f.d(o1, arg1, i2, i3, o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = api.V7.o.k1(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i0 = ((api.java.lang.Character) o0).charValue();
                    i1 = 46;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    arg1 = api.V7.o.i1(arg1, i0);
                case 7:
                    return arg1;
                case 8:
                    return o0;
            }
        }
    }
}
