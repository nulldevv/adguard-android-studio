package lowered.j9;

/** HttpConnection.java (j9.c) */
public final class HttpConnection {
    /** Li9/a$d; */
    public Object a;
    /** Li9/a$e; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.j9.HttpConnection$c.$allocate();
        ((api.j9.HttpConnection$c) o0).$init();
        ((api.j9.HttpConnection) self).a = o0;
        o0 = api.j9.HttpConnection$d.$allocate();
        ((api.j9.HttpConnection$d) o0).$init();
        ((api.j9.HttpConnection) self).b = o0;
        return;
    }

    /** c(Li9/a$d;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.j9.HttpConnection.j(arg1);
        return iA0;
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = api.j9.HttpConnection.f(arg1);
        return arg1;
    }

    /** e(Ljava/lang/String;)Li9/a; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.j9.HttpConnection.$allocate();
        ((api.j9.HttpConnection) o0).$init();
        ((api.i9.Connection) o0).b(arg1);
        return o0;
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "\"";
                    o1 = "%22";
                    arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.net.URL.$allocate();
                        ((api.java.net.URL) o0).$init(arg1);
                        o0 = api.j9.HttpConnection.h(o0);
                        arg1 = ((api.java.net.URL) o0).toExternalForm();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return arg1;
            }
        }
    }

    /** h(Ljava/net/URL;)Ljava/net/URL; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.net.URL) arg1).toExternalForm();
                        o1 = " ";
                        o2 = "%20";
                        o0 = ((api.java.lang.String) o0).replace(o1, o2);
                        o1 = api.java.net.URI.$allocate();
                        ((api.java.net.URI) o1).$init(o0);
                        o0 = api.java.net.URL.$allocate();
                        o1 = ((api.java.net.URI) o1).toASCIIString();
                        ((api.java.net.URL) o0).$init(o1);
                    } catch (caught.api.java.net.URISyntaxException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    return arg1;
            }
        }
    }

    /** j(Li9/a$d;)Z */
    public static int j(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.i9.Connection$d) arg1).data();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.i9.Connection$b.class);
                    i0 = ((api.i9.Connection$b) o0).b();
                    if (i0 == 0) { block = 1; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** a(Ljava/lang/String;)Li9/a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "User agent must not be null";
        api.j9.Validate.k(arg1, o0);
        o0 = ((api.j9.HttpConnection) self).a;
        o1 = "User-Agent";
        ((api.i9.Connection$a) o0).d(o1, arg1);
        return self;
    }

    /** b(Ljava/lang/String;)Li9/a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Must supply a valid URL";
                    api.j9.Validate.i(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.j9.HttpConnection) self).a;
                        o1 = api.java.net.URL.$allocate();
                        o2 = api.j9.HttpConnection.g(arg1);
                        ((api.java.net.URL) o1).$init(o2);
                        ((api.i9.Connection$a) o0).w(o1);
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return self;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Malformed URL: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** get()Ll9/f; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.j9.HttpConnection) self).a;
        o1 = api.i9.Connection$c.GET;
        ((api.i9.Connection$a) o0).c(o1);
        ((api.j9.HttpConnection) self).i();
        o0 = ((api.j9.HttpConnection) self).b;
        o0 = ((api.i9.Connection$e) o0).q();
        return o0;
    }

    /** i()Li9/a$e; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j9.HttpConnection) self).a;
        o0 = api.j9.HttpConnection$d.I(o0);
        ((api.j9.HttpConnection) self).b = o0;
        return o0;
    }
}
