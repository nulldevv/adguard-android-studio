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

/* JADX INFO: renamed from: o1.m, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentFilteringPermissionsBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\b\u0016\u0018\u0000 *2\u00020\u0001:\u0001&B;\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b\u0019\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$¨\u0006+"}, m19802d2 = {"Lo1/m;", "La3/b;", "", "", "packageNames", "", "filterTraffic", "blockAds", "filterHttpsTraffic", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "e", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "h", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "g", "(Ljava/lang/Boolean;)V", "j", "a", "k", "b", "f", "l", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: o1.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lo1/m$a;", "La3/a;", "Lo1/m;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lo1/m;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PersistentFilteringPermissionsBundle> {

        /* JADX INFO: renamed from: o1.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7839a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C7839a f18967e = new C7839a();

            public C7839a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView it) {
                Intrinsics.m19859f(it, "it");
                return it.mo10211e();
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersistentFilteringPermissionsBundle mo7a(DeserializedJsonView view) {
            List listM22325m;
            Intrinsics.m19859f(view, "view");
            List listMo10219m = view.mo10219m("packageNames", C7839a.f18967e);
            if (listMo10219m == null || (listM22325m = _Collections.m21920j0(listMo10219m)) == null) {
                listM22325m = Collections5.m22325m();
            }
            return new PersistentFilteringPermissionsBundle(listM22325m, view.mo10213g("filterTraffic"), view.mo10213g("blockAds"), view.mo10213g("filterHttpsTraffic"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: o1.m$b */
    /* JADX INFO: compiled from: PersistentFilteringPermissionsBundle.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "packageName", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f18968e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m22506a(SerializedJsonView arrayView, String packageName) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(packageName, "packageName");
            arrayView.mo10238d(packageName);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m22506a(serializedJsonView, str);
            return Unit.f18551a;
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
    public final List<String> m22499d() {
        return this.packageNames;
    }

    /* JADX INFO: renamed from: e */
    public final void m22500e(Boolean bool) {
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
                List listM21906b1 = _Collections.m21906b1(list);
                for (String str : list2) {
                    if (listM21906b1.contains(str)) {
                        listM21906b1.remove(str);
                    }
                }
            }
            return false;
        }
        return Intrinsics.m19854a(this.filterTraffic, persistentFilteringPermissionsBundle.filterTraffic) && Intrinsics.m19854a(this.blockAds, persistentFilteringPermissionsBundle.blockAds) && Intrinsics.m19854a(this.filterHttpsTraffic, persistentFilteringPermissionsBundle.filterHttpsTraffic);
    }

    /* JADX INFO: renamed from: f */
    public final void m22501f(Boolean bool) {
        this.filterHttpsTraffic = bool;
    }

    /* JADX INFO: renamed from: g */
    public final void m22502g(Boolean bool) {
        this.filterTraffic = bool;
    }

    /* JADX INFO: renamed from: h */
    public final void m22503h(List<String> list) {
        Intrinsics.m19859f(list, "<set-?>");
        this.packageNames = list;
    }

    public int hashCode() {
        int iHashCode = _Collections.m21910d1(this.packageNames).hashCode() * 31;
        Boolean bool = this.filterTraffic;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.blockAds;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.filterHttpsTraffic;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10239e("packageNames", this.packageNames, b.f18968e);
        view.mo10246l("filterTraffic", this.filterTraffic);
        view.mo10246l("blockAds", this.blockAds);
        view.mo10246l("filterHttpsTraffic", this.filterHttpsTraffic);
    }

    public String toString() {
        return "PersistentFilteringPermissionsBundle(packageNames=" + this.packageNames + ", filterTraffic=" + this.filterTraffic + ", blockAds=" + this.blockAds + ", filterHttpsTraffic=" + this.filterHttpsTraffic + ")";
    }

    public PersistentFilteringPermissionsBundle(List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3) {
        Intrinsics.m19859f(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.filterTraffic = bool;
        this.blockAds = bool2;
        this.filterHttpsTraffic = bool3;
    }

    public /* synthetic */ PersistentFilteringPermissionsBundle(List list, Boolean bool, Boolean bool2, Boolean bool3, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Collections5.m22325m() : list, (i9 & 2) != 0 ? null : bool, (i9 & 4) != 0 ? null : bool2, (i9 & 8) != 0 ? null : bool3);
    }
}
