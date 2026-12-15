package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$I) */
public final class TokeniserState$I {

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
                    i1 = 9;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    i1 = 10;
                    if (i0 == i1) { block = 12; continue; }
                case 2:
                    i1 = 12;
                    if (i0 == i1) { block = 12; continue; }
                case 3:
                    i1 = 13;
                    if (i0 == i1) { block = 12; continue; }
                case 4:
                    i1 = 32;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 47;
                    if (i0 == i1) { block = 11; continue; }
                case 6:
                    i1 = 62;
                    if (i0 == i1) { block = 10; continue; }
                case 7:
                    i1 = 65535;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeAttributeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 13; continue;
                case 9:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 13; continue;
                case 10:
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 13; continue;
                case 11:
                    arg2 = api.org.jsoup.parser.TokeniserState.SelfClosingStartTag;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 13; continue;
                case 12:
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeAttributeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 13:
                    return;
            }
        }
    }
}
