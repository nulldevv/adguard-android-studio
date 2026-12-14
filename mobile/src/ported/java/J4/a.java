package J4;

/** NotificationBuilderPackager.kt */
public final class a {
    public static final J4.a$a p;
    public static final java.util.concurrent.atomic.AtomicInteger q;
    public final android.content.Context a;
    public final S4.c b;
    public int c;
    public i5.c d;
    public i5.c e;
    public i5.c f;
    public i5.a g;
    public boolean h;
    public androidx.core.app.NotificationCompat$Style i;
    public String j;
    public android.graphics.Bitmap k;
    public boolean l;
    public boolean m;
    public K4.b n;
    public final java.util.ArrayList o;

    static {
        J4.a$a item = new J4.a$a((kotlin.jvm.internal.h) null);
        p = item;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        q = atomicInteger;
    }

    public a(android.content.Context context, S4.c channelInfo) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) channelInfo, "channelInfo");
        this.a = context;
        this.b = channelInfo;
        i5.c item = new i5.c(context);
        this.d = item;
        i5.c item2 = new i5.c(context);
        this.e = item2;
        i5.c item3 = new i5.c(context);
        this.f = item3;
        android.content.Context context2 = context.getApplicationContext();
        kotlin.jvm.internal.p.f((Object) context2, "getApplicationContext(...)");
        i5.a item4 = new i5.a(context2);
        this.g = item4;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.o = arrayList;
    }

    public static final java.util.ArrayList a(J4.a item) {
        return item.o;
    }

    public static final S4.c b(J4.a item) {
        return item.b;
    }

    public static final K4.b c(J4.a item) {
        return item.n;
    }

    public static final void d(J4.a item, e7.n item2, android.content.Intent intent) {
        item.s(item2, intent);
    }

    public final void e(K4.c pendingIntentReceiver, kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.g((Object) pendingIntentReceiver, "pendingIntentReceiver");
        kotlin.jvm.internal.p.g((Object) block, "block");
        java.util.ArrayList arrayList = this.o;
        android.content.Context context = this.a;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = J4.a.q;
        int value = atomicInteger.getAndIncrement();
        K4.a item = new K4.a(context, pendingIntentReceiver, value);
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

    public final i5.a h() {
        return this.g;
    }

    public final android.graphics.Bitmap i() {
        return this.k;
    }

    public final i5.c j() {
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

    public final i5.c o() {
        return this.f;
    }

    public final i5.c p() {
        return this.e;
    }

    public final void q(K4.c pendingIntentReceiver, kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.g((Object) pendingIntentReceiver, "pendingIntentReceiver");
        kotlin.jvm.internal.p.g((Object) block, "block");
        java.util.concurrent.atomic.AtomicInteger atomicInteger = J4.a.q;
        int value = atomicInteger.getAndIncrement();
        K4.b item = new K4.b(pendingIntentReceiver, value);
        android.content.Context context = this.a;
        block.invoke((Object) item, (Object) context);
        this.n = item;
    }

    public final kotlin.jvm.functions.Function1 r(e7.n cancelOnTapExtra) {
        kotlin.jvm.internal.p.g((Object) cancelOnTapExtra, "cancelOnTapExtra");
        J4.a$b item = new J4.a$b(this, cancelOnTapExtra);
        return item;
    }

    public final void s(e7.n item, android.content.Intent intent) {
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
