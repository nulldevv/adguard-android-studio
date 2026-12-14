package lowered.l9;

/** l9.n */
public final class n {

    /** a(Ll9/m;)Ll9/f$a; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.m) arg1).A();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.l9.f) arg1).R0();
                    block = 3; continue;
                case 2:
                    arg1 = api.l9.f.$allocate();
                    o0 = "";
                    ((api.l9.f) arg1).$init(o0);
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(Ll9/m;)Lorg/jsoup/parser/g; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.m) arg1).A();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.l9.f) arg1).T0();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.l9.f) arg1).T0();
                    block = 4; continue;
                case 3:
                    arg1 = api.org.jsoup.parser.g.$allocate();
                    o0 = api.org.jsoup.parser.b.$allocate();
                    ((api.org.jsoup.parser.b) o0).$init();
                    ((api.org.jsoup.parser.g) arg1).$init(o0);
                case 4:
                    return arg1;
            }
        }
    }
}
