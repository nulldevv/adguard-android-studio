package lowered.j8;

/** LinkReferenceDefinitionParser.java (j8.o$b) */
public final class LinkReferenceDefinitionParser$b {
    /** [Lj8/o$b; */
    public static Object[] $VALUES;
    /** Lj8/o$b; */
    public static Object DESTINATION;
    /** Lj8/o$b; */
    public static Object LABEL;
    /** Lj8/o$b; */
    public static Object PARAGRAPH;
    /** Lj8/o$b; */
    public static Object START_DEFINITION;
    /** Lj8/o$b; */
    public static Object START_TITLE;
    /** Lj8/o$b; */
    public static Object TITLE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.j8.LinkReferenceDefinitionParser$b.$allocate();
        o1 = "START_DEFINITION";
        i2 = 0;
        o2 = null;
        ((api.j8.LinkReferenceDefinitionParser$b) o0).$init(o1, i2);
        api.j8.LinkReferenceDefinitionParser$b.START_DEFINITION = o0;
        o1 = api.j8.LinkReferenceDefinitionParser$b.$allocate();
        o2 = "LABEL";
        i3 = 1;
        ((api.j8.LinkReferenceDefinitionParser$b) o1).$init(o2, i3);
        api.j8.LinkReferenceDefinitionParser$b.LABEL = o1;
        o2 = api.j8.LinkReferenceDefinitionParser$b.$allocate();
        o3 = "DESTINATION";
        i4 = 2;
        ((api.j8.LinkReferenceDefinitionParser$b) o2).$init(o3, i4);
        api.j8.LinkReferenceDefinitionParser$b.DESTINATION = o2;
        o3 = api.j8.LinkReferenceDefinitionParser$b.$allocate();
        o4 = "START_TITLE";
        i5 = 3;
        ((api.j8.LinkReferenceDefinitionParser$b) o3).$init(o4, i5);
        api.j8.LinkReferenceDefinitionParser$b.START_TITLE = o3;
        o4 = api.j8.LinkReferenceDefinitionParser$b.$allocate();
        o5 = "TITLE";
        i6 = 4;
        ((api.j8.LinkReferenceDefinitionParser$b) o4).$init(o5, i6);
        api.j8.LinkReferenceDefinitionParser$b.TITLE = o4;
        o5 = api.j8.LinkReferenceDefinitionParser$b.$allocate();
        o6 = "PARAGRAPH";
        i7 = 5;
        ((api.j8.LinkReferenceDefinitionParser$b) o5).$init(o6, i7);
        api.j8.LinkReferenceDefinitionParser$b.PARAGRAPH = o5;
        o0 = new api.j8.LinkReferenceDefinitionParser$b[] {(api.j8.LinkReferenceDefinitionParser$b) o0, (api.j8.LinkReferenceDefinitionParser$b) o1, (api.j8.LinkReferenceDefinitionParser$b) o2, (api.j8.LinkReferenceDefinitionParser$b) o3, (api.j8.LinkReferenceDefinitionParser$b) o4, (api.j8.LinkReferenceDefinitionParser$b) o5};
        api.j8.LinkReferenceDefinitionParser$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lj8/o$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.j8.LinkReferenceDefinitionParser$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.j8.LinkReferenceDefinitionParser$b.class);
        return arg1;
    }

    /** values()[Lj8/o$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.j8.LinkReferenceDefinitionParser$b.$VALUES;
        o0 = ((api.arrays.api_j8_o$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.j8.LinkReferenceDefinitionParser$b[].class);
        return o0;
    }
}
