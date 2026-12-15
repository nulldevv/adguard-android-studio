package lowered.F6;

/** MarkwonConfiguration.java (F6.g$b) */
public final class MarkwonConfiguration$b {
    /** LG6/c; */
    public Object a;
    /** LJ6/a; */
    public Object b;
    /** LL6/a; */
    public Object c;
    /** LF6/c; */
    public Object d;
    /** LK6/a; */
    public Object e;
    /** LJ6/d; */
    public Object f;
    /** LF6/j; */
    public Object g;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LF6/g$b;)LG6/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.F6.MarkwonConfiguration$b) arg1).a;
        return arg1;
    }

    /** b(LF6/g$b;)LJ6/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.F6.MarkwonConfiguration$b) arg1).b;
        return arg1;
    }

    /** c(LF6/g$b;)LL6/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.F6.MarkwonConfiguration$b) arg1).c;
        return arg1;
    }

    /** d(LF6/g$b;)LF6/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.F6.MarkwonConfiguration$b) arg1).d;
        return arg1;
    }

    /** e(LF6/g$b;)LK6/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.F6.MarkwonConfiguration$b) arg1).e;
        return arg1;
    }

    /** f(LF6/g$b;)LJ6/d; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.F6.MarkwonConfiguration$b) arg1).f;
        return arg1;
    }

    /** g(LF6/g$b;)LF6/j; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.F6.MarkwonConfiguration$b) arg1).g;
        return arg1;
    }

    /** h(LG6/c;LF6/j;)LF6/g; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.F6.MarkwonConfiguration$b) self).a = arg1;
                    ((api.F6.MarkwonConfiguration$b) self).g = arg2;
                    arg1 = ((api.F6.MarkwonConfiguration$b) self).b;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.J6.AsyncDrawableLoader.a();
                    ((api.F6.MarkwonConfiguration$b) self).b = arg1;
                case 2:
                    arg1 = ((api.F6.MarkwonConfiguration$b) self).c;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.L6.SyntaxHighlightNoOp.$allocate();
                    ((api.L6.SyntaxHighlightNoOp) arg1).$init();
                    ((api.F6.MarkwonConfiguration$b) self).c = arg1;
                case 4:
                    arg1 = ((api.F6.MarkwonConfiguration$b) self).d;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.F6.LinkResolverDef.$allocate();
                    ((api.F6.LinkResolverDef) arg1).$init();
                    ((api.F6.MarkwonConfiguration$b) self).d = arg1;
                case 6:
                    arg1 = ((api.F6.MarkwonConfiguration$b) self).e;
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.K6.ImageDestinationProcessor.a();
                    ((api.F6.MarkwonConfiguration$b) self).e = arg1;
                case 8:
                    arg1 = ((api.F6.MarkwonConfiguration$b) self).f;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.J6.ImageSizeResolverDef.$allocate();
                    ((api.J6.ImageSizeResolverDef) arg1).$init();
                    ((api.F6.MarkwonConfiguration$b) self).f = arg1;
                case 10:
                    arg1 = api.F6.MarkwonConfiguration.$allocate();
                    iA2 = 0;
                    arg2 = null;
                    ((api.F6.MarkwonConfiguration) arg1).$init(self, arg2);
                    return arg1;
            }
        }
    }
}
