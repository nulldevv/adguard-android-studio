package lowered.androidx.constraintlayout.core.parser;

/** CLParser.java (androidx.constraintlayout.core.parser.CLParser$TYPE) */
public final class CLParser$TYPE {
    /** [Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object ARRAY;
    /** Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object KEY;
    /** Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object NUMBER;
    /** Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object OBJECT;
    /** Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object STRING;
    /** Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object TOKEN;
    /** Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object UNKNOWN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.$allocate();
        o1 = "UNKNOWN";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.parser.CLParser$TYPE) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.parser.CLParser$TYPE.UNKNOWN = o0;
        o1 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.$allocate();
        o2 = "OBJECT";
        i3 = 1;
        ((api.androidx.constraintlayout.core.parser.CLParser$TYPE) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.parser.CLParser$TYPE.OBJECT = o1;
        o2 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.$allocate();
        o3 = "ARRAY";
        i4 = 2;
        ((api.androidx.constraintlayout.core.parser.CLParser$TYPE) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.parser.CLParser$TYPE.ARRAY = o2;
        o3 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.$allocate();
        o4 = "NUMBER";
        i5 = 3;
        ((api.androidx.constraintlayout.core.parser.CLParser$TYPE) o3).$init(o4, i5);
        api.androidx.constraintlayout.core.parser.CLParser$TYPE.NUMBER = o3;
        o4 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.$allocate();
        o5 = "STRING";
        i6 = 4;
        ((api.androidx.constraintlayout.core.parser.CLParser$TYPE) o4).$init(o5, i6);
        api.androidx.constraintlayout.core.parser.CLParser$TYPE.STRING = o4;
        o5 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.$allocate();
        o6 = "KEY";
        i7 = 5;
        ((api.androidx.constraintlayout.core.parser.CLParser$TYPE) o5).$init(o6, i7);
        api.androidx.constraintlayout.core.parser.CLParser$TYPE.KEY = o5;
        o6 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.$allocate();
        o7 = "TOKEN";
        i8 = 6;
        ((api.androidx.constraintlayout.core.parser.CLParser$TYPE) o6).$init(o7, i8);
        api.androidx.constraintlayout.core.parser.CLParser$TYPE.TOKEN = o6;
        o0 = new api.androidx.constraintlayout.core.parser.CLParser$TYPE[] {(api.androidx.constraintlayout.core.parser.CLParser$TYPE) o0, (api.androidx.constraintlayout.core.parser.CLParser$TYPE) o1, (api.androidx.constraintlayout.core.parser.CLParser$TYPE) o2, (api.androidx.constraintlayout.core.parser.CLParser$TYPE) o3, (api.androidx.constraintlayout.core.parser.CLParser$TYPE) o4, (api.androidx.constraintlayout.core.parser.CLParser$TYPE) o5, (api.androidx.constraintlayout.core.parser.CLParser$TYPE) o6};
        api.androidx.constraintlayout.core.parser.CLParser$TYPE.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.parser.CLParser$TYPE.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/parser/CLParser$TYPE; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_parser_CLParser$TYPE$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLParser$TYPE[].class);
        return o0;
    }
}
