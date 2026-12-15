package lowered.N5;

/** MarkwonConfiguration.java (N5.g$b) */
public final class MarkwonConfiguration$b {
    /** LO5/c; */
    public Object a;
    /** LR5/a; */
    public Object b;
    /** LT5/a; */
    public Object c;
    /** LN5/c; */
    public Object d;
    /** LS5/a; */
    public Object e;
    /** LR5/d; */
    public Object f;
    /** LN5/j; */
    public Object g;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LN5/g$b;)LO5/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.N5.MarkwonConfiguration$b) arg1).a;
        return arg1;
    }

    /** b(LN5/g$b;)LR5/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.N5.MarkwonConfiguration$b) arg1).b;
        return arg1;
    }

    /** c(LN5/g$b;)LT5/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.N5.MarkwonConfiguration$b) arg1).c;
        return arg1;
    }

    /** d(LN5/g$b;)LN5/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N5.MarkwonConfiguration$b) arg1).d;
        return arg1;
    }

    /** e(LN5/g$b;)LS5/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.N5.MarkwonConfiguration$b) arg1).e;
        return arg1;
    }

    /** f(LN5/g$b;)LR5/d; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.N5.MarkwonConfiguration$b) arg1).f;
        return arg1;
    }

    /** g(LN5/g$b;)LN5/j; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.N5.MarkwonConfiguration$b) arg1).g;
        return arg1;
    }

    /** h(LO5/c;LN5/j;)LN5/g; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.N5.MarkwonConfiguration$b) self).a = arg1;
                    ((api.N5.MarkwonConfiguration$b) self).g = arg2;
                    arg1 = ((api.N5.MarkwonConfiguration$b) self).b;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.R5.AsyncDrawableLoader.a();
                    ((api.N5.MarkwonConfiguration$b) self).b = arg1;
                case 2:
                    arg1 = ((api.N5.MarkwonConfiguration$b) self).c;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.T5.SyntaxHighlightNoOp.$allocate();
                    ((api.T5.SyntaxHighlightNoOp) arg1).$init();
                    ((api.N5.MarkwonConfiguration$b) self).c = arg1;
                case 4:
                    arg1 = ((api.N5.MarkwonConfiguration$b) self).d;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.N5.LinkResolverDef.$allocate();
                    ((api.N5.LinkResolverDef) arg1).$init();
                    ((api.N5.MarkwonConfiguration$b) self).d = arg1;
                case 6:
                    arg1 = ((api.N5.MarkwonConfiguration$b) self).e;
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.S5.ImageDestinationProcessor.a();
                    ((api.N5.MarkwonConfiguration$b) self).e = arg1;
                case 8:
                    arg1 = ((api.N5.MarkwonConfiguration$b) self).f;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.R5.ImageSizeResolverDef.$allocate();
                    ((api.R5.ImageSizeResolverDef) arg1).$init();
                    ((api.N5.MarkwonConfiguration$b) self).f = arg1;
                case 10:
                    arg1 = api.N5.MarkwonConfiguration.$allocate();
                    iA2 = 0;
                    arg2 = null;
                    ((api.N5.MarkwonConfiguration) arg1).$init(self, arg2);
                    return arg1;
            }
        }
    }
}
