package io.sentry.android.core;

/** CurrentActivityHolder.java */
public class X {
    public static final io.sentry.android.core.X b;
    public java.lang.ref.WeakReference a;

    static {
        io.sentry.android.core.X item = new io.sentry.android.core.X();
        b = item;
    }

    public X() {}

    public static io.sentry.android.core.X c() {
        return io.sentry.android.core.X.b;
    }

    public void a() {
        this.a = null;
    }

    public android.app.Activity b() {
        java.lang.ref.WeakReference weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        Object object = ((java.lang.ref.Reference) weakReference).get();
        return (android.app.Activity) object;
    }

    public void d(android.app.Activity activity) {
        java.lang.ref.WeakReference weakReference = this.a;
        if (weakReference == null) {
            java.lang.ref.WeakReference weakReference2 = new java.lang.ref.WeakReference((Object) activity);
            this.a = weakReference2;
            return;
        }
        Object object = ((java.lang.ref.Reference) weakReference).get();
        if (object != activity) {
            java.lang.ref.WeakReference weakReference3 = new java.lang.ref.WeakReference((Object) activity);
            this.a = weakReference3;
            return;
        }
    }
}
