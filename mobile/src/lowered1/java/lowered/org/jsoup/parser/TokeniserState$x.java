package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$x) */
public final class TokeniserState$x {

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
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    if (iA2 == 0) { block = 10; continue; }
                case 1:
                    i0 = 45;
                    if (iA2 == i0) { block = 9; continue; }
                case 2:
                    i0 = 60;
                    if (iA2 == i0) { block = 8; continue; }
                case 3:
                    i0 = 62;
                    if (iA2 == i0) { block = 7; continue; }
                case 4:
                    i0 = 65535;
                    if (iA2 == i0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscaped;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 6:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 7:
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptData;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 8:
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscapedLessthanSign;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 9:
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(iA2);
                    block = 11; continue;
                case 10:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    iA2 = 65533;
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscaped;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 11:
                    return;
            }
        }
    }
}
