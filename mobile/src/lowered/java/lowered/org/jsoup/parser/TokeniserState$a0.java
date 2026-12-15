package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$a0) */
public final class TokeniserState$a0 {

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
                    if (iA2 == 0) { block = 8; continue; }
                case 1:
                    i0 = 39;
                    if (iA2 == i0) { block = 7; continue; }
                case 2:
                    i0 = 62;
                    i1 = 1;
                    if (iA2 == i0) { block = 6; continue; }
                case 3:
                    i0 = 65535;
                    if (iA2 == i0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    arg1 = ((api.org.jsoup.parser.Token$e) arg1).d;
                    ((api.java.lang.StringBuilder) arg1).append$3(iA2);
                    block = 9; continue;
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).f = i1;
                    ((api.org.jsoup.parser.Tokeniser) arg1).o();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 9; continue;
                case 6:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    ((api.org.jsoup.parser.Token$e) arg2).f = i1;
                    ((api.org.jsoup.parser.Tokeniser) arg1).o();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 9; continue;
                case 7:
                    arg2 = api.org.jsoup.parser.TokeniserState.AfterDoctypePublicIdentifier;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 9; continue;
                case 8:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    arg1 = ((api.org.jsoup.parser.Token$e) arg1).d;
                    iA2 = 65533;
                    ((api.java.lang.StringBuilder) arg1).append$3(iA2);
                case 9:
                    return;
            }
        }
    }
}
