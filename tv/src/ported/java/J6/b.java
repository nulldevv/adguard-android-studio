package J6;

/** exceptions.kt */
public final class b extends Exception {
    public b(IllegalAccessException cause) {
        super("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", (Throwable) cause);
        kotlin.jvm.internal.p.f((Object) cause, "cause");
    }
}
