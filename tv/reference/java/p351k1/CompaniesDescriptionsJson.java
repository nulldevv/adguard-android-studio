package p351k1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p293e3.ObjectValueMapDeserializers2;
import p293e3.ObjectValueMapSerializer;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: k1.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: CompaniesDescriptionsJson.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u0019\u001dB\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R0\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0007¨\u0006\u001e"}, m19802d2 = {"Lk1/a;", "La3/b;", "", "", "Lk1/a$b;", "companies", "<init>", "(Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "setCompanies", IntegerTokenConverter.CONVERTER_KEY, "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class CompaniesDescriptionsJson implements JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Map<String, CompanyDescriptionJson> companies;

    /* JADX INFO: renamed from: k1.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CompaniesDescriptionsJson.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lk1/a$a;", "La3/a;", "Lk1/a;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lk1/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<CompaniesDescriptionsJson> {

        /* JADX INFO: renamed from: k1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompaniesDescriptionsJson.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"La3/a;", "Lk1/a$b;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7814a extends Lambda implements InterfaceC0107a<JsonDeserializable<CompanyDescriptionJson>> {

            /* JADX INFO: renamed from: e */
            public static final C7814a f16550e = new C7814a();

            public C7814a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<CompanyDescriptionJson> invoke() {
                return CompanyDescriptionJson.INSTANCE;
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompaniesDescriptionsJson mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return new CompaniesDescriptionsJson((Map) view.mo10222p("companies", new ObjectValueMapDeserializers2(C7814a.f16550e)));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: k1.a$b, reason: from toString */
    /* JADX INFO: compiled from: CompaniesDescriptionsJson.kt */
    @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0005¨\u0006\u001a"}, m19802d2 = {"Lk1/a$b;", "La3/b;", "", "description", "<init>", "(Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", "setDescription", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class CompanyDescriptionJson implements JsonSerializable2 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public String description;

        /* JADX INFO: renamed from: k1.a$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: CompaniesDescriptionsJson.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lk1/a$b$a;", "La3/a;", "Lk1/a$b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lk1/a$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<CompanyDescriptionJson> {
            public Companion() {
            }

            @Override // p238a3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CompanyDescriptionJson mo7a(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("description");
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                return new CompanyDescriptionJson(strMo10221o);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public CompanyDescriptionJson(String description) {
            Intrinsics.m19859f(description, "description");
            this.description = description;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CompanyDescriptionJson) && Intrinsics.m19854a(this.description, ((CompanyDescriptionJson) other).description);
        }

        public int hashCode() {
            return this.description.hashCode();
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("description", this.description);
        }

        public String toString() {
            return "CompanyDescriptionJson(description=" + this.description + ")";
        }
    }

    public CompaniesDescriptionsJson(Map<String, CompanyDescriptionJson> map) {
        this.companies = map;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, CompanyDescriptionJson> m19199a() {
        return this.companies;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CompaniesDescriptionsJson) && Intrinsics.m19854a(this.companies, ((CompaniesDescriptionsJson) other).companies);
    }

    public int hashCode() {
        Map<String, CompanyDescriptionJson> map = this.companies;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        Map<String, CompanyDescriptionJson> map = this.companies;
        if (map != null) {
            view.mo10248n("companies", new ObjectValueMapSerializer(map));
        }
    }

    public String toString() {
        return "CompaniesDescriptionsJson(companies=" + this.companies + ")";
    }
}
