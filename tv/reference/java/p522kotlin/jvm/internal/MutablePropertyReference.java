package p522kotlin.jvm.internal;

import p079I6.KProperty;

/* JADX INFO: renamed from: kotlin.jvm.internal.w, reason: use source file name */
/* JADX INFO: compiled from: MutablePropertyReference.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MutablePropertyReference extends PropertyReference implements KProperty {
    public MutablePropertyReference() {
    }

    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, i9);
    }
}
