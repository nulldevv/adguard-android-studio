package lowered.m9;

/** NodeTraversor.java (m9.f) */
public final class NodeTraversor {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lm9/e;Ll9/m;)Lm9/e$a; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = arg2;
                    i2 = i0;
                case 1:
                    if (o1 == null) { block = 25; continue; }
                case 2:
                    o3 = ((api.m9.NodeFilter) arg1).b(o1, i2);
                    o4 = api.m9.NodeFilter$a.STOP;
                    if (o3 != o4) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    o4 = api.m9.NodeFilter$a.CONTINUE;
                    if (o3 != o4) { block = 7; continue; }
                case 5:
                    i4 = ((api.l9.Node) o1).i();
                    if (i4 <= 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.l9.Node) o1).h(i0);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    o4 = ((api.l9.Node) o1).t();
                    if (o4 != null) { block = 16; continue; }
                case 8:
                    if (i2 <= 0) { block = 16; continue; }
                case 9:
                    o4 = api.m9.NodeFilter$a.CONTINUE;
                    if (o3 == o4) { block = 11; continue; }
                case 10:
                    o5 = api.m9.NodeFilter$a.SKIP_CHILDREN;
                    if (o3 != o5) { block = 13; continue; }
                case 11:
                    o3 = ((api.m9.NodeFilter) arg1).a(o1, i2);
                    o5 = api.m9.NodeFilter$a.STOP;
                    if (o3 != o5) { block = 13; continue; }
                case 12:
                    return o3;
                case 13:
                    o5 = ((api.l9.Node) o1).C();
                    i2 = i2 + -1;
                    o6 = api.m9.NodeFilter$a.REMOVE;
                    if (o3 != o6) { block = 15; continue; }
                case 14:
                    ((api.l9.Node) o1).F();
                case 15:
                    o3 = o4;
                    o1 = o5;
                    block = 7; continue;
                case 16:
                    o4 = api.m9.NodeFilter$a.CONTINUE;
                    if (o3 == o4) { block = 18; continue; }
                case 17:
                    o4 = api.m9.NodeFilter$a.SKIP_CHILDREN;
                    if (o3 != o4) { block = 20; continue; }
                case 18:
                    o3 = ((api.m9.NodeFilter) arg1).a(o1, i2);
                    o4 = api.m9.NodeFilter$a.STOP;
                    if (o3 != o4) { block = 20; continue; }
                case 19:
                    return o3;
                case 20:
                    if (o1 != arg2) { block = 22; continue; }
                case 21:
                    return o3;
                case 22:
                    o4 = ((api.l9.Node) o1).t();
                    o5 = api.m9.NodeFilter$a.REMOVE;
                    if (o3 != o5) { block = 24; continue; }
                case 23:
                    ((api.l9.Node) o1).F();
                case 24:
                    o1 = o4;
                    block = 1; continue;
                case 25:
                    arg1 = api.m9.NodeFilter$a.CONTINUE;
                    return arg1;
            }
        }
    }

    /** b(Lm9/g;Ll9/m;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = arg2;
                    i2 = i0;
                case 1:
                    if (o1 == null) { block = 10; continue; }
                case 2:
                    ((api.m9.NodeVisitor) arg1).b(o1, i2);
                    i3 = ((api.l9.Node) o1).i();
                    if (i3 <= 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.l9.Node) o1).h(i0);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 4:
                    o3 = ((api.l9.Node) o1).t();
                    if (o3 != null) { block = 7; continue; }
                case 5:
                    if (i2 <= 0) { block = 7; continue; }
                case 6:
                    ((api.m9.NodeVisitor) arg1).a(o1, i2);
                    o1 = ((api.l9.Node) o1).C();
                    i2 = i2 + -1;
                    block = 4; continue;
                case 7:
                    ((api.m9.NodeVisitor) arg1).a(o1, i2);
                    if (o1 != arg2) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = ((api.l9.Node) o1).t();
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }
}
