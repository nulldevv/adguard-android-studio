package lowered.g;

/** g.g */
public final class g {

    /** a(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.g.g$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 != i0) { block = 4; continue; }
                case 3:
                    arg1 = "Failed to start with internal error";
                    block = 7; continue;
                case 4:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = "Failed to start because the CA certificate of a key is invalid";
                    block = 7; continue;
                case 6:
                    arg1 = "Started successfully";
                case 7:
                    return arg1;
            }
        }
    }
}
