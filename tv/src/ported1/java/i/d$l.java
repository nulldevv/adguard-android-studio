package i;

/** ApplicationUpdateManager.kt */
public final class d$l extends G2.b {
    public final q2.d a;
    public final java.util.concurrent.CountDownLatch b;
    public final i.d c;
    public final java.io.File d;
    public final String e;

    public d$l(q2.d item, java.util.concurrent.CountDownLatch countDownLatch, i.d item2, java.io.File file, String text) {
        super();
        this.a = item;
        this.b = countDownLatch;
        this.c = item2;
        this.d = file;
        this.e = text;
    }

    public void a(int value) {
        F2.n item = i.d.S1();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("APK downloading progress: ");
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        item.debug(text);
        q2.d item2 = this.a;
        i.a$c item3 = new i.a$c(value);
        item2.g((Object) item3);
    }

    public void b(S2.f state) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        int[] array = i.d$l$a.a;
        int value = ((Enum) state).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return;
        }
        if (value2 == 2) {
            F2.n item = i.d.S1();
            S2.f$a item2 = state.getCause();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("APK downloading was canceled by cause: ");
            stringBuilder.append((Object) item2);
            String text = stringBuilder.toString();
            item.info(text);
            q2.d item3 = this.a;
            i.a$b$a item4 = i.a$b$a.Canceled;
            i.a$b item5 = new i.a$b(item4);
            item3.g((Object) item5);
            java.util.concurrent.CountDownLatch countDownLatch = this.b;
            countDownLatch.countDown();
            return;
        }
        if (value2 != 3) {
            m6.l item6 = new m6.l();
            throw item6;
        }
        q2.d item7 = this.a;
        i.d item8 = this.c;
        java.io.File file = this.d;
        String text2 = this.e;
        i.a item9 = i.d.V1(item8, file, text2);
        item7.g((Object) item9);
        java.util.concurrent.CountDownLatch countDownLatch2 = this.b;
        countDownLatch2.countDown();
    }
}
