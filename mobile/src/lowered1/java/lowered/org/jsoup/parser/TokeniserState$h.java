package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$h) */
public final class TokeniserState$h {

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
        Object o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    i1 = 33;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 47;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 65535;
                    o2 = "<";
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(o2);
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptData;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 7; continue;
                case 4:
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(o2);
                    ((api.org.jsoup.parser.Tokeniser) arg1).q(self);
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 7; continue;
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).i();
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataEndTagOpen;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 7; continue;
                case 6:
                    arg2 = "<!";
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    arg2 = api.org.jsoup.parser.TokeniserState.ScriptDataEscapeStart;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                case 7:
                    return;
            }
        }
    }
}
