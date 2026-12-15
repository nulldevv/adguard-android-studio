package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$n0) */
public final class TokeniserState$n0 {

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
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).s();
                    i1 = 33;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 47;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 63;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    iA2 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    iA2 = 1;
                    ((api.org.jsoup.parser.Tokeniser) arg1).h(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.TagName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 9; continue;
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(self);
                    iA2 = 60;
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(iA2);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 9; continue;
                case 6:
                    ((api.org.jsoup.parser.Tokeniser) arg1).e();
                    arg2 = api.org.jsoup.parser.TokeniserState.BogusComment;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                    block = 9; continue;
                case 7:
                    arg2 = api.org.jsoup.parser.TokeniserState.EndTagOpen;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                    block = 9; continue;
                case 8:
                    arg2 = api.org.jsoup.parser.TokeniserState.MarkupDeclarationOpen;
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg2);
                case 9:
                    return;
            }
        }
    }
}
