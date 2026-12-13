package p038D7;

import p323e7.Result2;
import p323e7.Result3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D7.b, reason: use source file name */
/* JADX INFO: compiled from: CacheByClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "LD7/a;", "a", "(Lkotlin/jvm/functions/Function1;)LD7/a;", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class CacheByClass2 {
    static {
        Object objM27668a;
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Result3.m27672a(th));
        }
        if (Result2.m27671d(objM27668a)) {
            objM27668a = Boolean.TRUE;
        }
        Object objM27668a2 = Result2.m27668a(objM27668a);
        Boolean bool = Boolean.FALSE;
        if (Result2.m27670c(objM27668a2)) {
            objM27668a2 = bool;
        }
        ((Boolean) objM27668a2).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static final <V> CacheByClass<V> m1943a(Function1<? super Class<?>, ? extends V> compute) {
        Intrinsics3.m34267g(compute, "compute");
        return new CacheByClass3(compute);
    }
}
