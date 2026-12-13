package p082I1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsServer_N90_53d8b62d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u0000 02\u00020\u0001:\u0001\u001eBI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, m34209d2 = {"LI1/b;", "LX3/b;", "", "id", "providerId", "", Action.NAME_ATTRIBUTE, "LI1/a;", "type", "", "upstreams", "", "parallelResolve", "<init>", "(IILjava/lang/String;LI1/a;Ljava/util/List;Z)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "I", "a", IntegerTokenConverter.CONVERTER_KEY, "getProviderId", "j", "Ljava/lang/String;", "b", "k", "LI1/a;", "c", "()LI1/a;", "l", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "m", "Z", "getParallelResolve", "()Z", "n", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: I1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsServer_N90_53d8b62d.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LI1/b$a;", "LX3/a;", "LI1/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LI1/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<DnsServer_N90_53d8b62d> {

        /* JADX INFO: renamed from: I1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsServer_N90_53d8b62d.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10902a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10902a f3492e = new C10902a();

            public C10902a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DnsServer_N90_53d8b62d mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            if (numMo13964b == null) {
                throw new IllegalArgumentException("Missing required field: id".toString());
            }
            int iIntValue = numMo13964b.intValue();
            Integer numMo13964b2 = view.mo13964b("providerId");
            if (numMo13964b2 == null) {
                throw new IllegalArgumentException("Missing required field: providerId".toString());
            }
            int iIntValue2 = numMo13964b2.intValue();
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            String str = strMo13978p;
            String strMo13978p2 = view.mo13978p("type");
            if (strMo13978p2 == null) {
                strMo13978p2 = "Regular";
            }
            DnsServerType_N90_53d8b62d dnsServerType_N90_53d8b62dM4638a = DnsServerType_N90_53d8b62d.INSTANCE.m4638a(strMo13978p2);
            List listMo13975m = view.mo13975m("upstreams", C10902a.f3492e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            List list = listM28624m;
            Boolean boolMo13969g = view.mo13969g("parallelResolve");
            return new DnsServer_N90_53d8b62d(iIntValue, iIntValue2, str, dnsServerType_N90_53d8b62dM4638a, list, boolMo13969g != null ? boolMo13969g.booleanValue() : false);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I1.b$b */
    /* JADX INFO: compiled from: DnsServer_N90_53d8b62d.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "upstream", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f3493e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m4645a(SerializedJsonView arrayView, String upstream) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(upstream, "upstream");
            arrayView.mo13999g(upstream);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m4645a(serializedJsonView, str);
            return Unit.f31232a;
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
    public final List<String> m4642d() {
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
        return this.id == dnsServer_N90_53d8b62d.id && this.providerId == dnsServer_N90_53d8b62d.providerId && Intrinsics3.m34262b(this.name, dnsServer_N90_53d8b62d.name) && this.type == dnsServer_N90_53d8b62d.type && Intrinsics3.m34262b(this.upstreams, dnsServer_N90_53d8b62d.upstreams) && this.parallelResolve == dnsServer_N90_53d8b62d.parallelResolve;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.providerId)) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.upstreams.hashCode()) * 31) + Boolean.hashCode(this.parallelResolve);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("id", Integer.valueOf(this.id));
        view.mo14002j("providerId", Integer.valueOf(this.providerId));
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("type", this.type.toString());
        view.mo14000h("upstreams", this.upstreams, b.f3493e);
        view.mo14007o("parallelResolve", Boolean.valueOf(this.parallelResolve));
    }

    public String toString() {
        return "DnsServer_N90_53d8b62d(id=" + this.id + ", providerId=" + this.providerId + ", name=" + this.name + ", type=" + this.type + ", upstreams=" + this.upstreams + ", parallelResolve=" + this.parallelResolve + ")";
    }

    public DnsServer_N90_53d8b62d(int i10, int i11, String name, DnsServerType_N90_53d8b62d type, List<String> upstreams, boolean z9) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(upstreams, "upstreams");
        this.id = i10;
        this.providerId = i11;
        this.name = name;
        this.type = type;
        this.upstreams = upstreams;
        this.parallelResolve = z9;
    }

    public /* synthetic */ DnsServer_N90_53d8b62d(int i10, int i11, String str, DnsServerType_N90_53d8b62d dnsServerType_N90_53d8b62d, List list, boolean z9, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? Integer.MIN_VALUE : i10, (i12 & 2) == 0 ? i11 : Integer.MIN_VALUE, (i12 & 4) != 0 ? "" : str, (i12 & 8) != 0 ? DnsServerType_N90_53d8b62d.Regular : dnsServerType_N90_53d8b62d, (i12 & 16) != 0 ? Collections4.m28624m() : list, (i12 & 32) != 0 ? false : z9);
    }
}
