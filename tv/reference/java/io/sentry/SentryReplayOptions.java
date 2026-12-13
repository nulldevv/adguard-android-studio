package io.sentry;

import androidx.work.WorkRequest;
import ch.qos.logback.core.CoreConstants;
import io.sentry.util.SampleRateUtils;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.s2, reason: use source file name */
/* JADX INFO: compiled from: SentryReplayOptions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryReplayOptions {

    /* JADX INFO: renamed from: a */
    public Double f15920a;

    /* JADX INFO: renamed from: b */
    public Double f15921b;

    /* JADX INFO: renamed from: c */
    public Set<String> f15922c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d */
    public Set<String> f15923d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e */
    public String f15924e = null;

    /* JADX INFO: renamed from: f */
    public String f15925f = null;

    /* JADX INFO: renamed from: g */
    public a f15926g = a.MEDIUM;

    /* JADX INFO: renamed from: h */
    public int f15927h = 1;

    /* JADX INFO: renamed from: i */
    public long f15928i = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;

    /* JADX INFO: renamed from: j */
    public long f15929j = 5000;

    /* JADX INFO: renamed from: k */
    public long f15930k = CoreConstants.MILLIS_IN_ONE_HOUR;

    /* JADX INFO: renamed from: io.sentry.s2$a */
    /* JADX INFO: compiled from: SentryReplayOptions.java */
    public enum a {
        LOW(0.8f, 50000),
        MEDIUM(1.0f, 75000),
        HIGH(1.0f, 100000);

        public final int bitRate;
        public final float sizeScale;

        a(float f9, int i9) {
            this.sizeScale = f9;
            this.bitRate = i9;
        }
    }

    public SentryReplayOptions(boolean z9) {
        if (z9) {
            return;
        }
        m18350q(true);
        m18349p(true);
        this.f15922c.add("android.webkit.WebView");
        this.f15922c.add("android.widget.VideoView");
        this.f15922c.add("androidx.media3.ui.PlayerView");
        this.f15922c.add("com.google.android.exoplayer2.ui.PlayerView");
        this.f15922c.add("com.google.android.exoplayer2.ui.StyledPlayerView");
    }

    /* JADX INFO: renamed from: a */
    public void m18334a(String str) {
        this.f15922c.add(str);
    }

    /* JADX INFO: renamed from: b */
    public void m18335b(String str) {
        this.f15923d.add(str);
    }

    /* JADX INFO: renamed from: c */
    public long m18336c() {
        return this.f15928i;
    }

    /* JADX INFO: renamed from: d */
    public int m18337d() {
        return this.f15927h;
    }

    /* JADX INFO: renamed from: e */
    public Set<String> m18338e() {
        return this.f15922c;
    }

    /* JADX INFO: renamed from: f */
    public String m18339f() {
        return this.f15924e;
    }

    /* JADX INFO: renamed from: g */
    public Double m18340g() {
        return this.f15921b;
    }

    /* JADX INFO: renamed from: h */
    public a m18341h() {
        return this.f15926g;
    }

    /* JADX INFO: renamed from: i */
    public long m18342i() {
        return this.f15930k;
    }

    /* JADX INFO: renamed from: j */
    public Double m18343j() {
        return this.f15920a;
    }

    /* JADX INFO: renamed from: k */
    public long m18344k() {
        return this.f15929j;
    }

    /* JADX INFO: renamed from: l */
    public Set<String> m18345l() {
        return this.f15923d;
    }

    /* JADX INFO: renamed from: m */
    public String m18346m() {
        return this.f15925f;
    }

    /* JADX INFO: renamed from: n */
    public boolean m18347n() {
        return m18343j() != null && m18343j().doubleValue() > 0.0d;
    }

    /* JADX INFO: renamed from: o */
    public boolean m18348o() {
        return m18340g() != null && m18340g().doubleValue() > 0.0d;
    }

    /* JADX INFO: renamed from: p */
    public void m18349p(boolean z9) {
        if (z9) {
            m18334a("android.widget.ImageView");
            this.f15923d.remove("android.widget.ImageView");
        } else {
            m18335b("android.widget.ImageView");
            this.f15922c.remove("android.widget.ImageView");
        }
    }

    /* JADX INFO: renamed from: q */
    public void m18350q(boolean z9) {
        if (z9) {
            m18334a("android.widget.TextView");
            this.f15923d.remove("android.widget.TextView");
        } else {
            m18335b("android.widget.TextView");
            this.f15922c.remove("android.widget.TextView");
        }
    }

    /* JADX INFO: renamed from: r */
    public void m18351r(Double d9) {
        if (SampleRateUtils.m18587c(d9)) {
            this.f15921b = d9;
            return;
        }
        throw new IllegalArgumentException("The value " + d9 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    /* JADX INFO: renamed from: s */
    public void m18352s(Double d9) {
        if (SampleRateUtils.m18587c(d9)) {
            this.f15920a = d9;
            return;
        }
        throw new IllegalArgumentException("The value " + d9 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }
}
