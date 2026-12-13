package p102L2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p093K2.DnsServersDataResolver;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L2.b, reason: use source file name */
/* JADX INFO: compiled from: DnsServer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0016\u0018\u00002\u00020\u0001:\u0001&B/\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\r\"\u0004\b\u001a\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, m19802d2 = {"LL2/b;", "La3/b;", "", "", "upstreams", Action.NAME_ATTRIBUTE, "", "id", "LL2/c;", "type", "<init>", "(Ljava/util/List;Ljava/lang/String;ILL2/c;)V", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "f", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "j", "I", "a", "setId", "(I)V", "k", "LL2/c;", "c", "()LL2/c;", "setType", "(LL2/c;)V", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class DnsServer implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<String> upstreams;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int id;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DnsServerType type;

    /* JADX INFO: renamed from: L2.b$a */
    /* JADX INFO: compiled from: DnsServer.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LL2/b$a;", "La3/a;", "LL2/b;", "LK2/b;", "resolver", "<init>", "(LK2/b;)V", "Lf3/a;", "view", "b", "(Lf3/a;)LL2/b;", "e", "LK2/b;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements JsonDeserializable<DnsServer> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final DnsServersDataResolver resolver;

        /* JADX INFO: renamed from: L2.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsServer.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7692a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C7692a f2850e = new C7692a();

            public C7692a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        public a(DnsServersDataResolver resolver) {
            Intrinsics.m19859f(resolver, "resolver");
            this.resolver = resolver;
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DnsServer mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            List listMo10219m = view.mo10219m("upstreams", C7692a.f2850e);
            List listM21920j0 = listMo10219m != null ? _Collections.m21920j0(listMo10219m) : null;
            String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
            Integer numMo10208b = view.mo10208b("id");
            DnsServerType dnsServerTypeMo3265a = this.resolver.mo3265a(view.mo10221o("type"));
            if (strMo10221o == null) {
                strMo10221o = "";
            }
            return new DnsServer(listM21920j0, strMo10221o, numMo10208b != null ? numMo10208b.intValue() : -1, dnsServerTypeMo3265a);
        }
    }

    /* JADX INFO: renamed from: L2.b$b */
    /* JADX INFO: compiled from: DnsServer.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "upstream", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f2851e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m3497a(SerializedJsonView arrayView, String upstream) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(upstream, "upstream");
            arrayView.mo10238d(upstream);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m3497a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    public DnsServer(List<String> list, String name, int i9, DnsServerType type) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(type, "type");
        this.upstreams = list;
        this.name = name;
        this.id = i9;
        this.type = type;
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
    public final DnsServerType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m3492d() {
        return this.upstreams;
    }

    /* JADX INFO: renamed from: e */
    public final void m3493e(String str) {
        Intrinsics.m19859f(str, "<set-?>");
        this.name = str;
    }

    public boolean equals(Object other) {
        DnsServer dnsServer = other instanceof DnsServer ? (DnsServer) other : null;
        return dnsServer != null && this.id == dnsServer.id;
    }

    /* JADX INFO: renamed from: f */
    public final void m3494f(List<String> list) {
        this.upstreams = list;
    }

    public int hashCode() {
        return this.id;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        List<String> list = this.upstreams;
        if (list != null) {
            view.mo10239e("upstreams", list, b.f2851e);
        }
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        view.mo10241g("id", Integer.valueOf(this.id));
        view.mo10236b("type", this.type.toString());
    }

    public String toString() {
        String str = this.name;
        int i9 = this.id;
        DnsServerType dnsServerType = this.type;
        List<String> list = this.upstreams;
        return "DnsServer(name=" + str + " id=" + i9 + " type=" + dnsServerType + " upstreams=[" + (list != null ? _Collections.m21932v0(list, ", ", null, null, 0, null, null, 62, null) : null) + "])";
    }
}
