package p114M5;

import com.squareup.wire.WireEnum;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M5.e, reason: use source file name */
/* JADX INFO: compiled from: InternalJvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\"'\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m19802d2 = {"Lcom/squareup/wire/z;", "E", "Ljava/lang/Class;", "a", "(Ljava/lang/Class;)Lcom/squareup/wire/z;", "identityOrNull", "wire-runtime"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "com/squareup/wire/internal/Internal")
public final /* synthetic */ class InternalJvm {
    /* JADX INFO: renamed from: a */
    public static final <E extends WireEnum> E m4157a(Class<E> cls) {
        E e9;
        Intrinsics.m19859f(cls, "<this>");
        E[] enumConstants = cls.getEnumConstants();
        Intrinsics.m19858e(enumConstants, "getEnumConstants(...)");
        int length = enumConstants.length;
        for (int i9 = 0; i9 < length; i9++) {
            e9 = enumConstants[i9];
            E e10 = e9;
            Intrinsics.m19857d(e10, "null cannot be cast to non-null type com.squareup.wire.WireEnum");
            if (e10.getValue() == 0) {
                return e9;
            }
        }
        e9 = null;
        return e9;
    }
}
