package p471s1;

import android.graphics.drawable.Drawable;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p071H0.OriginalCertificateInfo;
import p505v2.FilteringState2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s1.d, reason: use source file name and from toString */
/* JADX INFO: compiled from: Tab.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b\"\u0010,\"\u0004\b-\u0010.R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b*\u00101R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u00100\u001a\u0004\b2\u00101R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00103\u001a\u0004\b\u001e\u00104\"\u0004\b5\u00106R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00107\u001a\u0004\b\u001b\u00108\"\u0004\b9\u0010:R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00100\u001a\u0004\b/\u00101\"\u0004\b;\u0010<¨\u0006="}, m34209d2 = {"Ls1/d;", "", "", "sessionId", "url", "title", "Landroid/graphics/drawable/Drawable;", "icon", "Lv2/k;", "filteringState", "", "keepEnabled", "sitePermissionExist", "LH0/a;", "certInfo", "", "blockedCount", "pendingDelete", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lv2/k;ZZLH0/a;Ljava/lang/Integer;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "g", "b", IntegerTokenConverter.CONVERTER_KEY, "p", "(Ljava/lang/String;)V", "c", "h", "o", DateTokenConverter.CONVERTER_KEY, "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "m", "(Landroid/graphics/drawable/Drawable;)V", "e", "Lv2/k;", "()Lv2/k;", "l", "(Lv2/k;)V", "f", "Z", "()Z", "getSitePermissionExist", "LH0/a;", "()LH0/a;", "k", "(LH0/a;)V", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", "(Ljava/lang/Integer;)V", "n", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class Tab {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String sessionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Drawable icon;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public FilteringState2 filteringState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean keepEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean sitePermissionExist;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public OriginalCertificateInfo certInfo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Integer blockedCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public boolean pendingDelete;

    public Tab(String sessionId, String url, String str, Drawable drawable, FilteringState2 filteringState2, boolean z9, boolean z10, OriginalCertificateInfo originalCertificateInfo, Integer num, boolean z11) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(url, "url");
        this.sessionId = sessionId;
        this.url = url;
        this.title = str;
        this.icon = drawable;
        this.filteringState = filteringState2;
        this.keepEnabled = z9;
        this.sitePermissionExist = z10;
        this.certInfo = originalCertificateInfo;
        this.blockedCount = num;
        this.pendingDelete = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getBlockedCount() {
        return this.blockedCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final OriginalCertificateInfo getCertInfo() {
        return this.certInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FilteringState2 getFilteringState() {
        return this.filteringState;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getKeepEnabled() {
        return this.keepEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tab)) {
            return false;
        }
        Tab tab = (Tab) other;
        return Intrinsics3.m34262b(this.sessionId, tab.sessionId) && Intrinsics3.m34262b(this.url, tab.url) && Intrinsics3.m34262b(this.title, tab.title) && Intrinsics3.m34262b(this.icon, tab.icon) && Intrinsics3.m34262b(this.filteringState, tab.filteringState) && this.keepEnabled == tab.keepEnabled && this.sitePermissionExist == tab.sitePermissionExist && Intrinsics3.m34262b(this.certInfo, tab.certInfo) && Intrinsics3.m34262b(this.blockedCount, tab.blockedCount) && this.pendingDelete == tab.pendingDelete;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getPendingDelete() {
        return this.pendingDelete;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.sessionId.hashCode() * 31) + this.url.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.icon;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        FilteringState2 filteringState2 = this.filteringState;
        int iHashCode4 = (((((iHashCode3 + (filteringState2 == null ? 0 : filteringState2.hashCode())) * 31) + Boolean.hashCode(this.keepEnabled)) * 31) + Boolean.hashCode(this.sitePermissionExist)) * 31;
        OriginalCertificateInfo originalCertificateInfo = this.certInfo;
        int iHashCode5 = (iHashCode4 + (originalCertificateInfo == null ? 0 : originalCertificateInfo.hashCode())) * 31;
        Integer num = this.blockedCount;
        return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.pendingDelete);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: j */
    public final void m37883j(Integer num) {
        this.blockedCount = num;
    }

    /* JADX INFO: renamed from: k */
    public final void m37884k(OriginalCertificateInfo originalCertificateInfo) {
        this.certInfo = originalCertificateInfo;
    }

    /* JADX INFO: renamed from: l */
    public final void m37885l(FilteringState2 filteringState2) {
        this.filteringState = filteringState2;
    }

    /* JADX INFO: renamed from: m */
    public final void m37886m(Drawable drawable) {
        this.icon = drawable;
    }

    /* JADX INFO: renamed from: n */
    public final void m37887n(boolean z9) {
        this.pendingDelete = z9;
    }

    /* JADX INFO: renamed from: o */
    public final void m37888o(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: p */
    public final void m37889p(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        return "Tab(sessionId=" + this.sessionId + ", url=" + this.url + ", title=" + this.title + ", icon=" + this.icon + ", filteringState=" + this.filteringState + ", keepEnabled=" + this.keepEnabled + ", sitePermissionExist=" + this.sitePermissionExist + ", certInfo=" + this.certInfo + ", blockedCount=" + this.blockedCount + ", pendingDelete=" + this.pendingDelete + ")";
    }
}
