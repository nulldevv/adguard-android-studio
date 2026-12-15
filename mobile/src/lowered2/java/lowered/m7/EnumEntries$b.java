package lowered.m7;

/** EnumEntries.kt (m7.b) */
public final class EnumEntries$b {

    /** a([Ljava/lang/Enum;)Lm7/a; */
    public static Object a(Object entries) throws Throwable {
        Object o0 = null;
        o0 = "entries";
        api.kotlin.jvm.internal.Intrinsics.g(entries, o0);
        o0 = api.m7.EnumEntries$c.$allocate();
        ((api.m7.EnumEntries$c) o0).$init(entries);
        return o0;
    }
}
