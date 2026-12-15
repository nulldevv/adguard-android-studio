package lowered.j9;

/** HttpConnection.java (j9.c$b) */
public final class HttpConnection$b {
    /** Ljava/net/URL; */
    public Object a;
    /** Li9/a$c; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.j9.HttpConnection$b) self).c = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.j9.HttpConnection$b) self).d = o0;
        return;
    }

    /** <init>(Lj9/c$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.j9.HttpConnection$b) self).$init();
        return;
    }

    /** D([B)Z */
    public static int D(Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    if (i0 < i3) { block = 10; continue; }
                case 1:
                    i0 = ((byte[]) arg1)[i2];
                    i0 = i0 & 255;
                    i4 = 239;
                    if (i0 != i4) { block = 10; continue; }
                case 2:
                    i0 = ((byte[]) arg1)[i1];
                    i0 = i0 & 255;
                    i4 = 187;
                    if (i0 != i4) { block = 4; continue; }
                case 3:
                    i0 = i1;
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i4 = 2;
                    i4 = ((byte[]) arg1)[i4];
                    i4 = i4 & 255;
                    i5 = 191;
                    if (i4 != i5) { block = 7; continue; }
                case 6:
                    i4 = i1;
                    block = 8; continue;
                case 7:
                    i4 = i2;
                case 8:
                    i0 = i0 & i4;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i3 = i2;
                case 11:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                case 12:
                    if (i3 >= i0) { block = 28; continue; }
                case 13:
                    i4 = ((byte[]) arg1)[i3];
                    i5 = i4 & 128;
                    if (i5 != 0) { block = 15; continue; }
                case 14:
                    block = 26; continue;
                case 15:
                    i5 = i4 & 224;
                    i6 = 192;
                    if (i5 != i6) { block = 17; continue; }
                case 16:
                    i4 = i3 + 1;
                    block = 21; continue;
                case 17:
                    i5 = i4 & 240;
                    i7 = 224;
                    if (i5 != i7) { block = 19; continue; }
                case 18:
                    i4 = i3 + 2;
                    block = 21; continue;
                case 19:
                    i4 = i4 & 248;
                    i5 = 240;
                    if (i4 != i5) { block = 27; continue; }
                case 20:
                    i4 = i3 + 3;
                case 21:
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    if (i4 < i5) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    if (i3 >= i4) { block = 26; continue; }
                case 24:
                    i3 = i3 + 1;
                    i5 = ((byte[]) arg1)[i3];
                    i5 = i5 & i6;
                    i7 = 128;
                    if (i5 == i7) { block = 23; continue; }
                case 25:
                    return i2;
                case 26:
                    i3 = i3 + i1;
                    block = 12; continue;
                case 27:
                    return i2;
                case 28:
                    return i1;
            }
        }
    }

    /** y(Ljava/lang/String;)Ljava/lang/String; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "ISO-8859-1";
                        o0 = ((api.java.lang.String) arg1).getBytes$2(o0);
                        i1 = api.j9.HttpConnection$b.D(o0);
                        if (i1 != 0) { block = 2; continue; }
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        return arg1;
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.java.lang.String.$allocate();
                        o2 = "UTF-8";
                        ((api.java.lang.String) o1).$init$2(o0, o2);
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o1;
                case 4:
                    return arg1;
            }
        }
    }

    /** A(Ljava/lang/String;)Z */
    public static int A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "Cookie name must not be empty";
        api.j9.Validate.i(arg1, o0);
        o0 = ((api.j9.HttpConnection$b) self).d;
        iA1 = ((api.java.util.Map) o0).containsKey(arg1);
        return iA1;
    }

    /** B(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.h(arg1);
                    api.j9.Validate.h(arg2);
                    arg1 = ((api.j9.HttpConnection$b) self).C(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i0 = ((api.java.lang.String) arg2).equalsIgnoreCase(o0);
                    if (i0 == 0) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** C(Ljava/lang/String;)Ljava/util/List; */
    public static Object C(Object self, Object arg1) throws Throwable {
        api.j9.Validate.h(arg1);
        arg1 = ((api.j9.HttpConnection$b) self).z(arg1);
        return arg1;
    }

    /** E(Ljava/lang/String;)Ljava/util/Map$Entry; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.k9.Normalizer.a(arg1);
                    o0 = ((api.j9.HttpConnection$b) self).c;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = api.k9.Normalizer.a(o2);
                    i2 = ((api.java.lang.String) o2).$equals(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** c(Li9/a$c;)Li9/a$a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "Method must not be null";
        api.j9.Validate.k(arg1, o0);
        ((api.j9.HttpConnection$b) self).b = arg1;
        return self;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Li9/a$a; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "Header name must not be empty";
        api.j9.Validate.i(arg1, o0);
        ((api.j9.HttpConnection$b) self).r(arg1);
        ((api.j9.HttpConnection$b) self).x(arg1, arg2);
        return self;
    }

    /** f(Ljava/lang/String;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "Header name must not be empty";
        api.j9.Validate.i(arg1, o0);
        arg1 = ((api.j9.HttpConnection$b) self).z(arg1);
        iA1 = ((api.java.util.List) arg1).isEmpty();
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** i()Ljava/net/URL; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j9.HttpConnection$b) self).a;
        return o0;
    }

    /** j()Li9/a$c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j9.HttpConnection$b) self).b;
        return o0;
    }

    /** l(Ljava/lang/String;Ljava/lang/String;)Li9/a$a; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "Cookie name must not be empty";
        api.j9.Validate.i(arg1, o0);
        o0 = "Cookie value must not be null";
        api.j9.Validate.k(arg2, o0);
        o0 = ((api.j9.HttpConnection$b) self).d;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** n()Ljava/util/Map; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j9.HttpConnection$b) self).c;
        return o0;
    }

    /** o()Ljava/util/Map; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j9.HttpConnection$b) self).d;
        return o0;
    }

    /** r(Ljava/lang/String;)Li9/a$a; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Header name must not be empty";
                    api.j9.Validate.i(arg1, o0);
                    arg1 = ((api.j9.HttpConnection$b) self).E(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.j9.HttpConnection$b) self).c;
                    arg1 = ((api.java.util.Map$Entry) arg1).getKey();
                    ((api.java.util.Map) o0).remove(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** s(Ljava/lang/String;)Ljava/lang/String; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Header name must not be null";
                    api.j9.Validate.k(arg1, o0);
                    arg1 = ((api.j9.HttpConnection$b) self).z(arg1);
                    i0 = ((api.java.util.List) arg1).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ", ";
                    arg1 = api.k9.StringUtil.j(arg1, o0);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** w(Ljava/net/URL;)Li9/a$a; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "URL must not be null";
        api.j9.Validate.k(arg1, o0);
        ((api.j9.HttpConnection$b) self).a = arg1;
        return self;
    }

    /** x(Ljava/lang/String;Ljava/lang/String;)Li9/a$a; */
    public static Object x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.h(arg1);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = "";
                case 2:
                    o0 = ((api.j9.HttpConnection$b) self).C(arg1);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.j9.HttpConnection$b) self).c;
                    ((api.java.util.Map) o1).put(arg1, o0);
                case 4:
                    arg1 = api.j9.HttpConnection$b.y(arg2);
                    ((api.java.util.List) o0).add(arg1);
                    return self;
            }
        }
    }

    /** z(Ljava/lang/String;)Ljava/util/List; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    o0 = ((api.j9.HttpConnection$b) self).c;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = ((api.java.lang.String) arg1).equalsIgnoreCase(o2);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    arg1 = ((api.java.util.Map$Entry) o1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
                case 4:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
            }
        }
    }
}
