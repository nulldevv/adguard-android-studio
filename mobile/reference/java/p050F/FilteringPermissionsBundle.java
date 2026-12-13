package p050F;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p546z1.PersistentFilteringPermissionsBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilteringPermissionsBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B=\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\rJ\u001a\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0005R\u0011\u0010\u001c\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u0006!"}, m34209d2 = {"LF/a;", "Lz1/m;", "", "uid", "<init>", "(I)V", "", "", "packageNames", "", "filterTraffic", "blockAds", "filterHttpsTraffic", "(ILjava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "m", "I", "k", "setUid", "j", "()Z", "filterTrafficOrDefault", IntegerTokenConverter.CONVERTER_KEY, "blockAdsOrDefault", "n", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FilteringPermissionsBundle extends PersistentFilteringPermissionsBundle {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public int uid;

    public FilteringPermissionsBundle() {
        this(0, 1, null);
    }

    @Override // p546z1.PersistentFilteringPermissionsBundle
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FilteringPermissionsBundle) && super.equals(other) && this.uid == ((FilteringPermissionsBundle) other).uid;
    }

    @Override // p546z1.PersistentFilteringPermissionsBundle
    public int hashCode() {
        return (super.hashCode() * 31) + this.uid;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3061i() {
        Boolean blockAds = getBlockAds();
        if (blockAds != null) {
            return blockAds.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3062j() {
        Boolean filterTraffic = getFilterTraffic();
        if (filterTraffic != null) {
            return filterTraffic.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    @Override // p546z1.PersistentFilteringPermissionsBundle
    public String toString() {
        return "FilteringPermissionsBundle(uid=" + this.uid + ")";
    }

    public /* synthetic */ FilteringPermissionsBundle(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? -1 : i10);
    }

    public FilteringPermissionsBundle(int i10) {
        super(null, null, null, null, 15, null);
        this.uid = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilteringPermissionsBundle(int i10, List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3) {
        this(i10);
        Intrinsics3.m34267g(packageNames, "packageNames");
        m40677h(packageNames);
        m40676g(bool);
        m40674e(bool2);
        m40675f(bool3);
    }
}
