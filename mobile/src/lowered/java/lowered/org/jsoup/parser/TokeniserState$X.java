package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$X) */
public final class TokeniserState$X {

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
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    i0 = 9;
                    if (iA2 == i0) { block = 14; continue; }
                case 1:
                    i0 = 10;
                    if (iA2 == i0) { block = 14; continue; }
                case 2:
                    i0 = 12;
                    if (iA2 == i0) { block = 14; continue; }
                case 3:
                    i0 = 13;
                    if (iA2 == i0) { block = 14; continue; }
                case 4:
                    i0 = 32;
                    if (iA2 == i0) { block = 14; continue; }
                case 5:
                    i0 = 34;
                    if (iA2 == i0) { block = 13; continue; }
                case 6:
                    i0 = 39;
                    if (iA2 == i0) { block = 12; continue; }
                case 7:
                    i0 = 62;
                    i1 = 1;
                    if (iA2 == i0) { block = 11; continue; }
                case 8:
                    i0 = 65535;
                    if (iA2 == i0) { block = 10; continue; }
                case 9:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).f = i1;
                    arg2 = api.org.jsoup.parser.TokeniserState.BogusDoctype;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 15; continue;
                case 10:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).f = i1;
                    ((api.org.jsoup.parser.Tokeniser) arg1).o();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 15; continue;
                case 11:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).f = i1;
                    ((api.org.jsoup.parser.Tokeniser) arg1).o();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 15; continue;
                case 12:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.DoctypePublicIdentifier_singleQuoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 15; continue;
                case 13:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.DoctypePublicIdentifier_doubleQuoted;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 15; continue;
                case 14:
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeDoctypePublicIdentifier;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 15:
                    return;
            }
        }
    }
}
