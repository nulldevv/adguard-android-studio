package p482x2;

import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x2.e, reason: use source file name */
/* JADX INFO: compiled from: EnsureDataModelDecorator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00028\u00002\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\"\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lx2/e;", "", "T", "Lx2/d;", "base", "Lkotlin/Function1;", "initializer", "<init>", "(Lx2/d;Lkotlin/jvm/functions/Function1;)V", "get", "()Ljava/lang/Object;", "calculate", "b", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "update", "a", "Lm6/E;", "c", "()V", "Lx2/d;", "Lkotlin/jvm/functions/Function1;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EnsureDataModelDecorator<T> implements DataModel<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DataModel<T> base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<T, T> initializer;

    /* JADX WARN: Multi-variable type inference failed */
    public EnsureDataModelDecorator(DataModel<T> base, Function1<? super T, ? extends T> initializer) {
        Intrinsics.m19859f(base, "base");
        Intrinsics.m19859f(initializer, "initializer");
        this.base = base;
        this.initializer = initializer;
    }

    @Override // p482x2.DataModel
    /* JADX INFO: renamed from: a */
    public T mo25729a(Function1<? super T, ? extends T> update) {
        Intrinsics.m19859f(update, "update");
        m25741c();
        return this.base.mo25729a(update);
    }

    @Override // p482x2.DataModel
    /* JADX INFO: renamed from: b */
    public T mo25730b(Function1<? super T, ? extends T> calculate) {
        Intrinsics.m19859f(calculate, "calculate");
        return this.base.mo25730b(calculate);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: c */
    public final void m25741c() {
        if (this.base.get() == null) {
            this.base.mo25730b((Function1<? super T, ? extends T>) this.initializer);
        }
    }

    @Override // p482x2.DataModel
    public T get() {
        return this.base.get();
    }
}
