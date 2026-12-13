package p568kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.z, reason: use source file name */
/* JADX INFO: compiled from: PropertyReference0Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    public Object get() {
        return getGetter().call(new Object[0]);
    }
}
