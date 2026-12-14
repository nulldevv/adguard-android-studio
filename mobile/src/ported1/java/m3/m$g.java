package m3;

/** DefaultThreading.android.kt */
public final class m$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final m3.m$g e;

    static {
        m3.m$g item = new m3.m$g();
        e = item;
    }

    public m$g() {
        super(1);
    }

    public final Boolean a(java.lang.ref.WeakReference it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = ((java.lang.ref.Reference) it).get();
        if (object != null) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) object;
        Boolean item = this.a(weakReference);
        return item;
    }
}
