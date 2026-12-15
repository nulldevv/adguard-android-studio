package lowered.org.jsoup.parser;

/** Token.java (org.jsoup.parser.i$j) */
public final class Token$j {
    /** [Lorg/jsoup/parser/i$j; */
    public static Object[] $VALUES;
    /** Lorg/jsoup/parser/i$j; */
    public static Object Character;
    /** Lorg/jsoup/parser/i$j; */
    public static Object Comment;
    /** Lorg/jsoup/parser/i$j; */
    public static Object Doctype;
    /** Lorg/jsoup/parser/i$j; */
    public static Object EOF;
    /** Lorg/jsoup/parser/i$j; */
    public static Object EndTag;
    /** Lorg/jsoup/parser/i$j; */
    public static Object StartTag;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.org.jsoup.parser.Token$j.$allocate();
        o1 = "Doctype";
        i2 = 0;
        o2 = null;
        ((api.org.jsoup.parser.Token$j) o0).$init(o1, i2);
        api.org.jsoup.parser.Token$j.Doctype = o0;
        o1 = api.org.jsoup.parser.Token$j.$allocate();
        o2 = "StartTag";
        i3 = 1;
        ((api.org.jsoup.parser.Token$j) o1).$init(o2, i3);
        api.org.jsoup.parser.Token$j.StartTag = o1;
        o2 = api.org.jsoup.parser.Token$j.$allocate();
        o3 = "EndTag";
        i4 = 2;
        ((api.org.jsoup.parser.Token$j) o2).$init(o3, i4);
        api.org.jsoup.parser.Token$j.EndTag = o2;
        o3 = api.org.jsoup.parser.Token$j.$allocate();
        o4 = "Comment";
        i5 = 3;
        ((api.org.jsoup.parser.Token$j) o3).$init(o4, i5);
        api.org.jsoup.parser.Token$j.Comment = o3;
        o4 = api.org.jsoup.parser.Token$j.$allocate();
        o5 = "Character";
        i6 = 4;
        ((api.org.jsoup.parser.Token$j) o4).$init(o5, i6);
        api.org.jsoup.parser.Token$j.Character = o4;
        o5 = api.org.jsoup.parser.Token$j.$allocate();
        o6 = "EOF";
        i7 = 5;
        ((api.org.jsoup.parser.Token$j) o5).$init(o6, i7);
        api.org.jsoup.parser.Token$j.EOF = o5;
        o0 = new api.org.jsoup.parser.Token$j[] {(api.org.jsoup.parser.Token$j) o0, (api.org.jsoup.parser.Token$j) o1, (api.org.jsoup.parser.Token$j) o2, (api.org.jsoup.parser.Token$j) o3, (api.org.jsoup.parser.Token$j) o4, (api.org.jsoup.parser.Token$j) o5};
        api.org.jsoup.parser.Token$j.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lorg/jsoup/parser/i$j; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.Token$j.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.org.jsoup.parser.Token$j.class);
        return arg1;
    }

    /** values()[Lorg/jsoup/parser/i$j; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.Token$j.$VALUES;
        o0 = ((api.arrays.api_org_jsoup_parser_i$j$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.org.jsoup.parser.Token$j[].class);
        return o0;
    }
}
