package p003A2;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.k, reason: use source file name */
/* JADX INFO: compiled from: EnumExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a;\u0010\u0005\u001a\u00020\u0004\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002\"\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"", "E", "", "values", "", "a", "(Ljava/lang/Enum;[Ljava/lang/Enum;)Z", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class EnumExtensions {
    /* JADX INFO: renamed from: a */
    public static final <E extends Enum<E>> boolean m91a(Enum<E> r9, E... values) {
        Intrinsics.m19859f(r9, "<this>");
        Intrinsics.m19859f(values, "values");
        for (E e9 : values) {
            if (Intrinsics.m19854a(r9, e9)) {
                return true;
            }
        }
        return false;
    }
}
