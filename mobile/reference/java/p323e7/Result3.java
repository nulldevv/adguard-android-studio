package p323e7;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.p, reason: use source file name */
/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"", "exception", "", "a", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "Le7/o;", "Le7/E;", "b", "(Ljava/lang/Object;)V", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Result3 {
    /* JADX INFO: renamed from: a */
    public static final Object m27672a(Throwable exception) {
        Intrinsics3.m34267g(exception, "exception");
        return new Result2.Failure(exception);
    }

    /* JADX INFO: renamed from: b */
    public static final void m27673b(Object obj) throws Throwable {
        if (obj instanceof Result2.Failure) {
            throw ((Result2.Failure) obj).exception;
        }
    }
}
