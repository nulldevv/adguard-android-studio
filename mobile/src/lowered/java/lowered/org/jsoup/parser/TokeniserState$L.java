package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$L) */
public final class TokeniserState$L {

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
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "--";
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).w(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.Tokeniser) arg1).f();
                    arg2 = api.org.jsoup.parser.TokeniserState.CommentStart;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 7; continue;
                case 2:
                    o0 = "DOCTYPE";
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).x(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.org.jsoup.parser.TokeniserState.Doctype;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 7; continue;
                case 4:
                    o0 = "[CDATA[";
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).w(o0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).i();
                    arg2 = api.org.jsoup.parser.TokeniserState.CdataSection;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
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
