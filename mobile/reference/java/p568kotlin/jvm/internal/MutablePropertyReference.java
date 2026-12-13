package p568kotlin.jvm.internal;

import p008A7.KProperty;

/* JADX INFO: renamed from: kotlin.jvm.internal.w, reason: use source file name */
/* JADX INFO: compiled from: MutablePropertyReference.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MutablePropertyReference extends PropertyReference implements KProperty {
    public MutablePropertyReference() {
    }

    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
