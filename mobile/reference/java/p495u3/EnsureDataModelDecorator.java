package p495u3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p407m3.Future;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u3.e, reason: use source file name */
/* JADX INFO: compiled from: EnsureDataModelDecorator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJI\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\b\b\u0001\u0010\u000b*\u00020\u00012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\b\b\u0001\u0010\u000b*\u00020\u00012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J%\u0010\u0012\u001a\u00028\u00002\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00028\u00002\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0013JI\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0016\"\b\b\u0001\u0010\u000b*\u00020\u00012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\"\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"Lu3/e;", "", "T", "Lu3/d;", "base", "Lkotlin/Function1;", "initializer", "<init>", "(Lu3/d;Lkotlin/jvm/functions/Function1;)V", "get", "()Ljava/lang/Object;", "R", "calculate", "convert", "Lu3/f;", "b", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu3/f;", "f", "c", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", DateTokenConverter.CONVERTER_KEY, "update", "Lm3/s;", "e", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm3/s;", "a", "Le7/E;", "g", "()V", "Lu3/d;", "Lkotlin/jvm/functions/Function1;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EnsureDataModelDecorator<T> implements DataModel<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DataModel<T> base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<T, T> initializer;

    /* JADX WARN: Multi-variable type inference failed */
    public EnsureDataModelDecorator(DataModel<T> base, Function1<? super T, ? extends T> initializer) {
        Intrinsics3.m34267g(base, "base");
        Intrinsics3.m34267g(initializer, "initializer");
        this.base = base;
        this.initializer = initializer;
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: a */
    public T mo38312a(Function1<? super T, ? extends T> update) {
        Intrinsics3.m34267g(update, "update");
        m38325g();
        return this.base.mo38312a(update);
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: b */
    public <R> RequestedData<R> mo38313b(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends R> convert) {
        Intrinsics3.m34267g(calculate, "calculate");
        Intrinsics3.m34267g(convert, "convert");
        return this.base.mo38313b(calculate, convert);
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: c */
    public T mo38314c(Function1<? super T, ? extends T> calculate) {
        Intrinsics3.m34267g(calculate, "calculate");
        return this.base.mo38314c(calculate);
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: d */
    public T mo38315d(Function1<? super T, ? extends T> calculate) {
        Intrinsics3.m34267g(calculate, "calculate");
        return this.base.mo38315d(calculate);
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: e */
    public <R> Future<R> mo38316e(Function1<? super T, ? extends T> update, Function1<? super T, ? extends R> convert) {
        Intrinsics3.m34267g(update, "update");
        Intrinsics3.m34267g(convert, "convert");
        m38325g();
        return this.base.mo38316e(update, convert);
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: f */
    public <R> RequestedData<R> mo38317f(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends R> convert) {
        Intrinsics3.m34267g(calculate, "calculate");
        Intrinsics3.m34267g(convert, "convert");
        return this.base.mo38317f(calculate, convert);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: g */
    public final void m38325g() {
        if (this.base.get() == null) {
            this.base.mo38314c((Function1<? super T, ? extends T>) this.initializer);
        }
    }

    @Override // p495u3.DataModel
    public T get() {
        return this.base.get();
    }
}
