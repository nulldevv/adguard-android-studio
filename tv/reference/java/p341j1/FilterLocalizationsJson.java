package p341j1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p293e3.ObjectValueMapDeserializers;
import p293e3.ObjectValueMapDeserializers2;
import p293e3.ObjectValueMapSerializer;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p331i1.LocalizationInfo;
import p376m6.Unit;
import p386n6.Maps2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j1.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterLocalizationsJson.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00182\u00020\u0001:\u0001\u0014BS\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002\u0012$\b\u0002\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R3\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R3\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m19802d2 = {"Lj1/a;", "La3/b;", "", "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "filters", "tags", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "e", "Ljava/util/Map;", "c", "()Ljava/util/Map;", IntegerTokenConverter.CONVERTER_KEY, DateTokenConverter.CONVERTER_KEY, "j", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilterLocalizationsJson implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k */
    public static final JsonDeserializable<Map<String, LocalizationInfo>> f16127k = new ObjectValueMapDeserializers2(b.f16132e);

    /* JADX INFO: renamed from: l */
    public static final JsonDeserializable<Map<Integer, Map<String, LocalizationInfo>>> f16128l = new ObjectValueMapDeserializers(a.f16131e);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Map<Integer, Map<String, LocalizationInfo>> filters;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Map<Integer, Map<String, LocalizationInfo>> tags;

    /* JADX INFO: renamed from: j1.a$a */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00040\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"La3/a;", "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<JsonDeserializable<Map<String, ? extends LocalizationInfo>>> {

        /* JADX INFO: renamed from: e */
        public static final a f16131e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, LocalizationInfo>> invoke() {
            return FilterLocalizationsJson.f16127k;
        }
    }

    /* JADX INFO: renamed from: j1.a$b */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"La3/a;", "Li1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<JsonDeserializable<LocalizationInfo>> {

        /* JADX INFO: renamed from: e */
        public static final b f16132e = new b();

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<LocalizationInfo> invoke() {
            return LocalizationInfo.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: j1.a$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR6\u0010\u000e\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\tj\u0002`\r0\t0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\tj\u0002`\r0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"Lj1/a$c;", "La3/a;", "Lj1/a;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lj1/a;", "", "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "IntToLocaleMapDeserializer", "La3/a;", "LocaleMapDeserializer", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilterLocalizationsJson> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilterLocalizationsJson mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            Map mapM21986h = (Map) view.mo10222p("filters", FilterLocalizationsJson.f16128l);
            if (mapM21986h == null) {
                mapM21986h = Maps2.m21986h();
            }
            Map mapM21986h2 = (Map) view.mo10222p("tags", FilterLocalizationsJson.f16128l);
            if (mapM21986h2 == null) {
                mapM21986h2 = Maps2.m21986h();
            }
            return new FilterLocalizationsJson(mapM21986h, mapM21986h2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: j1.a$d */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "filtersView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<SerializedJsonView, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18748a(SerializedJsonView filtersView) {
            Intrinsics.m19859f(filtersView, "filtersView");
            for (Map.Entry<Integer, Map<String, LocalizationInfo>> entry : FilterLocalizationsJson.this.m18743c().entrySet()) {
                filtersView.mo10248n(String.valueOf(entry.getKey().intValue()), new ObjectValueMapSerializer(entry.getValue()));
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m18748a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: j1.a$e */
    /* JADX INFO: compiled from: FilterLocalizationsJson.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "tagsView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<SerializedJsonView, Unit> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18749a(SerializedJsonView tagsView) {
            Intrinsics.m19859f(tagsView, "tagsView");
            for (Map.Entry<Integer, Map<String, LocalizationInfo>> entry : FilterLocalizationsJson.this.m18744d().entrySet()) {
                tagsView.mo10248n(String.valueOf(entry.getKey().intValue()), new ObjectValueMapSerializer(entry.getValue()));
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m18749a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterLocalizationsJson() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    public final Map<Integer, Map<String, LocalizationInfo>> m18743c() {
        return this.filters;
    }

    /* JADX INFO: renamed from: d */
    public final Map<Integer, Map<String, LocalizationInfo>> m18744d() {
        return this.tags;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10235a("filters", new d());
        view.mo10235a("tags", new e());
    }

    public String toString() {
        return "FilterLocalizationsJson(filters=" + this.filters + ", tags=" + this.tags + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterLocalizationsJson(Map<Integer, ? extends Map<String, LocalizationInfo>> filters, Map<Integer, ? extends Map<String, LocalizationInfo>> tags) {
        Intrinsics.m19859f(filters, "filters");
        Intrinsics.m19859f(tags, "tags");
        this.filters = filters;
        this.tags = tags;
    }

    public /* synthetic */ FilterLocalizationsJson(Map map, Map map2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Maps2.m21986h() : map, (i9 & 2) != 0 ? Maps2.m21986h() : map2);
    }
}
