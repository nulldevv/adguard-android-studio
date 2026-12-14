package lowered.B0;

/** B0.a */
public final class a {
    /** LB0/a$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.B0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B0.a$a) o0).$init(o1);
        api.B0.a.d = o0;
        o0 = api.C3.q.a;
        o1 = api.B0.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.B0.a.e = o0;
        return;
    }

    /** <init>(Ln4/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.n4.a) self).$init(arg1);
        return;
    }

    /** a()Ln4/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B0.a.e;
                    o1 = "Applying adaptation N94: cleanup legacy hprof dump directory";
                    ((api.C3.n) o0).info(o1);
                    o1 = ((api.n4.a) self).c();
                    o1 = ((api.n4.g) o1).d();
                    o2 = ((api.l4.c) o1).s();
                    o3 = "dump";
                    o2 = ((api.l4.e) o2).b(o3);
                    i3 = ((api.l4.c) o1).o(o2);
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    o1 = "Legacy dump directory does not exist, nothing to clean up";
                    ((api.C3.n) o0).info(o1);
                    o0 = api.n4.b$a.a;
                    return o0;
                case 2:
                    try {
                        ((api.l4.c) o1).m(o2);
                        o1 = ((api.l4.e) o2).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Successfully removed legacy dump directory: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o0).info(o1);
                        o0 = api.n4.b$a.a;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.B0.a.e;
                    o2 = "Failed to remove legacy dump directory";
                    ((api.C3.n) o1).warn(o2, o0);
                    o1 = api.n4.b$c.$allocate();
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to remove legacy dump directory: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.n4.b$c) o1).$init(o0);
                    o0 = o1;
                case 5:
                    return o0;
            }
        }
    }
}
