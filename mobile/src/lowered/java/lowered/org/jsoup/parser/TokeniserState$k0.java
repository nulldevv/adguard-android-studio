package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$k0) */
public final class TokeniserState$k0 {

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
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "]]>";
                    o1 = ((api.org.jsoup.parser.CharacterReader) arg2).n(o0);
                    o2 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).w(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).t();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = api.org.jsoup.parser.Token$b.$allocate();
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.org.jsoup.parser.Token$b) arg2).$init(o0);
                    ((api.org.jsoup.parser.Tokeniser) arg1).l(arg2);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 3:
                    return;
            }
        }
    }
}
