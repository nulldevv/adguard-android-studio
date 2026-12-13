package p062G1;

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

/* JADX INFO: renamed from: G1.u, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle_N85_7efee084.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001$B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, m34209d2 = {"LG1/u;", "LX3/b;", "", "", "packageNames", "", "processThroughOutboundProxy", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "getPackageNames", "()Ljava/util/List;", "setPackageNames", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "getProcessThroughOutboundProxy", "()Ljava/lang/Boolean;", "setProcessThroughOutboundProxy", "(Ljava/lang/Boolean;)V", "j", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class PersistentOutboundProxyPermissionBundle_N85_7efee084 implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<String> packageNames;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Boolean processThroughOutboundProxy;

    /* JADX INFO: renamed from: G1.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LG1/u$a;", "LX3/a;", "LG1/u;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LG1/u;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PersistentOutboundProxyPermissionBundle_N85_7efee084> {

        /* JADX INFO: renamed from: G1.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle_N85_7efee084.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10889a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10889a f2594e = new C10889a();

            public C10889a() {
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
        public PersistentOutboundProxyPermissionBundle_N85_7efee084 mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m("packageNames", C10889a.f2594e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new PersistentOutboundProxyPermissionBundle_N85_7efee084(listM28624m, view.mo13969g("processThroughOutboundProxy"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: G1.u$b */
    /* JADX INFO: compiled from: PersistentOutboundProxyPermissionBundle_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "packageName", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f2595e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m3741a(SerializedJsonView arrayView, String packageName) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(packageName, "packageName");
            arrayView.mo13999g(packageName);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m3741a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public PersistentOutboundProxyPermissionBundle_N85_7efee084(List<String> packageNames, Boolean bool) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.processThroughOutboundProxy = bool;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistentOutboundProxyPermissionBundle_N85_7efee084)) {
            return false;
        }
        PersistentOutboundProxyPermissionBundle_N85_7efee084 persistentOutboundProxyPermissionBundle_N85_7efee084 = (PersistentOutboundProxyPermissionBundle_N85_7efee084) other;
        return Intrinsics3.m34262b(this.packageNames, persistentOutboundProxyPermissionBundle_N85_7efee084.packageNames) && Intrinsics3.m34262b(this.processThroughOutboundProxy, persistentOutboundProxyPermissionBundle_N85_7efee084.processThroughOutboundProxy);
    }

    public int hashCode() {
        int iHashCode = this.packageNames.hashCode() * 31;
        Boolean bool = this.processThroughOutboundProxy;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o("processThroughOutboundProxy", this.processThroughOutboundProxy);
        view.mo14000h("packageNames", this.packageNames, b.f2595e);
    }

    public String toString() {
        return "PersistentOutboundProxyPermissionBundle_N85_7efee084(packageNames=" + this.packageNames + ", processThroughOutboundProxy=" + this.processThroughOutboundProxy + ")";
    }
}
