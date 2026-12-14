package lowered.X7;

/** X7.x0 */
public abstract class x0 {

    /** N()LX7/x0; */
    public abstract Object N();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.X7.D) self).$init();
        return;
    }

    /** A0()Ljava/lang/String; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.T.c();
                    if (self != o0) { block = 2; continue; }
                case 1:
                    o0 = "Dispatchers.Main";
                    return o0;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        o0 = ((api.X7.x0) o0).N();
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    if (self != o0) { block = 8; continue; }
                case 7:
                    o0 = "Dispatchers.Main.immediate";
                    return o0;
                case 8:
                    return o1;
            }
        }
    }

    /** limitedParallelism(I)LX7/D; */
    public static Object limitedParallelism(Object self, int arg1) throws Throwable {
        api.c8.n.a(arg1);
        return self;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.x0) self).A0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.X7.K.a(self);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 64;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = api.X7.K.b(self);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    return o0;
            }
        }
    }
}
