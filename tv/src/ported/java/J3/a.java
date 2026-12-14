package J3;

/** NotificationBuilderPackager.kt */
public final class a {
    public static final J3.a$a p;
    public static final java.util.concurrent.atomic.AtomicInteger q;
    public final android.content.Context a;
    public final P3.c b;
    public int c;
    public e4.b d;
    public e4.b e;
    public e4.b f;
    public e4.a g;
    public boolean h;
    public androidx.core.app.NotificationCompat$Style i;
    public String j;
    public android.graphics.Bitmap k;
    public boolean l;
    public boolean m;
    public K3.b n;
    public final java.util.ArrayList o;

    static {
        J3.a$a item = new J3.a$a((kotlin.jvm.internal.h) null);
        p = item;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        q = atomicInteger;
    }

    public a(android.content.Context context, P3.c channelInfo) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) channelInfo, "channelInfo");
        this.a = context;
        this.b = channelInfo;
        e4.b item = new e4.b(context);
        this.d = item;
        e4.b item2 = new e4.b(context);
        this.e = item2;
        e4.b item3 = new e4.b(context);
        this.f = item3;
        android.content.Context context2 = context.getApplicationContext();
        kotlin.jvm.internal.p.e((Object) context2, "getApplicationContext(...)");
        e4.a item4 = new e4.a(context2);
        this.g = item4;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.o = arrayList;
    }

    public static final java.util.ArrayList a(J3.a item) {
        return item.o;
    }

    public static final P3.c b(J3.a item) {
        return item.b;
    }

    public static final K3.b c(J3.a item) {
        return item.n;
    }

    public static final void d(J3.a item, m6.n item2, android.content.Intent intent) {
        item.s(item2, intent);
    }

    public final void e(K3.c pendingIntentReceiver, kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.f((Object) pendingIntentReceiver, "pendingIntentReceiver");
        kotlin.jvm.internal.p.f((Object) block, "block");
        java.util.ArrayList arrayList = this.o;
        android.content.Context context = this.a;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = J3.a.q;
        int value = atomicInteger.getAndIncrement();
        K3.a item = new K3.a(context, pendingIntentReceiver, value);
        android.content.Context context2 = this.a;
        block.invoke((Object) item, (Object) context2);
        arrayList.add((Object) item);
    }

    public final boolean f() {
        return this.m;
    }

    public final String g() {
        return this.j;
    }

    public final e4.a h() {
        return this.g;
    }

    public final android.graphics.Bitmap i() {
        return this.k;
    }

    public final e4.b j() {
        return this.d;
    }

    public final boolean k() {
        return this.h;
    }

    public final boolean l() {
        return this.l;
    }

    public final int m() {
        return this.c;
    }

    public final androidx.core.app.NotificationCompat$Style n() {
        return this.i;
    }

    public final e4.b o() {
        return this.f;
    }

    public final e4.b p() {
        return this.e;
    }

    public final void q(K3.c pendingIntentReceiver, kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.f((Object) pendingIntentReceiver, "pendingIntentReceiver");
        kotlin.jvm.internal.p.f((Object) block, "block");
        java.util.concurrent.atomic.AtomicInteger atomicInteger = J3.a.q;
        int value = atomicInteger.getAndIncrement();
        K3.b item = new K3.b(pendingIntentReceiver, value);
        android.content.Context context = this.a;
        block.invoke((Object) item, (Object) context);
        this.n = item;
    }

    public final kotlin.jvm.functions.Function1 r(m6.n cancelOnTapExtra) {
        kotlin.jvm.internal.p.f((Object) cancelOnTapExtra, "cancelOnTapExtra");
        J3.a$b item = new J3.a$b(this, cancelOnTapExtra);
        return item;
    }

    public final void s(m6.n item, android.content.Intent intent) {
        boolean flag = this.m;
        if (flag) {
            if (intent == null) {
                return;
            }
            Object object = item.c();
            String text = (String) object;
            Object object2 = item.d();
            Number number = (Number) object2;
            int value = number.intValue();
            intent.putExtra(text, value);
            return;
        }
    }

    public final void t(boolean flag) {
        this.m = flag;
    }

    public final void u(android.graphics.Bitmap bitmap) {
        this.k = bitmap;
    }

    public final void v(boolean flag) {
        this.h = flag;
    }

    public final void w(int value) {
        this.c = value;
    }

    public final void x(androidx.core.app.NotificationCompat$Style style) {
        this.i = style;
    }
}
