package p334f7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.X, reason: use source file name */
/* JADX INFO: compiled from: Sets.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a7\u0010\f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\nj\b\u0012\u0004\u0012\u00028\u0000`\u000b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"T", "", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/Set;", "", "elements", IntegerTokenConverter.CONVERTER_KEY, "([Ljava/lang/Object;)Ljava/util/Set;", "", "g", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "e", "([Ljava/lang/Object;)Ljava/util/HashSet;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "f", "([Ljava/lang/Object;)Ljava/util/LinkedHashSet;", "h", "(Ljava/util/Set;)Ljava/util/Set;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/SetsKt")
public class Sets2 extends SetsJVM {
    /* JADX INFO: renamed from: d */
    public static <T> Set<T> m28321d() {
        return Sets.f31889e;
    }

    /* JADX INFO: renamed from: e */
    public static <T> HashSet<T> m28322e(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return (HashSet) _Arrays.m28510r0(elements, new HashSet(MapsJVM.m28274d(elements.length)));
    }

    /* JADX INFO: renamed from: f */
    public static <T> LinkedHashSet<T> m28323f(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return (LinkedHashSet) _Arrays.m28510r0(elements, new LinkedHashSet(MapsJVM.m28274d(elements.length)));
    }

    /* JADX INFO: renamed from: g */
    public static <T> Set<T> m28324g(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return (Set) _Arrays.m28510r0(elements, new LinkedHashSet(MapsJVM.m28274d(elements.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final <T> Set<T> m28325h(Set<? extends T> set) {
        Intrinsics3.m34267g(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : SetsJVM.m28320c(set.iterator().next());
        }
        return m28321d();
    }

    /* JADX INFO: renamed from: i */
    public static <T> Set<T> m28326i(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return elements.length > 0 ? _Arrays.m28475L0(elements) : m28321d();
    }
}
