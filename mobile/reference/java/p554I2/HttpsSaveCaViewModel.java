package p554I2;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.Card;
import p032D1.Links;
import p090J.HttpsFilteringManager;
import p090J.SecurityCertificateType;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p334f7._Collections;
import p372j1.UiSettingsManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I2.J, reason: use source file name */
/* JADX INFO: compiled from: HttpsSaveCaViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"LI2/J;", "LM5/a;", "LJ/i;", "httpsFilteringManager", "LD1/h;", "links", "Lj1/c;", "uiSettingsManager", "LJ3/t;", "eventsManager", "<init>", "(LJ/i;LD1/h;Lj1/c;LJ3/t;)V", "Landroid/net/Uri;", "uri", "LJ/q;", "certType", "Le7/E;", "c", "(Landroid/net/Uri;LJ/q;)V", "", DateTokenConverter.CONVERTER_KEY, "(LJ/q;)Ljava/lang/String;", "e", "()Ljava/lang/String;", "f", "()V", "b", "LJ/i;", "LD1/h;", "Lj1/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsSaveCaViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpsSaveCaViewModel(HttpsFilteringManager httpsFilteringManager, Links links, UiSettingsManager uiSettingsManager, EventsManager eventsManager) {
        super(eventsManager);
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        this.httpsFilteringManager = httpsFilteringManager;
        this.links = links;
        this.uiSettingsManager = uiSettingsManager;
    }

    /* JADX INFO: renamed from: c */
    public final void m5021c(Uri uri, SecurityCertificateType certType) {
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(certType, "certType");
        this.httpsFilteringManager.mo6552E8(uri, certType);
    }

    /* JADX INFO: renamed from: d */
    public final String m5022d(SecurityCertificateType certType) {
        Intrinsics3.m34267g(certType, "certType");
        return this.httpsFilteringManager.mo6559K5(certType);
    }

    /* JADX INFO: renamed from: e */
    public final String m5023e() {
        return this.links.mo1646e0();
    }

    /* JADX INFO: renamed from: f */
    public final void m5024f() {
        UiSettingsManager uiSettingsManager = this.uiSettingsManager;
        uiSettingsManager.mo32963H0(_Collections.m28175I0(uiSettingsManager.mo33023z1(), Card.HttpsFiltering));
    }
}
