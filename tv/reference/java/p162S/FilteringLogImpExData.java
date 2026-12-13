package p162S;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import java.util.Set;
import p036E.FilterEventType;
import p036E.FilterRequestOrigin;
import p036E.FilterRequestType;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p332i2.ResourceType;
import p376m6.Unit;
import p386n6._Collections;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S.a, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012\"\u0004\b\u001d\u0010\u0014R*\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0010\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R*\u0010&\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b%\u0010\u0012\"\u0004\b\u001c\u0010\u0014R*\u0010(\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b'\u0010\u0012\"\u0004\b \u0010\u0014R$\u0010.\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010*\u001a\u0004\b\u0017\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m19802d2 = {"LS/a;", "La3/b;", "La3/a;", "<init>", "()V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "Lf3/a;", "b", "(Lf3/a;)LS/a;", "", "LE/g;", "e", "Ljava/util/Set;", "g", "()Ljava/util/Set;", "n", "(Ljava/util/Set;)V", "filterRequestTypes", "LE/f;", IntegerTokenConverter.CONVERTER_KEY, "f", "m", "filterRequestOrigins", "LE/e;", "j", "l", "filterEventTypes", "Li2/a;", "k", "h", "o", "filterResourceTypes", "", "c", "filterApps", DateTokenConverter.CONVERTER_KEY, "filterCompanies", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "p", "(Ljava/lang/Boolean;)V", "showUniqueUrlsOnly", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: S.a$a */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final a f5151e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics.m19859f(arrayView, "arrayView");
            return arrayView.mo10211e();
        }
    }

    /* JADX INFO: renamed from: S.a$b */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "LE/g;", "a", "(Lf3/a;)LE/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<DeserializedJsonView, FilterRequestType> {

        /* JADX INFO: renamed from: e */
        public static final b f5152e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterRequestType invoke(DeserializedJsonView arrayView) {
            Intrinsics.m19859f(arrayView, "arrayView");
            return FilterRequestType.INSTANCE.m853a(arrayView.mo10211e());
        }
    }

    /* JADX INFO: renamed from: S.a$c */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "LE/f;", "a", "(Lf3/a;)LE/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, FilterRequestOrigin> {

        /* JADX INFO: renamed from: e */
        public static final c f5153e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterRequestOrigin invoke(DeserializedJsonView arrayView) {
            Intrinsics.m19859f(arrayView, "arrayView");
            return FilterRequestOrigin.INSTANCE.m852a(arrayView.mo10211e());
        }
    }

    /* JADX INFO: renamed from: S.a$d */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "LE/e;", "a", "(Lf3/a;)LE/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<DeserializedJsonView, FilterEventType> {

        /* JADX INFO: renamed from: e */
        public static final d f5154e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterEventType invoke(DeserializedJsonView arrayView) {
            Intrinsics.m19859f(arrayView, "arrayView");
            return FilterEventType.INSTANCE.m851a(arrayView.mo10211e());
        }
    }

    /* JADX INFO: renamed from: S.a$e */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "Li2/a;", "a", "(Lf3/a;)Li2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<DeserializedJsonView, ResourceType> {

        /* JADX INFO: renamed from: e */
        public static final e f5155e = new e();

        /* JADX INFO: renamed from: S.a$e$a */
        /* JADX INFO: compiled from: FilteringLogImpExData.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ EnumEntries<ResourceType> f5156a = EnumEntries2.m25252a(ResourceType.values());
        }

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ResourceType invoke(DeserializedJsonView arrayView) {
            Intrinsics.m19859f(arrayView, "arrayView");
            String strMo10211e = arrayView.mo10211e();
            ResourceType resourceType = null;
            if (strMo10211e == null) {
                return null;
            }
            for (ResourceType resourceType2 : a.f5156a) {
                if (Intrinsics.m19854a(resourceType2.name(), strMo10211e)) {
                    resourceType = resourceType2;
                    break;
                }
            }
            return resourceType;
        }
    }

    /* JADX INFO: renamed from: S.a$f */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final f f5157e = new f();

        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics.m19859f(arrayView, "arrayView");
            return arrayView.mo10211e();
        }
    }

    /* JADX INFO: renamed from: S.a$g */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "LE/g;", "type", "Lm6/E;", "a", "(Lf3/b;LE/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<SerializedJsonView, FilterRequestType, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f5158e = new g();

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5900a(SerializedJsonView arrayView, FilterRequestType type) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(type, "type");
            arrayView.mo10238d(type.toJsonString());
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, FilterRequestType filterRequestType) {
            m5900a(serializedJsonView, filterRequestType);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: S.a$h */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "LE/f;", "origin", "Lm6/E;", "a", "(Lf3/b;LE/f;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<SerializedJsonView, FilterRequestOrigin, Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f5159e = new h();

        public h() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5901a(SerializedJsonView arrayView, FilterRequestOrigin origin) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(origin, "origin");
            arrayView.mo10238d(origin.toJsonString());
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, FilterRequestOrigin filterRequestOrigin) {
            m5901a(serializedJsonView, filterRequestOrigin);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: S.a$i */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "LE/e;", "type", "Lm6/E;", "a", "(Lf3/b;LE/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<SerializedJsonView, FilterEventType, Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f5160e = new i();

        public i() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5902a(SerializedJsonView arrayView, FilterEventType type) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(type, "type");
            arrayView.mo10238d(type.toJsonString());
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, FilterEventType filterEventType) {
            m5902a(serializedJsonView, filterEventType);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: S.a$j */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "Li2/a;", "type", "Lm6/E;", "a", "(Lf3/b;Li2/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<SerializedJsonView, ResourceType, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f5161e = new j();

        public j() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5903a(SerializedJsonView arrayView, ResourceType type) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(type, "type");
            arrayView.mo10238d(type.name());
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, ResourceType resourceType) {
            m5903a(serializedJsonView, resourceType);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: S.a$k */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "app", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final k f5162e = new k();

        public k() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5904a(SerializedJsonView arrayView, String app) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(app, "app");
            arrayView.mo10238d(app);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m5904a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: S.a$l */
    /* JADX INFO: compiled from: FilteringLogImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "company", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final l f5163e = new l();

        public l() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5905a(SerializedJsonView arrayView, String company) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(company, "company");
            arrayView.mo10238d(company);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m5905a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FilteringLogImpExData mo7a(DeserializedJsonView view) {
        List listM21920j0;
        Set<String> setM21910d1;
        List listM21920j1;
        Set<String> setM21910d2;
        List listM21920j2;
        Set<? extends ResourceType> setM21910d3;
        List listM21920j3;
        Set<? extends FilterEventType> setM21910d4;
        List listM21920j4;
        Set<? extends FilterRequestOrigin> setM21910d5;
        List listM21920j5;
        Set<? extends FilterRequestType> setM21910d6;
        Intrinsics.m19859f(view, "view");
        List listMo10219m = view.mo10219m(DataKey.FilterRequestsTypes.getIdentifier(), b.f5152e);
        if (listMo10219m != null && (listM21920j5 = _Collections.m21920j0(listMo10219m)) != null && (setM21910d6 = _Collections.m21910d1(listM21920j5)) != null) {
            this.filterRequestTypes = setM21910d6;
        }
        List listMo10219m2 = view.mo10219m(DataKey.FilterRequestsOrigins.getIdentifier(), c.f5153e);
        if (listMo10219m2 != null && (listM21920j4 = _Collections.m21920j0(listMo10219m2)) != null && (setM21910d5 = _Collections.m21910d1(listM21920j4)) != null) {
            this.filterRequestOrigins = setM21910d5;
        }
        List listMo10219m3 = view.mo10219m(DataKey.FilterEventTypes.getIdentifier(), d.f5154e);
        if (listMo10219m3 != null && (listM21920j3 = _Collections.m21920j0(listMo10219m3)) != null && (setM21910d4 = _Collections.m21910d1(listM21920j3)) != null) {
            this.filterEventTypes = setM21910d4;
        }
        List listMo10219m4 = view.mo10219m(DataKey.FilterResourceTypes.getIdentifier(), e.f5155e);
        if (listMo10219m4 != null && (listM21920j2 = _Collections.m21920j0(listMo10219m4)) != null && (setM21910d3 = _Collections.m21910d1(listM21920j2)) != null) {
            this.filterResourceTypes = setM21910d3;
        }
        List listMo10219m5 = view.mo10219m(DataKey.FilterApps.getIdentifier(), f.f5157e);
        if (listMo10219m5 != null && (listM21920j1 = _Collections.m21920j0(listMo10219m5)) != null && (setM21910d2 = _Collections.m21910d1(listM21920j1)) != null) {
            this.filterApps = setM21910d2;
        }
        List listMo10219m6 = view.mo10219m(DataKey.FilterCompanies.getIdentifier(), a.f5151e);
        if (listMo10219m6 != null && (listM21920j0 = _Collections.m21920j0(listMo10219m6)) != null && (setM21910d1 = _Collections.m21910d1(listM21920j0)) != null) {
            this.filterCompanies = setM21910d1;
        }
        Boolean boolMo10213g = view.mo10213g(DataKey.ShowUniqueUrlsOnly.getIdentifier());
        if (boolMo10213g != null) {
            this.showUniqueUrlsOnly = boolMo10213g;
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final Set<String> m5880c() {
        return this.filterApps;
    }

    /* JADX INFO: renamed from: d */
    public final Set<String> m5881d() {
        return this.filterCompanies;
    }

    /* JADX INFO: renamed from: e */
    public final Set<FilterEventType> m5882e() {
        return this.filterEventTypes;
    }

    /* JADX INFO: renamed from: f */
    public final Set<FilterRequestOrigin> m5883f() {
        return this.filterRequestOrigins;
    }

    /* JADX INFO: renamed from: g */
    public final Set<FilterRequestType> m5884g() {
        return this.filterRequestTypes;
    }

    /* JADX INFO: renamed from: h */
    public final Set<ResourceType> m5885h() {
        return this.filterResourceTypes;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getShowUniqueUrlsOnly() {
        return this.showUniqueUrlsOnly;
    }

    /* JADX INFO: renamed from: j */
    public final void m5887j(Set<String> set) {
        this.filterApps = set;
    }

    /* JADX INFO: renamed from: k */
    public final void m5888k(Set<String> set) {
        this.filterCompanies = set;
    }

    /* JADX INFO: renamed from: l */
    public final void m5889l(Set<? extends FilterEventType> set) {
        this.filterEventTypes = set;
    }

    /* JADX INFO: renamed from: m */
    public final void m5890m(Set<? extends FilterRequestOrigin> set) {
        this.filterRequestOrigins = set;
    }

    /* JADX INFO: renamed from: n */
    public final void m5891n(Set<? extends FilterRequestType> set) {
        this.filterRequestTypes = set;
    }

    /* JADX INFO: renamed from: o */
    public final void m5892o(Set<? extends ResourceType> set) {
        this.filterResourceTypes = set;
    }

    /* JADX INFO: renamed from: p */
    public final void m5893p(Boolean bool) {
        this.showUniqueUrlsOnly = bool;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        Set<? extends FilterRequestType> set = this.filterRequestTypes;
        if (set != null) {
            view.mo10239e(DataKey.FilterRequestsTypes.getIdentifier(), _Collections.m21902Z0(set), g.f5158e);
        }
        Set<? extends FilterRequestOrigin> set2 = this.filterRequestOrigins;
        if (set2 != null) {
            view.mo10239e(DataKey.FilterRequestsOrigins.getIdentifier(), _Collections.m21902Z0(set2), h.f5159e);
        }
        Set<? extends FilterEventType> set3 = this.filterEventTypes;
        if (set3 != null) {
            view.mo10239e(DataKey.FilterEventTypes.getIdentifier(), _Collections.m21902Z0(set3), i.f5160e);
        }
        Set<? extends ResourceType> set4 = this.filterResourceTypes;
        if (set4 != null) {
            view.mo10239e(DataKey.FilterResourceTypes.getIdentifier(), _Collections.m21902Z0(set4), j.f5161e);
        }
        Set<String> set5 = this.filterApps;
        if (set5 != null) {
            view.mo10239e(DataKey.FilterApps.getIdentifier(), _Collections.m21902Z0(set5), k.f5162e);
        }
        Set<String> set6 = this.filterCompanies;
        if (set6 != null) {
            view.mo10239e(DataKey.FilterCompanies.getIdentifier(), _Collections.m21902Z0(set6), l.f5163e);
        }
        view.mo10246l(DataKey.ShowUniqueUrlsOnly.getIdentifier(), this.showUniqueUrlsOnly);
    }
}
