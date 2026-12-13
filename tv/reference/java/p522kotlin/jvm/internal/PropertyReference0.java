package p522kotlin.jvm.internal;

import p079I6.KCallable;
import p079I6.KProperty5;

/* JADX INFO: renamed from: kotlin.jvm.internal.y, reason: use source file name */
/* JADX INFO: compiled from: PropertyReference0.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference0 extends PropertyReference implements KProperty5 {
    public PropertyReference0() {
    }

    @Override // p522kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m19814g(this);
    }

    @Override // p016B6.InterfaceC0107a
    public Object invoke() {
        return get();
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, i9);
    }

    @Override // p079I6.KProperty4
    public KProperty5.a getGetter() {
        return ((KProperty5) getReflected()).getGetter();
    }
}
