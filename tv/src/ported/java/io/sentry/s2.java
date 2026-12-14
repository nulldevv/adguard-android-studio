package io.sentry;

/** SentryReplayOptions.java */
public final class s2 {
    public Double a;
    public Double b;
    public java.util.Set c;
    public java.util.Set d;
    public String e;
    public String f;
    public io.sentry.s2$a g;
    public int h;
    public long i;
    public long j;
    public long k;

    public s2(boolean flag) {
        java.util.concurrent.CopyOnWriteArraySet copyOnWriteArraySet = new java.util.concurrent.CopyOnWriteArraySet();
        this.c = copyOnWriteArraySet;
        java.util.concurrent.CopyOnWriteArraySet copyOnWriteArraySet2 = new java.util.concurrent.CopyOnWriteArraySet();
        this.d = copyOnWriteArraySet2;
        this.e = null;
        this.f = null;
        io.sentry.s2$a item = io.sentry.s2$a.MEDIUM;
        this.g = item;
        this.h = 1;
        this.i = 30000L;
        this.j = 5000L;
        this.k = 3600000L;
        if (flag) {
            return;
        }
        this.q(true);
        this.p(true);
        java.util.Set set = this.c;
        set.add((Object) "android.webkit.WebView");
        java.util.Set set2 = this.c;
        set2.add((Object) "android.widget.VideoView");
        java.util.Set set3 = this.c;
        set3.add((Object) "androidx.media3.ui.PlayerView");
        java.util.Set set4 = this.c;
        set4.add((Object) "com.google.android.exoplayer2.ui.PlayerView");
        java.util.Set set5 = this.c;
        set5.add((Object) "com.google.android.exoplayer2.ui.StyledPlayerView");
    }

    public void a(String text) {
        java.util.Set set = this.c;
        set.add((Object) text);
    }

    public void b(String text) {
        java.util.Set set = this.d;
        set.add((Object) text);
    }

    public long c() {
        return this.i;
    }

    public int d() {
        return this.h;
    }

    public java.util.Set e() {
        return this.c;
    }

    public String f() {
        return this.e;
    }

    public Double g() {
        return this.b;
    }

    public io.sentry.s2$a h() {
        return this.g;
    }

    public long i() {
        return this.k;
    }

    public Double j() {
        return this.a;
    }

    public long k() {
        return this.j;
    }

    public java.util.Set l() {
        return this.d;
    }

    public String m() {
        return this.f;
    }

    public boolean n() {
        Double item = this.j();
        if (item == null) {
            return false;
        }
        Double item2 = this.j();
        double value = item2.doubleValue();
        int value2 = (value == 0.0d ? 0 : value > 0.0d ? 1 : -1);
        if (value2 <= 0) {
            return false;
        }
        return true;
    }

    public boolean o() {
        Double item = this.g();
        if (item == null) {
            return false;
        }
        Double item2 = this.g();
        double value = item2.doubleValue();
        int value2 = (value == 0.0d ? 0 : value > 0.0d ? 1 : -1);
        if (value2 <= 0) {
            return false;
        }
        return true;
    }

    public void p(boolean flag) {
        if (!flag) {
            this.b("android.widget.ImageView");
            java.util.Set set = this.c;
            set.remove((Object) "android.widget.ImageView");
            return;
        }
        this.a("android.widget.ImageView");
        java.util.Set set2 = this.d;
        set2.remove((Object) "android.widget.ImageView");
    }

    public void q(boolean flag) {
        if (!flag) {
            this.b("android.widget.TextView");
            java.util.Set set = this.c;
            set.remove((Object) "android.widget.TextView");
            return;
        }
        this.a("android.widget.TextView");
        java.util.Set set2 = this.d;
        set2.remove((Object) "android.widget.TextView");
    }

    public void r(Double item) {
        boolean flag = io.sentry.util.t.c(item);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The value ");
            stringBuilder.append((Object) item);
            stringBuilder.append(" is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        this.b = item;
    }

    public void s(Double item) {
        boolean flag = io.sentry.util.t.c(item);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The value ");
            stringBuilder.append((Object) item);
            stringBuilder.append(" is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        this.a = item;
    }
}
