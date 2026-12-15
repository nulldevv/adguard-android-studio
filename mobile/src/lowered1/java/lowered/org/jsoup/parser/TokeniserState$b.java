package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$b) */
public final class TokeniserState$b {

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
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 47;
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).y(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.Tokeniser) arg1).i();
                    arg2 = api.org.jsoup.parser.TokeniserState.RCDATAEndTagOpen;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                    block = 7; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).b();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "</";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.org.jsoup.parser.Tokeniser) arg1).b();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).r(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).h(i0);
                    o1 = ((api.org.jsoup.parser.Tokeniser) arg1).b();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).B(o1);
                    ((api.org.jsoup.parser.Tokeniser) arg1).i = o0;
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 7; continue;
                case 6:
                    arg2 = "<";
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    arg2 = api.org.jsoup.parser.TokeniserState.Rcdata;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 7:
                    return;
            }
        }
    }
}
