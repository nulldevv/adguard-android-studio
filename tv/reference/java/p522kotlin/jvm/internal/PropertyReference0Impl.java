package p522kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.z, reason: use source file name */
/* JADX INFO: compiled from: PropertyReference0Impl.java */
/* JADX INFO: loaded from: classes2.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, i9);
    }

    public Object get() {
        return getGetter().call(new Object[0]);
    }
}
