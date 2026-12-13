package p568kotlin.jvm.internal;

import p008A7.KCallable;
import p008A7.KProperty2;
import p008A7.KProperty5;

/* JADX INFO: renamed from: kotlin.jvm.internal.s, reason: use source file name */
/* JADX INFO: compiled from: MutablePropertyReference0.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements KProperty2 {
    public MutablePropertyReference0() {
    }

    @Override // p568kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m34219e(this);
    }

    @Override // p008A7.KProperty5
    public Object getDelegate() {
        return ((KProperty2) getReflected()).getDelegate();
    }

    @Override // p488t7.InterfaceC10177a
    public Object invoke() {
        return get();
    }

    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // p008A7.KProperty4
    public KProperty5.a getGetter() {
        return ((KProperty2) getReflected()).getGetter();
    }

    @Override // p008A7.KProperty
    public KProperty2.a getSetter() {
        return ((KProperty2) getReflected()).getSetter();
    }

    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
