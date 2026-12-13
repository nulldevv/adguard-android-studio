package p376m6;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.q, reason: use source file name */
/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0002\u0018\u0000 \u001a*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004:\u0001\u001bB\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0019\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m19802d2 = {"Lm6/q;", "T", "Lm6/g;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Lkotlin/Function0;", "initializer", "<init>", "(LB6/a;)V", "", "isInitialized", "()Z", "", "toString", "()Ljava/lang/String;", "e", "LB6/a;", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "_value", "j", "final", "getValue", "()Ljava/lang/Object;", "value", "k", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LazyJVM2<T> implements Lazy5<T>, Serializable {

    /* JADX INFO: renamed from: l */
    public static final AtomicReferenceFieldUpdater<LazyJVM2<?>, Object> f18568l = AtomicReferenceFieldUpdater.newUpdater(LazyJVM2.class, Object.class, IntegerTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public volatile InterfaceC0107a<? extends T> initializer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public volatile Object _value;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Object final;

    public LazyJVM2(InterfaceC0107a<? extends T> initializer) {
        Intrinsics.m19859f(initializer, "initializer");
        this.initializer = initializer;
        Lazy2 lazy2 = Lazy2.f18545a;
        this._value = lazy2;
        this.final = lazy2;
    }

    @Override // p376m6.Lazy5
    public T getValue() {
        T t9 = (T) this._value;
        Lazy2 lazy2 = Lazy2.f18545a;
        if (t9 != lazy2) {
            return t9;
        }
        InterfaceC0107a<? extends T> interfaceC0107a = this.initializer;
        if (interfaceC0107a != null) {
            T tInvoke = interfaceC0107a.invoke();
            if (C2335a.m9216a(f18568l, this, lazy2, tInvoke)) {
                this.initializer = null;
                return tInvoke;
            }
        }
        return (T) this._value;
    }

    @Override // p376m6.Lazy5
    public boolean isInitialized() {
        return this._value != Lazy2.f18545a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
