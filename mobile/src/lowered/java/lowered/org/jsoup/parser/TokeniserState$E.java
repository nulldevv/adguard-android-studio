package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$E) */
public final class TokeniserState$E {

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
                    o0 = api.org.jsoup.parser.TokeniserState.attributeDoubleValueCharsSorted;
                    o0 = ((api.org.jsoup.parser.CharacterReader) arg2).p(o0);
                    i1 = ((api.java.lang.String) o0).length();
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) o1).s(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) o0).F();
                case 3:
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    if (iA2 == 0) { block = 13; continue; }
                case 4:
                    i0 = 34;
                    if (iA2 == i0) { block = 12; continue; }
                case 5:
                    i1 = 38;
                    if (iA2 == i1) { block = 9; continue; }
                case 6:
                    i0 = 65535;
                    if (iA2 == i0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).r(iA2);
                    block = 14; continue;
                case 8:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 14; continue;
                case 9:
                    arg2 = api.java.lang.Character.valueOf(i0);
                    i0 = 1;
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).d(arg2, i0);
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).t(arg2);
                    block = 14; continue;
                case 11:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).r(i1);
                    block = 14; continue;
                case 12:
                    arg2 = api.org.jsoup.parser.TokeniserState.AfterAttributeValue_quoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 14; continue;
                case 13:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    iA2 = 65533;
                    ((api.org.jsoup.parser.Token$i) arg1).r(iA2);
                case 14:
                    return;
            }
        }
    }
}
