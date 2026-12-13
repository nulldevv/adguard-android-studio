package p323e7;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.q, reason: use source file name */
/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0002\u0018\u0000 \u001a*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004:\u0001\u001bB\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0019\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m34209d2 = {"Le7/q;", "T", "Le7/g;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Lkotlin/Function0;", "initializer", "<init>", "(Lt7/a;)V", "", "isInitialized", "()Z", "", "toString", "()Ljava/lang/String;", "e", "Lt7/a;", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "_value", "j", "final", "getValue", "()Ljava/lang/Object;", "value", "k", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LazyJVM2<T> implements Lazy5<T>, Serializable {

    /* JADX INFO: renamed from: l */
    public static final AtomicReferenceFieldUpdater<LazyJVM2<?>, Object> f31249l = AtomicReferenceFieldUpdater.newUpdater(LazyJVM2.class, Object.class, IntegerTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public volatile InterfaceC10177a<? extends T> initializer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public volatile Object _value;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Object final;

    public LazyJVM2(InterfaceC10177a<? extends T> initializer) {
        Intrinsics3.m34267g(initializer, "initializer");
        this.initializer = initializer;
        Lazy2 lazy2 = Lazy2.f31226a;
        this._value = lazy2;
        this.final = lazy2;
    }

    @Override // p323e7.Lazy5
    public T getValue() {
        T t10 = (T) this._value;
        Lazy2 lazy2 = Lazy2.f31226a;
        if (t10 != lazy2) {
            return t10;
        }
        InterfaceC10177a<? extends T> interfaceC10177a = this.initializer;
        if (interfaceC10177a != null) {
            T tInvoke = interfaceC10177a.invoke();
            if (C3056a.m14866a(f31249l, this, lazy2, tInvoke)) {
                this.initializer = null;
                return tInvoke;
            }
        }
        return (T) this._value;
    }

    @Override // p323e7.Lazy5
    public boolean isInitialized() {
        return this._value != Lazy2.f31226a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
