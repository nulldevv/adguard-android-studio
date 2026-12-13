package p232X1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p139N8.MatchResult2;
import p139N8.Regex4;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p570o2.SettingKey;
import p570o2.SettingRow;
import p570o2.SettingText;

/* JADX INFO: renamed from: X1.t, reason: use source file name */
/* JADX INFO: compiled from: FiltersScreenSearch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\b\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LX1/t;", "", "<init>", "()V", "", "", "filterIds", "", "a", "(Ljava/util/List;)Ljava/lang/String;", "Lo2/D0;", "row", "query", "", "c", "(Lo2/D0;Ljava/lang/String;)Z", "tag", "values", "b", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "LX1/t$b;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)LX1/t$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersScreenSearch {

    /* JADX INFO: renamed from: a */
    public static final FiltersScreenSearch f12074a = new FiltersScreenSearch();

    /* JADX INFO: renamed from: X1.t$a */
    /* JADX INFO: compiled from: FiltersScreenSearch.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u000b\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LX1/t$a;", "", "<init>", "()V", "Lo2/D0;", "row", "", "query", "LX1/t$b;", "parsedQuery", "", "a", "(Lo2/D0;Ljava/lang/String;LX1/t$b;)Z", "b", "c", "LX1/t$a$a;", "LX1/t$a$b;", "LX1/t$a$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a {

        /* JADX INFO: renamed from: X1.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FiltersScreenSearch.kt */
        @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LX1/t$a$a;", "LX1/t$a;", "<init>", "()V", "Lo2/D0;", "row", "", "query", "LX1/t$b;", "parsedQuery", "", "a", "(Lo2/D0;Ljava/lang/String;LX1/t$b;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class C11010a extends a {

            /* JADX INFO: renamed from: a */
            public static final C11010a f12075a = new C11010a();

            public C11010a() {
                super(null);
            }

            @Override // p232X1.FiltersScreenSearch.a
            /* JADX INFO: renamed from: a */
            public boolean mo13402a(SettingRow row, String query, ParsedQuery parsedQuery) {
                List<String> listM13404b;
                Intrinsics3.m34267g(row, "row");
                Intrinsics3.m34267g(query, "query");
                SettingKey entryKey = row.mo35476b().getCategory().getEntryKey();
                SettingKey.FilterGroup filterGroup = entryKey instanceof SettingKey.FilterGroup ? (SettingKey.FilterGroup) entryKey : null;
                if (parsedQuery == null || (listM13404b = parsedQuery.m13404b()) == null || listM13404b.isEmpty()) {
                    return false;
                }
                for (String str : listM13404b) {
                    if (filterGroup != null) {
                        FilterGroup filterGroup2 = (FilterGroup) Countable.a.ofOrNull$default(FilterGroup.INSTANCE, filterGroup.getGroupCode(), null, 2, null);
                        String strName = filterGroup2 != null ? filterGroup2.name() : null;
                        if (strName != null && StringsJVM.m8996x(strName, str, true)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C11010a);
            }

            public int hashCode() {
                return 142630400;
            }

            public String toString() {
                return "Group";
            }
        }

        /* JADX INFO: renamed from: X1.t$a$b */
        /* JADX INFO: compiled from: FiltersScreenSearch.kt */
        @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LX1/t$a$b;", "LX1/t$a;", "<init>", "()V", "Lo2/D0;", "row", "", "query", "LX1/t$b;", "parsedQuery", "", "a", "(Lo2/D0;Ljava/lang/String;LX1/t$b;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends a {

            /* JADX INFO: renamed from: a */
            public static final b f12076a = new b();

            public b() {
                super(null);
            }

            @Override // p232X1.FiltersScreenSearch.a
            /* JADX INFO: renamed from: a */
            public boolean mo13402a(SettingRow row, String query, ParsedQuery parsedQuery) {
                List<String> listM13404b;
                Intrinsics3.m34267g(row, "row");
                Intrinsics3.m34267g(query, "query");
                SettingKey key = row.mo35476b().getKey();
                SettingKey.Filter filter = key instanceof SettingKey.Filter ? (SettingKey.Filter) key : null;
                if (parsedQuery == null || (listM13404b = parsedQuery.m13404b()) == null) {
                    return false;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listM13404b.iterator();
                while (it.hasNext()) {
                    Integer numM8974m = StringNumberConversions.m8974m((String) it.next());
                    if (numM8974m != null) {
                        arrayList.add(numM8974m);
                    }
                }
                return _Collections.m28197b0(arrayList, filter != null ? Integer.valueOf(filter.getFilterId()) : null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 380037753;
            }

            public String toString() {
                return "Ids";
            }
        }

        /* JADX INFO: renamed from: X1.t$a$c */
        /* JADX INFO: compiled from: FiltersScreenSearch.kt */
        @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LX1/t$a$c;", "LX1/t$a;", "<init>", "()V", "Lo2/D0;", "row", "", "query", "LX1/t$b;", "parsedQuery", "", "a", "(Lo2/D0;Ljava/lang/String;LX1/t$b;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class c extends a {

            /* JADX INFO: renamed from: a */
            public static final c f12077a = new c();

            public c() {
                super(null);
            }

            @Override // p232X1.FiltersScreenSearch.a
            /* JADX INFO: renamed from: a */
            public boolean mo13402a(SettingRow row, String query, ParsedQuery parsedQuery) {
                Intrinsics3.m34267g(row, "row");
                Intrinsics3.m34267g(query, "query");
                SettingText title = row.mo35476b().getTitle();
                SettingText.Raw raw = title instanceof SettingText.Raw ? (SettingText.Raw) title : null;
                if (raw == null) {
                    return false;
                }
                String english = raw.getEnglish();
                return (english != null && Strings2.m9014N(english, query, true)) || Strings2.m9014N(raw.getLocalized(), query, true);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -1103585558;
            }

            public String toString() {
                return "Name";
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo13402a(SettingRow row, String query, ParsedQuery parsedQuery);

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: X1.t$b, reason: from toString */
    /* JADX INFO: compiled from: FiltersScreenSearch.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LX1/t$b;", "", "", "identifier", "", "values", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParsedQuery {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String identifier;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> values;

        public ParsedQuery(String identifier, List<String> values) {
            Intrinsics3.m34267g(identifier, "identifier");
            Intrinsics3.m34267g(values, "values");
            this.identifier = identifier;
            this.values = values;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m13404b() {
            return this.values;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParsedQuery)) {
                return false;
            }
            ParsedQuery parsedQuery = (ParsedQuery) other;
            return Intrinsics3.m34262b(this.identifier, parsedQuery.identifier) && Intrinsics3.m34262b(this.values, parsedQuery.values);
        }

        public int hashCode() {
            return (this.identifier.hashCode() * 31) + this.values.hashCode();
        }

        public String toString() {
            return "ParsedQuery(identifier=" + this.identifier + ", values=" + this.values + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m13398a(List<Integer> filterIds) {
        Intrinsics3.m34267g(filterIds, "filterIds");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(filterIds, 10));
        Iterator<T> it = filterIds.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        return m13399b("ids", arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final String m13399b(String tag, List<String> values) {
        if (values.size() != 1) {
            return tag + ":" + _Collections.m28223u0(values, "\",\"", "[\"", "\"]", 0, null, null, 56, null);
        }
        return tag + ":\"" + _Collections.m28179M0(values) + "\"";
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13400c(SettingRow row, String query) {
        String lowerCase;
        a aVar;
        String identifier;
        Intrinsics3.m34267g(row, "row");
        Intrinsics3.m34267g(query, "query");
        ParsedQuery parsedQueryM13401d = m13401d(query);
        if (parsedQueryM13401d == null || (identifier = parsedQueryM13401d.getIdentifier()) == null) {
            lowerCase = null;
        } else {
            lowerCase = identifier.toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics3.m34262b(lowerCase, "group")) {
            aVar = a.C11010a.f12075a;
        } else {
            aVar = Intrinsics3.m34262b(lowerCase, "ids") ? a.b.f12076a : a.c.f12077a;
        }
        return aVar.mo13402a(row, query, parsedQueryM13401d);
    }

    /* JADX INFO: renamed from: d */
    public final ParsedQuery m13401d(String query) {
        List listM28616e;
        MatchResult2 matchResult2M8867c = Regex4.m8867c(new Regex4("(\\w+):\\s*(\\[.*?\\]|\".*?\")"), query, 0, 2, null);
        if (matchResult2M8867c == null) {
            return null;
        }
        String str = matchResult2M8867c.mo8855b().get(1);
        String str2 = matchResult2M8867c.mo8855b().get(2);
        if (StringsJVM.m8988K(str2, "[", false, 2, null)) {
            List listM9002D0 = Strings2.m9002D0(_Strings.m8826i1(_Strings.m8825h1(str2, 1), 1), new String[]{"\",\""}, false, 0, 6, null);
            listM28616e = new ArrayList(Iterables2.m28635x(listM9002D0, 10));
            Iterator it = listM9002D0.iterator();
            while (it.hasNext()) {
                listM28616e.add(Strings2.m9047d1((String) it.next(), '\"'));
            }
        } else {
            listM28616e = CollectionsJVM.m28616e(Strings2.m9047d1(str2, '\"'));
        }
        return new ParsedQuery(str, listM28616e);
    }
}
