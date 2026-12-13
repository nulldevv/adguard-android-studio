package p522kotlin.jvm.internal;

import p079I6.KCallable;
import p079I6.KProperty2;
import p079I6.KProperty5;

/* JADX INFO: renamed from: kotlin.jvm.internal.s, reason: use source file name */
/* JADX INFO: compiled from: MutablePropertyReference0.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements KProperty2 {
    public MutablePropertyReference0() {
    }

    @Override // p522kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m19812e(this);
    }

    @Override // p079I6.KProperty5
    public Object getDelegate() {
        return ((KProperty2) getReflected()).getDelegate();
    }

    @Override // p016B6.InterfaceC0107a
    public Object invoke() {
        return get();
    }

    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // p079I6.KProperty4
    public KProperty5.a getGetter() {
        return ((KProperty2) getReflected()).getGetter();
    }

    @Override // p079I6.KProperty
    public KProperty2.a getSetter() {
        return ((KProperty2) getReflected()).getSetter();
    }

    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, i9);
    }
}
