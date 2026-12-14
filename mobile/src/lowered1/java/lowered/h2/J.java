package lowered.h2;

/** h2.J */
public final class J {

    /** a(LI3/c;)I */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.h2.J$a.a;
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
                    iA0 = api.e.l.hv;
                    block = 8; continue;
                case 3:
                    iA0 = api.e.l.Q5;
                    block = 8; continue;
                case 4:
                    iA0 = api.e.l.R5;
                    block = 8; continue;
                case 5:
                    iA0 = api.e.l.H5;
                    block = 8; continue;
                case 6:
                    iA0 = api.e.l.G5;
                    block = 8; continue;
                case 7:
                    iA0 = api.e.l.iv;
                case 8:
                    return iA0;
            }
        }
    }
}
