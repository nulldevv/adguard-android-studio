package p209U8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p159P8.ThreadContextElement2;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U8.K, reason: use source file name and from toString */
/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\b2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0016\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010\u0015*\u00020\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m34209d2 = {"LU8/K;", "T", "LP8/G0;", "value", "Ljava/lang/ThreadLocal;", "threadLocal", "<init>", "(Ljava/lang/Object;Ljava/lang/ThreadLocal;)V", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "p", "(Lj7/g;)Ljava/lang/Object;", "oldState", "Le7/E;", "s0", "(Lj7/g;Ljava/lang/Object;)V", "Lj7/g$c;", Action.KEY_ATTRIBUTE, "minusKey", "(Lj7/g$c;)Lj7/g;", "Lj7/g$b;", "E", "get", "(Lj7/g$c;)Lj7/g$b;", "", "toString", "()Ljava/lang/String;", "e", "Ljava/lang/Object;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/ThreadLocal;", "j", "Lj7/g$c;", "getKey", "()Lj7/g$c;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ThreadLocal<T> implements ThreadContextElement2<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final T value;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final java.lang.ThreadLocal<T> threadLocal;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final CoroutineContext4.c<?> key;

    public ThreadLocal(T t10, java.lang.ThreadLocal<T> threadLocal) {
        this.value = t10;
        this.threadLocal = threadLocal;
        this.key = new ThreadLocalKey(threadLocal);
    }

    @Override // p378j7.CoroutineContext4
    public <R> R fold(R r10, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
        return (R) ThreadContextElement2.a.m9843a(this, r10, function2);
    }

    @Override // p378j7.CoroutineContext4.b, p378j7.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> key) {
        if (!Intrinsics3.m34262b(getKey(), key)) {
            return null;
        }
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // p378j7.CoroutineContext4.b
    public CoroutineContext4.c<?> getKey() {
        return this.key;
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> key) {
        return Intrinsics3.m34262b(getKey(), key) ? CoroutineContextImpl4.f36107e : this;
    }

    @Override // p159P8.ThreadContextElement2
    /* JADX INFO: renamed from: p */
    public T mo9841p(CoroutineContext4 context) {
        T t10 = this.threadLocal.get();
        this.threadLocal.set(this.value);
        return t10;
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 coroutineContext4) {
        return ThreadContextElement2.a.m9844b(this, coroutineContext4);
    }

    @Override // p159P8.ThreadContextElement2
    /* JADX INFO: renamed from: s0 */
    public void mo9842s0(CoroutineContext4 context, T oldState) {
        this.threadLocal.set(oldState);
    }

    public String toString() {
        return "ThreadLocal(value=" + this.value + ", threadLocal = " + this.threadLocal + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
