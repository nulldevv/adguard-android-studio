package p092J1;

import ch.qos.logback.core.joran.action.Action;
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

/* JADX INFO: renamed from: J1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsServer_N91_98309020.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00011B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00062"}, m34209d2 = {"LJ1/b;", "LX3/b;", "", "id", "", Action.NAME_ATTRIBUTE, "LJ1/a;", "type", "", "upstreams", "<init>", "(ILjava/lang/String;LJ1/a;Ljava/util/List;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "I", "getId", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "j", "LJ1/a;", "getType", "()LJ1/a;", "setType", "(LJ1/a;)V", "k", "Ljava/util/List;", "getUpstreams", "()Ljava/util/List;", "setUpstreams", "(Ljava/util/List;)V", "l", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: J1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsServer_N91_98309020.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LJ1/b$a;", "LX3/a;", "LJ1/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LJ1/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<DnsServer_N91_98309020> {

        /* JADX INFO: renamed from: J1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsServer_N91_98309020.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10936a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10936a f5710e = new C10936a();

            public C10936a() {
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
        public DnsServer_N91_98309020 mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            if (numMo13964b == null) {
                throw new IllegalArgumentException("Missing required field: id".toString());
            }
            int iIntValue = numMo13964b.intValue();
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            String strMo13978p2 = view.mo13978p("type");
            if (strMo13978p2 == null) {
                strMo13978p2 = "Regular";
            }
            DnsServerType_N91_98309020 dnsServerType_N91_98309020M6723a = DnsServerType_N91_98309020.INSTANCE.m6723a(strMo13978p2);
            List listMo13975m = view.mo13975m("upstreams", C10936a.f5710e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new DnsServer_N91_98309020(iIntValue, strMo13978p, dnsServerType_N91_98309020M6723a, listM28624m);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: J1.b$b */
    /* JADX INFO: compiled from: DnsServer_N91_98309020.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "upstream", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f5711e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6726a(SerializedJsonView arrayView, String upstream) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(upstream, "upstream");
            arrayView.mo13999g(upstream);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m6726a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public DnsServer_N91_98309020(int i10, String name, DnsServerType_N91_98309020 type, List<String> upstreams) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(upstreams, "upstreams");
        this.id = i10;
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
        return this.id == dnsServer_N91_98309020.id && Intrinsics3.m34262b(this.name, dnsServer_N91_98309020.name) && this.type == dnsServer_N91_98309020.type && Intrinsics3.m34262b(this.upstreams, dnsServer_N91_98309020.upstreams);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.upstreams.hashCode();
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("id", Integer.valueOf(this.id));
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("type", this.type.toString());
        view.mo14000h("upstreams", this.upstreams, b.f5711e);
    }

    public String toString() {
        return "DnsServer_N91_98309020(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", upstreams=" + this.upstreams + ")";
    }
}
