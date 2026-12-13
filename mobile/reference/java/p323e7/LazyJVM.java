package p323e7;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.i, reason: use source file name */
/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"T", "Lkotlin/Function0;", "initializer", "Le7/g;", "b", "(Lt7/a;)Le7/g;", "Le7/k;", "mode", "a", "(Le7/k;Lt7/a;)Le7/g;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/LazyKt")
public class LazyJVM {

    /* JADX INFO: renamed from: e7.i$a */
    /* JADX INFO: compiled from: LazyJVM.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31243a;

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
            f31243a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> Lazy5<T> m27661a(Lazy7 mode, InterfaceC10177a<? extends T> initializer) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(initializer, "initializer");
        int i10 = a.f31243a[mode.ordinal()];
        if (i10 == 1) {
            return new LazyJVM3(initializer, null, 2, null);
        }
        if (i10 == 2) {
            return new LazyJVM2(initializer);
        }
        if (i10 == 3) {
            return new Lazy3(initializer);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public static <T> Lazy5<T> m27662b(InterfaceC10177a<? extends T> initializer) {
        Intrinsics3.m34267g(initializer, "initializer");
        return new LazyJVM3(initializer, null, 2, null);
    }
}
