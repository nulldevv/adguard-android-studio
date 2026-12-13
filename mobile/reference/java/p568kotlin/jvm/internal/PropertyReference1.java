package p568kotlin.jvm.internal;

import p008A7.KCallable;
import p008A7.KProperty6;

/* JADX INFO: renamed from: kotlin.jvm.internal.A, reason: use source file name */
/* JADX INFO: compiled from: PropertyReference1.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PropertyReference1 extends PropertyReference implements KProperty6 {
    public PropertyReference1() {
    }

    @Override // p568kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m34222h(this);
    }

    @Override // p008A7.KProperty6
    public Object getDelegate(Object obj) {
        return ((KProperty6) getReflected()).getDelegate(obj);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // p008A7.KProperty4
    public KProperty6.a getGetter() {
        return ((KProperty6) getReflected()).getGetter();
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
