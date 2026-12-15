package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$B) */
public final class TokeniserState$B {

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
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.org.jsoup.parser.TokeniserState.attributeNameCharsSorted;
                    o0 = ((api.org.jsoup.parser.CharacterReader) arg2).p(o0);
                    o1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) o1).q(o0);
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    if (iA2 == 0) { block = 18; continue; }
                case 1:
                    i0 = 32;
                    if (iA2 == i0) { block = 17; continue; }
                case 2:
                    i0 = 34;
                    if (iA2 == i0) { block = 16; continue; }
                case 3:
                    i0 = 39;
                    if (iA2 == i0) { block = 16; continue; }
                case 4:
                    i0 = 47;
                    if (iA2 == i0) { block = 15; continue; }
                case 5:
                    i0 = 65535;
                    if (iA2 == i0) { block = 14; continue; }
                case 6:
                    i0 = 9;
                    if (iA2 == i0) { block = 17; continue; }
                case 7:
                    i0 = 10;
                    if (iA2 == i0) { block = 17; continue; }
                case 8:
                    i0 = 12;
                    if (iA2 == i0) { block = 17; continue; }
                case 9:
                    i0 = 13;
                    if (iA2 == i0) { block = 17; continue; }
                case 10:
                    switch (iA2) {
                        case 60: block = 16; continue;
                        case 61: block = 13; continue;
                        case 62: block = 12; continue;
                    }
                case 11:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).p(iA2);
                    block = 19; continue;
                case 12:
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 19; continue;
                case 13:
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeAttributeValue;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 19; continue;
                case 14:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 19; continue;
                case 15:
                    arg2 = api.org.jsoup.parser.TokeniserState.SelfClosingStartTag;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 19; continue;
                case 16:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).p(iA2);
                    block = 19; continue;
                case 17:
                    arg2 = api.org.jsoup.parser.TokeniserState.AfterAttributeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 19; continue;
                case 18:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    iA2 = 65533;
                    ((api.org.jsoup.parser.Token$i) arg1).p(iA2);
                case 19:
                    return;
            }
        }
    }
}
