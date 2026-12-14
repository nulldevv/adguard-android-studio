package lowered.l9;

/** l9.b$a */
public final class b$a {
    public int e;
    /** Ll9/b; */
    public Object i;

    /** <init>(Ll9/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.l9.b$a) self).i = arg1;
        ((api.java.lang.Object) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.l9.b$a) self).e = iA1;
        return;
    }

    /** a()Ll9/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        o0 = api.l9.a.$allocate();
        o1 = ((api.l9.b$a) self).i;
        o2 = ((api.l9.b) o1).i;
        i3 = ((api.l9.b$a) self).e;
        o2 = ((Object[]) o2)[i3];
        o4 = ((api.l9.b) o1).j;
        o3 = ((Object[]) o4)[i3];
        ((api.l9.a) o0).$init(o2, o3, o1);
        i1 = ((api.l9.b$a) self).e;
        i1 = i1 + 1;
        ((api.l9.b$a) self).e = i1;
        return o0;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.b$a) self).e;
                    o1 = ((api.l9.b$a) self).i;
                    i1 = api.l9.b.a(o1);
                    i2 = 1;
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.l9.b$a) self).i;
                    o1 = ((api.l9.b) o0).i;
                    i3 = ((api.l9.b$a) self).e;
                    o1 = ((Object[]) o1)[i3];
                    i0 = api.l9.b.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.l9.b$a) self).e;
                    i0 = i0 + i2;
                    ((api.l9.b$a) self).e = i0;
                    block = 0; continue;
                case 3:
                    i0 = ((api.l9.b$a) self).e;
                    o1 = ((api.l9.b$a) self).i;
                    i1 = api.l9.b.a(o1);
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    return i2;
            }
        }
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.b$a) self).a();
        return o0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.l9.b$a) self).i;
        i1 = ((api.l9.b$a) self).e;
        i1 = i1 + -1;
        ((api.l9.b$a) self).e = i1;
        api.l9.b.c(o0, i1);
        return;
    }
}
