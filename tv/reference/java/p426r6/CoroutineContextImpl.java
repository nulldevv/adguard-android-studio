package p426r6;

import ch.qos.logback.core.joran.action.Action;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r6.a, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lr6/a;", "Lr6/g$b;", "Lr6/g$c;", Action.KEY_ATTRIBUTE, "<init>", "(Lr6/g$c;)V", "Lr6/g$c;", "getKey", "()Lr6/g$c;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class CoroutineContextImpl implements CoroutineContext4.b {
    private final CoroutineContext4.c<?> key;

    public CoroutineContextImpl(CoroutineContext4.c<?> key) {
        Intrinsics.m19859f(key, "key");
        this.key = key;
    }

    @Override // p426r6.CoroutineContext4
    public <R> R fold(R r9, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
        return (R) CoroutineContext4.b.a.m23785a(this, r9, function2);
    }

    @Override // p426r6.CoroutineContext4.b, p426r6.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> cVar) {
        return (E) CoroutineContext4.b.a.m23786b(this, cVar);
    }

    @Override // p426r6.CoroutineContext4.b
    public CoroutineContext4.c<?> getKey() {
        return this.key;
    }

    @Override // p426r6.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> cVar) {
        return CoroutineContext4.b.a.m23787c(this, cVar);
    }

    @Override // p426r6.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 coroutineContext4) {
        return CoroutineContext4.b.a.m23788d(this, coroutineContext4);
    }
}
