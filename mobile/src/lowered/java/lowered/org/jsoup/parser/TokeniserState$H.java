package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$H) */
public final class TokeniserState$H {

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
                    o0 = api.org.jsoup.parser.TokeniserState.attributeValueUnquoted;
                    o0 = ((api.org.jsoup.parser.CharacterReader) arg2).p(o0);
                    i1 = ((api.java.lang.String) o0).length();
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) o1).s(o0);
                case 2:
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    if (iA2 == 0) { block = 22; continue; }
                case 3:
                    i0 = 32;
                    if (iA2 == i0) { block = 21; continue; }
                case 4:
                    i0 = 34;
                    if (iA2 == i0) { block = 20; continue; }
                case 5:
                    i0 = 96;
                    if (iA2 == i0) { block = 20; continue; }
                case 6:
                    i0 = 65535;
                    if (iA2 == i0) { block = 19; continue; }
                case 7:
                    i0 = 9;
                    if (iA2 == i0) { block = 21; continue; }
                case 8:
                    i0 = 10;
                    if (iA2 == i0) { block = 21; continue; }
                case 9:
                    i0 = 12;
                    if (iA2 == i0) { block = 21; continue; }
                case 10:
                    i0 = 13;
                    if (iA2 == i0) { block = 21; continue; }
                case 11:
                    i0 = 38;
                    if (iA2 == i0) { block = 16; continue; }
                case 12:
                    i0 = 39;
                    if (iA2 == i0) { block = 20; continue; }
                case 13:
                    switch (iA2) {
                        case 60: block = 20; continue;
                        case 61: block = 20; continue;
                        case 62: block = 15; continue;
                    }
                case 14:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).r(iA2);
                    block = 23; continue;
                case 15:
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 23; continue;
                case 16:
                    iA2 = 62;
                    arg2 = api.java.lang.Character.valueOf(iA2);
                    i1 = 1;
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).d(arg2, i1);
                    if (arg2 == null) { block = 18; continue; }
                case 17:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).t(arg2);
                    block = 23; continue;
                case 18:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).r(i0);
                    block = 23; continue;
                case 19:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 23; continue;
                case 20:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg1).r(iA2);
                    block = 23; continue;
                case 21:
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeAttributeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 23; continue;
                case 22:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    iA2 = 65533;
                    ((api.org.jsoup.parser.Token$i) arg1).r(iA2);
                case 23:
                    return;
            }
        }
    }
}
