package lowered.org.jsoup.parser;

/** org.jsoup.parser.c$w */
public final class c$w {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.c) self).$init(arg1, arg2, o0);
        return;
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.i) arg1).g();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.i) arg1).a();
                    ((api.org.jsoup.parser.b) arg2).O(arg1);
                    block = 6; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.i) arg1).j();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.b) arg2).q(self);
                    ((api.org.jsoup.parser.b) arg2).j0();
                    o0 = ((api.org.jsoup.parser.b) arg2).i0();
                    ((api.org.jsoup.parser.b) arg2).C0(o0);
                    iA1 = ((api.org.jsoup.parser.b) arg2).f(arg1);
                    return iA1;
                case 4:
                    iA1 = ((api.org.jsoup.parser.i) arg1).k();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.b) arg2).j0();
                    arg1 = ((api.org.jsoup.parser.b) arg2).i0();
                    ((api.org.jsoup.parser.b) arg2).C0(arg1);
                case 6:
                    iA1 = 1;
                    return iA1;
            }
        }
    }
}
