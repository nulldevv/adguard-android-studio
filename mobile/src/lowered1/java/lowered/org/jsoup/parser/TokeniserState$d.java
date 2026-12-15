package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$d) */
public final class TokeniserState$d {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.TokeniserState) self).$init(arg1, arg2, o0);
        return;
    }

    /** anythingElse(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;)V */
    public static void anythingElse(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "</";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.org.jsoup.parser.Tokeniser) arg1).k(o0);
        ((api.org.jsoup.parser.CharacterReader) arg2).K();
        arg2 = api.org.jsoup.parser.TokeniserState.Rcdata;
        ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
        return;
    }

    /** read(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;)V */
    public static void read(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.org.jsoup.parser.CharacterReader) arg2).i();
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) o0).v(arg2);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
                case 2:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    i1 = 9;
                    if (i0 == i1) { block = 16; continue; }
                case 3:
                    i1 = 10;
                    if (i0 == i1) { block = 16; continue; }
                case 4:
                    i1 = 12;
                    if (i0 == i1) { block = 16; continue; }
                case 5:
                    i1 = 13;
                    if (i0 == i1) { block = 16; continue; }
                case 6:
                    i1 = 32;
                    if (i0 == i1) { block = 16; continue; }
                case 7:
                    i1 = 47;
                    if (i0 == i1) { block = 13; continue; }
                case 8:
                    i1 = 62;
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    ((api.org.jsoup.parser.TokeniserState$d) self).anythingElse(arg1, arg2);
                    block = 19; continue;
                case 10:
                    i0 = ((api.org.jsoup.parser.Tokeniser) arg1).t();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 19; continue;
                case 12:
                    ((api.org.jsoup.parser.TokeniserState$d) self).anythingElse(arg1, arg2);
                    block = 19; continue;
                case 13:
                    i0 = ((api.org.jsoup.parser.Tokeniser) arg1).t();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    arg2 = api.org.jsoup.parser.TokeniserState.SelfClosingStartTag;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 19; continue;
                case 15:
                    ((api.org.jsoup.parser.TokeniserState$d) self).anythingElse(arg1, arg2);
                    block = 19; continue;
                case 16:
                    i0 = ((api.org.jsoup.parser.Tokeniser) arg1).t();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeAttributeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 19; continue;
                case 18:
                    ((api.org.jsoup.parser.TokeniserState$d) self).anythingElse(arg1, arg2);
                case 19:
                    return;
            }
        }
    }
}
