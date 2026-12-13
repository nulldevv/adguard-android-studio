package p281d1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.PromoNotification;
import p280d0.UiSettingsImpexParamsProvider;
import p391o1.CallToBuyLicenseNotification;
import p391o1.LicenseExpirationNotification;
import p391o1.TrialExpirationNotification;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: d1.c, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u00012\u00020\u0002R\u001c\u0010\b\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00158&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010 \u001a\u0004\u0018\u00010\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0005\"\u0004\b\"\u0010\u0007¨\u0006$"}, m19802d2 = {"Ld1/c;", "Ld0/b;", "", "", "A1", "()Z", "B1", "(Z)V", "staleIntegrationDialogShownThisSession", "Lcom/adguard/android/storage/PromoNotification;", "l", "()Lcom/adguard/android/storage/PromoNotification;", "o", "(Lcom/adguard/android/storage/PromoNotification;)V", "promoNotification", "Lo1/j;", IntegerTokenConverter.CONVERTER_KEY, "()Lo1/j;", "q", "(Lo1/j;)V", "licenseExpirationNotification", "Lo1/r;", "G", "()Lo1/r;", "Z", "(Lo1/r;)V", "trialExpirationNotification", "Lo1/b;", "h0", "()Lo1/b;", "z", "(Lo1/b;)V", "callToBuyLicenseNotification", "getLicenseOrTrialScreenExpiredShown", "D1", "licenseOrTrialScreenExpiredShown", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface UiSettingsManager extends UiSettingsImpexParamsProvider {
    /* JADX INFO: renamed from: A1 */
    boolean mo14272A1();

    /* JADX INFO: renamed from: B1 */
    void mo14273B1(boolean z9);

    /* JADX INFO: renamed from: D1 */
    void mo14274D1(boolean z9);

    /* JADX INFO: renamed from: G */
    TrialExpirationNotification mo14275G();

    /* JADX INFO: renamed from: Z */
    void mo14276Z(TrialExpirationNotification trialExpirationNotification);

    /* JADX INFO: renamed from: h0 */
    CallToBuyLicenseNotification mo14277h0();

    /* JADX INFO: renamed from: i */
    LicenseExpirationNotification mo14278i();

    /* JADX INFO: renamed from: l */
    PromoNotification mo14279l();

    /* JADX INFO: renamed from: o */
    void mo14280o(PromoNotification promoNotification);

    /* JADX INFO: renamed from: q */
    void mo14281q(LicenseExpirationNotification licenseExpirationNotification);

    /* JADX INFO: renamed from: z */
    void mo14282z(CallToBuyLicenseNotification callToBuyLicenseNotification);
}
