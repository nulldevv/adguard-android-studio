package p062G1;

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

/* JADX INFO: renamed from: G1.t, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentFilteringPermissionsBundle_N85_7efee084.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001\u001bB;\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"¨\u0006*"}, m34209d2 = {"LG1/t;", "LX3/b;", "", "", "packageNames", "", "filterTraffic", "blockAds", "filterHttpsTraffic", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "a", "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "getFilterTraffic", "()Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "j", "getBlockAds", "b", "k", "getFilterHttpsTraffic", "c", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class PersistentFilteringPermissionsBundle_N85_7efee084 implements JsonSerializable2 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> packageNames;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Boolean filterTraffic;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Boolean blockAds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public Boolean filterHttpsTraffic;

    /* JADX INFO: renamed from: G1.t$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LG1/t$a;", "LX3/a;", "LG1/t;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LG1/t;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PersistentFilteringPermissionsBundle_N85_7efee084> {

        /* JADX INFO: renamed from: G1.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle_N85_7efee084.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arr", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10888a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10888a f2589e = new C10888a();

            public C10888a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arr) {
                Intrinsics3.m34267g(arr, "arr");
                return arr.mo13967e();
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersistentFilteringPermissionsBundle_N85_7efee084 mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m("packageNames", C10888a.f2589e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new PersistentFilteringPermissionsBundle_N85_7efee084(listM28624m, view.mo13969g("filterTraffic"), view.mo13969g("blockAds"), view.mo13969g("filterHttpsTraffic"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: G1.t$b */
    /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "packageName", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f2590e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m3738a(SerializedJsonView arrayView, String packageName) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(packageName, "packageName");
            arrayView.mo13999g(packageName);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m3738a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public PersistentFilteringPermissionsBundle_N85_7efee084() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m3732a() {
        return this.packageNames;
    }

    /* JADX INFO: renamed from: b */
    public final void m3733b(Boolean bool) {
        this.blockAds = bool;
    }

    /* JADX INFO: renamed from: c */
    public final void m3734c(Boolean bool) {
        this.filterHttpsTraffic = bool;
    }

    /* JADX INFO: renamed from: d */
    public final void m3735d(Boolean bool) {
        this.filterTraffic = bool;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistentFilteringPermissionsBundle_N85_7efee084)) {
            return false;
        }
        PersistentFilteringPermissionsBundle_N85_7efee084 persistentFilteringPermissionsBundle_N85_7efee084 = (PersistentFilteringPermissionsBundle_N85_7efee084) other;
        return Intrinsics3.m34262b(this.packageNames, persistentFilteringPermissionsBundle_N85_7efee084.packageNames) && Intrinsics3.m34262b(this.filterTraffic, persistentFilteringPermissionsBundle_N85_7efee084.filterTraffic) && Intrinsics3.m34262b(this.blockAds, persistentFilteringPermissionsBundle_N85_7efee084.blockAds) && Intrinsics3.m34262b(this.filterHttpsTraffic, persistentFilteringPermissionsBundle_N85_7efee084.filterHttpsTraffic);
    }

    public int hashCode() {
        int iHashCode = this.packageNames.hashCode() * 31;
        Boolean bool = this.filterTraffic;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.blockAds;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.filterHttpsTraffic;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o("filterTraffic", this.filterTraffic);
        view.mo14007o("blockAds", this.blockAds);
        view.mo14007o("filterHttpsTraffic", this.filterHttpsTraffic);
        view.mo14000h("packageNames", this.packageNames, b.f2590e);
    }

    public String toString() {
        return "PersistentFilteringPermissionsBundle_N85_7efee084(packageNames=" + this.packageNames + ", filterTraffic=" + this.filterTraffic + ", blockAds=" + this.blockAds + ", filterHttpsTraffic=" + this.filterHttpsTraffic + ")";
    }

    public PersistentFilteringPermissionsBundle_N85_7efee084(List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.filterTraffic = bool;
        this.blockAds = bool2;
        this.filterHttpsTraffic = bool3;
    }

    public /* synthetic */ PersistentFilteringPermissionsBundle_N85_7efee084(List list, Boolean bool, Boolean bool2, Boolean bool3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : bool3);
    }
}
