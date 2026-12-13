package p530x5;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.e, reason: use source file name */
/* JADX INFO: compiled from: Countable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, m34209d2 = {"Lx5/e;", "", "", "getCode", "()I", "code", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Countable {

    /* JADX INFO: renamed from: x5.e$a */
    /* JADX INFO: compiled from: Countable.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lx5/e$a;", "Lx5/e;", "T", "", "Lkotlin/Function0;", "", "valuesSupplier", "<init>", "(Lt7/a;)V", "", "code", "", "customWarnMessageIfNotFound", "ofOrNull", "(ILjava/lang/String;)Lx5/e;", "Lt7/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a<T extends Countable> {
        private final InterfaceC10177a<T[]> valuesSupplier;

        public a(InterfaceC10177a<T[]> valuesSupplier) {
            Intrinsics3.m34267g(valuesSupplier, "valuesSupplier");
            this.valuesSupplier = valuesSupplier;
        }

        public static /* synthetic */ Countable ofOrNull$default(a aVar, int i10, String str, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ofOrNull");
            }
            if ((i11 & 2) != 0) {
                str = null;
            }
            return aVar.ofOrNull(i10, str);
        }

        public final T ofOrNull(int code, String customWarnMessageIfNotFound) {
            for (T t10 : this.valuesSupplier.invoke()) {
                if (t10.getCode() == code) {
                    return t10;
                }
            }
            if (customWarnMessageIfNotFound == null) {
                return null;
            }
            System.out.println((Object) customWarnMessageIfNotFound);
            return null;
        }
    }

    int getCode();
}
