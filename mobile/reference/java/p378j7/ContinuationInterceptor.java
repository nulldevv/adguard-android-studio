package p378j7;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j7.e, reason: use source file name */
/* JADX INFO: compiled from: ContinuationInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m34209d2 = {"Lj7/e;", "Lj7/g$b;", "T", "Lj7/d;", "continuation", "interceptContinuation", "(Lj7/d;)Lj7/d;", "Le7/E;", "releaseInterceptedContinuation", "(Lj7/d;)V", "h", "b", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ContinuationInterceptor extends CoroutineContext4.b {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f36105e;

    /* JADX INFO: renamed from: j7.e$a */
    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <E extends CoroutineContext4.b> E m33160a(ContinuationInterceptor continuationInterceptor, CoroutineContext4.c<E> key) {
            Intrinsics3.m34267g(key, "key");
            if (!(key instanceof CoroutineContextImpl2)) {
                if (ContinuationInterceptor.INSTANCE != key) {
                    return null;
                }
                Intrinsics3.m34265e(continuationInterceptor, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return continuationInterceptor;
            }
            CoroutineContextImpl2 coroutineContextImpl2 = (CoroutineContextImpl2) key;
            if (!coroutineContextImpl2.m33154a(continuationInterceptor.getKey())) {
                return null;
            }
            E e10 = (E) coroutineContextImpl2.m33155b(continuationInterceptor);
            if (e10 instanceof CoroutineContext4.b) {
                return e10;
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static CoroutineContext4 m33161b(ContinuationInterceptor continuationInterceptor, CoroutineContext4.c<?> key) {
            Intrinsics3.m34267g(key, "key");
            if (!(key instanceof CoroutineContextImpl2)) {
                return ContinuationInterceptor.INSTANCE == key ? CoroutineContextImpl4.f36107e : continuationInterceptor;
            }
            CoroutineContextImpl2 coroutineContextImpl2 = (CoroutineContextImpl2) key;
            return (!coroutineContextImpl2.m33154a(continuationInterceptor.getKey()) || coroutineContextImpl2.m33155b(continuationInterceptor) == null) ? continuationInterceptor : CoroutineContextImpl4.f36107e;
        }
    }

    /* JADX INFO: renamed from: j7.e$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lj7/e$b;", "Lj7/g$c;", "Lj7/e;", "<init>", "()V", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements CoroutineContext4.c<ContinuationInterceptor> {

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ Companion f36105e = new Companion();
    }

    <T> Continuation<T> interceptContinuation(Continuation<? super T> continuation);

    void releaseInterceptedContinuation(Continuation<?> continuation);
}
