package p559T8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: T8.j, reason: use source file name */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J8\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\tH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000e*\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0096\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00012\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0096\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LT8/j;", "Lj7/g;", "", "e", "originalContext", "<init>", "(Ljava/lang/Throwable;Lj7/g;)V", "R", "initial", "Lkotlin/Function2;", "Lj7/g$b;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "E", "Lj7/g$c;", Action.KEY_ATTRIBUTE, "get", "(Lj7/g$c;)Lj7/g$b;", "minusKey", "(Lj7/g$c;)Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "plus", "(Lj7/g;)Lj7/g;", "Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SafeCollector implements CoroutineContext4 {
    public final Throwable e;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ CoroutineContext4 f10197i;

    public SafeCollector(Throwable th, CoroutineContext4 coroutineContext4) {
        this.e = th;
        this.f10197i = coroutineContext4;
    }

    @Override // p378j7.CoroutineContext4
    public <R> R fold(R initial, Function2<? super R, ? super CoroutineContext4.b, ? extends R> operation) {
        return (R) this.f10197i.fold(initial, operation);
    }

    @Override // p378j7.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> key) {
        return (E) this.f10197i.get(key);
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> key) {
        return this.f10197i.minusKey(key);
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 context) {
        return this.f10197i.plus(context);
    }
}
