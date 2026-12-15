package lowered.a2;

/** AppsAndCompaniesStatisticsAssistant.kt (a2.a) */
public final class AppsAndCompaniesStatisticsAssistant {
    public String iconsLink;
    /** Ljava/util/Map; */
    public Object domainsWithCompanies;
    /** Ljava/util/Map; */
    public Object companies;

    /** <init>(Ljava/lang/String;Ljava/util/Map;)V */
    public static void initialize(Object self, Object iconsLink, Object domainsWithCompanies) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "iconsLink";
                    api.kotlin.jvm.internal.Intrinsics.f(iconsLink, o0);
                    o0 = "domainsWithCompanies";
                    api.kotlin.jvm.internal.Intrinsics.f(domainsWithCompanies, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.a2.AppsAndCompaniesStatisticsAssistant) self).iconsLink = iconsLink;
                    ((api.a2.AppsAndCompaniesStatisticsAssistant) self).domainsWithCompanies = domainsWithCompanies;
                    iconsLink = ((api.java.util.Map) domainsWithCompanies).values();
                    domainsWithCompanies = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.n6.q.x(iconsLink, i0);
                    ((api.java.util.ArrayList) domainsWithCompanies).$init(i0);
                    iconsLink = ((api.java.lang.Iterable) iconsLink).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) iconsLink).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) iconsLink).next();
                    o0 = bridge.Runtime.cast(o0, api.k1.Company.class);
                    o1 = ((api.k1.Company) o0).c();
                    o0 = api.m6.Tuples$t.a(o1, o0);
                    ((api.java.util.Collection) domainsWithCompanies).add(o0);
                    block = 1; continue;
                case 3:
                    iconsLink = api.n6.L.s(domainsWithCompanies);
                    ((api.a2.AppsAndCompaniesStatisticsAssistant) self).companies = iconsLink;
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Lm6/n; */
    public static Object a(Object self, Object serverAddress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.a2.AppsAndCompaniesStatisticsAssistant) self).b(serverAddress);
                    if (o1 == null) { block = 12; continue; }
                case 1:
                    iA1 = 1;
                    o2 = new char[iA1];
                    iA1 = 46;
                    ((char[]) o2)[i0] = (char) iA1;
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    serverAddress = api.V7.o.C0(o1, o2, i3, i4, i5, o6);
                    if (serverAddress == null) { block = 12; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.java.util.List) serverAddress).isEmpty();
                    if (i2 != 0) { block = 8; continue; }
                case 3:
                    i2 = ((api.java.util.List) serverAddress).size();
                    serverAddress = ((api.java.util.List) serverAddress).listIterator(i2);
                case 4:
                    i2 = ((api.java.util.ListIterator) serverAddress).hasPrevious();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.ListIterator) serverAddress).previous();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.n6.q.o0(o1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ".";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.ArrayList) o1).add(i0, o2);
                    block = 4; continue;
                case 7:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 4; continue;
                case 8:
                    serverAddress = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) serverAddress).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) serverAddress).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.a2.AppsAndCompaniesStatisticsAssistant) self).domainsWithCompanies;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.k1.Company.class);
                    if (o1 == null) { block = 9; continue; }
                case 11:
                    serverAddress = api.m6.Tuples$t.a(o0, o1);
                    return serverAddress;
                case 12:
                    iA1 = 0;
                    serverAddress = null;
                    return serverAddress;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object serverAddress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (serverAddress == null) { block = 8; continue; }
                case 1:
                    o1 = api.C4.Networker.n;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i1 = api.C4.NetworkerCommonPart.d(o1, serverAddress, i2, i3, o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = api.V7.o.k1(serverAddress);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i0 = ((api.java.lang.Character) o0).charValue();
                    i1 = 46;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    serverAddress = api.V7.o.i1(serverAddress, i0);
                case 7:
                    return serverAddress;
                case 8:
                    return o0;
            }
        }
    }
}
