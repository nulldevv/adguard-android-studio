package p323e7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.r, reason: use source file name */
/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B!\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0019\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"Le7/r;", "T", "Le7/g;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Lkotlin/Function0;", "initializer", "", "lock", "<init>", "(Lt7/a;Ljava/lang/Object;)V", "", "isInitialized", "()Z", "", "toString", "()Ljava/lang/String;", "e", "Lt7/a;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "_value", "j", "getValue", "()Ljava/lang/Object;", "value", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LazyJVM3<T> implements Lazy5<T>, Serializable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public InterfaceC10177a<? extends T> initializer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public volatile Object _value;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Object lock;

    public LazyJVM3(InterfaceC10177a<? extends T> initializer, Object obj) {
        Intrinsics3.m34267g(initializer, "initializer");
        this.initializer = initializer;
        this._value = Lazy2.f31226a;
        this.lock = obj == null ? this : obj;
    }

    @Override // p323e7.Lazy5
    public T getValue() {
        T tInvoke;
        T t10 = (T) this._value;
        Lazy2 lazy2 = Lazy2.f31226a;
        if (t10 != lazy2) {
            return t10;
        }
        synchronized (this.lock) {
            tInvoke = (T) this._value;
            if (tInvoke == lazy2) {
                InterfaceC10177a<? extends T> interfaceC10177a = this.initializer;
                Intrinsics3.m34264d(interfaceC10177a);
                tInvoke = interfaceC10177a.invoke();
                this._value = tInvoke;
                this.initializer = null;
            }
        }
        return tInvoke;
    }

    @Override // p323e7.Lazy5
    public boolean isInitialized() {
        return this._value != Lazy2.f31226a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ LazyJVM3(InterfaceC10177a interfaceC10177a, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC10177a, (i10 & 2) != 0 ? null : obj);
    }
}
