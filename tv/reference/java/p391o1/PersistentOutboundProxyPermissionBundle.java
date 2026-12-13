package p391o1;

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

/* JADX INFO: renamed from: o1.n, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B#\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001b\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, m19802d2 = {"Lo1/n;", "La3/b;", "La3/a;", "", "", "packageNames", "", "processThroughOutboundProxy", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "Lf3/a;", "b", "(Lf3/a;)Lo1/n;", "e", "Ljava/util/List;", "c", "()Ljava/util/List;", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", "f", "(Ljava/lang/Boolean;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public class PersistentOutboundProxyPermissionBundle implements JsonSerializable2, JsonDeserializable<PersistentOutboundProxyPermissionBundle> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<String> packageNames;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Boolean processThroughOutboundProxy;

    /* JADX INFO: renamed from: o1.n$a */
    /* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final a f18971e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics.m19859f(it, "it");
            return it.mo10211e();
        }
    }

    /* JADX INFO: renamed from: o1.n$b */
    /* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "serializedJsonView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f18972e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m22513a(SerializedJsonView serializedJsonView, String item) {
            Intrinsics.m19859f(serializedJsonView, "serializedJsonView");
            Intrinsics.m19859f(item, "item");
            serializedJsonView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m22513a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PersistentOutboundProxyPermissionBundle() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersistentOutboundProxyPermissionBundle mo7a(DeserializedJsonView view) {
        List listM22325m;
        Intrinsics.m19859f(view, "view");
        Boolean boolMo10213g = view.mo10213g("processThroughOutboundProxy");
        List listMo10219m = view.mo10219m("packageNames", a.f18971e);
        if (listMo10219m == null || (listM22325m = _Collections.m21920j0(listMo10219m)) == null) {
            listM22325m = Collections5.m22325m();
        }
        return new PersistentOutboundProxyPermissionBundle(listM22325m, boolMo10213g);
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m22508c() {
        return this.packageNames;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getProcessThroughOutboundProxy() {
        return this.processThroughOutboundProxy;
    }

    /* JADX INFO: renamed from: e */
    public final void m22510e(List<String> list) {
        Intrinsics.m19859f(list, "<set-?>");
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
        if (!Intrinsics.m19854a(this.processThroughOutboundProxy, persistentOutboundProxyPermissionBundle.processThroughOutboundProxy)) {
            return false;
        }
        List<String> list = this.packageNames;
        List<String> list2 = persistentOutboundProxyPermissionBundle.packageNames;
        if (list != null || list2 != null) {
            if (list != null && list2 != null && list.size() == list2.size()) {
                List listM21906b1 = _Collections.m21906b1(list);
                for (String str : list2) {
                    if (listM21906b1.contains(str)) {
                        listM21906b1.remove(str);
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m22511f(Boolean bool) {
        this.processThroughOutboundProxy = bool;
    }

    public int hashCode() {
        int iHashCode = _Collections.m21910d1(this.packageNames).hashCode() * 31;
        Boolean bool = this.processThroughOutboundProxy;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10239e("packageNames", this.packageNames, b.f18972e);
        Boolean bool = this.processThroughOutboundProxy;
        if (bool != null) {
            view.mo10246l("processThroughOutboundProxy", bool);
        }
    }

    public String toString() {
        return "PersistentOutboundProxyPermissionBundle(packageNames=" + this.packageNames + ", processThroughOutboundProxy=" + this.processThroughOutboundProxy + ")";
    }

    public PersistentOutboundProxyPermissionBundle(List<String> packageNames, Boolean bool) {
        Intrinsics.m19859f(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.processThroughOutboundProxy = bool;
    }

    public /* synthetic */ PersistentOutboundProxyPermissionBundle(List list, Boolean bool, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Collections5.m22325m() : list, (i9 & 2) != 0 ? null : bool);
    }
}
