package lowered.l9;

/** DataNode.java (l9.e) */
public final class DataNode {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.l9.LeafNode) self).$init();
        ((api.l9.LeafNode) self).j = arg1;
        return;
    }

    /** U()Ll9/e; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).$parent$k();
        o0 = bridge.Runtime.cast(o0, api.l9.DataNode.class);
        return o0;
    }

    /** V()Ljava/lang/String; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).R();
        return o0;
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l9.LeafNode) self).$parent$a(arg1);
        return arg1;
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l9.LeafNode) self).$parent$c(arg1);
        return arg1;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.DataNode) self).U();
        return o0;
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).$parent$f();
        return o0;
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l9.LeafNode) self).$parent$i();
        return i0;
    }

    /** k()Ll9/m; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.DataNode) self).U();
        return o0;
    }

    /** n()Ll9/m; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).$parent$n();
        return o0;
    }

    /** p(Ljava/lang/String;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.l9.LeafNode) self).$parent$p(arg1);
        return iA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).w();
        return o0;
    }

    /** u()Ljava/lang/String; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = "#data";
        return o0;
    }

    /** y(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void y(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.l9.DataNode) self).V();
        ((api.java.lang.Appendable) arg1).append(oA2);
        return;
    }

    /** z(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void z(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        return;
    }
}
