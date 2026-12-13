package p106L6;

import p376m6.Result2;
import p376m6.Result3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.b, reason: use source file name */
/* JADX INFO: compiled from: CacheByClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "LL6/a;", "a", "(Lkotlin/jvm/functions/Function1;)LL6/a;", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class CacheByClass2 {
    static {
        Object objM21612a;
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM21612a = Result2.m21612a(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM21612a = Result2.m21612a(Result3.m21616a(th));
        }
        if (Result2.m21615d(objM21612a)) {
            objM21612a = Boolean.TRUE;
        }
        Object objM21612a2 = Result2.m21612a(objM21612a);
        Boolean bool = Boolean.FALSE;
        if (Result2.m21614c(objM21612a2)) {
            objM21612a2 = bool;
        }
        ((Boolean) objM21612a2).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static final <V> CacheByClass<V> m3787a(Function1<? super Class<?>, ? extends V> compute) {
        Intrinsics.m19859f(compute, "compute");
        return new CacheByClass3(compute);
    }
}
