package lowered.l9;

/** Node.java (l9.m$a) */
public final class Node$a {
    /** Ljava/lang/Appendable; */
    public Object a;
    /** Ll9/f$a; */
    public Object b;

    /** <init>(Ljava/lang/Appendable;Ll9/f$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.l9.Node$a) self).a = arg1;
        ((api.l9.Node$a) self).b = arg2;
        ((api.l9.Document$a) arg2).i();
        return;
    }

    /** a(Ll9/m;I)V */
    public static void a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) arg1).u();
                    o1 = "#text";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.l9.Node$a) self).a;
                        o1 = ((api.l9.Node$a) self).b;
                        ((api.l9.Node) arg1).z(o0, arg2, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    oA2 = api.i9.SerializationException.$allocate();
                    ((api.i9.SerializationException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 4:
                    return;
            }
        }
    }

    /** b(Ll9/m;I)V */
    public static void b(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.l9.Node$a) self).a;
                        o1 = ((api.l9.Node$a) self).b;
                        ((api.l9.Node) arg1).y(o0, arg2, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    oA2 = api.i9.SerializationException.$allocate();
                    ((api.i9.SerializationException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }
}
