package lowered.k8;

/** AbstractParser.java (k8.b) */
public final class AbstractParser {
    /** Lk8/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.k8.ExtensionRegistryLite.c();
        api.k8.AbstractParser.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lk8/d;Lk8/g;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k8.AbstractParser) self).i(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/io/InputStream;Lk8/g;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k8.AbstractParser) self).g(arg1, arg2);
        return arg1;
    }

    /** c(Ljava/io/InputStream;Lk8/g;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k8.AbstractParser) self).h(arg1, arg2);
        return arg1;
    }

    /** e(Lk8/q;)Lk8/q; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.k8.MessageLiteOrBuilder) arg1).isInitialized();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.k8.AbstractParser) self).f(arg1);
                    o0 = ((api.k8.UninitializedMessageException) o0).a();
                    arg1 = ((api.k8.InvalidProtocolBufferException) o0).i(arg1);
                    throw (Throwable) arg1;
                case 4:
                    return arg1;
            }
        }
    }

    /** f(Lk8/q;)Lk8/w; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.k8.AbstractMessageLite ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.k8.AbstractMessageLite.class);
                    arg1 = ((api.k8.AbstractMessageLite) arg1).g();
                    return arg1;
                case 2:
                    o0 = api.k8.UninitializedMessageException.$allocate();
                    ((api.k8.UninitializedMessageException) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** g(Ljava/io/InputStream;Lk8/g;)Lk8/q; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k8.AbstractParser) self).j(arg1, arg2);
        arg1 = ((api.k8.AbstractParser) self).e(arg1);
        return arg1;
    }

    /** h(Ljava/io/InputStream;Lk8/g;)Lk8/q; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k8.AbstractParser) self).k(arg1, arg2);
        arg1 = ((api.k8.AbstractParser) self).e(arg1);
        return arg1;
    }

    /** i(Lk8/d;Lk8/g;)Lk8/q; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k8.AbstractParser) self).l(arg1, arg2);
        arg1 = ((api.k8.AbstractParser) self).e(arg1);
        return arg1;
    }

    /** j(Ljava/io/InputStream;Lk8/g;)Lk8/q; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.java.io.InputStream) arg1).read();
                        i1 = -1;
                        if (i0 != i1) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        return arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i0 = api.k8.CodedInputStream.B(i0, arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    o1 = api.k8.AbstractMessageLite$a$a.$allocate();
                    ((api.k8.AbstractMessageLite$a$a) o1).$init(arg1, i0);
                    arg1 = ((api.k8.AbstractParser) self).k(o1, arg2);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** k(Ljava/io/InputStream;Lk8/g;)Lk8/q; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.k8.CodedInputStream.g(arg1);
                    arg2 = ((api.k8.Parser) self).d(arg1, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.k8.MessageLite.class);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.k8.CodedInputStream) arg1).a(i0);
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg2;
                case 3:
                    arg1 = caughtError;
                    arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(Lk8/d;Lk8/g;)Lk8/q; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.k8.ByteString) arg1).q();
                    arg2 = ((api.k8.Parser) self).d(arg1, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.k8.MessageLite.class);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.k8.CodedInputStream) arg1).a(i0);
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg2;
                case 3:
                    arg1 = caughtError;
                    arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
