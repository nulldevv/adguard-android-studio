package x6;

/** NetworkObserver.kt */
public final class b {
    public final android.content.Context a;
    public final java.util.List b;
    public x6.a c;
    public android.net.ConnectivityManager.NetworkCallback d;

    public b(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = context;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.b = arrayList;
    }

    public final void a() {
        android.net.ConnectivityManager.NetworkCallback networkCallback = this.d;
        if (networkCallback != null) {
            android.content.Context context = this.a;
            Object object = context.getSystemService("connectivity");
            kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type android.net.ConnectivityManager");
            android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) object;
            connectivityManager.unregisterNetworkCallback(networkCallback);
            java.util.List list = this.b;
            list.clear();
            this.d = null;
            return;
        }
    }

    public final void b(android.content.Context context) {
        x6.b$b item = new x6.b$b(this);
        this.d = item;
        Object object = context.getSystemService("connectivity");
        kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type android.net.ConnectivityManager");
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) object;
        connectivityManager.registerDefaultNetworkCallback((android.net.ConnectivityManager.NetworkCallback) item);
    }

    public final java.util.List c() {
        return this.b;
    }

    public final void d() {
        android.content.Context context = this.a;
        this.b(context);
    }
}
