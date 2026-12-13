package p481x1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: x1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsServer_N90_53d8b62d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u0000 02\u00020\u0001:\u0001\u001eBI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, m19802d2 = {"Lx1/b;", "La3/b;", "", "id", "providerId", "", Action.NAME_ATTRIBUTE, "Lx1/a;", "type", "", "upstreams", "", "parallelResolve", "<init>", "(IILjava/lang/String;Lx1/a;Ljava/util/List;Z)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "I", "a", IntegerTokenConverter.CONVERTER_KEY, "getProviderId", "j", "Ljava/lang/String;", "b", "k", "Lx1/a;", "c", "()Lx1/a;", "l", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "m", "Z", "getParallelResolve", "()Z", "n", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class DnsServer_N90_53d8b62d implements JsonSerializable2 {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final int providerId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final DnsServerType_N90_53d8b62d type;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final List<String> upstreams;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean parallelResolve;

    /* JADX INFO: renamed from: x1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsServer_N90_53d8b62d.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lx1/b$a;", "La3/a;", "Lx1/b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lx1/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<DnsServer_N90_53d8b62d> {

        /* JADX INFO: renamed from: x1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsServer_N90_53d8b62d.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7907a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C7907a f21347e = new C7907a();

            public C7907a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DnsServer_N90_53d8b62d mo7a(DeserializedJsonView view) {
            List listM22325m;
            Intrinsics.m19859f(view, "view");
            Integer numMo10208b = view.mo10208b("id");
            if (numMo10208b == null) {
                throw new IllegalArgumentException("Missing required field: id".toString());
            }
            int iIntValue = numMo10208b.intValue();
            Integer numMo10208b2 = view.mo10208b("providerId");
            if (numMo10208b2 == null) {
                throw new IllegalArgumentException("Missing required field: providerId".toString());
            }
            int iIntValue2 = numMo10208b2.intValue();
            String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
            if (strMo10221o == null) {
                strMo10221o = "";
            }
            String str = strMo10221o;
            String strMo10221o2 = view.mo10221o("type");
            if (strMo10221o2 == null) {
                strMo10221o2 = "Regular";
            }
            DnsServerType_N90_53d8b62d dnsServerType_N90_53d8b62dM25713a = DnsServerType_N90_53d8b62d.INSTANCE.m25713a(strMo10221o2);
            List listMo10219m = view.mo10219m("upstreams", C7907a.f21347e);
            if (listMo10219m == null || (listM22325m = _Collections.m21920j0(listMo10219m)) == null) {
                listM22325m = Collections5.m22325m();
            }
            List list = listM22325m;
            Boolean boolMo10213g = view.mo10213g("parallelResolve");
            return new DnsServer_N90_53d8b62d(iIntValue, iIntValue2, str, dnsServerType_N90_53d8b62dM25713a, list, boolMo10213g != null ? boolMo10213g.booleanValue() : false);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: x1.b$b */
    /* JADX INFO: compiled from: DnsServer_N90_53d8b62d.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "upstream", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f21348e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m25720a(SerializedJsonView arrayView, String upstream) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(upstream, "upstream");
            arrayView.mo10238d(upstream);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m25720a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    public DnsServer_N90_53d8b62d() {
        this(0, 0, null, null, null, false, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DnsServerType_N90_53d8b62d getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m25717d() {
        return this.upstreams;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsServer_N90_53d8b62d)) {
            return false;
        }
        DnsServer_N90_53d8b62d dnsServer_N90_53d8b62d = (DnsServer_N90_53d8b62d) other;
        return this.id == dnsServer_N90_53d8b62d.id && this.providerId == dnsServer_N90_53d8b62d.providerId && Intrinsics.m19854a(this.name, dnsServer_N90_53d8b62d.name) && this.type == dnsServer_N90_53d8b62d.type && Intrinsics.m19854a(this.upstreams, dnsServer_N90_53d8b62d.upstreams) && this.parallelResolve == dnsServer_N90_53d8b62d.parallelResolve;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.providerId)) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.upstreams.hashCode()) * 31) + Boolean.hashCode(this.parallelResolve);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10241g("id", Integer.valueOf(this.id));
        view.mo10241g("providerId", Integer.valueOf(this.providerId));
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        view.mo10236b("type", this.type.toString());
        view.mo10239e("upstreams", this.upstreams, b.f21348e);
        view.mo10246l("parallelResolve", Boolean.valueOf(this.parallelResolve));
    }

    public String toString() {
        return "DnsServer_N90_53d8b62d(id=" + this.id + ", providerId=" + this.providerId + ", name=" + this.name + ", type=" + this.type + ", upstreams=" + this.upstreams + ", parallelResolve=" + this.parallelResolve + ")";
    }

    public DnsServer_N90_53d8b62d(int i9, int i10, String name, DnsServerType_N90_53d8b62d type, List<String> upstreams, boolean z9) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(upstreams, "upstreams");
        this.id = i9;
        this.providerId = i10;
        this.name = name;
        this.type = type;
        this.upstreams = upstreams;
        this.parallelResolve = z9;
    }

    public /* synthetic */ DnsServer_N90_53d8b62d(int i9, int i10, String str, DnsServerType_N90_53d8b62d dnsServerType_N90_53d8b62d, List list, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Integer.MIN_VALUE : i9, (i11 & 2) == 0 ? i10 : Integer.MIN_VALUE, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? DnsServerType_N90_53d8b62d.Regular : dnsServerType_N90_53d8b62d, (i11 & 16) != 0 ? Collections5.m22325m() : list, (i11 & 32) != 0 ? false : z9);
    }
}
