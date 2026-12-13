package p074H3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p084I3.DnsProvider;
import p084I3.Feature2;
import p084I3.FeaturedDnsServer;
import p139N8.StringNumberConversions;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p291c4.DeserializedJsonView;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p528x3.CollectionExtensions;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: H3.a, reason: use source file name */
/* JADX INFO: compiled from: DnsProvidersParser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u0007()*+\u001c\u0017'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J1\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010#J1\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J1\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010&¨\u0006,"}, m34209d2 = {"LH3/a;", "", "<init>", "()V", "", "providersJson", "localizationsJson", "featuresJson", "LH3/b;", "resolver", "LX3/c;", "jsonSerializer", "", "LI3/a;", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LH3/b;LX3/c;)Ljava/util/List;", "LH3/a$e;", "providerJson", "LH3/a$d;", "localizations", "", "LH3/a$a;", "featureMap", "f", "(LH3/a$e;LH3/a$d;Ljava/util/Map;LH3/b;)LI3/a;", "featureJson", "featureType", "LI3/d;", "e", "(LH3/a$a;LH3/a$d;Ljava/lang/String;)LI3/d;", "", "providerId", "locale", "localeWithCountryCode", "j", "(LH3/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "h", "(LH3/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsProvidersParser {

    /* JADX INFO: renamed from: a */
    public static final DnsProvidersParser f3140a = new DnsProvidersParser();

    /* JADX INFO: renamed from: H3.a$a, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0012B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0018"}, m34209d2 = {"LH3/a$a;", "", "", Action.NAME_ATTRIBUTE, "type", "description", "logo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", DateTokenConverter.CONVERTER_KEY, "e", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class FeatureJson {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String logo;

        /* JADX INFO: renamed from: H3.a$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LH3/a$a$a;", "LX3/a;", "LH3/a$a;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH3/a$a;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<FeatureJson> {
            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public FeatureJson mo0a(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                String strMo13978p2 = view.mo13978p("type");
                if (strMo13978p2 == null) {
                    strMo13978p2 = "";
                }
                String strMo13978p3 = view.mo13978p("description");
                if (strMo13978p3 == null) {
                    strMo13978p3 = "";
                }
                String strMo13978p4 = view.mo13978p("logo");
                return new FeatureJson(strMo13978p, strMo13978p2, strMo13978p3, strMo13978p4 != null ? strMo13978p4 : "");
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public FeatureJson(String name, String type, String description, String logo) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(description, "description");
            Intrinsics3.m34267g(logo, "logo");
            this.name = name;
            this.type = type;
            this.description = description;
            this.logo = logo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLogo() {
            return this.logo;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeatureJson)) {
                return false;
            }
            FeatureJson featureJson = (FeatureJson) other;
            return Intrinsics3.m34262b(this.name, featureJson.name) && Intrinsics3.m34262b(this.type, featureJson.type) && Intrinsics3.m34262b(this.description, featureJson.description) && Intrinsics3.m34262b(this.logo, featureJson.logo);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.description.hashCode()) * 31) + this.logo.hashCode();
        }

        public String toString() {
            return "FeatureJson(name=" + this.name + ", type=" + this.type + ", description=" + this.description + ", logo=" + this.logo + ")";
        }
    }

    /* JADX INFO: renamed from: H3.a$b */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LH3/a$b;", "LX3/a;", "", "", "LH3/a$c;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Ljava/util/Map;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements JsonDeserializable<Map<String, ? extends Map<String, ? extends LocalizationEntryJson>>> {

        /* JADX INFO: renamed from: e */
        public static final b f3146e = new b();

        /* JADX INFO: renamed from: H3.a$b$a */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/a;", "featureView", "", "", "LH3/a$c;", "a", "(Lc4/a;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, Map<String, ? extends LocalizationEntryJson>> {

            /* JADX INFO: renamed from: e */
            public static final a f3147e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, LocalizationEntryJson> invoke(DeserializedJsonView featureView) {
                Intrinsics3.m34267g(featureView, "featureView");
                List<String> listMo13971i = featureView.mo13971i();
                if (listMo13971i == null) {
                    return Maps2.m28278h();
                }
                ArrayList arrayList = new ArrayList();
                for (String str : listMo13971i) {
                    LocalizationEntryJson localizationEntryJson = (LocalizationEntryJson) featureView.mo13979q(str, LocalizationEntryJson.INSTANCE);
                    Tuples tuplesM27680a = localizationEntryJson != null ? Tuples3.m27680a(str, localizationEntryJson) : null;
                    if (tuplesM27680a != null) {
                        arrayList.add(tuplesM27680a);
                    }
                }
                return Maps2.m28289s(arrayList);
            }
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<String, Map<String, LocalizationEntryJson>> mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null) {
                return Maps2.m28278h();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : listMo13971i) {
                Map map = (Map) view.mo13973k(str, a.f3147e);
                Tuples tuplesM27680a = map == null ? null : Tuples3.m27680a(str, map);
                if (tuplesM27680a != null) {
                    arrayList.add(tuplesM27680a);
                }
            }
            return Maps2.m28289s(arrayList);
        }
    }

    /* JADX INFO: renamed from: H3.a$c, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0014"}, m34209d2 = {"LH3/a$c;", "", "", Action.NAME_ATTRIBUTE, "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class LocalizationEntryJson {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String description;

        /* JADX INFO: renamed from: H3.a$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LH3/a$c$a;", "LX3/a;", "LH3/a$c;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH3/a$c;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<LocalizationEntryJson> {
            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LocalizationEntryJson mo0a(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return new LocalizationEntryJson(view.mo13978p(Action.NAME_ATTRIBUTE), view.mo13978p("description"));
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public LocalizationEntryJson(String str, String str2) {
            this.name = str;
            this.description = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalizationEntryJson)) {
                return false;
            }
            LocalizationEntryJson localizationEntryJson = (LocalizationEntryJson) other;
            return Intrinsics3.m34262b(this.name, localizationEntryJson.name) && Intrinsics3.m34262b(this.description, localizationEntryJson.description);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "LocalizationEntryJson(name=" + this.name + ", description=" + this.description + ")";
        }
    }

    /* JADX INFO: renamed from: H3.a$d, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012BG\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u0002\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R/\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R/\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"LH3/a$d;", "", "", "", "", "LH3/a$c;", "providers", "features", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "c", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class LocalizationsJson {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Map<Integer, Map<String, LocalizationEntryJson>> providers;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Map<String, Map<String, LocalizationEntryJson>> features;

        /* JADX INFO: renamed from: H3.a$d$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LH3/a$d$a;", "LX3/a;", "LH3/a$d;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH3/a$d;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<LocalizationsJson> {
            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LocalizationsJson mo0a(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Map map = (Map) view.mo13979q("providers", f.f3161e);
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                Map map2 = (Map) view.mo13979q("features", b.f3146e);
                if (map2 != null) {
                    linkedHashMap2.putAll(map2);
                }
                return new LocalizationsJson(linkedHashMap, linkedHashMap2);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LocalizationsJson(Map<Integer, ? extends Map<String, LocalizationEntryJson>> providers, Map<String, ? extends Map<String, LocalizationEntryJson>> features) {
            Intrinsics3.m34267g(providers, "providers");
            Intrinsics3.m34267g(features, "features");
            this.providers = providers;
            this.features = features;
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, Map<String, LocalizationEntryJson>> m4336a() {
            return this.features;
        }

        /* JADX INFO: renamed from: b */
        public final Map<Integer, Map<String, LocalizationEntryJson>> m4337b() {
            return this.providers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalizationsJson)) {
                return false;
            }
            LocalizationsJson localizationsJson = (LocalizationsJson) other;
            return Intrinsics3.m34262b(this.providers, localizationsJson.providers) && Intrinsics3.m34262b(this.features, localizationsJson.features);
        }

        public int hashCode() {
            return (this.providers.hashCode() * 31) + this.features.hashCode();
        }

        public String toString() {
            return "LocalizationsJson(providers=" + this.providers + ", features=" + this.features + ")";
        }
    }

    /* JADX INFO: renamed from: H3.a$e, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\b\u0018\u0000  2\u00020\u0001:\u0001\u0016BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0019\u0010\u000fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006!"}, m34209d2 = {"LH3/a$e;", "", "", "providerId", "", Action.NAME_ATTRIBUTE, "description", "logo", "homepage", "", "LH3/a$g;", "servers", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "c", "f", "Ljava/util/List;", "()Ljava/util/List;", "g", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ProviderJson {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int providerId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String logo;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String homepage;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final List<ServerJson> servers;

        /* JADX INFO: renamed from: H3.a$e$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LH3/a$e$a;", "LX3/a;", "LH3/a$e;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH3/a$e;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<ProviderJson> {
            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ProviderJson mo0a(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Integer numMo13964b = view.mo13964b("providerId");
                int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
                String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
                String str = strMo13978p == null ? "" : strMo13978p;
                String strMo13978p2 = view.mo13978p("description");
                String str2 = strMo13978p2 == null ? "" : strMo13978p2;
                String strMo13978p3 = view.mo13978p("logo");
                String strMo13978p4 = view.mo13978p("homepage");
                List listMo13968f = view.mo13968f("servers", ServerJson.INSTANCE);
                if (listMo13968f == null) {
                    listMo13968f = Collections4.m28624m();
                }
                return new ProviderJson(iIntValue, str, str2, strMo13978p3, strMo13978p4, listMo13968f);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public ProviderJson(int i10, String name, String description, String str, String str2, List<ServerJson> servers) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(description, "description");
            Intrinsics3.m34267g(servers, "servers");
            this.providerId = i10;
            this.name = name;
            this.description = description;
            this.logo = str;
            this.homepage = str2;
            this.servers = servers;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getHomepage() {
            return this.homepage;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLogo() {
            return this.logo;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getProviderId() {
            return this.providerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProviderJson)) {
                return false;
            }
            ProviderJson providerJson = (ProviderJson) other;
            return this.providerId == providerJson.providerId && Intrinsics3.m34262b(this.name, providerJson.name) && Intrinsics3.m34262b(this.description, providerJson.description) && Intrinsics3.m34262b(this.logo, providerJson.logo) && Intrinsics3.m34262b(this.homepage, providerJson.homepage) && Intrinsics3.m34262b(this.servers, providerJson.servers);
        }

        /* JADX INFO: renamed from: f */
        public final List<ServerJson> m4344f() {
            return this.servers;
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.providerId) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31;
            String str = this.logo;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.homepage;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.servers.hashCode();
        }

        public String toString() {
            return "ProviderJson(providerId=" + this.providerId + ", name=" + this.name + ", description=" + this.description + ", logo=" + this.logo + ", homepage=" + this.homepage + ", servers=" + this.servers + ")";
        }
    }

    /* JADX INFO: renamed from: H3.a$f */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LH3/a$f;", "LX3/a;", "", "", "", "LH3/a$c;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Ljava/util/Map;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f implements JsonDeserializable<Map<Integer, ? extends Map<String, ? extends LocalizationEntryJson>>> {

        /* JADX INFO: renamed from: e */
        public static final f f3161e = new f();

        /* JADX INFO: renamed from: H3.a$f$a */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/a;", "providerView", "", "", "LH3/a$c;", "a", "(Lc4/a;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, Map<String, ? extends LocalizationEntryJson>> {

            /* JADX INFO: renamed from: e */
            public static final a f3162e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, LocalizationEntryJson> invoke(DeserializedJsonView providerView) {
                Intrinsics3.m34267g(providerView, "providerView");
                List<String> listMo13971i = providerView.mo13971i();
                if (listMo13971i == null) {
                    return Maps2.m28278h();
                }
                ArrayList arrayList = new ArrayList();
                for (String str : listMo13971i) {
                    LocalizationEntryJson localizationEntryJson = (LocalizationEntryJson) providerView.mo13979q(str, LocalizationEntryJson.INSTANCE);
                    Tuples tuplesM27680a = localizationEntryJson != null ? Tuples3.m27680a(str, localizationEntryJson) : null;
                    if (tuplesM27680a != null) {
                        arrayList.add(tuplesM27680a);
                    }
                }
                return Maps2.m28289s(arrayList);
            }
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<Integer, Map<String, LocalizationEntryJson>> mo0a(DeserializedJsonView view) {
            Map map;
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null) {
                return Maps2.m28278h();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : listMo13971i) {
                Integer numM8974m = StringNumberConversions.m8974m(str);
                Tuples tuplesM27680a = null;
                if (numM8974m != null && (map = (Map) view.mo13973k(str, a.f3162e)) != null) {
                    tuplesM27680a = Tuples3.m27680a(numM8974m, map);
                }
                if (tuplesM27680a != null) {
                    arrayList.add(tuplesM27680a);
                }
            }
            return Maps2.m28289s(arrayList);
        }
    }

    /* JADX INFO: renamed from: H3.a$g, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\b\u0018\u0000  2\u00020\u0001:\u0001\u0015BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006!"}, m34209d2 = {"LH3/a$g;", "", "", "id", "providerId", "", Action.NAME_ATTRIBUTE, "type", "", "upstreams", "features", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "getProviderId", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "g", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ServerJson {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int providerId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String type;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final List<String> upstreams;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final List<String> features;

        /* JADX INFO: renamed from: H3.a$g$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LH3/a$g$a;", "LX3/a;", "LH3/a$g;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH3/a$g;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<ServerJson> {

            /* JADX INFO: renamed from: H3.a$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsProvidersParser.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10899a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10899a f3170e = new C10899a();

                public C10899a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView it) {
                    Intrinsics3.m34267g(it, "it");
                    String strMo13967e = it.mo13967e();
                    return strMo13967e == null ? "" : strMo13967e;
                }
            }

            /* JADX INFO: renamed from: H3.a$g$a$b */
            /* JADX INFO: compiled from: DnsProvidersParser.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final b f3171e = new b();

                public b() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView it) {
                    Intrinsics3.m34267g(it, "it");
                    String strMo13967e = it.mo13967e();
                    return strMo13967e == null ? "" : strMo13967e;
                }
            }

            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ServerJson mo0a(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Integer numMo13964b = view.mo13964b("id");
                int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
                Integer numMo13964b2 = view.mo13964b("providerId");
                int iIntValue2 = numMo13964b2 != null ? numMo13964b2.intValue() : 0;
                String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                String str = strMo13978p;
                String strMo13978p2 = view.mo13978p("type");
                if (strMo13978p2 == null) {
                    strMo13978p2 = "dns";
                }
                String str2 = strMo13978p2;
                List listMo13975m = view.mo13975m("upstreams", C10899a.f3170e);
                if (listMo13975m == null) {
                    listMo13975m = Collections4.m28624m();
                }
                List list = listMo13975m;
                List listMo13975m2 = view.mo13975m("features", b.f3171e);
                if (listMo13975m2 == null) {
                    listMo13975m2 = Collections4.m28624m();
                }
                return new ServerJson(iIntValue, iIntValue2, str, str2, list, listMo13975m2);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public ServerJson(int i10, int i11, String name, String type, List<String> upstreams, List<String> features) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(upstreams, "upstreams");
            Intrinsics3.m34267g(features, "features");
            this.id = i10;
            this.providerId = i11;
            this.name = name;
            this.type = type;
            this.upstreams = upstreams;
            this.features = features;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m4348a() {
            return this.features;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: e */
        public final List<String> m4352e() {
            return this.upstreams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServerJson)) {
                return false;
            }
            ServerJson serverJson = (ServerJson) other;
            return this.id == serverJson.id && this.providerId == serverJson.providerId && Intrinsics3.m34262b(this.name, serverJson.name) && Intrinsics3.m34262b(this.type, serverJson.type) && Intrinsics3.m34262b(this.upstreams, serverJson.upstreams) && Intrinsics3.m34262b(this.features, serverJson.features);
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.providerId)) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.upstreams.hashCode()) * 31) + this.features.hashCode();
        }

        public String toString() {
            return "ServerJson(id=" + this.id + ", providerId=" + this.providerId + ", name=" + this.name + ", type=" + this.type + ", upstreams=" + this.upstreams + ", features=" + this.features + ")";
        }
    }

    /* JADX INFO: renamed from: H3.a$h */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "locale", "localeWithCountryCode", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LocalizationsJson f3172e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f3173i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FeatureJson f3174j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(LocalizationsJson localizationsJson, String str, FeatureJson featureJson) {
            super(2);
            this.f3172e = localizationsJson;
            this.f3173i = str;
            this.f3174j = featureJson;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo40893invoke(String locale, String localeWithCountryCode) {
            Intrinsics3.m34267g(locale, "locale");
            Intrinsics3.m34267g(localeWithCountryCode, "localeWithCountryCode");
            String strM4321g = DnsProvidersParser.f3140a.m4321g(this.f3172e, this.f3173i, locale, localeWithCountryCode);
            return strM4321g == null ? this.f3174j.getDescription() : strM4321g;
        }
    }

    /* JADX INFO: renamed from: H3.a$i */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "locale", "localeWithCountryCode", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LocalizationsJson f3175e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f3176i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FeatureJson f3177j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LocalizationsJson localizationsJson, String str, FeatureJson featureJson) {
            super(2);
            this.f3175e = localizationsJson;
            this.f3176i = str;
            this.f3177j = featureJson;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo40893invoke(String locale, String localeWithCountryCode) {
            Intrinsics3.m34267g(locale, "locale");
            Intrinsics3.m34267g(localeWithCountryCode, "localeWithCountryCode");
            String strM4322h = DnsProvidersParser.f3140a.m4322h(this.f3175e, this.f3176i, locale, localeWithCountryCode);
            return strM4322h == null ? this.f3177j.getName() : strM4322h;
        }
    }

    /* JADX INFO: renamed from: H3.a$j */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "locale", "localeWithCountryCode", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LocalizationsJson f3178e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProviderJson f3179i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(LocalizationsJson localizationsJson, ProviderJson providerJson) {
            super(2);
            this.f3178e = localizationsJson;
            this.f3179i = providerJson;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo40893invoke(String locale, String localeWithCountryCode) {
            Intrinsics3.m34267g(locale, "locale");
            Intrinsics3.m34267g(localeWithCountryCode, "localeWithCountryCode");
            String strM4323i = DnsProvidersParser.f3140a.m4323i(this.f3178e, this.f3179i.getProviderId(), locale, localeWithCountryCode);
            return strM4323i == null ? this.f3179i.getDescription() : strM4323i;
        }
    }

    /* JADX INFO: renamed from: H3.a$k */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "locale", "localeWithCountryCode", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LocalizationsJson f3180e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProviderJson f3181i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(LocalizationsJson localizationsJson, ProviderJson providerJson) {
            super(2);
            this.f3180e = localizationsJson;
            this.f3181i = providerJson;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo40893invoke(String locale, String localeWithCountryCode) {
            Intrinsics3.m34267g(locale, "locale");
            Intrinsics3.m34267g(localeWithCountryCode, "localeWithCountryCode");
            String strM4324j = DnsProvidersParser.f3140a.m4324j(this.f3180e, this.f3181i.getProviderId(), locale, localeWithCountryCode);
            return strM4324j == null ? this.f3181i.getName() : strM4324j;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Feature2 m4319e(FeatureJson featureJson, LocalizationsJson localizations, String featureType) {
        return new Feature2(new i(localizations, featureType, featureJson), new h(localizations, featureType, featureJson), featureJson.getLogo(), featureType);
    }

    /* JADX INFO: renamed from: f */
    public final DnsProvider m4320f(ProviderJson providerJson, LocalizationsJson localizations, Map<String, FeatureJson> featureMap, DnsServersDataResolver resolver) {
        k kVar = new k(localizations, providerJson);
        j jVar = new j(localizations, providerJson);
        List<ServerJson> listM4344f = providerJson.m4344f();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM4344f, 10));
        for (ServerJson serverJson : listM4344f) {
            List<String> listM4348a = serverJson.m4348a();
            ArrayList arrayList2 = new ArrayList();
            for (String str : listM4348a) {
                FeatureJson featureJson = featureMap.get(str);
                Feature2 feature2M4319e = featureJson != null ? f3140a.m4319e(featureJson, localizations, str) : null;
                if (feature2M4319e != null) {
                    arrayList2.add(feature2M4319e);
                }
            }
            arrayList.add(new FeaturedDnsServer(serverJson.m4352e(), serverJson.getName(), serverJson.getId(), resolver.mo4360a(serverJson.getType()), arrayList2));
        }
        return new DnsProvider(kVar, jVar, arrayList, providerJson.getProviderId(), providerJson.getHomepage(), providerJson.getLogo());
    }

    /* JADX INFO: renamed from: g */
    public final String m4321g(LocalizationsJson localizations, String featureType, String locale, String localeWithCountryCode) {
        String description;
        Map<String, LocalizationEntryJson> map = localizations.m4336a().get(featureType);
        if (map == null) {
            return null;
        }
        LocalizationEntryJson localizationEntryJson = map.get(localeWithCountryCode);
        if (localizationEntryJson != null && (description = localizationEntryJson.getDescription()) != null) {
            return description;
        }
        LocalizationEntryJson localizationEntryJson2 = map.get(locale);
        if (localizationEntryJson2 != null) {
            return localizationEntryJson2.getDescription();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final String m4322h(LocalizationsJson localizations, String featureType, String locale, String localeWithCountryCode) {
        String name;
        Map<String, LocalizationEntryJson> map = localizations.m4336a().get(featureType);
        if (map == null) {
            return null;
        }
        LocalizationEntryJson localizationEntryJson = map.get(localeWithCountryCode);
        if (localizationEntryJson != null && (name = localizationEntryJson.getName()) != null) {
            return name;
        }
        LocalizationEntryJson localizationEntryJson2 = map.get(locale);
        if (localizationEntryJson2 != null) {
            return localizationEntryJson2.getName();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final String m4323i(LocalizationsJson localizations, int providerId, String locale, String localeWithCountryCode) {
        String description;
        Map<String, LocalizationEntryJson> map = localizations.m4337b().get(Integer.valueOf(providerId));
        if (map == null) {
            return null;
        }
        LocalizationEntryJson localizationEntryJson = map.get(localeWithCountryCode);
        if (localizationEntryJson != null && (description = localizationEntryJson.getDescription()) != null) {
            return description;
        }
        LocalizationEntryJson localizationEntryJson2 = map.get(locale);
        if (localizationEntryJson2 != null) {
            return localizationEntryJson2.getDescription();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final String m4324j(LocalizationsJson localizations, int providerId, String locale, String localeWithCountryCode) {
        String name;
        Map<String, LocalizationEntryJson> map = localizations.m4337b().get(Integer.valueOf(providerId));
        if (map == null) {
            return null;
        }
        LocalizationEntryJson localizationEntryJson = map.get(localeWithCountryCode);
        if (localizationEntryJson != null && (name = localizationEntryJson.getName()) != null) {
            return name;
        }
        LocalizationEntryJson localizationEntryJson2 = map.get(locale);
        if (localizationEntryJson2 != null) {
            return localizationEntryJson2.getName();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final List<DnsProvider> m4325k(String providersJson, String localizationsJson, String featuresJson, DnsServersDataResolver resolver, JsonSerializer2 jsonSerializer) {
        LocalizationsJson localizationsJson2;
        List list;
        Intrinsics3.m34267g(providersJson, "providersJson");
        Intrinsics3.m34267g(localizationsJson, "localizationsJson");
        Intrinsics3.m34267g(featuresJson, "featuresJson");
        Intrinsics3.m34267g(resolver, "resolver");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        List list2 = (List) jsonSerializer.mo13517b(providersJson, new ListDeserializer(ProviderJson.INSTANCE));
        if (list2 != null && (localizationsJson2 = (LocalizationsJson) jsonSerializer.mo13517b(localizationsJson, LocalizationsJson.INSTANCE)) != null && (list = (List) jsonSerializer.mo13517b(featuresJson, new ListDeserializer(FeatureJson.INSTANCE))) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((FeatureJson) obj).getType(), obj);
            }
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(f3140a.m4320f((ProviderJson) it.next(), localizationsJson2, linkedHashMap, resolver));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (CollectionExtensions.m39814a(((DnsProvider) obj2).m6259g())) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        return Collections4.m28624m();
    }
}
