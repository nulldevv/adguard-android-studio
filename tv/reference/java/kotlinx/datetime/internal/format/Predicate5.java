package kotlinx.datetime.internal.format;

import java.util.List;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.PredicateKt, reason: use source file name */
/* JADX INFO: compiled from: Predicate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a(\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0004H\u0000¨\u0006\u0005"}, m19802d2 = {"conjunctionPredicate", "Lkotlinx/datetime/internal/format/Predicate;", "T", "predicates", "", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class Predicate5 {
    public static final <T> Predicate<T> conjunctionPredicate(List<? extends Predicate<? super T>> predicates) {
        Intrinsics.m19859f(predicates, "predicates");
        if (predicates.isEmpty()) {
            return Predicate6.INSTANCE;
        }
        return predicates.size() == 1 ? (Predicate) _Collections.m21887M0(predicates) : new Predicate4(predicates);
    }
}
