package p093K2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p003A2.CollectionExtensions;
import p070H6._Ranges;
import p102L2.DnsProvider;
import p102L2.Feature2;
import p102L2.FeaturedDnsServer;
import p197V7.StringNumberConversions;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p303f3.DeserializedJsonView;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K2.a, reason: use source file name */
/* JADX INFO: compiled from: DnsProvidersParser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u0007()*+\u001c\u0017'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J1\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010#J1\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J1\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010&¨\u0006,"}, m19802d2 = {"LK2/a;", "", "<init>", "()V", "", "providersJson", "localizationsJson", "featuresJson", "LK2/b;", "resolver", "La3/c;", "jsonSerializer", "", "LL2/a;", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LK2/b;La3/c;)Ljava/util/List;", "LK2/a$e;", "providerJson", "LK2/a$d;", "localizations", "", "LK2/a$a;", "featureMap", "f", "(LK2/a$e;LK2/a$d;Ljava/util/Map;LK2/b;)LL2/a;", "featureJson", "featureType", "LL2/d;", "e", "(LK2/a$a;LK2/a$d;Ljava/lang/String;)LL2/d;", "", "providerId", "locale", "localeWithCountryCode", "j", "(LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "h", "(LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DnsProvidersParser {

    /* JADX INFO: renamed from: a */
    public static final DnsProvidersParser f2532a = new DnsProvidersParser();

    /* JADX INFO: renamed from: K2.a$a, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0012B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0018"}, m19802d2 = {"LK2/a$a;", "", "", Action.NAME_ATTRIBUTE, "type", "description", "logo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", DateTokenConverter.CONVERTER_KEY, "e", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: K2.a$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LK2/a$a$a;", "La3/a;", "LK2/a$a;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LK2/a$a;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<FeatureJson> {
            public Companion() {
            }

            @Override // p238a3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public FeatureJson mo7a(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                String strMo10221o2 = view.mo10221o("type");
                if (strMo10221o2 == null) {
                    strMo10221o2 = "";
                }
                String strMo10221o3 = view.mo10221o("description");
                if (strMo10221o3 == null) {
                    strMo10221o3 = "";
                }
                String strMo10221o4 = view.mo10221o("logo");
                return new FeatureJson(strMo10221o, strMo10221o2, strMo10221o3, strMo10221o4 != null ? strMo10221o4 : "");
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public FeatureJson(String name, String type, String description, String logo) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(description, "description");
            Intrinsics.m19859f(logo, "logo");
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
            return Intrinsics.m19854a(this.name, featureJson.name) && Intrinsics.m19854a(this.type, featureJson.type) && Intrinsics.m19854a(this.description, featureJson.description) && Intrinsics.m19854a(this.logo, featureJson.logo);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.description.hashCode()) * 31) + this.logo.hashCode();
        }

        public String toString() {
            return "FeatureJson(name=" + this.name + ", type=" + this.type + ", description=" + this.description + ", logo=" + this.logo + ")";
        }
    }

    /* JADX INFO: renamed from: K2.a$b */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LK2/a$b;", "La3/a;", "", "", "LK2/a$c;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Ljava/util/Map;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b implements JsonDeserializable<Map<String, ? extends Map<String, ? extends LocalizationEntryJson>>> {

        /* JADX INFO: renamed from: e */
        public static final b f2538e = new b();

        /* JADX INFO: renamed from: K2.a$b$a */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/a;", "featureView", "", "", "LK2/a$c;", "a", "(Lf3/a;)Ljava/util/Map;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, Map<String, ? extends LocalizationEntryJson>> {

            /* JADX INFO: renamed from: e */
            public static final a f2539e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, LocalizationEntryJson> invoke(DeserializedJsonView featureView) {
                Intrinsics.m19859f(featureView, "featureView");
                List<String> listMo10215i = featureView.mo10215i();
                if (listMo10215i == null) {
                    return Maps2.m21986h();
                }
                ArrayList arrayList = new ArrayList();
                for (String str : listMo10215i) {
                    LocalizationEntryJson localizationEntryJson = (LocalizationEntryJson) featureView.mo10222p(str, LocalizationEntryJson.INSTANCE);
                    Tuples tuplesM21624a = localizationEntryJson != null ? Tuples3.m21624a(str, localizationEntryJson) : null;
                    if (tuplesM21624a != null) {
                        arrayList.add(tuplesM21624a);
                    }
                }
                return Maps2.m21997s(arrayList);
            }
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<String, Map<String, LocalizationEntryJson>> mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            List<String> listMo10215i = view.mo10215i();
            if (listMo10215i == null) {
                return Maps2.m21986h();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : listMo10215i) {
                Map map = (Map) view.mo10217k(str, a.f2539e);
                Tuples tuplesM21624a = map == null ? null : Tuples3.m21624a(str, map);
                if (tuplesM21624a != null) {
                    arrayList.add(tuplesM21624a);
                }
            }
            return Maps2.m21997s(arrayList);
        }
    }

    /* JADX INFO: renamed from: K2.a$c, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0014"}, m19802d2 = {"LK2/a$c;", "", "", Action.NAME_ATTRIBUTE, "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class LocalizationEntryJson {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String description;

        /* JADX INFO: renamed from: K2.a$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LK2/a$c$a;", "La3/a;", "LK2/a$c;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LK2/a$c;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<LocalizationEntryJson> {
            public Companion() {
            }

            @Override // p238a3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LocalizationEntryJson mo7a(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return new LocalizationEntryJson(view.mo10221o(Action.NAME_ATTRIBUTE), view.mo10221o("description"));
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
            return Intrinsics.m19854a(this.name, localizationEntryJson.name) && Intrinsics.m19854a(this.description, localizationEntryJson.description);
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

    /* JADX INFO: renamed from: K2.a$d, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012BG\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u0002\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R/\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R/\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"LK2/a$d;", "", "", "", "", "LK2/a$c;", "providers", "features", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "c", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class LocalizationsJson {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Map<Integer, Map<String, LocalizationEntryJson>> providers;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Map<String, Map<String, LocalizationEntryJson>> features;

        /* JADX INFO: renamed from: K2.a$d$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LK2/a$d$a;", "La3/a;", "LK2/a$d;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LK2/a$d;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<LocalizationsJson> {
            public Companion() {
            }

            @Override // p238a3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LocalizationsJson mo7a(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Map map = (Map) view.mo10222p("providers", f.f2553e);
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                Map map2 = (Map) view.mo10222p("features", b.f2538e);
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
            Intrinsics.m19859f(providers, "providers");
            Intrinsics.m19859f(features, "features");
            this.providers = providers;
            this.features = features;
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, Map<String, LocalizationEntryJson>> m3241a() {
            return this.features;
        }

        /* JADX INFO: renamed from: b */
        public final Map<Integer, Map<String, LocalizationEntryJson>> m3242b() {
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
            return Intrinsics.m19854a(this.providers, localizationsJson.providers) && Intrinsics.m19854a(this.features, localizationsJson.features);
        }

        public int hashCode() {
            return (this.providers.hashCode() * 31) + this.features.hashCode();
        }

        public String toString() {
            return "LocalizationsJson(providers=" + this.providers + ", features=" + this.features + ")";
        }
    }

    /* JADX INFO: renamed from: K2.a$e, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\b\u0018\u0000  2\u00020\u0001:\u0001\u0016BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0019\u0010\u000fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006!"}, m19802d2 = {"LK2/a$e;", "", "", "providerId", "", Action.NAME_ATTRIBUTE, "description", "logo", "homepage", "", "LK2/a$g;", "servers", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "c", "f", "Ljava/util/List;", "()Ljava/util/List;", "g", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: K2.a$e$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LK2/a$e$a;", "La3/a;", "LK2/a$e;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LK2/a$e;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<ProviderJson> {
            public Companion() {
            }

            @Override // p238a3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ProviderJson mo7a(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Integer numMo10208b = view.mo10208b("providerId");
                int iIntValue = numMo10208b != null ? numMo10208b.intValue() : 0;
                String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
                String str = strMo10221o == null ? "" : strMo10221o;
                String strMo10221o2 = view.mo10221o("description");
                String str2 = strMo10221o2 == null ? "" : strMo10221o2;
                String strMo10221o3 = view.mo10221o("logo");
                String strMo10221o4 = view.mo10221o("homepage");
                List listMo10212f = view.mo10212f("servers", ServerJson.INSTANCE);
                if (listMo10212f == null) {
                    listMo10212f = Collections5.m22325m();
                }
                return new ProviderJson(iIntValue, str, str2, strMo10221o3, strMo10221o4, listMo10212f);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public ProviderJson(int i9, String name, String description, String str, String str2, List<ServerJson> servers) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(description, "description");
            Intrinsics.m19859f(servers, "servers");
            this.providerId = i9;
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
            return this.providerId == providerJson.providerId && Intrinsics.m19854a(this.name, providerJson.name) && Intrinsics.m19854a(this.description, providerJson.description) && Intrinsics.m19854a(this.logo, providerJson.logo) && Intrinsics.m19854a(this.homepage, providerJson.homepage) && Intrinsics.m19854a(this.servers, providerJson.servers);
        }

        /* JADX INFO: renamed from: f */
        public final List<ServerJson> m3249f() {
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

    /* JADX INFO: renamed from: K2.a$f */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LK2/a$f;", "La3/a;", "", "", "", "LK2/a$c;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Ljava/util/Map;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f implements JsonDeserializable<Map<Integer, ? extends Map<String, ? extends LocalizationEntryJson>>> {

        /* JADX INFO: renamed from: e */
        public static final f f2553e = new f();

        /* JADX INFO: renamed from: K2.a$f$a */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/a;", "providerView", "", "", "LK2/a$c;", "a", "(Lf3/a;)Ljava/util/Map;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, Map<String, ? extends LocalizationEntryJson>> {

            /* JADX INFO: renamed from: e */
            public static final a f2554e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, LocalizationEntryJson> invoke(DeserializedJsonView providerView) {
                Intrinsics.m19859f(providerView, "providerView");
                List<String> listMo10215i = providerView.mo10215i();
                if (listMo10215i == null) {
                    return Maps2.m21986h();
                }
                ArrayList arrayList = new ArrayList();
                for (String str : listMo10215i) {
                    LocalizationEntryJson localizationEntryJson = (LocalizationEntryJson) providerView.mo10222p(str, LocalizationEntryJson.INSTANCE);
                    Tuples tuplesM21624a = localizationEntryJson != null ? Tuples3.m21624a(str, localizationEntryJson) : null;
                    if (tuplesM21624a != null) {
                        arrayList.add(tuplesM21624a);
                    }
                }
                return Maps2.m21997s(arrayList);
            }
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<Integer, Map<String, LocalizationEntryJson>> mo7a(DeserializedJsonView view) {
            Map map;
            Intrinsics.m19859f(view, "view");
            List<String> listMo10215i = view.mo10215i();
            if (listMo10215i == null) {
                return Maps2.m21986h();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : listMo10215i) {
                Integer numM7120m = StringNumberConversions.m7120m(str);
                Tuples tuplesM21624a = null;
                if (numM7120m != null && (map = (Map) view.mo10217k(str, a.f2554e)) != null) {
                    tuplesM21624a = Tuples3.m21624a(numM7120m, map);
                }
                if (tuplesM21624a != null) {
                    arrayList.add(tuplesM21624a);
                }
            }
            return Maps2.m21997s(arrayList);
        }
    }

    /* JADX INFO: renamed from: K2.a$g, reason: from toString */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\b\u0018\u0000  2\u00020\u0001:\u0001\u0015BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006!"}, m19802d2 = {"LK2/a$g;", "", "", "id", "providerId", "", Action.NAME_ATTRIBUTE, "type", "", "upstreams", "features", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "getProviderId", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "g", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: K2.a$g$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DnsProvidersParser.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LK2/a$g$a;", "La3/a;", "LK2/a$g;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LK2/a$g;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<ServerJson> {

            /* JADX INFO: renamed from: K2.a$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsProvidersParser.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7690a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7690a f2562e = new C7690a();

                public C7690a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView it) {
                    Intrinsics.m19859f(it, "it");
                    String strMo10211e = it.mo10211e();
                    return strMo10211e == null ? "" : strMo10211e;
                }
            }

            /* JADX INFO: renamed from: K2.a$g$a$b */
            /* JADX INFO: compiled from: DnsProvidersParser.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final b f2563e = new b();

                public b() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView it) {
                    Intrinsics.m19859f(it, "it");
                    String strMo10211e = it.mo10211e();
                    return strMo10211e == null ? "" : strMo10211e;
                }
            }

            public Companion() {
            }

            @Override // p238a3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ServerJson mo7a(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Integer numMo10208b = view.mo10208b("id");
                int iIntValue = numMo10208b != null ? numMo10208b.intValue() : 0;
                Integer numMo10208b2 = view.mo10208b("providerId");
                int iIntValue2 = numMo10208b2 != null ? numMo10208b2.intValue() : 0;
                String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                String str = strMo10221o;
                String strMo10221o2 = view.mo10221o("type");
                if (strMo10221o2 == null) {
                    strMo10221o2 = "dns";
                }
                String str2 = strMo10221o2;
                List listMo10219m = view.mo10219m("upstreams", C7690a.f2562e);
                if (listMo10219m == null) {
                    listMo10219m = Collections5.m22325m();
                }
                List list = listMo10219m;
                List listMo10219m2 = view.mo10219m("features", b.f2563e);
                if (listMo10219m2 == null) {
                    listMo10219m2 = Collections5.m22325m();
                }
                return new ServerJson(iIntValue, iIntValue2, str, str2, list, listMo10219m2);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public ServerJson(int i9, int i10, String name, String type, List<String> upstreams, List<String> features) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(upstreams, "upstreams");
            Intrinsics.m19859f(features, "features");
            this.id = i9;
            this.providerId = i10;
            this.name = name;
            this.type = type;
            this.upstreams = upstreams;
            this.features = features;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m3253a() {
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
        public final List<String> m3257e() {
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
            return this.id == serverJson.id && this.providerId == serverJson.providerId && Intrinsics.m19854a(this.name, serverJson.name) && Intrinsics.m19854a(this.type, serverJson.type) && Intrinsics.m19854a(this.upstreams, serverJson.upstreams) && Intrinsics.m19854a(this.features, serverJson.features);
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.providerId)) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.upstreams.hashCode()) * 31) + this.features.hashCode();
        }

        public String toString() {
            return "ServerJson(id=" + this.id + ", providerId=" + this.providerId + ", name=" + this.name + ", type=" + this.type + ", upstreams=" + this.upstreams + ", features=" + this.features + ")";
        }
    }

    /* JADX INFO: renamed from: K2.a$h */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "locale", "localeWithCountryCode", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LocalizationsJson f2564e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f2565i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FeatureJson f2566j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(LocalizationsJson localizationsJson, String str, FeatureJson featureJson) {
            super(2);
            this.f2564e = localizationsJson;
            this.f2565i = str;
            this.f2566j = featureJson;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo26418invoke(String locale, String localeWithCountryCode) {
            Intrinsics.m19859f(locale, "locale");
            Intrinsics.m19859f(localeWithCountryCode, "localeWithCountryCode");
            String strM3226g = DnsProvidersParser.f2532a.m3226g(this.f2564e, this.f2565i, locale, localeWithCountryCode);
            return strM3226g == null ? this.f2566j.getDescription() : strM3226g;
        }
    }

    /* JADX INFO: renamed from: K2.a$i */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "locale", "localeWithCountryCode", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LocalizationsJson f2567e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f2568i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FeatureJson f2569j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LocalizationsJson localizationsJson, String str, FeatureJson featureJson) {
            super(2);
            this.f2567e = localizationsJson;
            this.f2568i = str;
            this.f2569j = featureJson;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo26418invoke(String locale, String localeWithCountryCode) {
            Intrinsics.m19859f(locale, "locale");
            Intrinsics.m19859f(localeWithCountryCode, "localeWithCountryCode");
            String strM3227h = DnsProvidersParser.f2532a.m3227h(this.f2567e, this.f2568i, locale, localeWithCountryCode);
            return strM3227h == null ? this.f2569j.getName() : strM3227h;
        }
    }

    /* JADX INFO: renamed from: K2.a$j */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "locale", "localeWithCountryCode", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LocalizationsJson f2570e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProviderJson f2571i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(LocalizationsJson localizationsJson, ProviderJson providerJson) {
            super(2);
            this.f2570e = localizationsJson;
            this.f2571i = providerJson;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo26418invoke(String locale, String localeWithCountryCode) {
            Intrinsics.m19859f(locale, "locale");
            Intrinsics.m19859f(localeWithCountryCode, "localeWithCountryCode");
            String strM3228i = DnsProvidersParser.f2532a.m3228i(this.f2570e, this.f2571i.getProviderId(), locale, localeWithCountryCode);
            return strM3228i == null ? this.f2571i.getDescription() : strM3228i;
        }
    }

    /* JADX INFO: renamed from: K2.a$k */
    /* JADX INFO: compiled from: DnsProvidersParser.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "locale", "localeWithCountryCode", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LocalizationsJson f2572e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProviderJson f2573i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(LocalizationsJson localizationsJson, ProviderJson providerJson) {
            super(2);
            this.f2572e = localizationsJson;
            this.f2573i = providerJson;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo26418invoke(String locale, String localeWithCountryCode) {
            Intrinsics.m19859f(locale, "locale");
            Intrinsics.m19859f(localeWithCountryCode, "localeWithCountryCode");
            String strM3229j = DnsProvidersParser.f2532a.m3229j(this.f2572e, this.f2573i.getProviderId(), locale, localeWithCountryCode);
            return strM3229j == null ? this.f2573i.getName() : strM3229j;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Feature2 m3224e(FeatureJson featureJson, LocalizationsJson localizations, String featureType) {
        return new Feature2(new i(localizations, featureType, featureJson), new h(localizations, featureType, featureJson), featureJson.getLogo(), featureType);
    }

    /* JADX INFO: renamed from: f */
    public final DnsProvider m3225f(ProviderJson providerJson, LocalizationsJson localizations, Map<String, FeatureJson> featureMap, DnsServersDataResolver resolver) {
        k kVar = new k(localizations, providerJson);
        j jVar = new j(localizations, providerJson);
        List<ServerJson> listM3249f = providerJson.m3249f();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM3249f, 10));
        for (ServerJson serverJson : listM3249f) {
            List<String> listM3253a = serverJson.m3253a();
            ArrayList arrayList2 = new ArrayList();
            for (String str : listM3253a) {
                FeatureJson featureJson = featureMap.get(str);
                Feature2 feature2M3224e = featureJson != null ? f2532a.m3224e(featureJson, localizations, str) : null;
                if (feature2M3224e != null) {
                    arrayList2.add(feature2M3224e);
                }
            }
            arrayList.add(new FeaturedDnsServer(serverJson.m3257e(), serverJson.getName(), serverJson.getId(), resolver.mo3265a(serverJson.getType()), arrayList2));
        }
        return new DnsProvider(kVar, jVar, arrayList, providerJson.getProviderId(), providerJson.getHomepage(), providerJson.getLogo());
    }

    /* JADX INFO: renamed from: g */
    public final String m3226g(LocalizationsJson localizations, String featureType, String locale, String localeWithCountryCode) {
        String description;
        Map<String, LocalizationEntryJson> map = localizations.m3241a().get(featureType);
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
    public final String m3227h(LocalizationsJson localizations, String featureType, String locale, String localeWithCountryCode) {
        String name;
        Map<String, LocalizationEntryJson> map = localizations.m3241a().get(featureType);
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
    public final String m3228i(LocalizationsJson localizations, int providerId, String locale, String localeWithCountryCode) {
        String description;
        Map<String, LocalizationEntryJson> map = localizations.m3242b().get(Integer.valueOf(providerId));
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
    public final String m3229j(LocalizationsJson localizations, int providerId, String locale, String localeWithCountryCode) {
        String name;
        Map<String, LocalizationEntryJson> map = localizations.m3242b().get(Integer.valueOf(providerId));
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
    public final List<DnsProvider> m3230k(String providersJson, String localizationsJson, String featuresJson, DnsServersDataResolver resolver, JsonSerializer2 jsonSerializer) {
        LocalizationsJson localizationsJson2;
        List list;
        Intrinsics.m19859f(providersJson, "providersJson");
        Intrinsics.m19859f(localizationsJson, "localizationsJson");
        Intrinsics.m19859f(featuresJson, "featuresJson");
        Intrinsics.m19859f(resolver, "resolver");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        List list2 = (List) jsonSerializer.mo8706a(providersJson, new ListDeserializer(ProviderJson.INSTANCE));
        if (list2 != null && (localizationsJson2 = (LocalizationsJson) jsonSerializer.mo8706a(localizationsJson, LocalizationsJson.INSTANCE)) != null && (list = (List) jsonSerializer.mo8706a(featuresJson, new ListDeserializer(FeatureJson.INSTANCE))) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((FeatureJson) obj).getType(), obj);
            }
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(f2532a.m3225f((ProviderJson) it.next(), localizationsJson2, linkedHashMap, resolver));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (CollectionExtensions.m85a(((DnsProvider) obj2).m3488f())) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        return Collections5.m22325m();
    }
}
