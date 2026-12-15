package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$V) */
public final class TokeniserState$V {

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
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.org.jsoup.parser.CharacterReader) arg2).i();
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    arg1 = ((api.org.jsoup.parser.Token$e) arg1).b;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
                case 2:
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    if (iA2 == 0) { block = 14; continue; }
                case 3:
                    i0 = 32;
                    if (iA2 == i0) { block = 13; continue; }
                case 4:
                    i0 = 62;
                    if (iA2 == i0) { block = 12; continue; }
                case 5:
                    i0 = 65535;
                    if (iA2 == i0) { block = 11; continue; }
                case 6:
                    i0 = 9;
                    if (iA2 == i0) { block = 13; continue; }
                case 7:
                    i0 = 10;
                    if (iA2 == i0) { block = 13; continue; }
                case 8:
                    i0 = 12;
                    if (iA2 == i0) { block = 13; continue; }
                case 9:
                    i0 = 13;
                    if (iA2 == i0) { block = 13; continue; }
                case 10:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    arg1 = ((api.org.jsoup.parser.Token$e) arg1).b;
                    ((api.java.lang.StringBuilder) arg1).append$3(iA2);
                    block = 15; continue;
                case 11:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    i0 = 1;
                    ((api.org.jsoup.parser.Token$e) arg2).f = i0;
                    ((api.org.jsoup.parser.Tokeniser) arg1).o();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 15; continue;
                case 12:
                    ((api.org.jsoup.parser.Tokeniser) arg1).o();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 15; continue;
                case 13:
                    arg2 = api.org.jsoup.parser.TokeniserState.AfterDoctypeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 15; continue;
                case 14:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).m;
                    arg1 = ((api.org.jsoup.parser.Token$e) arg1).b;
                    iA2 = 65533;
                    ((api.java.lang.StringBuilder) arg1).append$3(iA2);
                case 15:
                    return;
            }
        }
    }
}
