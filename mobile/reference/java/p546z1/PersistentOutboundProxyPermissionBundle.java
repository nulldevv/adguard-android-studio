package p546z1;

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

/* JADX INFO: renamed from: z1.n, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B#\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001b\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, m34209d2 = {"Lz1/n;", "LX3/b;", "LX3/a;", "", "", "packageNames", "", "processThroughOutboundProxy", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Lc4/a;", "b", "(Lc4/a;)Lz1/n;", "e", "Ljava/util/List;", "c", "()Ljava/util/List;", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", "f", "(Ljava/lang/Boolean;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PersistentOutboundProxyPermissionBundle implements JsonSerializable2, JsonDeserializable<PersistentOutboundProxyPermissionBundle> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<String> packageNames;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Boolean processThroughOutboundProxy;

    /* JADX INFO: renamed from: z1.n$a */
    /* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final a f42320e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: z1.n$b */
    /* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "serializedJsonView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f42321e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m40687a(SerializedJsonView serializedJsonView, String item) {
            Intrinsics3.m34267g(serializedJsonView, "serializedJsonView");
            Intrinsics3.m34267g(item, "item");
            serializedJsonView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m40687a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PersistentOutboundProxyPermissionBundle() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersistentOutboundProxyPermissionBundle mo0a(DeserializedJsonView view) {
        List listM28624m;
        Intrinsics3.m34267g(view, "view");
        Boolean boolMo13969g = view.mo13969g("processThroughOutboundProxy");
        List listMo13975m = view.mo13975m("packageNames", a.f42320e);
        if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
            listM28624m = Collections4.m28624m();
        }
        return new PersistentOutboundProxyPermissionBundle(listM28624m, boolMo13969g);
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m40682c() {
        return this.packageNames;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getProcessThroughOutboundProxy() {
        return this.processThroughOutboundProxy;
    }

    /* JADX INFO: renamed from: e */
    public final void m40684e(List<String> list) {
        Intrinsics3.m34267g(list, "<set-?>");
        this.packageNames = list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistentOutboundProxyPermissionBundle)) {
            return false;
        }
        PersistentOutboundProxyPermissionBundle persistentOutboundProxyPermissionBundle = (PersistentOutboundProxyPermissionBundle) other;
        if (!Intrinsics3.m34262b(this.processThroughOutboundProxy, persistentOutboundProxyPermissionBundle.processThroughOutboundProxy)) {
            return false;
        }
        List<String> list = this.packageNames;
        List<String> list2 = persistentOutboundProxyPermissionBundle.packageNames;
        if (list != null || list2 != null) {
            if (list != null && list2 != null && list.size() == list2.size()) {
                List listM28198b1 = _Collections.m28198b1(list);
                for (String str : list2) {
                    if (listM28198b1.contains(str)) {
                        listM28198b1.remove(str);
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m40685f(Boolean bool) {
        this.processThroughOutboundProxy = bool;
    }

    public int hashCode() {
        int iHashCode = _Collections.m28202d1(this.packageNames).hashCode() * 31;
        Boolean bool = this.processThroughOutboundProxy;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14000h("packageNames", this.packageNames, b.f42321e);
        Boolean bool = this.processThroughOutboundProxy;
        if (bool != null) {
            view.mo14007o("processThroughOutboundProxy", bool);
        }
    }

    public String toString() {
        return "PersistentOutboundProxyPermissionBundle(packageNames=" + this.packageNames + ", processThroughOutboundProxy=" + this.processThroughOutboundProxy + ")";
    }

    public PersistentOutboundProxyPermissionBundle(List<String> packageNames, Boolean bool) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.processThroughOutboundProxy = bool;
    }

    public /* synthetic */ PersistentOutboundProxyPermissionBundle(List list, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? null : bool);
    }
}
