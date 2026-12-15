package lowered.u6;

/** EnumEntries.kt (u6.b) */
public final class EnumEntries$b {

    /** a([Ljava/lang/Enum;)Lu6/a; */
    public static Object a(Object entries) throws Throwable {
        Object o0 = null;
        o0 = "entries";
        api.kotlin.jvm.internal.Intrinsics.f(entries, o0);
        o0 = api.u6.EnumEntries$c.$allocate();
        ((api.u6.EnumEntries$c) o0).$init(entries);
        return o0;
    }
}
