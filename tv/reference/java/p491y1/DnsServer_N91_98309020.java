package p491y1;

import ch.qos.logback.core.joran.action.Action;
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

/* JADX INFO: renamed from: y1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsServer_N91_98309020.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00011B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00062"}, m19802d2 = {"Ly1/b;", "La3/b;", "", "id", "", Action.NAME_ATTRIBUTE, "Ly1/a;", "type", "", "upstreams", "<init>", "(ILjava/lang/String;Ly1/a;Ljava/util/List;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "I", "getId", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "j", "Ly1/a;", "getType", "()Ly1/a;", "setType", "(Ly1/a;)V", "k", "Ljava/util/List;", "getUpstreams", "()Ljava/util/List;", "setUpstreams", "(Ljava/util/List;)V", "l", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class DnsServer_N91_98309020 implements JsonSerializable2 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public DnsServerType_N91_98309020 type;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public List<String> upstreams;

    /* JADX INFO: renamed from: y1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsServer_N91_98309020.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Ly1/b$a;", "La3/a;", "Ly1/b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Ly1/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<DnsServer_N91_98309020> {

        /* JADX INFO: renamed from: y1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsServer_N91_98309020.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7912a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C7912a f21778e = new C7912a();

            public C7912a() {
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
        public DnsServer_N91_98309020 mo7a(DeserializedJsonView view) {
            List listM22325m;
            Intrinsics.m19859f(view, "view");
            Integer numMo10208b = view.mo10208b("id");
            if (numMo10208b == null) {
                throw new IllegalArgumentException("Missing required field: id".toString());
            }
            int iIntValue = numMo10208b.intValue();
            String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
            if (strMo10221o == null) {
                strMo10221o = "";
            }
            String strMo10221o2 = view.mo10221o("type");
            if (strMo10221o2 == null) {
                strMo10221o2 = "Regular";
            }
            DnsServerType_N91_98309020 dnsServerType_N91_98309020M26153a = DnsServerType_N91_98309020.INSTANCE.m26153a(strMo10221o2);
            List listMo10219m = view.mo10219m("upstreams", C7912a.f21778e);
            if (listMo10219m == null || (listM22325m = _Collections.m21920j0(listMo10219m)) == null) {
                listM22325m = Collections5.m22325m();
            }
            return new DnsServer_N91_98309020(iIntValue, strMo10221o, dnsServerType_N91_98309020M26153a, listM22325m);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: y1.b$b */
    /* JADX INFO: compiled from: DnsServer_N91_98309020.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "upstream", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f21779e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m26156a(SerializedJsonView arrayView, String upstream) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(upstream, "upstream");
            arrayView.mo10238d(upstream);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m26156a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    public DnsServer_N91_98309020(int i9, String name, DnsServerType_N91_98309020 type, List<String> upstreams) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(upstreams, "upstreams");
        this.id = i9;
        this.name = name;
        this.type = type;
        this.upstreams = upstreams;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsServer_N91_98309020)) {
            return false;
        }
        DnsServer_N91_98309020 dnsServer_N91_98309020 = (DnsServer_N91_98309020) other;
        return this.id == dnsServer_N91_98309020.id && Intrinsics.m19854a(this.name, dnsServer_N91_98309020.name) && this.type == dnsServer_N91_98309020.type && Intrinsics.m19854a(this.upstreams, dnsServer_N91_98309020.upstreams);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.upstreams.hashCode();
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10241g("id", Integer.valueOf(this.id));
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        view.mo10236b("type", this.type.toString());
        view.mo10239e("upstreams", this.upstreams, b.f21779e);
    }

    public String toString() {
        return "DnsServer_N91_98309020(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", upstreams=" + this.upstreams + ")";
    }
}
