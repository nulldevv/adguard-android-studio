package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$W) */
public final class TokeniserState$W {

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
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).t();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).f = i1;
                    ((api.org.jsoup.parser.Tokeniser) arg1).o();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    return;
                case 2:
                    i0 = 5;
                    o0 = new char[i0];
                    ((char[]) o0)[0] = (char) 9;
                    ((char[]) o0)[1] = (char) 10;
                    ((char[]) o0)[2] = (char) 13;
                    ((char[]) o0)[3] = (char) 12;
                    ((char[]) o0)[4] = (char) 32;
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).A(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.CharacterReader) arg2).a();
                    block = 11; continue;
                case 4:
                    i0 = 62;
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).y(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).o();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                    block = 11; continue;
                case 6:
                    o0 = "PUBLIC";
                    i2 = ((api.org.jsoup.parser.CharacterReader) arg2).x(o0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).c = o0;
                    arg2 = api.org.jsoup.parser.TokeniserState.AfterDoctypePublicKeyword;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 8:
                    o0 = "SYSTEM";
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).x(o0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).c = o0;
                    arg2 = api.org.jsoup.parser.TokeniserState.AfterDoctypeSystemKeyword;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 10:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).f = i1;
                    arg2 = api.org.jsoup.parser.TokeniserState.BogusDoctype;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                case 11:
                    return;
            }
        }
    }
}
