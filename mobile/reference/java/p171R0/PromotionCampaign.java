package p171R0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: PromotionCampaign.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m34209d2 = {"LR0/a;", "", "", "title", "subtitle", "buttonText", "buttonUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class PromotionCampaign {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String buttonText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String buttonUrl;

    public PromotionCampaign(String title, String subtitle, String str, String str2) {
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(subtitle, "subtitle");
        this.title = title;
        this.subtitle = subtitle;
        this.buttonText = str;
        this.buttonUrl = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getButtonUrl() {
        return this.buttonUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromotionCampaign)) {
            return false;
        }
        PromotionCampaign promotionCampaign = (PromotionCampaign) other;
        return Intrinsics3.m34262b(this.title, promotionCampaign.title) && Intrinsics3.m34262b(this.subtitle, promotionCampaign.subtitle) && Intrinsics3.m34262b(this.buttonText, promotionCampaign.buttonText) && Intrinsics3.m34262b(this.buttonUrl, promotionCampaign.buttonUrl);
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31;
        String str = this.buttonText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buttonUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PromotionCampaign(title=" + this.title + ", subtitle=" + this.subtitle + ", buttonText=" + this.buttonText + ", buttonUrl=" + this.buttonUrl + ")";
    }
}
