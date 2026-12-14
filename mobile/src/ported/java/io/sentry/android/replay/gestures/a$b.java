package io.sentry.android.replay.gestures;

/** GestureRecorder.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;

    public a$b(android.view.View view) {
        super(1);
        this.e = view;
    }

    public final Boolean a(java.lang.ref.WeakReference it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = ((java.lang.ref.Reference) it).get();
        android.view.View view = this.e;
        boolean flag = kotlin.jvm.internal.p.b(object, (Object) view);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) object;
        Boolean item = this.a(weakReference);
        return item;
    }
}
