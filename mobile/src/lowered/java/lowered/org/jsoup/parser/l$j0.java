package lowered.org.jsoup.parser;

/** org.jsoup.parser.l$j0 */
public final class l$j0 {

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
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.org.jsoup.parser.a) arg2).e();
                    i0 = 62;
                    if (iA2 == i0) { block = 4; continue; }
                case 1:
                    i0 = 65535;
                    if (iA2 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.org.jsoup.parser.k) arg1).o();
                    arg2 = api.org.jsoup.parser.l.Data;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                    block = 5; continue;
                case 4:
                    ((api.org.jsoup.parser.k) arg1).o();
                    arg2 = api.org.jsoup.parser.l.Data;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                case 5:
                    return;
            }
        }
    }
}
