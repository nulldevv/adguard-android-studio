package lowered.N5;

/** MarkwonImpl.java (N5.h) */
public final class MarkwonImpl {
    /** Landroid/widget/TextView$BufferType; */
    public Object a;
    /** Ln8/d; */
    public Object b;
    /** LN5/m; */
    public Object c;
    /** LN5/g; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    public boolean f;

    /** <init>(Landroid/widget/TextView$BufferType;LN5/e$b;Ln8/d;LN5/m;LN5/g;Ljava/util/List;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        ((api.N5.Markwon) self).$init();
        ((api.N5.MarkwonImpl) self).a = arg1;
        ((api.N5.MarkwonImpl) self).b = arg3;
        ((api.N5.MarkwonImpl) self).c = arg4;
        ((api.N5.MarkwonImpl) self).d = arg5;
        ((api.N5.MarkwonImpl) self).e = arg6;
        ((api.N5.MarkwonImpl) self).f = arg7;
        return;
    }

    /** b(Ljava/lang/String;)Lm8/r; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N5.MarkwonImpl) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.N5.MarkwonPlugin.class);
                    arg1 = ((api.N5.MarkwonPlugin) o1).b(arg1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.N5.MarkwonImpl) self).b;
                    arg1 = ((api.n8.Parser) o0).b(arg1);
                    return arg1;
            }
        }
    }

    /** c(Lm8/r;)Landroid/text/Spanned; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N5.MarkwonImpl) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.N5.MarkwonPlugin.class);
                    ((api.N5.MarkwonPlugin) o1).d(arg1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.N5.MarkwonImpl) self).c;
                    o0 = ((api.N5.MarkwonVisitorFactory) o0).a();
                    ((api.m8.Node) arg1).a(o0);
                    o1 = ((api.N5.MarkwonImpl) self).e;
                    o1 = ((api.java.util.List) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.N5.MarkwonPlugin.class);
                    ((api.N5.MarkwonPlugin) o2).h(arg1, o0);
                    block = 4; continue;
                case 6:
                    arg1 = ((api.N5.MarkwonVisitor) o0).builder();
                    arg1 = ((api.N5.SpannableBuilder) arg1).l();
                    return arg1;
            }
        }
    }
}
