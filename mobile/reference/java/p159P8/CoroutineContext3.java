package p159P8;

import ch.qos.logback.core.joran.action.Action;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P8.L0, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"LP8/L0;", "Lj7/g$b;", "Lj7/g$c;", "<init>", "()V", "getKey", "()Lj7/g$c;", Action.KEY_ATTRIBUTE, "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class CoroutineContext3 implements CoroutineContext4.b, CoroutineContext4.c<CoroutineContext3> {

    /* JADX INFO: renamed from: e */
    public static final CoroutineContext3 f8475e = new CoroutineContext3();

    @Override // p378j7.CoroutineContext4
    public <R> R fold(R r10, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
        return (R) CoroutineContext4.b.a.m33166a(this, r10, function2);
    }

    @Override // p378j7.CoroutineContext4.b, p378j7.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> cVar) {
        return (E) CoroutineContext4.b.a.m33167b(this, cVar);
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> cVar) {
        return CoroutineContext4.b.a.m33168c(this, cVar);
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 coroutineContext4) {
        return CoroutineContext4.b.a.m33169d(this, coroutineContext4);
    }

    @Override // p378j7.CoroutineContext4.b
    public CoroutineContext4.c<?> getKey() {
        return this;
    }
}
