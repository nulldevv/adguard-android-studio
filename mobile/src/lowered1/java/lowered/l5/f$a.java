package lowered.l5;

/** l5.f$a */
public final class f$a {

    /** a(Ll5/f;)Ll5/f; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l5.f$f.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.l5.f$d.a;
                    block = 10; continue;
                case 2:
                    o0 = api.l5.f$e.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.l5.f$b.a;
                    block = 10; continue;
                case 4:
                    o0 = api.l5.f$d.a;
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.l5.f$b.a;
                    block = 10; continue;
                case 6:
                    o1 = api.l5.f$c.a;
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = o0;
                    block = 10; continue;
                case 8:
                    o1 = api.l5.f$b.a;
                    iA0 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (iA0 == 0) { block = 11; continue; }
                case 9:
                    block = 7; continue;
                case 10:
                    return arg1;
                case 11:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
