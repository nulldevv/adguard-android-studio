package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$r) */
public final class TokeniserState$r {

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
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.org.jsoup.parser.Tokeniser) arg1).h(i0);
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    i1 = ((api.org.jsoup.parser.CharacterReader) arg2).s();
                    ((api.org.jsoup.parser.Token$i) o0).u(i1);
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).s();
                    ((api.java.lang.StringBuilder) o0).append$3(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataEscapedEndTagName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                    block = 3; continue;
                case 2:
                    arg2 = "</";
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataEscaped;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 3:
                    return;
            }
        }
    }
}
