package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$Q) */
public final class TokeniserState$Q {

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
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    o0 = "--";
                    if (iA2 == 0) { block = 10; continue; }
                case 1:
                    i1 = 33;
                    if (iA2 == i1) { block = 9; continue; }
                case 2:
                    i1 = 45;
                    if (iA2 == i1) { block = 8; continue; }
                case 3:
                    i1 = 62;
                    if (iA2 == i1) { block = 7; continue; }
                case 4:
                    i1 = 65535;
                    if (iA2 == i1) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    o1 = ((api.org.jsoup.parser.Tokeniser) arg1).n;
                    o0 = ((api.org.jsoup.parser.Token$d) o1).q(o0);
                    ((api.org.jsoup.parser.Token$d) o0).p(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.Comment;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 6:
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    ((api.org.jsoup.parser.Tokeniser) arg1).n();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 7:
                    ((api.org.jsoup.parser.Tokeniser) arg1).n();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 8:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).n;
                    ((api.org.jsoup.parser.Token$d) arg1).p(i1);
                    block = 11; continue;
                case 9:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.CommentEndBang;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 11; continue;
                case 10:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).n;
                    arg2 = ((api.org.jsoup.parser.Token$d) arg2).q(o0);
                    i0 = 65533;
                    ((api.org.jsoup.parser.Token$d) arg2).p(i0);
                    arg2 = api.org.jsoup.parser.TokeniserState.Comment;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 11:
                    return;
            }
        }
    }
}
