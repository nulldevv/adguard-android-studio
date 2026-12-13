package p237a2;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import p023C4.C0173e;
import p023C4.NetworkerCommonPart;
import p197V7.Strings2;
import p197V7._Strings;
import p351k1.Company;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a2.a, reason: use source file name */
/* JADX INFO: compiled from: AppsAndCompaniesStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, m19802d2 = {"La2/a;", "", "", "iconsLink", "", "Lk1/c;", "domainsWithCompanies", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "serverAddress", "Lm6/n;", "a", "(Ljava/lang/String;)Lm6/n;", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "Ljava/util/Map;", "c", "companies", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AppsAndCompaniesStatisticsAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String iconsLink;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<String, Company> domainsWithCompanies;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map<String, Company> companies;

    public AppsAndCompaniesStatisticsAssistant(String iconsLink, Map<String, Company> domainsWithCompanies) {
        Intrinsics.m19859f(iconsLink, "iconsLink");
        Intrinsics.m19859f(domainsWithCompanies, "domainsWithCompanies");
        this.iconsLink = iconsLink;
        this.domainsWithCompanies = domainsWithCompanies;
        Collection<Company> collectionValues = domainsWithCompanies.values();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionValues, 10));
        for (Company company : collectionValues) {
            arrayList.add(Tuples3.m21624a(company.getName(), company));
        }
        this.companies = Maps2.m21997s(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final Tuples<String, Company> m8704a(String serverAddress) {
        List listM7147C0;
        String strM8705b = m8705b(serverAddress);
        if (strM8705b == null || (listM7147C0 = Strings2.m7147C0(strM8705b, new char[]{CoreConstants.DOT}, false, 0, 6, null)) == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList();
        if (!listM7147C0.isEmpty()) {
            ListIterator listIterator = listM7147C0.listIterator(listM7147C0.size());
            while (listIterator.hasPrevious()) {
                String str = (String) listIterator.previous();
                String str2 = (String) _Collections.m21925o0(arrayList);
                if (str2 != null) {
                    arrayList.add(0, str + "." + str2);
                } else {
                    arrayList.add(str);
                }
            }
        }
        for (String str3 : arrayList) {
            Company company = this.domainsWithCompanies.get(str3);
            if (company != null) {
                return Tuples3.m21624a(str3, company);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m8705b(String serverAddress) {
        if (serverAddress == null || NetworkerCommonPart.m658d(C0173e.f493n, serverAddress, false, 2, null)) {
            return null;
        }
        Character chM6981k1 = _Strings.m6981k1(serverAddress);
        return (chM6981k1 != null && chM6981k1.charValue() == '.') ? _Strings.m6979i1(serverAddress, 1) : serverAddress;
    }
}
