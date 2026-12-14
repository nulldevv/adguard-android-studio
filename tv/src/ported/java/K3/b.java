package K3;

/** PendingIntentPackager.kt */
public class b {
    public static final K3.b$a e;
    public static final F2.n f;
    public final K3.c a;
    public final int b;
    public int c;
    public android.content.Intent d;

    static {
        K3.b$a item = new K3.b$a((kotlin.jvm.internal.h) null);
        e = item;
        F2.q item2 = F2.q.a;
        Class type = K3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        f = item3;
    }

    public b(K3.c pendingIntentReceiver, int value) {
        kotlin.jvm.internal.p.f((Object) pendingIntentReceiver, "pendingIntentReceiver");
        this.a = pendingIntentReceiver;
        this.b = value;
    }

    public static final F2.n a() {
        return K3.b.f;
    }

    public static final K3.c b(K3.b item) {
        return item.a;
    }

    public static final int c(K3.b item) {
        return item.b;
    }

    public final int d() {
        return this.c;
    }

    public final android.content.Intent e() {
        return this.d;
    }

    public final kotlin.jvm.functions.Function1 f() {
        android.content.Intent intent = this.d;
        if (intent == null) {
            return null;
        }
        K3.b$b item = new K3.b$b(this, intent);
        return item;
    }

    public final void g(int value) {
        this.c = value;
    }

    public final void h(android.content.Intent intent) {
        this.d = intent;
    }
}
