package lowered.org.jsoup.parser;

/** org.jsoup.parser.l$m0 */
public final class l$m0 {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.l) self).$init(arg1, arg2, o0);
        return;
    }

    /** read(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;)V */
    public static void read(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.a) arg2).s();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 65535;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.org.jsoup.parser.a) arg2).m(i0);
                    ((api.org.jsoup.parser.k) arg1).k(arg2);
                    block = 5; continue;
                case 3:
                    arg2 = api.org.jsoup.parser.i$f.$allocate();
                    ((api.org.jsoup.parser.i$f) arg2).$init();
                    ((api.org.jsoup.parser.k) arg1).l(arg2);
                    block = 5; continue;
                case 4:
                    ((api.org.jsoup.parser.k) arg1).s(self);
                    ((api.org.jsoup.parser.a) arg2).a();
                    iA2 = 65533;
                    ((api.org.jsoup.parser.k) arg1).j(iA2);
                case 5:
                    return;
            }
        }
    }
}
