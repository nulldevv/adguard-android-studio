package lowered.l9;

/** CDataNode.java (l9.c) */
public final class CDataNode {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.l9.TextNode) self).$init(arg1);
        return;
    }

    /** U()Ll9/p; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.CDataNode) self).Z();
        return o0;
    }

    /** Z()Ll9/c; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.TextNode) self).$parent$U();
        o0 = bridge.Runtime.cast(o0, api.l9.CDataNode.class);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.CDataNode) self).Z();
        return o0;
    }

    /** k()Ll9/m; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.CDataNode) self).Z();
        return o0;
    }

    /** u()Ljava/lang/String; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = "#cdata";
        return o0;
    }

    /** y(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void y(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        oA2 = "<![CDATA[";
        arg1 = ((api.java.lang.Appendable) arg1).append(oA2);
        oA2 = ((api.l9.TextNode) self).V();
        ((api.java.lang.Appendable) arg1).append(oA2);
        return;
    }

    /** z(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void z(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        oA2 = "]]>";
                        ((api.java.lang.Appendable) arg1).append(oA2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    oA2 = api.i9.UncheckedIOException.$allocate();
                    ((api.i9.UncheckedIOException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }
}
