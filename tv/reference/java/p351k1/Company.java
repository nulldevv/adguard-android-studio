package p351k1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.statistics.generated.CompanyCategory;
import java.util.HashSet;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k1.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: Company.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001\u0016B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!\"\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u000e¨\u0006'"}, m19802d2 = {"Lk1/c;", "", "", Action.NAME_ATTRIBUTE, "displayName", "url", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "category", "Ljava/util/HashSet;", "domains", "companyId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/model/statistics/generated/CompanyCategory;Ljava/util/HashSet;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "getDisplayName", "getUrl", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "()Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "e", "Ljava/util/HashSet;", "()Ljava/util/HashSet;", "setDomains", "(Ljava/util/HashSet;)V", "f", "getCompanyId", "g", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class Company {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String displayName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final CompanyCategory category;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public HashSet<String> domains;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String companyId;

    public Company(String name, String displayName, String url, CompanyCategory category, HashSet<String> domains, String str) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(displayName, "displayName");
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(category, "category");
        Intrinsics.m19859f(domains, "domains");
        this.name = name;
        this.displayName = displayName;
        this.url = url;
        this.category = category;
        this.domains = domains;
        this.companyId = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CompanyCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: b */
    public final HashSet<String> m19214b() {
        return this.domains;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Company)) {
            return false;
        }
        Company company = (Company) other;
        return Intrinsics.m19854a(this.name, company.name) && Intrinsics.m19854a(this.displayName, company.displayName) && Intrinsics.m19854a(this.url, company.url) && this.category == company.category && Intrinsics.m19854a(this.domains, company.domains) && Intrinsics.m19854a(this.companyId, company.companyId);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.name.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.category.hashCode()) * 31) + this.domains.hashCode()) * 31;
        String str = this.companyId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Company(name=" + this.name + ", displayName=" + this.displayName + ", url=" + this.url + ", category=" + this.category + ", domains=" + this.domains + ", companyId=" + this.companyId + ")";
    }
}
