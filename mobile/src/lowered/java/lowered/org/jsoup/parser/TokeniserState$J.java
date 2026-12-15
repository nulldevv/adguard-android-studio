package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$J) */
public final class TokeniserState$J {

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
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    i1 = 62;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 65535;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeAttributeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 5; continue;
                case 3:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 5; continue;
                case 4:
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    i0 = 1;
                    ((api.org.jsoup.parser.Token$i) arg2).i = i0;
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 5:
                    return;
            }
        }
    }
}
