package C5;

/** WeakHolder.android.kt */
public class c {
    public java.lang.ref.WeakReference a;

    public c() {
        this((Object) null, 1, (kotlin.jvm.internal.h) null);
    }

    public c(Object object) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference(object);
        this.a = weakReference;
    }

    public c(Object object, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? null : object));
    }

    public final Object a() {
        java.lang.ref.WeakReference weakReference = this.a;
        return ((java.lang.ref.Reference) weakReference).get();
    }

    public final void b(Object object) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference(object);
        this.a = weakReference;
    }
}
