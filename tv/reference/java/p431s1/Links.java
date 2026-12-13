package p431s1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: s1.h, reason: use source file name */
/* JADX INFO: compiled from: Links.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b*\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u0004J\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010\fJ'\u0010&\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002H&¢\u0006\u0004\b(\u0010#J\u001f\u0010)\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010#J\u0017\u0010*\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b*\u0010\fJ\u000f\u0010+\u001a\u00020\u0002H&¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0002H&¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b-\u0010\u0004J\u0017\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0002H&¢\u0006\u0004\b/\u0010\fJ\u0017\u00100\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0002H&¢\u0006\u0004\b0\u0010\f¨\u00061"}, m19802d2 = {"Ls1/h;", "", "", "F", "()Ljava/lang/String;", "licenseKey", "appId", "", "cryptoPaymentAllowed", "t", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "D", "(Ljava/lang/String;)Ljava/lang/String;", "n", "s", "a", "A", "C", "z", "b", "l", IntegerTokenConverter.CONVERTER_KEY, "c", "j", "y", "u", "v", "m", "o", "G", "x", "e", "from", "channel", "B", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "w", "isPlayStoreAvailable", "E", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "r", "k", "q", "h", "p", "telemetryUrl", DateTokenConverter.CONVERTER_KEY, "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface Links {
    /* JADX INFO: renamed from: A */
    String mo15053A();

    /* JADX INFO: renamed from: B */
    String mo15054B(String from, String channel);

    /* JADX INFO: renamed from: C */
    String mo15055C();

    /* JADX INFO: renamed from: D */
    String mo15056D(String licenseKey);

    /* JADX INFO: renamed from: E */
    String mo15057E(String from, String channel, String isPlayStoreAvailable);

    /* JADX INFO: renamed from: F */
    String mo15058F();

    /* JADX INFO: renamed from: G */
    String mo15059G();

    /* JADX INFO: renamed from: a */
    String mo15060a();

    /* JADX INFO: renamed from: b */
    String mo15061b();

    /* JADX INFO: renamed from: c */
    String mo15062c();

    /* JADX INFO: renamed from: d */
    String mo15063d(String telemetryUrl);

    /* JADX INFO: renamed from: e */
    String mo15064e();

    /* JADX INFO: renamed from: f */
    String mo15065f(String telemetryUrl);

    /* JADX INFO: renamed from: g */
    String mo15066g(String appId, String from);

    /* JADX INFO: renamed from: h */
    String mo15067h();

    /* JADX INFO: renamed from: i */
    String mo15068i();

    /* JADX INFO: renamed from: j */
    String mo15069j();

    /* JADX INFO: renamed from: k */
    String mo15070k(String licenseKey);

    /* JADX INFO: renamed from: l */
    String mo15071l();

    /* JADX INFO: renamed from: m */
    String mo15072m();

    /* JADX INFO: renamed from: n */
    String mo15073n();

    /* JADX INFO: renamed from: o */
    String mo15074o();

    /* JADX INFO: renamed from: p */
    String mo15075p();

    /* JADX INFO: renamed from: q */
    String mo15076q();

    /* JADX INFO: renamed from: r */
    String mo15077r(String appId, String from);

    /* JADX INFO: renamed from: s */
    String mo15078s();

    /* JADX INFO: renamed from: t */
    String mo15079t(String licenseKey, String appId, boolean cryptoPaymentAllowed);

    /* JADX INFO: renamed from: u */
    String mo15080u();

    /* JADX INFO: renamed from: v */
    String mo15081v();

    /* JADX INFO: renamed from: w */
    String mo15082w(String from);

    /* JADX INFO: renamed from: x */
    String mo15083x();

    /* JADX INFO: renamed from: y */
    String mo15084y();

    /* JADX INFO: renamed from: z */
    String mo15085z();
}
