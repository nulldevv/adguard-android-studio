package lowered.o2;

/** o2.P0 */
public final class P0 {

    /** a(Lcom/adguard/android/storage/AutoUpdatePeriod;)I */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.o2.P0$a.b;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA0 = api.e.l.K4;
                    block = 8; continue;
                case 3:
                    iA0 = api.e.l.G4;
                    block = 8; continue;
                case 4:
                    iA0 = api.e.l.J4;
                    block = 8; continue;
                case 5:
                    iA0 = api.e.l.H4;
                    block = 8; continue;
                case 6:
                    iA0 = api.e.l.I4;
                    block = 8; continue;
                case 7:
                    iA0 = api.e.l.F4;
                case 8:
                    return iA0;
            }
        }
    }

    /** b(Lcom/adguard/android/storage/UpdateChannel;)I */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "channel";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.o2.P0$a.a;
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
                    iA0 = api.e.l.S4;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA0 = api.e.l.R4;
                    block = 7; continue;
                case 6:
                    iA0 = api.e.l.T4;
                case 7:
                    return iA0;
            }
        }
    }

    /** c(Lcom/adguard/android/storage/UpdateChannel;)I */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "channel";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.o2.P0$a.a;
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
                    iA0 = api.e.l.V4;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA0 = api.e.l.Q4;
                    block = 7; continue;
                case 6:
                    iA0 = api.e.l.W4;
                case 7:
                    return iA0;
            }
        }
    }
}
