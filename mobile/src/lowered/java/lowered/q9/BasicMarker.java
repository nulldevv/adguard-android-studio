package lowered.q9;

/** BasicMarker.java (q9.a) */
public final class BasicMarker {
    public static String j;
    public static String k;
    public static String l;
    public String e;
    /** Ljava/util/List; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.q9.BasicMarker) self).i = o0;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.q9.BasicMarker) self).e = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "A marker name cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q9.BasicMarker) self).i;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** b()Ljava/util/Iterator; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q9.BasicMarker) self).i;
        o0 = ((api.java.util.List) o0).iterator();
        return o0;
    }

    /** contains(Ljava/lang/String;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.q9.BasicMarker) self).e;
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = ((api.q9.BasicMarker) self).a();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.q9.BasicMarker) self).i;
                    o0 = ((api.java.util.List) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o9.Marker.class);
                    i2 = ((api.o9.Marker) o2).contains(arg1);
                    if (i2 == 0) { block = 5; continue; }
                case 7:
                    return i1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Other cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = (arg1 instanceof api.o9.Marker ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.o9.Marker.class);
                    o0 = ((api.q9.BasicMarker) self).e;
                    arg1 = ((api.o9.Marker) arg1).getName();
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q9.BasicMarker) self).e;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.q9.BasicMarker) self).e;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** s(Lo9/f;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.q9.BasicMarker) self).$equals(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = ((api.q9.BasicMarker) self).a();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.q9.BasicMarker) self).i;
                    o0 = ((api.java.util.List) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o9.Marker.class);
                    i2 = ((api.o9.Marker) o2).s(arg1);
                    if (i2 == 0) { block = 5; continue; }
                case 7:
                    return i1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Other cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q9.BasicMarker) self).a();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.q9.BasicMarker) self).getName();
                    return o0;
                case 2:
                    o0 = ((api.q9.BasicMarker) self).b();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    o2 = ((api.q9.BasicMarker) self).getName();
                    ((api.java.lang.StringBuilder) o1).$init$2(o2);
                    i2 = 32;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o2 = api.q9.BasicMarker.j;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o9.Marker.class);
                    o2 = ((api.o9.Marker) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    o2 = api.q9.BasicMarker.l;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    block = 3; continue;
                case 6:
                    o0 = api.q9.BasicMarker.k;
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
