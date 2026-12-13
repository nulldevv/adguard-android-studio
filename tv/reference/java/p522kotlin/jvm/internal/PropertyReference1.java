package p522kotlin.jvm.internal;

import p079I6.KCallable;
import p079I6.KProperty6;

/* JADX INFO: renamed from: kotlin.jvm.internal.A, reason: use source file name */
/* JADX INFO: compiled from: PropertyReference1.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference1 extends PropertyReference implements KProperty6 {
    public PropertyReference1() {
    }

    @Override // p522kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m19815h(this);
    }

    @Override // p079I6.KProperty6
    public Object getDelegate(Object obj) {
        return ((KProperty6) getReflected()).getDelegate(obj);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // p079I6.KProperty4
    public KProperty6.a getGetter() {
        return ((KProperty6) getReflected()).getGetter();
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, i9);
    }
}
