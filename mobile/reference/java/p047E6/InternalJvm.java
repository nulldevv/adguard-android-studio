package p047E6;

import com.squareup.wire.WireEnum;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E6.e, reason: use source file name */
/* JADX INFO: compiled from: InternalJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\"'\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"Lcom/squareup/wire/z;", "E", "Ljava/lang/Class;", "a", "(Ljava/lang/Class;)Lcom/squareup/wire/z;", "identityOrNull", "wire-runtime"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "com/squareup/wire/internal/Internal")
public final /* synthetic */ class InternalJvm {
    /* JADX INFO: renamed from: a */
    public static final <E extends WireEnum> E m2956a(Class<E> cls) {
        E e10;
        Intrinsics3.m34267g(cls, "<this>");
        E[] enumConstants = cls.getEnumConstants();
        Intrinsics3.m34266f(enumConstants, "getEnumConstants(...)");
        int length = enumConstants.length;
        for (int i10 = 0; i10 < length; i10++) {
            e10 = enumConstants[i10];
            E e11 = e10;
            Intrinsics3.m34265e(e11, "null cannot be cast to non-null type com.squareup.wire.WireEnum");
            if (e11.getValue() == 0) {
                return e10;
            }
        }
        e10 = null;
        return e10;
    }
}
