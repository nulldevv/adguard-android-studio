package p334f7;

import java.util.Collections;
import java.util.Set;
import p345g7.SetBuilder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.W, reason: use source file name */
/* JADX INFO: compiled from: SetsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0006\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"T", "element", "", "c", "(Ljava/lang/Object;)Ljava/util/Set;", "E", "", "b", "()Ljava/util/Set;", "builder", "a", "(Ljava/util/Set;)Ljava/util/Set;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/SetsKt")
public class SetsJVM {
    /* JADX INFO: renamed from: a */
    public static <E> Set<E> m28318a(Set<E> builder) {
        Intrinsics3.m34267g(builder, "builder");
        return ((SetBuilder) builder).m29188b();
    }

    /* JADX INFO: renamed from: b */
    public static <E> Set<E> m28319b() {
        return new SetBuilder();
    }

    /* JADX INFO: renamed from: c */
    public static <T> Set<T> m28320c(T t10) {
        Set<T> setSingleton = Collections.singleton(t10);
        Intrinsics3.m34266f(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
