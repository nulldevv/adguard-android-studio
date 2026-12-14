package p2;

/** DefaultThreading.android.kt */
public final class l$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final p2.l$g e;

    static {
        p2.l$g item = new p2.l$g();
        e = item;
    }

    public l$g() {
        super(1);
    }

    public final Boolean a(java.lang.ref.WeakReference it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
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
