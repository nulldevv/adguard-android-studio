package lowered.org.jsoup.parser;

/** org.jsoup.parser.l$O */
public final class l$O {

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
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i1 = 45;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 65535;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.k) arg1).n;
                    i0 = 2;
                    o0 = new char[i0];
                    ((char[]) o0)[0] = (char) 45;
                    ((char[]) o0)[1] = (char) 0;
                    arg2 = ((api.org.jsoup.parser.a) arg2).o(o0);
                    ((api.org.jsoup.parser.i$d) arg1).q(arg2);
                    block = 7; continue;
                case 4:
                    ((api.org.jsoup.parser.k) arg1).q(self);
                    ((api.org.jsoup.parser.k) arg1).n();
                    arg2 = api.org.jsoup.parser.l.Data;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                    block = 7; continue;
                case 5:
                    arg2 = api.org.jsoup.parser.l.CommentEndDash;
                    ((api.org.jsoup.parser.k) arg1).a(arg2);
                    block = 7; continue;
                case 6:
                    ((api.org.jsoup.parser.k) arg1).s(self);
                    ((api.org.jsoup.parser.a) arg2).a();
                    arg1 = ((api.org.jsoup.parser.k) arg1).n;
                    iA2 = 65533;
                    ((api.org.jsoup.parser.i$d) arg1).p(iA2);
                case 7:
                    return;
            }
        }
    }
}
