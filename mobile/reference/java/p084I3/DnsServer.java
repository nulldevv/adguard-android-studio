package p084I3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p074H3.DnsServersDataResolver;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I3.b, reason: use source file name */
/* JADX INFO: compiled from: DnsServer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0016\u0018\u00002\u00020\u0001:\u0001&B/\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\r\"\u0004\b\u001a\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, m34209d2 = {"LI3/b;", "LX3/b;", "", "", "upstreams", Action.NAME_ATTRIBUTE, "", "id", "LI3/c;", "type", "<init>", "(Ljava/util/List;Ljava/lang/String;ILI3/c;)V", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "f", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "j", "I", "a", "setId", "(I)V", "k", "LI3/c;", "c", "()LI3/c;", "setType", "(LI3/c;)V", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class DnsServer implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<String> upstreams;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int id;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DnsServerType type;

    /* JADX INFO: renamed from: I3.b$a */
    /* JADX INFO: compiled from: DnsServer.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LI3/b$a;", "LX3/a;", "LI3/b;", "LH3/b;", "resolver", "<init>", "(LH3/b;)V", "Lc4/a;", "view", "b", "(Lc4/a;)LI3/b;", "e", "LH3/b;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements JsonDeserializable<DnsServer> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final DnsServersDataResolver resolver;

        /* JADX INFO: renamed from: I3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsServer.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10929a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10929a f5319e = new C10929a();

            public C10929a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        public a(DnsServersDataResolver resolver) {
            Intrinsics3.m34267g(resolver, "resolver");
            this.resolver = resolver;
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DnsServer mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m("upstreams", C10929a.f5319e);
            List listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            Integer numMo13964b = view.mo13964b("id");
            DnsServerType dnsServerTypeMo4360a = this.resolver.mo4360a(view.mo13978p("type"));
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            return new DnsServer(listM28211i0, strMo13978p, numMo13964b != null ? numMo13964b.intValue() : -1, dnsServerTypeMo4360a);
        }
    }

    /* JADX INFO: renamed from: I3.b$b */
    /* JADX INFO: compiled from: DnsServer.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "upstream", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f5320e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6268a(SerializedJsonView arrayView, String upstream) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(upstream, "upstream");
            arrayView.mo13999g(upstream);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m6268a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public DnsServer(List<String> list, String name, int i10, DnsServerType type) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(type, "type");
        this.upstreams = list;
        this.name = name;
        this.id = i10;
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
    public final List<String> m6263d() {
        return this.upstreams;
    }

    /* JADX INFO: renamed from: e */
    public final void m6264e(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.name = str;
    }

    public boolean equals(Object other) {
        DnsServer dnsServer = other instanceof DnsServer ? (DnsServer) other : null;
        return dnsServer != null && this.id == dnsServer.id;
    }

    /* JADX INFO: renamed from: f */
    public final void m6265f(List<String> list) {
        this.upstreams = list;
    }

    public int hashCode() {
        return this.id;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        List<String> list = this.upstreams;
        if (list != null) {
            view.mo14000h("upstreams", list, b.f5320e);
        }
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo14002j("id", Integer.valueOf(this.id));
        view.mo13997e("type", this.type.toString());
    }

    public String toString() {
        String str = this.name;
        int i10 = this.id;
        DnsServerType dnsServerType = this.type;
        List<String> list = this.upstreams;
        return "DnsServer(name=" + str + " id=" + i10 + " type=" + dnsServerType + " upstreams=[" + (list != null ? _Collections.m28223u0(list, ", ", null, null, 0, null, null, 62, null) : null) + "])";
    }
}
