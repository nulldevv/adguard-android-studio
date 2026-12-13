package p482t1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.statistics.generated.CompanyCategory;
import java.util.HashSet;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t1.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: Company.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\u0016B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001c\u0010 \"\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0019\u0010\u000e¨\u0006$"}, m34209d2 = {"Lt1/c;", "", "", Action.NAME_ATTRIBUTE, "displayName", "url", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "category", "Ljava/util/HashSet;", "domains", "companyId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/model/statistics/generated/CompanyCategory;Ljava/util/HashSet;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "c", "f", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "()Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "Ljava/util/HashSet;", "()Ljava/util/HashSet;", "setDomains", "(Ljava/util/HashSet;)V", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class Company {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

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

    /* JADX INFO: renamed from: t1.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Company.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lt1/c$a;", "", "<init>", "()V", "", Action.NAME_ATTRIBUTE, "displayName", "url", "Lt1/c;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lt1/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Company m38033b(Companion companion, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            if ((i10 & 4) != 0) {
                str3 = "";
            }
            return companion.m38034a(str, str2, str3);
        }

        /* JADX INFO: renamed from: a */
        public final Company m38034a(String name, String displayName, String url) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(displayName, "displayName");
            Intrinsics3.m34267g(url, "url");
            return new Company(name, displayName, url, CompanyCategory.OTHER, new HashSet(), null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Company(String name, String displayName, String url, CompanyCategory category, HashSet<String> domains, String str) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(displayName, "displayName");
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(category, "category");
        Intrinsics3.m34267g(domains, "domains");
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

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCompanyId() {
        return this.companyId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: d */
    public final HashSet<String> m38030d() {
        return this.domains;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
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
        return Intrinsics3.m34262b(this.name, company.name) && Intrinsics3.m34262b(this.displayName, company.displayName) && Intrinsics3.m34262b(this.url, company.url) && this.category == company.category && Intrinsics3.m34262b(this.domains, company.domains) && Intrinsics3.m34262b(this.companyId, company.companyId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUrl() {
        return this.url;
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
