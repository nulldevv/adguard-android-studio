package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$K) */
public final class TokeniserState$K {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.TokeniserState) self).$init(arg1, arg2, o0);
        return;
    }

    /** read(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;)V */
    public static void read(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).n;
                    i1 = 62;
                    o2 = ((api.org.jsoup.parser.CharacterReader) arg2).m(i1);
                    ((api.org.jsoup.parser.Token$d) o0).q(o2);
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    if (iA2 == i1) { block = 2; continue; }
                case 1:
                    i0 = 65535;
                    if (iA2 != i0) { block = 3; continue; }
                case 2:
                    ((api.org.jsoup.parser.Tokeniser) arg1).n();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 3:
                    return;
            }
        }
    }
}
