package lowered.O5;

/** CorePlugin.java (O5.a$g) */
public final class CorePlugin$g {
    /** LO5/a; */
    public Object a;

    /** <init>(LO5/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.O5.CorePlugin$g) self).a = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LN5/l;Lm8/r;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.m8.Text.class);
        ((api.O5.CorePlugin$g) self).b(arg1, arg2);
        return;
    }

    /** b(LN5/l;Lm8/w;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.m8.Text) arg2).m();
                    o0 = ((api.N5.MarkwonVisitor) arg1).builder();
                    ((api.N5.SpannableBuilder) o0).d(arg2);
                    o0 = ((api.O5.CorePlugin$g) self).a;
                    o0 = api.O5.CorePlugin.j(o0);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.N5.MarkwonVisitor) arg1).length();
                    i1 = ((api.java.lang.String) arg2).length();
                    i0 = i0 - i1;
                    o1 = ((api.O5.CorePlugin$g) self).a;
                    o1 = api.O5.CorePlugin.j(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.O5.CorePlugin$p.class);
                    ((api.O5.CorePlugin$p) o2).a(arg1, arg2, i0);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }
}
