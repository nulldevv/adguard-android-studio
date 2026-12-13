package p528x3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.k, reason: use source file name */
/* JADX INFO: compiled from: EnumExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a;\u0010\u0005\u001a\u00020\u0004\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002\"\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"", "E", "", "values", "", "a", "(Ljava/lang/Enum;[Ljava/lang/Enum;)Z", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class EnumExtensions {
    /* JADX INFO: renamed from: a */
    public static final <E extends Enum<E>> boolean m39821a(Enum<E> r10, E... values) {
        Intrinsics3.m34267g(r10, "<this>");
        Intrinsics3.m34267g(values, "values");
        for (E e10 : values) {
            if (Intrinsics3.m34262b(r10, e10)) {
                return true;
            }
        }
        return false;
    }
}
