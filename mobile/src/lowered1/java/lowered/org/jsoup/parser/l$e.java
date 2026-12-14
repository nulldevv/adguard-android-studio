package lowered.org.jsoup.parser;

/** org.jsoup.parser.l$e */
public final class l$e {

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
                    i0 = 47;
                    iA2 = ((api.org.jsoup.parser.a) arg2).y(i0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.k) arg1).i();
                    arg2 = api.org.jsoup.parser.l.RawtextEndTagOpen;
                    ((api.org.jsoup.parser.k) arg1).a(arg2);
                    block = 3; continue;
                case 2:
                    iA2 = 60;
                    ((api.org.jsoup.parser.k) arg1).j(iA2);
                    arg2 = api.org.jsoup.parser.l.Rawtext;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                case 3:
                    return;
            }
        }
    }
}
