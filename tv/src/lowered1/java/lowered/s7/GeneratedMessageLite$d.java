package lowered.s7;

/** GeneratedMessageLite.java (s7.i$d) */
public final class GeneratedMessageLite$d {
    /** Ls7/h; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.s7.GeneratedMessageLite) self).$init();
        o0 = api.s7.FieldSet.t();
        ((api.s7.GeneratedMessageLite$d) self).i = o0;
        return;
    }

    /** <init>(Ls7/i$c;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.s7.GeneratedMessageLite) self).$init();
        arg1 = api.s7.GeneratedMessageLite$c.n(arg1);
        ((api.s7.GeneratedMessageLite$d) self).i = arg1;
        return;
    }

    /** r(Ls7/i$d;)Ls7/h; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.s7.GeneratedMessageLite$d) arg1).i;
        return arg1;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s7.GeneratedMessageLite$d) self).i;
        ((api.s7.FieldSet) o0).q();
        return;
    }

    /** p(Ls7/e;Ls7/f;Ls7/g;I)Z */
    public static int p(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i5 = 0, iA1 = 0;
        o0 = ((api.s7.GeneratedMessageLite$d) self).i;
        o1 = ((api.s7.MessageLiteOrBuilder) self).a();
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        i5 = arg4;
        iA1 = api.s7.GeneratedMessageLite.i(o0, o1, o2, o3, o4, i5);
        return iA1;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.s7.GeneratedMessageLite$d) self).i;
        i0 = ((api.s7.FieldSet) o0).n();
        return i0;
    }

    /** t()I */
    public static int t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.s7.GeneratedMessageLite$d) self).i;
        i0 = ((api.s7.FieldSet) o0).k();
        return i0;
    }

    /** u(Ls7/i$f;)Ljava/lang/Object; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite$d) self).z(arg1);
                    o0 = ((api.s7.GeneratedMessageLite$d) self).i;
                    o1 = ((api.s7.GeneratedMessageLite$f) arg1).d;
                    o0 = ((api.s7.FieldSet) o0).h(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.s7.GeneratedMessageLite$f) arg1).b;
                    return arg1;
                case 2:
                    arg1 = ((api.s7.GeneratedMessageLite$f) arg1).a(o0);
                    return arg1;
            }
        }
    }

    /** v(Ls7/i$f;I)Ljava/lang/Object; */
    public static Object v(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        ((api.s7.GeneratedMessageLite$d) self).z(arg1);
        o0 = ((api.s7.GeneratedMessageLite$d) self).i;
        o1 = ((api.s7.GeneratedMessageLite$f) arg1).d;
        oA2 = ((api.s7.FieldSet) o0).i(o1, arg2);
        arg1 = ((api.s7.GeneratedMessageLite$f) arg1).e(oA2);
        return arg1;
    }

    /** w(Ls7/i$f;)I */
    public static int w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.s7.GeneratedMessageLite$d) self).z(arg1);
        o0 = ((api.s7.GeneratedMessageLite$d) self).i;
        arg1 = ((api.s7.GeneratedMessageLite$f) arg1).d;
        iA1 = ((api.s7.FieldSet) o0).j(arg1);
        return iA1;
    }

    /** x(Ls7/i$f;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.s7.GeneratedMessageLite$d) self).z(arg1);
        o0 = ((api.s7.GeneratedMessageLite$d) self).i;
        arg1 = ((api.s7.GeneratedMessageLite$f) arg1).d;
        iA1 = ((api.s7.FieldSet) o0).m(arg1);
        return iA1;
    }

    /** y()Ls7/i$d$a; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.s7.GeneratedMessageLite$d$a.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.s7.GeneratedMessageLite$d$a) o0).$init(self, i1, o2);
        return o0;
    }

    /** z(Ls7/i$f;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.s7.GeneratedMessageLite$f) arg1).b();
                    o0 = ((api.s7.MessageLiteOrBuilder) self).a();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
