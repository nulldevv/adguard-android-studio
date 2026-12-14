package lowered.Y2;

/** Y2.e */
public final class e {
    /** LQ3/a; */
    public Object a;
    /** Ljava/lang/Exception; */
    public Object b;

    /** <init>(LQ3/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Y2.e) self).a = arg1;
        return;
    }

    /** a(LQ3/l;Ljava/lang/String;)I */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.l) arg1).b();
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    i0 = ((api.Q3.l) arg1).c();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.lang.Number) o0).intValue();
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    return iA1;
                case 6:
                    o0 = api.java.io.IOException.$allocate();
                    iA1 = ((api.Q3.l) arg1).c();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown response code for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = " request: ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 7:
                    arg2 = ((api.Q3.l) arg1).b();
                    ((api.Y2.e) self).b = arg2;
                    arg2 = api.java.io.IOException.$allocate();
                    arg1 = ((api.Q3.l) arg1).b();
                    ((api.java.io.IOException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** b()Ljava/lang/Exception; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y2.e) self).b;
        return o0;
    }

    /** get(Ljava/lang/String;Ljava/io/OutputStream;)I */
    public static int get(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "out";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                case 1:
                    try {
                        o1 = ((api.Y2.e) self).a;
                        o3 = api.Q3.s.$allocate();
                        ((api.Q3.s) o3).$init(arg2);
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o2 = arg1;
                        arg1 = api.Q3.a$a.d(o1, o2, o3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.x3.f.a(arg2);
                    arg2 = "GET";
                    iA1 = ((api.Y2.e) self).a(arg1, arg2);
                    return iA1;
                case 3:
                    arg1 = caughtError;
                    api.x3.f.a(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** post(Ljava/lang/String;[BLjava/io/OutputStream;)I */
    public static int post(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "body";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "out";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                case 1:
                    try {
                        o0 = ((api.Y2.e) self).a;
                        o10 = api.Q3.f.$allocate();
                        o3 = api.Q3.j.POST;
                        o5 = api.Q3.g$e.$allocate();
                        i1 = 2;
                        i2 = 0;
                        o2 = null;
                        ((api.Q3.g$e) o5).$init(arg2, o2, i1, o2);
                        o7 = api.Q3.s.$allocate();
                        ((api.Q3.s) o7).$init(arg3);
                        i8 = 20;
                        i9 = 0;
                        o9 = null;
                        i4 = 0;
                        o4 = null;
                        i6 = 0;
                        o6 = null;
                        o1 = o10;
                        o2 = arg1;
                        ((api.Q3.f) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
                        arg1 = ((api.Q3.a) o0).a(o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.x3.f.a(arg3);
                    arg2 = "POST";
                    iA1 = ((api.Y2.e) self).a(arg1, arg2);
                    return iA1;
                case 3:
                    arg1 = caughtError;
                    api.x3.f.a(arg3);
                    throw (Throwable) arg1;
            }
        }
    }
}
