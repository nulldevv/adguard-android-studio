package p102L2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p014B4.LocaleInfo;
import p014B4.Localization;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L2.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012Jz\u0010\u0014\u001a\u00020\u00002\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b \u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b'\u0010\u0017¨\u0006("}, m19802d2 = {"LL2/a;", "", "Lkotlin/Function2;", "", "nameLocalizer", "descriptionLocalizer", "", "LL2/e;", "servers", "", "id", "homepage", "logo", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "LB4/f;", "localization", "e", "(LB4/f;)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)LL2/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function2;", "b", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", "I", "Ljava/lang/String;", "getHomepage", "getLogo", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class DnsProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Function2<String, String, String> nameLocalizer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Function2<String, String, String> descriptionLocalizer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<FeaturedDnsServer> servers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int id;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String homepage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String logo;

    /* JADX WARN: Multi-variable type inference failed */
    public DnsProvider(Function2<? super String, ? super String, String> nameLocalizer, Function2<? super String, ? super String, String> descriptionLocalizer, List<FeaturedDnsServer> servers, int i9, String str, String str2) {
        Intrinsics.m19859f(nameLocalizer, "nameLocalizer");
        Intrinsics.m19859f(descriptionLocalizer, "descriptionLocalizer");
        Intrinsics.m19859f(servers, "servers");
        this.nameLocalizer = nameLocalizer;
        this.descriptionLocalizer = descriptionLocalizer;
        this.servers = servers;
        this.id = i9;
        this.homepage = str;
        this.logo = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DnsProvider m3483b(DnsProvider dnsProvider, Function2 function2, Function2 function3, List list, int i9, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function2 = dnsProvider.nameLocalizer;
        }
        if ((i10 & 2) != 0) {
            function3 = dnsProvider.descriptionLocalizer;
        }
        Function2 function4 = function3;
        if ((i10 & 4) != 0) {
            list = dnsProvider.servers;
        }
        List list2 = list;
        if ((i10 & 8) != 0) {
            i9 = dnsProvider.id;
        }
        int i11 = i9;
        if ((i10 & 16) != 0) {
            str = dnsProvider.homepage;
        }
        String str3 = str;
        if ((i10 & 32) != 0) {
            str2 = dnsProvider.logo;
        }
        return dnsProvider.m3484a(function2, function4, list2, i11, str3, str2);
    }

    /* JADX INFO: renamed from: a */
    public final DnsProvider m3484a(Function2<? super String, ? super String, String> nameLocalizer, Function2<? super String, ? super String, String> descriptionLocalizer, List<FeaturedDnsServer> servers, int id, String homepage, String logo) {
        Intrinsics.m19859f(nameLocalizer, "nameLocalizer");
        Intrinsics.m19859f(descriptionLocalizer, "descriptionLocalizer");
        Intrinsics.m19859f(servers, "servers");
        return new DnsProvider(nameLocalizer, descriptionLocalizer, servers, id, homepage, logo);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d */
    public final String m3486d(Localization localization) {
        Intrinsics.m19859f(localization, "localization");
        LocaleInfo localeInfoM369a = localization.m369a();
        return this.descriptionLocalizer.mo26418invoke(localeInfoM369a.getLanguage(), localeInfoM369a.m368c());
    }

    /* JADX INFO: renamed from: e */
    public final String m3487e(Localization localization) {
        Intrinsics.m19859f(localization, "localization");
        LocaleInfo localeInfoM369a = localization.m369a();
        return this.nameLocalizer.mo26418invoke(localeInfoM369a.getLanguage(), localeInfoM369a.m368c());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsProvider)) {
            return false;
        }
        DnsProvider dnsProvider = (DnsProvider) other;
        return Intrinsics.m19854a(this.nameLocalizer, dnsProvider.nameLocalizer) && Intrinsics.m19854a(this.descriptionLocalizer, dnsProvider.descriptionLocalizer) && Intrinsics.m19854a(this.servers, dnsProvider.servers) && this.id == dnsProvider.id && Intrinsics.m19854a(this.homepage, dnsProvider.homepage) && Intrinsics.m19854a(this.logo, dnsProvider.logo);
    }

    /* JADX INFO: renamed from: f */
    public final List<FeaturedDnsServer> m3488f() {
        return this.servers;
    }

    public int hashCode() {
        int iHashCode = ((((((this.nameLocalizer.hashCode() * 31) + this.descriptionLocalizer.hashCode()) * 31) + this.servers.hashCode()) * 31) + Integer.hashCode(this.id)) * 31;
        String str = this.homepage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.logo;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DnsProvider(nameLocalizer=" + this.nameLocalizer + ", descriptionLocalizer=" + this.descriptionLocalizer + ", servers=" + this.servers + ", id=" + this.id + ", homepage=" + this.homepage + ", logo=" + this.logo + ")";
    }
}
