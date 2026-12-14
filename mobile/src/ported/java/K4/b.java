package K4;

/** PendingIntentPackager.kt */
public class b {
    public static final K4.b$a e;
    public static final C3.n f;
    public final K4.c a;
    public final int b;
    public int c;
    public android.content.Intent d;

    static {
        K4.b$a item = new K4.b$a((kotlin.jvm.internal.h) null);
        e = item;
        C3.q item2 = C3.q.a;
        Class type = K4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        f = item3;
    }

    public b(K4.c pendingIntentReceiver, int value) {
        kotlin.jvm.internal.p.g((Object) pendingIntentReceiver, "pendingIntentReceiver");
        this.a = pendingIntentReceiver;
        this.b = value;
    }

    public static final C3.n a() {
        return K4.b.f;
    }

    public static final K4.c b(K4.b item) {
        return item.a;
    }

    public static final int c(K4.b item) {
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
        K4.b$b item = new K4.b$b(this, intent);
        return item;
    }

    public final void g(int value) {
        this.c = value;
    }

    public final void h(android.content.Intent intent) {
        this.d = intent;
    }
}
