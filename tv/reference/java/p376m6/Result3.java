package p376m6;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.p, reason: use source file name */
/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"", "exception", "", "a", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "Lm6/o;", "Lm6/E;", "b", "(Ljava/lang/Object;)V", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Result3 {
    /* JADX INFO: renamed from: a */
    public static final Object m21616a(Throwable exception) {
        Intrinsics.m19859f(exception, "exception");
        return new Result2.Failure(exception);
    }

    /* JADX INFO: renamed from: b */
    public static final void m21617b(Object obj) throws Throwable {
        if (obj instanceof Result2.Failure) {
            throw ((Result2.Failure) obj).exception;
        }
    }
}
