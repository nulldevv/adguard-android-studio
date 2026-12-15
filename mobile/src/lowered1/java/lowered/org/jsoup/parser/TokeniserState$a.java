package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$a) */
public final class TokeniserState$a {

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
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.CharacterReader) arg2).l();
                    o1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) o1).v(o0);
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    i1 = 32;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i1 = 47;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 60;
                    if (i0 == i1) { block = 12; continue; }
                case 4:
                    iA2 = 62;
                    if (i0 == iA2) { block = 13; continue; }
                case 5:
                    iA2 = 65535;
                    if (i0 == iA2) { block = 11; continue; }
                case 6:
                    iA2 = 9;
                    if (i0 == iA2) { block = 15; continue; }
                case 7:
                    iA2 = 10;
                    if (i0 == iA2) { block = 15; continue; }
                case 8:
                    iA2 = 12;
                    if (i0 == iA2) { block = 15; continue; }
                case 9:
                    iA2 = 13;
                    if (i0 == iA2) { block = 15; continue; }
                case 10:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).u(i0);
                    block = 17; continue;
                case 11:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 17; continue;
                case 12:
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                case 13:
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 17; continue;
                case 14:
                    arg2 = api.org.jsoup.parser.TokeniserState.SelfClosingStartTag;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 17; continue;
                case 15:
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeAttributeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 17; continue;
                case 16:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    arg2 = api.org.jsoup.parser.TokeniserState.access$300();
                    ((api.org.jsoup.parser.Token$i) arg1).v(arg2);
                case 17:
                    return;
            }
        }
    }
}
