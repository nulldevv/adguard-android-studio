package p568kotlin.jvm.internal;

import p008A7.KCallable;
import p008A7.KProperty5;

/* JADX INFO: renamed from: kotlin.jvm.internal.y, reason: use source file name */
/* JADX INFO: compiled from: PropertyReference0.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PropertyReference0 extends PropertyReference implements KProperty5 {
    public PropertyReference0() {
    }

    @Override // p568kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m34221g(this);
    }

    @Override // p488t7.InterfaceC10177a
    public Object invoke() {
        return get();
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // p008A7.KProperty4
    public KProperty5.a getGetter() {
        return ((KProperty5) getReflected()).getGetter();
    }
}
