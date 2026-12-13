package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.List;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.B, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b'\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0006R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0004\"\u0004\b\u001b\u0010\u0006R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0004\"\u0004\b\u001e\u0010\u0006R$\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R$\u0010+\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R$\u0010.\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R$\u00101\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R$\u00104\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u0010\"\"\u0004\b3\u0010$R$\u00107\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R$\u0010:\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010\"\"\u0004\b9\u0010$R$\u0010=\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u001e\u0010@\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0004\"\u0004\b?\u0010\u0006R\u001e\u0010C\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010\u0004\"\u0004\bB\u0010\u0006R\u001e\u0010F\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010\u0004\"\u0004\bE\u0010\u0006¨\u0006G"}, m19802d2 = {"Lt1/B;", "", "", "n", "()Ljava/lang/Boolean;", "setHttpsFilteringEnabled", "(Ljava/lang/Boolean;)V", "httpsFilteringEnabled", "", "f", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "certKeyPairInPem", "a", IntegerTokenConverter.CONVERTER_KEY, "intermediateCertKeyPairInPem", "c", "setFilterWithEvCertificate", "filterWithEvCertificate", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "j", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "setMode", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "mode", "k", "setAllowlistEnabled", "allowlistEnabled", "l", "setBlocklistEnabled", "blocklistEnabled", "", "p", "()Ljava/util/List;", "setAllowList", "(Ljava/util/List;)V", "allowList", "r", "setBlockList", "blockList", "s", "setDeletedAllowlistDefaultRules", "deletedAllowlistDefaultRules", "h", "setDisabledAllowlistDefaultRules", "disabledAllowlistDefaultRules", "b", "setAllowlistCustomRules", "allowlistCustomRules", "g", "setDisabledAllowlistCustomRules", "disabledAllowlistCustomRules", "o", "setDisabledBlocklistRules", "disabledBlocklistRules", "e", "setExcludedSubdomainsAllowlistRules", "excludedSubdomainsAllowlistRules", "t", "setExcludedSubdomainsBlocklistRules", "excludedSubdomainsBlocklistRules", "u", "setOcspCheckEnabled", "ocspCheckEnabled", "m", "setEnableEch", "enableEch", "q", "setHttp3FilteringEnabled", "http3FilteringEnabled", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface HttpsFilteringSettingsStorage {
    /* JADX INFO: renamed from: a */
    String mo24272a();

    /* JADX INFO: renamed from: b */
    List<String> mo24273b();

    /* JADX INFO: renamed from: c */
    Boolean mo24274c();

    /* JADX INFO: renamed from: d */
    void mo24275d(String str);

    /* JADX INFO: renamed from: e */
    List<String> mo24276e();

    /* JADX INFO: renamed from: f */
    String mo24277f();

    /* JADX INFO: renamed from: g */
    List<String> mo24278g();

    /* JADX INFO: renamed from: h */
    List<String> mo24279h();

    /* JADX INFO: renamed from: i */
    void mo24280i(String str);

    /* JADX INFO: renamed from: j */
    HttpsFilteringMode mo24281j();

    /* JADX INFO: renamed from: k */
    Boolean mo24282k();

    /* JADX INFO: renamed from: l */
    Boolean mo24283l();

    /* JADX INFO: renamed from: m */
    Boolean mo24284m();

    /* JADX INFO: renamed from: n */
    Boolean mo24285n();

    /* JADX INFO: renamed from: o */
    List<String> mo24286o();

    /* JADX INFO: renamed from: p */
    List<String> mo24287p();

    /* JADX INFO: renamed from: q */
    Boolean mo24288q();

    /* JADX INFO: renamed from: r */
    List<String> mo24289r();

    /* JADX INFO: renamed from: s */
    List<String> mo24290s();

    /* JADX INFO: renamed from: t */
    List<String> mo24291t();

    /* JADX INFO: renamed from: u */
    Boolean mo24292u();
}
