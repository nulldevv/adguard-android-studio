package lowered.l9;

/** XmlDeclaration.java (l9.q) */
public final class XmlDeclaration {
    public boolean l;

    /** <init>(Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.l9.LeafNode) self).$init();
        api.j9.Validate.j(arg1);
        ((api.l9.LeafNode) self).j = arg1;
        ((api.l9.XmlDeclaration) self).l = arg2;
        return;
    }

    /** U()Ll9/q; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).$parent$k();
        o0 = bridge.Runtime.cast(o0, api.l9.XmlDeclaration.class);
        return o0;
    }

    /** V(Ljava/lang/Appendable;Ll9/f$a;)V */
    public static void V(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.LeafNode) self).e();
                    o0 = ((api.l9.Attributes) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.l9.Attribute.class);
                    o2 = ((api.l9.Attribute) o1).b();
                    o3 = ((api.l9.XmlDeclaration) self).u();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    i2 = 32;
                    ((api.java.lang.Appendable) arg1).append(i2);
                    ((api.l9.Attribute) o1).e(arg1, arg2);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** W()Ljava/lang/String; */
    public static Object W(Object self) throws Throwable {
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
        o0 = ((api.l9.XmlDeclaration) self).U();
        return o0;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Ll9/m; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l9.LeafNode) self).$parent$d(arg1, arg2);
        return arg1;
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
        o0 = ((api.l9.XmlDeclaration) self).U();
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
        o0 = "#declaration";
        return o0;
    }

    /** y(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void y(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = "<";
                    oA2 = ((api.java.lang.Appendable) arg1).append(oA2);
                    i0 = ((api.l9.XmlDeclaration) self).l;
                    o1 = "?";
                    o2 = "!";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = o2;
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    oA2 = ((api.java.lang.Appendable) oA2).append(o0);
                    o0 = ((api.l9.LeafNode) self).R();
                    ((api.java.lang.Appendable) oA2).append(o0);
                    ((api.l9.XmlDeclaration) self).V(arg1, arg3);
                    arg2 = ((api.l9.XmlDeclaration) self).l;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    o1 = o2;
                case 5:
                    arg1 = ((api.java.lang.Appendable) arg1).append(o1);
                    oA2 = ">";
                    ((api.java.lang.Appendable) arg1).append(oA2);
                    return;
            }
        }
    }

    /** z(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void z(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        return;
    }
}
