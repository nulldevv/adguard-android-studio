package p444t4;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.e, reason: use source file name */
/* JADX INFO: compiled from: Countable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, m19802d2 = {"Lt4/e;", "", "", "getCode", "()I", "code", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface Countable {

    /* JADX INFO: renamed from: t4.e$a */
    /* JADX INFO: compiled from: Countable.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lt4/e$a;", "Lt4/e;", "T", "", "Lkotlin/Function0;", "", "valuesSupplier", "<init>", "(LB6/a;)V", "", "code", "", "customWarnMessageIfNotFound", "ofOrNull", "(ILjava/lang/String;)Lt4/e;", "LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class a<T extends Countable> {
        private final InterfaceC0107a<T[]> valuesSupplier;

        public a(InterfaceC0107a<T[]> valuesSupplier) {
            Intrinsics.m19859f(valuesSupplier, "valuesSupplier");
            this.valuesSupplier = valuesSupplier;
        }

        public static /* synthetic */ Countable ofOrNull$default(a aVar, int i9, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ofOrNull");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            return aVar.ofOrNull(i9, str);
        }

        public final T ofOrNull(int code, String customWarnMessageIfNotFound) {
            for (T t9 : this.valuesSupplier.invoke()) {
                if (t9.getCode() == code) {
                    return t9;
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
