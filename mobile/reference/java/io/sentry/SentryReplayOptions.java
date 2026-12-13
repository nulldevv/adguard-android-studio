package io.sentry;

import androidx.work.WorkRequest;
import ch.qos.logback.core.CoreConstants;
import io.sentry.util.SampleRateUtils;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.s2, reason: use source file name */
/* JADX INFO: compiled from: SentryReplayOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryReplayOptions {

    /* JADX INFO: renamed from: a */
    public Double f35772a;

    /* JADX INFO: renamed from: b */
    public Double f35773b;

    /* JADX INFO: renamed from: c */
    public Set<String> f35774c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d */
    public Set<String> f35775d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e */
    public String f35776e = null;

    /* JADX INFO: renamed from: f */
    public String f35777f = null;

    /* JADX INFO: renamed from: g */
    public a f35778g = a.MEDIUM;

    /* JADX INFO: renamed from: h */
    public int f35779h = 1;

    /* JADX INFO: renamed from: i */
    public long f35780i = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;

    /* JADX INFO: renamed from: j */
    public long f35781j = 5000;

    /* JADX INFO: renamed from: k */
    public long f35782k = CoreConstants.MILLIS_IN_ONE_HOUR;

    /* JADX INFO: renamed from: io.sentry.s2$a */
    /* JADX INFO: compiled from: SentryReplayOptions.java */
    public enum a {
        LOW(0.8f, 50000),
        MEDIUM(1.0f, 75000),
        HIGH(1.0f, 100000);

        public final int bitRate;
        public final float sizeScale;

        a(float f10, int i10) {
            this.sizeScale = f10;
            this.bitRate = i10;
        }
    }

    public SentryReplayOptions(boolean z9) {
        if (z9) {
            return;
        }
        m32530q(true);
        m32529p(true);
        this.f35774c.add("android.webkit.WebView");
        this.f35774c.add("android.widget.VideoView");
        this.f35774c.add("androidx.media3.ui.PlayerView");
        this.f35774c.add("com.google.android.exoplayer2.ui.PlayerView");
        this.f35774c.add("com.google.android.exoplayer2.ui.StyledPlayerView");
    }

    /* JADX INFO: renamed from: a */
    public void m32514a(String str) {
        this.f35774c.add(str);
    }

    /* JADX INFO: renamed from: b */
    public void m32515b(String str) {
        this.f35775d.add(str);
    }

    /* JADX INFO: renamed from: c */
    public long m32516c() {
        return this.f35780i;
    }

    /* JADX INFO: renamed from: d */
    public int m32517d() {
        return this.f35779h;
    }

    /* JADX INFO: renamed from: e */
    public Set<String> m32518e() {
        return this.f35774c;
    }

    /* JADX INFO: renamed from: f */
    public String m32519f() {
        return this.f35776e;
    }

    /* JADX INFO: renamed from: g */
    public Double m32520g() {
        return this.f35773b;
    }

    /* JADX INFO: renamed from: h */
    public a m32521h() {
        return this.f35778g;
    }

    /* JADX INFO: renamed from: i */
    public long m32522i() {
        return this.f35782k;
    }

    /* JADX INFO: renamed from: j */
    public Double m32523j() {
        return this.f35772a;
    }

    /* JADX INFO: renamed from: k */
    public long m32524k() {
        return this.f35781j;
    }

    /* JADX INFO: renamed from: l */
    public Set<String> m32525l() {
        return this.f35775d;
    }

    /* JADX INFO: renamed from: m */
    public String m32526m() {
        return this.f35777f;
    }

    /* JADX INFO: renamed from: n */
    public boolean m32527n() {
        return m32523j() != null && m32523j().doubleValue() > 0.0d;
    }

    /* JADX INFO: renamed from: o */
    public boolean m32528o() {
        return m32520g() != null && m32520g().doubleValue() > 0.0d;
    }

    /* JADX INFO: renamed from: p */
    public void m32529p(boolean z9) {
        if (z9) {
            m32514a("android.widget.ImageView");
            this.f35775d.remove("android.widget.ImageView");
        } else {
            m32515b("android.widget.ImageView");
            this.f35774c.remove("android.widget.ImageView");
        }
    }

    /* JADX INFO: renamed from: q */
    public void m32530q(boolean z9) {
        if (z9) {
            m32514a("android.widget.TextView");
            this.f35775d.remove("android.widget.TextView");
        } else {
            m32515b("android.widget.TextView");
            this.f35774c.remove("android.widget.TextView");
        }
    }

    /* JADX INFO: renamed from: r */
    public void m32531r(Double d10) {
        if (SampleRateUtils.m32767c(d10)) {
            this.f35773b = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    /* JADX INFO: renamed from: s */
    public void m32532s(Double d10) {
        if (SampleRateUtils.m32767c(d10)) {
            this.f35772a = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }
}
