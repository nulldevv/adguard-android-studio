package p386n6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.X, reason: use source file name */
/* JADX INFO: compiled from: Sets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a7\u0010\f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\nj\b\u0012\u0004\u0012\u00028\u0000`\u000b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"T", "", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/Set;", "", "elements", IntegerTokenConverter.CONVERTER_KEY, "([Ljava/lang/Object;)Ljava/util/Set;", "", "g", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "e", "([Ljava/lang/Object;)Ljava/util/HashSet;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "f", "([Ljava/lang/Object;)Ljava/util/LinkedHashSet;", "h", "(Ljava/util/Set;)Ljava/util/Set;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/SetsKt")
public class Sets2 extends SetsJVM {
    /* JADX INFO: renamed from: d */
    public static <T> Set<T> m22029d() {
        return Sets.f18779e;
    }

    /* JADX INFO: renamed from: e */
    public static <T> HashSet<T> m22030e(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return (HashSet) _Arrays.m22207n0(elements, new HashSet(MapsJVM.m21982d(elements.length)));
    }

    /* JADX INFO: renamed from: f */
    public static <T> LinkedHashSet<T> m22031f(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return (LinkedHashSet) _Arrays.m22207n0(elements, new LinkedHashSet(MapsJVM.m21982d(elements.length)));
    }

    /* JADX INFO: renamed from: g */
    public static <T> Set<T> m22032g(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return (Set) _Arrays.m22207n0(elements, new LinkedHashSet(MapsJVM.m21982d(elements.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final <T> Set<T> m22033h(Set<? extends T> set) {
        Intrinsics.m19859f(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : SetsJVM.m22028c(set.iterator().next());
        }
        return m22029d();
    }

    /* JADX INFO: renamed from: i */
    public static <T> Set<T> m22034i(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return elements.length > 0 ? _Arrays.m22171G0(elements) : m22029d();
    }
}
