package p220W;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import java.util.Set;
import p060G.FilterEventType;
import p060G.FilterRequestOrigin;
import p060G.FilterRequestType;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p308d3.ResourceType;
import p323e7.Unit;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W.a, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012\"\u0004\b\u001d\u0010\u0014R*\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0010\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R*\u0010&\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b%\u0010\u0012\"\u0004\b\u001c\u0010\u0014R*\u0010(\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b'\u0010\u0012\"\u0004\b \u0010\u0014R$\u0010.\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010*\u001a\u0004\b\u0017\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m34209d2 = {"LW/a;", "LX3/b;", "LX3/a;", "<init>", "()V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Lc4/a;", "b", "(Lc4/a;)LW/a;", "", "LG/g;", "e", "Ljava/util/Set;", "g", "()Ljava/util/Set;", "n", "(Ljava/util/Set;)V", "filterRequestTypes", "LG/f;", IntegerTokenConverter.CONVERTER_KEY, "f", "m", "filterRequestOrigins", "LG/e;", "j", "l", "filterEventTypes", "Ld3/a;", "k", "h", "o", "filterResourceTypes", "", "c", "filterApps", DateTokenConverter.CONVERTER_KEY, "filterCompanies", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "p", "(Ljava/lang/Boolean;)V", "showUniqueUrlsOnly", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringLogImpExData implements JsonSerializable2, JsonDeserializable<FilteringLogImpExData> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Set<? extends FilterRequestType> filterRequestTypes;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Set<? extends FilterRequestOrigin> filterRequestOrigins;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Set<? extends FilterEventType> filterEventTypes;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Set<? extends ResourceType> filterResourceTypes;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Set<String> filterApps;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Set<String> filterCompanies;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Boolean showUniqueUrlsOnly;

    /* JADX INFO: renamed from: W.a$a */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final a f11307e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: W.a$b */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG/g;", "a", "(Lc4/a;)LG/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<DeserializedJsonView, FilterRequestType> {

        /* JADX INFO: renamed from: e */
        public static final b f11308e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterRequestType invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return FilterRequestType.INSTANCE.m3348a(arrayView.mo13967e());
        }
    }

    /* JADX INFO: renamed from: W.a$c */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG/f;", "a", "(Lc4/a;)LG/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, FilterRequestOrigin> {

        /* JADX INFO: renamed from: e */
        public static final c f11309e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterRequestOrigin invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return FilterRequestOrigin.INSTANCE.m3347a(arrayView.mo13967e());
        }
    }

    /* JADX INFO: renamed from: W.a$d */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG/e;", "a", "(Lc4/a;)LG/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<DeserializedJsonView, FilterEventType> {

        /* JADX INFO: renamed from: e */
        public static final d f11310e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterEventType invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return FilterEventType.INSTANCE.m3346a(arrayView.mo13967e());
        }
    }

    /* JADX INFO: renamed from: W.a$e */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Ld3/a;", "a", "(Lc4/a;)Ld3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<DeserializedJsonView, ResourceType> {

        /* JADX INFO: renamed from: e */
        public static final e f11311e = new e();

        /* JADX INFO: renamed from: W.a$e$a */
        /* JADX INFO: compiled from: FilteringLogImpExData.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ EnumEntries<ResourceType> f11312a = EnumEntries2.m35125a(ResourceType.values());
        }

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ResourceType invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            String strMo13967e = arrayView.mo13967e();
            ResourceType resourceType = null;
            if (strMo13967e == null) {
                return null;
            }
            for (ResourceType resourceType2 : a.f11312a) {
                if (Intrinsics3.m34262b(resourceType2.name(), strMo13967e)) {
                    resourceType = resourceType2;
                    break;
                }
            }
            return resourceType;
        }
    }

    /* JADX INFO: renamed from: W.a$f */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final f f11313e = new f();

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: W.a$g */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "LG/g;", "type", "Le7/E;", "a", "(Lc4/b;LG/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<SerializedJsonView, FilterRequestType, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f11314e = new g();

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12797a(SerializedJsonView arrayView, FilterRequestType type) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(type, "type");
            arrayView.mo13999g(type.toJsonString());
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, FilterRequestType filterRequestType) {
            m12797a(serializedJsonView, filterRequestType);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W.a$h */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "LG/f;", "origin", "Le7/E;", "a", "(Lc4/b;LG/f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<SerializedJsonView, FilterRequestOrigin, Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f11315e = new h();

        public h() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12798a(SerializedJsonView arrayView, FilterRequestOrigin origin) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(origin, "origin");
            arrayView.mo13999g(origin.toJsonString());
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, FilterRequestOrigin filterRequestOrigin) {
            m12798a(serializedJsonView, filterRequestOrigin);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W.a$i */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "LG/e;", "type", "Le7/E;", "a", "(Lc4/b;LG/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<SerializedJsonView, FilterEventType, Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f11316e = new i();

        public i() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12799a(SerializedJsonView arrayView, FilterEventType type) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(type, "type");
            arrayView.mo13999g(type.toJsonString());
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, FilterEventType filterEventType) {
            m12799a(serializedJsonView, filterEventType);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W.a$j */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "Ld3/a;", "type", "Le7/E;", "a", "(Lc4/b;Ld3/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<SerializedJsonView, ResourceType, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f11317e = new j();

        public j() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12800a(SerializedJsonView arrayView, ResourceType type) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(type, "type");
            arrayView.mo13999g(type.name());
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, ResourceType resourceType) {
            m12800a(serializedJsonView, resourceType);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W.a$k */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "app", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final k f11318e = new k();

        public k() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12801a(SerializedJsonView arrayView, String app) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(app, "app");
            arrayView.mo13999g(app);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m12801a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W.a$l */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "company", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final l f11319e = new l();

        public l() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12802a(SerializedJsonView arrayView, String company) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(company, "company");
            arrayView.mo13999g(company);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m12802a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FilteringLogImpExData mo0a(DeserializedJsonView view) {
        List listM28211i0;
        Set<String> setM28202d1;
        List listM28211i1;
        Set<String> setM28202d2;
        List listM28211i2;
        Set<? extends ResourceType> setM28202d3;
        List listM28211i3;
        Set<? extends FilterEventType> setM28202d4;
        List listM28211i4;
        Set<? extends FilterRequestOrigin> setM28202d5;
        List listM28211i5;
        Set<? extends FilterRequestType> setM28202d6;
        Intrinsics3.m34267g(view, "view");
        List listMo13975m = view.mo13975m(DataKey.FilterRequestsTypes.getIdentifier(), b.f11308e);
        if (listMo13975m != null && (listM28211i5 = _Collections.m28211i0(listMo13975m)) != null && (setM28202d6 = _Collections.m28202d1(listM28211i5)) != null) {
            this.filterRequestTypes = setM28202d6;
        }
        List listMo13975m2 = view.mo13975m(DataKey.FilterRequestsOrigins.getIdentifier(), c.f11309e);
        if (listMo13975m2 != null && (listM28211i4 = _Collections.m28211i0(listMo13975m2)) != null && (setM28202d5 = _Collections.m28202d1(listM28211i4)) != null) {
            this.filterRequestOrigins = setM28202d5;
        }
        List listMo13975m3 = view.mo13975m(DataKey.FilterEventTypes.getIdentifier(), d.f11310e);
        if (listMo13975m3 != null && (listM28211i3 = _Collections.m28211i0(listMo13975m3)) != null && (setM28202d4 = _Collections.m28202d1(listM28211i3)) != null) {
            this.filterEventTypes = setM28202d4;
        }
        List listMo13975m4 = view.mo13975m(DataKey.FilterResourceTypes.getIdentifier(), e.f11311e);
        if (listMo13975m4 != null && (listM28211i2 = _Collections.m28211i0(listMo13975m4)) != null && (setM28202d3 = _Collections.m28202d1(listM28211i2)) != null) {
            this.filterResourceTypes = setM28202d3;
        }
        List listMo13975m5 = view.mo13975m(DataKey.FilterApps.getIdentifier(), f.f11313e);
        if (listMo13975m5 != null && (listM28211i1 = _Collections.m28211i0(listMo13975m5)) != null && (setM28202d2 = _Collections.m28202d1(listM28211i1)) != null) {
            this.filterApps = setM28202d2;
        }
        List listMo13975m6 = view.mo13975m(DataKey.FilterCompanies.getIdentifier(), a.f11307e);
        if (listMo13975m6 != null && (listM28211i0 = _Collections.m28211i0(listMo13975m6)) != null && (setM28202d1 = _Collections.m28202d1(listM28211i0)) != null) {
            this.filterCompanies = setM28202d1;
        }
        Boolean boolMo13969g = view.mo13969g(DataKey.ShowUniqueUrlsOnly.getIdentifier());
        if (boolMo13969g != null) {
            this.showUniqueUrlsOnly = boolMo13969g;
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final Set<String> m12777c() {
        return this.filterApps;
    }

    /* JADX INFO: renamed from: d */
    public final Set<String> m12778d() {
        return this.filterCompanies;
    }

    /* JADX INFO: renamed from: e */
    public final Set<FilterEventType> m12779e() {
        return this.filterEventTypes;
    }

    /* JADX INFO: renamed from: f */
    public final Set<FilterRequestOrigin> m12780f() {
        return this.filterRequestOrigins;
    }

    /* JADX INFO: renamed from: g */
    public final Set<FilterRequestType> m12781g() {
        return this.filterRequestTypes;
    }

    /* JADX INFO: renamed from: h */
    public final Set<ResourceType> m12782h() {
        return this.filterResourceTypes;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getShowUniqueUrlsOnly() {
        return this.showUniqueUrlsOnly;
    }

    /* JADX INFO: renamed from: j */
    public final void m12784j(Set<String> set) {
        this.filterApps = set;
    }

    /* JADX INFO: renamed from: k */
    public final void m12785k(Set<String> set) {
        this.filterCompanies = set;
    }

    /* JADX INFO: renamed from: l */
    public final void m12786l(Set<? extends FilterEventType> set) {
        this.filterEventTypes = set;
    }

    /* JADX INFO: renamed from: m */
    public final void m12787m(Set<? extends FilterRequestOrigin> set) {
        this.filterRequestOrigins = set;
    }

    /* JADX INFO: renamed from: n */
    public final void m12788n(Set<? extends FilterRequestType> set) {
        this.filterRequestTypes = set;
    }

    /* JADX INFO: renamed from: o */
    public final void m12789o(Set<? extends ResourceType> set) {
        this.filterResourceTypes = set;
    }

    /* JADX INFO: renamed from: p */
    public final void m12790p(Boolean bool) {
        this.showUniqueUrlsOnly = bool;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        Set<? extends FilterRequestType> set = this.filterRequestTypes;
        if (set != null) {
            view.mo14000h(DataKey.FilterRequestsTypes.getIdentifier(), _Collections.m28194Z0(set), g.f11314e);
        }
        Set<? extends FilterRequestOrigin> set2 = this.filterRequestOrigins;
        if (set2 != null) {
            view.mo14000h(DataKey.FilterRequestsOrigins.getIdentifier(), _Collections.m28194Z0(set2), h.f11315e);
        }
        Set<? extends FilterEventType> set3 = this.filterEventTypes;
        if (set3 != null) {
            view.mo14000h(DataKey.FilterEventTypes.getIdentifier(), _Collections.m28194Z0(set3), i.f11316e);
        }
        Set<? extends ResourceType> set4 = this.filterResourceTypes;
        if (set4 != null) {
            view.mo14000h(DataKey.FilterResourceTypes.getIdentifier(), _Collections.m28194Z0(set4), j.f11317e);
        }
        Set<String> set5 = this.filterApps;
        if (set5 != null) {
            view.mo14000h(DataKey.FilterApps.getIdentifier(), _Collections.m28194Z0(set5), k.f11318e);
        }
        Set<String> set6 = this.filterCompanies;
        if (set6 != null) {
            view.mo14000h(DataKey.FilterCompanies.getIdentifier(), _Collections.m28194Z0(set6), l.f11319e);
        }
        view.mo14007o(DataKey.ShowUniqueUrlsOnly.getIdentifier(), this.showUniqueUrlsOnly);
    }
}
