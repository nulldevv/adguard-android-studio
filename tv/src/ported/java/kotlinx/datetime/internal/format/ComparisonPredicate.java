package kotlinx.datetime.internal.format;

/** Predicate.kt */
public final class ComparisonPredicate implements kotlinx.datetime.internal.format.Predicate {
    private final Object expectedValue;
    private final kotlin.jvm.functions.Function1 getter;

    public ComparisonPredicate(Object object, kotlin.jvm.functions.Function1 getter) {
        kotlin.jvm.internal.p.f((Object) getter, "getter");
        this.expectedValue = object;
        this.getter = getter;
    }

    public boolean test(Object object) {
        kotlin.jvm.functions.Function1 function1 = this.getter;
        Object object2 = function1.invoke(object);
        Object object3 = this.expectedValue;
        return kotlin.jvm.internal.p.a(object2, object3);
    }
}
