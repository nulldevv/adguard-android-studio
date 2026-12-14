package kotlinx.datetime.internal.format;

/** Predicate.kt */
public final class PredicateKt {
    private PredicateKt() {}

    public static final kotlinx.datetime.internal.format.Predicate conjunctionPredicate(java.util.List predicates) {
        kotlin.jvm.internal.p.f((Object) predicates, "predicates");
        boolean flag = predicates.isEmpty();
        if (!flag) {
            int value = predicates.size();
            if (value != 1) {
                kotlinx.datetime.internal.format.ConjunctionPredicate conjunctionPredicate = new kotlinx.datetime.internal.format.ConjunctionPredicate(predicates);
                return conjunctionPredicate;
            }
            Object object = n6.q.M0(predicates);
            kotlinx.datetime.internal.format.Predicate predicate = (kotlinx.datetime.internal.format.Predicate) object;
            return predicate;
        }
        kotlinx.datetime.internal.format.Truth truth = kotlinx.datetime.internal.format.Truth.INSTANCE;
        return truth;
    }
}
