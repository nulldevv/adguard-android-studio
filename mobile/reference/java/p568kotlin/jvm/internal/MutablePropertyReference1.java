package p568kotlin.jvm.internal;

import p008A7.KCallable;
import p008A7.KProperty3;
import p008A7.KProperty6;

/* JADX INFO: renamed from: kotlin.jvm.internal.u, reason: use source file name */
/* JADX INFO: compiled from: MutablePropertyReference1.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements KProperty3 {
    public MutablePropertyReference1() {
    }

    @Override // p568kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m34220f(this);
    }

    @Override // p008A7.KProperty6
    public Object getDelegate(Object obj) {
        return ((KProperty3) getReflected()).getDelegate(obj);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // p008A7.KProperty4
    public KProperty6.a getGetter() {
        return ((KProperty3) getReflected()).getGetter();
    }

    @Override // p008A7.KProperty
    public KProperty3.a getSetter() {
        return ((KProperty3) getReflected()).getSetter();
    }

    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
