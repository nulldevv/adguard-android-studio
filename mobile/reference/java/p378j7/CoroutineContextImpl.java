package p378j7;

import ch.qos.logback.core.joran.action.Action;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j7.a, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lj7/a;", "Lj7/g$b;", "Lj7/g$c;", Action.KEY_ATTRIBUTE, "<init>", "(Lj7/g$c;)V", "Lj7/g$c;", "getKey", "()Lj7/g$c;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class CoroutineContextImpl implements CoroutineContext4.b {
    private final CoroutineContext4.c<?> key;

    public CoroutineContextImpl(CoroutineContext4.c<?> key) {
        Intrinsics3.m34267g(key, "key");
        this.key = key;
    }

    @Override // p378j7.CoroutineContext4
    public <R> R fold(R r10, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
        return (R) CoroutineContext4.b.a.m33166a(this, r10, function2);
    }

    @Override // p378j7.CoroutineContext4.b, p378j7.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> cVar) {
        return (E) CoroutineContext4.b.a.m33167b(this, cVar);
    }

    @Override // p378j7.CoroutineContext4.b
    public CoroutineContext4.c<?> getKey() {
        return this.key;
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> cVar) {
        return CoroutineContext4.b.a.m33168c(this, cVar);
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 coroutineContext4) {
        return CoroutineContext4.b.a.m33169d(this, coroutineContext4);
    }
}
