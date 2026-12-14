package androidx.room;

/** AmbiguousColumnResolver.kt */
final class AmbiguousColumnResolver$resolve$4 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final kotlin.jvm.internal.G $bestSolution;

    public AmbiguousColumnResolver$resolve$4(kotlin.jvm.internal.G item) {
        super(1);
        this.$bestSolution = item;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        androidx.room.AmbiguousColumnResolver$Solution$Companion companion = androidx.room.AmbiguousColumnResolver$Solution.Companion;
        androidx.room.AmbiguousColumnResolver$Solution solution = companion.build(it);
        kotlin.jvm.internal.G item = this.$bestSolution;
        Object object = item.e;
        androidx.room.AmbiguousColumnResolver$Solution solution2 = (androidx.room.AmbiguousColumnResolver$Solution) object;
        int value = solution.compareTo(solution2);
        if (value >= 0) {
            return;
        }
        kotlin.jvm.internal.G item2 = this.$bestSolution;
        item2.e = solution;
    }
}
