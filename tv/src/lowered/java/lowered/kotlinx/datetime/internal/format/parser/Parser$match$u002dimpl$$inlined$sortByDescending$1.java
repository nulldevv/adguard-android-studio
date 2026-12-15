package lowered.kotlinx.datetime.internal.format.parser;

/** Comparisons.kt (kotlinx.datetime.internal.format.parser.Parser$match-impl$$inlined$sortByDescending$1) */
public final class Parser$match$u002dimpl$$inlined$sortByDescending$1 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** compare(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int compare(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.parser.ParseError.class);
        iA2 = ((api.kotlinx.datetime.internal.format.parser.ParseError) arg2).getPosition();
        arg2 = api.java.lang.Integer.valueOf(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.format.parser.ParseError.class);
        iA1 = ((api.kotlinx.datetime.internal.format.parser.ParseError) arg1).getPosition();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        iA1 = api.q6.a.d(arg2, arg1);
        return iA1;
    }
}
