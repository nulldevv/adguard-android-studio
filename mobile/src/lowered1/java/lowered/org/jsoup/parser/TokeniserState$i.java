package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l$i) */
public final class TokeniserState$i {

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
        o0 = api.org.jsoup.parser.TokeniserState.ScriptDataEndTagName;
        o1 = api.org.jsoup.parser.TokeniserState.ScriptData;
        api.org.jsoup.parser.TokeniserState.access$400(arg1, arg2, o0, o1);
        return;
    }
}
