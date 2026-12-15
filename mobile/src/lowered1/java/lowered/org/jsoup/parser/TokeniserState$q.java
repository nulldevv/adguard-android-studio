package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$q) */
public final class TokeniserState$q {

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
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.Tokeniser) arg1).i();
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    i1 = ((api.org.jsoup.parser.CharacterReader) arg2).s();
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "<";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).s();
                    ((api.java.lang.StringBuilder) o0).append$3(iA2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscapeStart;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                    block = 5; continue;
                case 2:
                    i0 = 47;
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).y(i0);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.Tokeniser) arg1).i();
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataEscapedEndTagOpen;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                    block = 5; continue;
                case 4:
                    iA2 = 60;
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataEscaped;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 5:
                    return;
            }
        }
    }
}
