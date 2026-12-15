package lowered.io.sentry.protocol;

/** ViewHierarchyNode.java (io.sentry.protocol.D) */
public final class ViewHierarchyNode {
    public String e;
    public String i;
    public String j;
    public String k;
    /** Ljava/lang/Double; */
    public Object l;
    /** Ljava/lang/Double; */
    public Object m;
    /** Ljava/lang/Double; */
    public Object n;
    /** Ljava/lang/Double; */
    public Object o;
    public String p;
    /** Ljava/lang/Double; */
    public Object q;
    /** Ljava/util/List; */
    public Object r;
    /** Ljava/util/Map; */
    public Object s;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/protocol/D;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/D;Ljava/util/List;)Ljava/util/List; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).r = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/D;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).i = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/D;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).j = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/D;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).k = arg2;
        return arg2;
    }

    /** f(Lio/sentry/protocol/D;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).l = arg2;
        return arg2;
    }

    /** g(Lio/sentry/protocol/D;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).m = arg2;
        return arg2;
    }

    /** h(Lio/sentry/protocol/D;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).n = arg2;
        return arg2;
    }

    /** i(Lio/sentry/protocol/D;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).o = arg2;
        return arg2;
    }

    /** j(Lio/sentry/protocol/D;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).p = arg2;
        return arg2;
    }

    /** k(Lio/sentry/protocol/D;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) arg1).q = arg2;
        return arg2;
    }

    /** l(Ljava/lang/Double;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).q = arg1;
        return;
    }

    /** m(Ljava/util/List;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).r = arg1;
        return;
    }

    /** n(Ljava/lang/Double;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).m = arg1;
        return;
    }

    /** o(Ljava/lang/String;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).j = arg1;
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).i = arg1;
        return;
    }

    /** q(Ljava/util/Map;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).s = arg1;
        return;
    }

    /** r(Ljava/lang/String;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).p = arg1;
        return;
    }

    /** s(Ljava/lang/Double;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).l = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "rendering_system";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "identifier";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "tag";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "width";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).l;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "height";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).m;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).n;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "x";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).n;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 14:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).o;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = "y";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).o;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 16:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).p;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = "visibility";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).p;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 18:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).q;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o0 = "alpha";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).q;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 20:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).r;
                    if (o0 == null) { block = 23; continue; }
                case 21:
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    o0 = "children";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.ViewHierarchyNode) self).r;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 23:
                    o0 = ((api.io.sentry.protocol.ViewHierarchyNode) self).s;
                    if (o0 == null) { block = 27; continue; }
                case 24:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 25:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.ViewHierarchyNode) self).s;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 25; continue;
                case 27:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }

    /** t(Ljava/lang/Double;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).n = arg1;
        return;
    }

    /** u(Ljava/lang/Double;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.ViewHierarchyNode) self).o = arg1;
        return;
    }
}
