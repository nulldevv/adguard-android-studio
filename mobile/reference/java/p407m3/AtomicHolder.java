package p407m3;

import p323e7.Unit;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: m3.b, reason: use source file name */
/* JADX INFO: compiled from: AtomicHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\b\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R$\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\t\u0010\u0005¨\u0006\f"}, m34209d2 = {"Lm3/b;", "T", "", "value", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "_value", "b", "sync", "()Ljava/lang/Object;", "platform_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AtomicHolder<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public T _value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object sync = new Object();

    public AtomicHolder(T t10) {
        this._value = t10;
    }

    /* JADX INFO: renamed from: a */
    public final T m34994a() {
        T t10;
        synchronized (this.sync) {
            t10 = this._value;
        }
        return t10;
    }

    /* JADX INFO: renamed from: b */
    public final void m34995b(T t10) {
        synchronized (this.sync) {
            this._value = t10;
            Unit unit = Unit.f31232a;
        }
    }
}
