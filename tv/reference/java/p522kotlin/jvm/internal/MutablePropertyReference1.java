package p522kotlin.jvm.internal;

import p079I6.KCallable;
import p079I6.KProperty3;
import p079I6.KProperty6;

/* JADX INFO: renamed from: kotlin.jvm.internal.u, reason: use source file name */
/* JADX INFO: compiled from: MutablePropertyReference1.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements KProperty3 {
    public MutablePropertyReference1() {
    }

    @Override // p522kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m19813f(this);
    }

    @Override // p079I6.KProperty6
    public Object getDelegate(Object obj) {
        return ((KProperty3) getReflected()).getDelegate(obj);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // p079I6.KProperty4
    public KProperty6.a getGetter() {
        return ((KProperty3) getReflected()).getGetter();
    }

    @Override // p079I6.KProperty
    public KProperty3.a getSetter() {
        return ((KProperty3) getReflected()).getSetter();
    }

    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, i9);
    }
}
