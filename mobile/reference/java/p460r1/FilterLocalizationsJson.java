package p460r1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p280b4.ObjectValueMapDeserializers;
import p280b4.ObjectValueMapDeserializers2;
import p280b4.ObjectValueMapSerializer;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7.Maps2;
import p449q1.LocalizationInfo;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: r1.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterLocalizationsJson.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00182\u00020\u0001:\u0001\u0014BS\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002\u0012$\b\u0002\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R3\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R3\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m34209d2 = {"Lr1/a;", "LX3/b;", "", "", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "filters", "tags", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "e", "Ljava/util/Map;", "c", "()Ljava/util/Map;", IntegerTokenConverter.CONVERTER_KEY, DateTokenConverter.CONVERTER_KEY, "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterLocalizationsJson implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k */
    public static final JsonDeserializable<Map<String, LocalizationInfo>> f39527k = new ObjectValueMapDeserializers2(b.f39532e);

    /* JADX INFO: renamed from: l */
    public static final JsonDeserializable<Map<Integer, Map<String, LocalizationInfo>>> f39528l = new ObjectValueMapDeserializers(a.f39531e);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Map<Integer, Map<String, LocalizationInfo>> filters;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Map<Integer, Map<String, LocalizationInfo>> tags;

    /* JADX INFO: renamed from: r1.a$a */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00040\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LX3/a;", "", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends LocalizationInfo>>> {

        /* JADX INFO: renamed from: e */
        public static final a f39531e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, LocalizationInfo>> invoke() {
            return FilterLocalizationsJson.f39527k;
        }
    }

    /* JADX INFO: renamed from: r1.a$b */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo>> {

        /* JADX INFO: renamed from: e */
        public static final b f39532e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<LocalizationInfo> invoke() {
            return LocalizationInfo.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: r1.a$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR6\u0010\u000e\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\tj\u0002`\r0\t0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\tj\u0002`\r0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"Lr1/a$c;", "LX3/a;", "Lr1/a;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lr1/a;", "", "", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "IntToLocaleMapDeserializer", "LX3/a;", "LocaleMapDeserializer", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilterLocalizationsJson> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilterLocalizationsJson mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Map mapM28278h = (Map) view.mo13979q("filters", FilterLocalizationsJson.f39528l);
            if (mapM28278h == null) {
                mapM28278h = Maps2.m28278h();
            }
            Map mapM28278h2 = (Map) view.mo13979q("tags", FilterLocalizationsJson.f39528l);
            if (mapM28278h2 == null) {
                mapM28278h2 = Maps2.m28278h();
            }
            return new FilterLocalizationsJson(mapM28278h, mapM28278h2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: r1.a$d */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "filtersView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<SerializedJsonView, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m37721a(SerializedJsonView filtersView) {
            Intrinsics3.m34267g(filtersView, "filtersView");
            for (Map.Entry<Integer, Map<String, LocalizationInfo>> entry : FilterLocalizationsJson.this.m37716c().entrySet()) {
                filtersView.mo13995c(String.valueOf(entry.getKey().intValue()), new ObjectValueMapSerializer(entry.getValue()));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m37721a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: r1.a$e */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "tagsView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<SerializedJsonView, Unit> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m37722a(SerializedJsonView tagsView) {
            Intrinsics3.m34267g(tagsView, "tagsView");
            for (Map.Entry<Integer, Map<String, LocalizationInfo>> entry : FilterLocalizationsJson.this.m37717d().entrySet()) {
                tagsView.mo13995c(String.valueOf(entry.getKey().intValue()), new ObjectValueMapSerializer(entry.getValue()));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m37722a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterLocalizationsJson() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    public final Map<Integer, Map<String, LocalizationInfo>> m37716c() {
        return this.filters;
    }

    /* JADX INFO: renamed from: d */
    public final Map<Integer, Map<String, LocalizationInfo>> m37717d() {
        return this.tags;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13994b("filters", new d());
        view.mo13994b("tags", new e());
    }

    public String toString() {
        return "FilterLocalizationsJson(filters=" + this.filters + ", tags=" + this.tags + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterLocalizationsJson(Map<Integer, ? extends Map<String, LocalizationInfo>> filters, Map<Integer, ? extends Map<String, LocalizationInfo>> tags) {
        Intrinsics3.m34267g(filters, "filters");
        Intrinsics3.m34267g(tags, "tags");
        this.filters = filters;
        this.tags = tags;
    }

    public /* synthetic */ FilterLocalizationsJson(Map map, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Maps2.m28278h() : map, (i10 & 2) != 0 ? Maps2.m28278h() : map2);
    }
}
