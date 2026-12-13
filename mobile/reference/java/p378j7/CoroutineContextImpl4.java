package p378j7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.io.Serializable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j7.h, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\n\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00028\u00002\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u00012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lj7/h;", "Lj7/g;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "Lj7/g$b;", "E", "Lj7/g$c;", Action.KEY_ATTRIBUTE, "get", "(Lj7/g$c;)Lj7/g$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", CoreConstants.CONTEXT_SCOPE_VALUE, "plus", "(Lj7/g;)Lj7/g;", "minusKey", "(Lj7/g$c;)Lj7/g;", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CoroutineContextImpl4 implements CoroutineContext4, Serializable {

    /* JADX INFO: renamed from: e */
    public static final CoroutineContextImpl4 f36107e = new CoroutineContextImpl4();

    @Override // p378j7.CoroutineContext4
    public <R> R fold(R initial, Function2<? super R, ? super CoroutineContext4.b, ? extends R> operation) {
        Intrinsics3.m34267g(operation, "operation");
        return initial;
    }

    @Override // p378j7.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> key) {
        Intrinsics3.m34267g(key, "key");
        return this;
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 context) {
        Intrinsics3.m34267g(context, "context");
        return context;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
