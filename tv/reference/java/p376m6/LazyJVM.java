package p376m6;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.i, reason: use source file name */
/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"T", "Lkotlin/Function0;", "initializer", "Lm6/g;", "a", "(LB6/a;)Lm6/g;", "Lm6/k;", "mode", "b", "(Lm6/k;LB6/a;)Lm6/g;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/LazyKt")
public class LazyJVM {

    /* JADX INFO: renamed from: m6.i$a */
    /* JADX INFO: compiled from: LazyJVM.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18562a;

        static {
            int[] iArr = new int[Lazy7.values().length];
            try {
                iArr[Lazy7.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lazy7.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lazy7.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18562a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> Lazy5<T> m21605a(InterfaceC0107a<? extends T> initializer) {
        Intrinsics.m19859f(initializer, "initializer");
        return new LazyJVM3(initializer, null, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static <T> Lazy5<T> m21606b(Lazy7 mode, InterfaceC0107a<? extends T> initializer) {
        Intrinsics.m19859f(mode, "mode");
        Intrinsics.m19859f(initializer, "initializer");
        int i9 = a.f18562a[mode.ordinal()];
        if (i9 == 1) {
            return new LazyJVM3(initializer, null, 2, null);
        }
        if (i9 == 2) {
            return new LazyJVM2(initializer);
        }
        if (i9 == 3) {
            return new Lazy3(initializer);
        }
        throw new NoWhenBranchMatchedException();
    }
}
