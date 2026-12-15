package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$o0) */
public final class TokeniserState$o0 {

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
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).t();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = "</";
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 7; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    ((api.org.jsoup.parser.Tokeniser) arg1).h(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.TagName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 7; continue;
                case 4:
                    i0 = 62;
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).y(i0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                    block = 7; continue;
                case 6:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    ((api.org.jsoup.parser.Tokeniser) arg1).e();
                    arg2 = api.org.jsoup.parser.TokeniserState.BogusComment;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                case 7:
                    return;
            }
        }
    }
}
