package lowered.e8;

/** e8.c */
public final class c {

    /** a(Ljava/io/InputStream;)Le7/n; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        o0 = api.e8.a.g;
                        o0 = ((api.e8.a$a) o0).a(arg1);
                        i1 = ((api.e8.a) o0).h();
                        i2 = 0;
                        o2 = null;
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.k8.g.d();
                        api.e8.b.a(o1);
                        o1 = api.d8.m.W(arg1, o1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = api.e7.t.a(o1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    api.q7.c.a(arg1, o2);
                    return o0;
                case 7:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o1 = caughtError;
                    api.q7.c.a(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }
}
