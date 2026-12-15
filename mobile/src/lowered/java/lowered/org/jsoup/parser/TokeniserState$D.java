package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$D) */
public final class TokeniserState$D {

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
                    if (i0 == 0) { block = 19; continue; }
                case 1:
                    i1 = 32;
                    if (i0 == i1) { block = 20; continue; }
                case 2:
                    i1 = 34;
                    if (i0 == i1) { block = 18; continue; }
                case 3:
                    i1 = 96;
                    if (i0 == i1) { block = 17; continue; }
                case 4:
                    i1 = 65535;
                    if (i0 == i1) { block = 16; continue; }
                case 5:
                    i1 = 9;
                    if (i0 == i1) { block = 20; continue; }
                case 6:
                    i1 = 10;
                    if (i0 == i1) { block = 20; continue; }
                case 7:
                    i1 = 12;
                    if (i0 == i1) { block = 20; continue; }
                case 8:
                    i1 = 13;
                    if (i0 == i1) { block = 20; continue; }
                case 9:
                    i1 = 38;
                    if (i0 == i1) { block = 15; continue; }
                case 10:
                    i1 = 39;
                    if (i0 == i1) { block = 14; continue; }
                case 11:
                    switch (i0) {
                        case 60: block = 17; continue;
                        case 61: block = 17; continue;
                        case 62: block = 13; continue;
                    }
                case 12:
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    arg2 = api.org.jsoup.parser.TokeniserState.AttributeValue_unquoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 20; continue;
                case 13:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 20; continue;
                case 14:
                    arg2 = api.org.jsoup.parser.TokeniserState.AttributeValue_singleQuoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 20; continue;
                case 15:
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    arg2 = api.org.jsoup.parser.TokeniserState.AttributeValue_unquoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 20; continue;
                case 16:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 20; continue;
                case 17:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg2).r(i0);
                    arg2 = api.org.jsoup.parser.TokeniserState.AttributeValue_unquoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 20; continue;
                case 18:
                    arg2 = api.org.jsoup.parser.TokeniserState.AttributeValue_doubleQuoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 20; continue;
                case 19:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    i0 = 65533;
                    ((api.org.jsoup.parser.Token$i) arg2).r(i0);
                    arg2 = api.org.jsoup.parser.TokeniserState.AttributeValue_unquoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 20:
                    return;
            }
        }
    }
}
