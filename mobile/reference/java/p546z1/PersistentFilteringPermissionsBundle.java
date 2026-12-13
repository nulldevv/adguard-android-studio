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

/* JADX INFO: renamed from: z1.m, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentFilteringPermissionsBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\b\u0016\u0018\u0000 *2\u00020\u0001:\u0001&B;\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b\u0019\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$¨\u0006+"}, m34209d2 = {"Lz1/m;", "LX3/b;", "", "", "packageNames", "", "filterTraffic", "blockAds", "filterHttpsTraffic", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "e", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "h", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "g", "(Ljava/lang/Boolean;)V", "j", "a", "k", "b", "f", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PersistentFilteringPermissionsBundle implements JsonSerializable2 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<String> packageNames;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Boolean filterTraffic;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Boolean blockAds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public Boolean filterHttpsTraffic;

    /* JADX INFO: renamed from: z1.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lz1/m$a;", "LX3/a;", "Lz1/m;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lz1/m;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PersistentFilteringPermissionsBundle> {

        /* JADX INFO: renamed from: z1.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11745a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C11745a f42316e = new C11745a();

            public C11745a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return it.mo13967e();
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersistentFilteringPermissionsBundle mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m("packageNames", C11745a.f42316e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new PersistentFilteringPermissionsBundle(listM28624m, view.mo13969g("filterTraffic"), view.mo13969g("blockAds"), view.mo13969g("filterHttpsTraffic"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: z1.m$b */
    /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "packageName", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f42317e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m40680a(SerializedJsonView arrayView, String packageName) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(packageName, "packageName");
            arrayView.mo13999g(packageName);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m40680a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public PersistentFilteringPermissionsBundle() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getBlockAds() {
        return this.blockAds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getFilterHttpsTraffic() {
        return this.filterHttpsTraffic;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getFilterTraffic() {
        return this.filterTraffic;
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m40673d() {
        return this.packageNames;
    }

    /* JADX INFO: renamed from: e */
    public final void m40674e(Boolean bool) {
        this.blockAds = bool;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistentFilteringPermissionsBundle)) {
            return false;
        }
        List<String> list = this.packageNames;
        PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) other;
        List<String> list2 = persistentFilteringPermissionsBundle.packageNames;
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
        return Intrinsics3.m34262b(this.filterTraffic, persistentFilteringPermissionsBundle.filterTraffic) && Intrinsics3.m34262b(this.blockAds, persistentFilteringPermissionsBundle.blockAds) && Intrinsics3.m34262b(this.filterHttpsTraffic, persistentFilteringPermissionsBundle.filterHttpsTraffic);
    }

    /* JADX INFO: renamed from: f */
    public final void m40675f(Boolean bool) {
        this.filterHttpsTraffic = bool;
    }

    /* JADX INFO: renamed from: g */
    public final void m40676g(Boolean bool) {
        this.filterTraffic = bool;
    }

    /* JADX INFO: renamed from: h */
    public final void m40677h(List<String> list) {
        Intrinsics3.m34267g(list, "<set-?>");
        this.packageNames = list;
    }

    public int hashCode() {
        int iHashCode = _Collections.m28202d1(this.packageNames).hashCode() * 31;
        Boolean bool = this.filterTraffic;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.blockAds;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.filterHttpsTraffic;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14000h("packageNames", this.packageNames, b.f42317e);
        view.mo14007o("filterTraffic", this.filterTraffic);
        view.mo14007o("blockAds", this.blockAds);
        view.mo14007o("filterHttpsTraffic", this.filterHttpsTraffic);
    }

    public String toString() {
        return "PersistentFilteringPermissionsBundle(packageNames=" + this.packageNames + ", filterTraffic=" + this.filterTraffic + ", blockAds=" + this.blockAds + ", filterHttpsTraffic=" + this.filterHttpsTraffic + ")";
    }

    public PersistentFilteringPermissionsBundle(List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.filterTraffic = bool;
        this.blockAds = bool2;
        this.filterHttpsTraffic = bool3;
    }

    public /* synthetic */ PersistentFilteringPermissionsBundle(List list, Boolean bool, Boolean bool2, Boolean bool3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : bool3);
    }
}
