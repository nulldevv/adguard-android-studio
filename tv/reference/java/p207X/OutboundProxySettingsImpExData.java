package p207X;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p019C0.OutboundProxy;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p386n6._Collections;
import p391o1.PersistentOutboundProxyPermissionBundle;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: X.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: OutboundProxySettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001\u0013BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JX\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b\u001e\u0010%¨\u0006."}, m19802d2 = {"LX/a;", "La3/b;", "", "outboundProxyEnabled", "", "LC0/c;", "proxies", "", "selectedProxyId", "allowToFilterDnsRequests", "Lo1/n;", "permissionsList", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)LX/a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "f", "()Ljava/util/List;", "j", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "k", "c", "l", "m", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class OutboundProxySettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean outboundProxyEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<OutboundProxy> proxies;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer selectedProxyId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean allowToFilterDnsRequests;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final List<PersistentOutboundProxyPermissionBundle> permissionsList;

    /* JADX INFO: renamed from: X.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OutboundProxySettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LX/a$a;", "La3/a;", "LX/a;", "<init>", "()V", "c", "()LX/a;", "Lf3/a;", "view", "b", "(Lf3/a;)LX/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<OutboundProxySettingsImpExData> {

        /* JADX INFO: renamed from: X.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OutboundProxySettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "LC0/c;", "a", "(Lf3/a;)LC0/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7729a extends Lambda implements Function1<DeserializedJsonView, OutboundProxy> {

            /* JADX INFO: renamed from: e */
            public static final C7729a f6160e = new C7729a();

            public C7729a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final OutboundProxy invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return (OutboundProxy) arrayView.mo10218l(new OutboundProxy(null, null, null, false, 15, null));
            }
        }

        /* JADX INFO: renamed from: X.a$a$b */
        /* JADX INFO: compiled from: OutboundProxySettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "Lo1/n;", "a", "(Lf3/a;)Lo1/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, PersistentOutboundProxyPermissionBundle> {

            /* JADX INFO: renamed from: e */
            public static final b f6161e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PersistentOutboundProxyPermissionBundle invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return (PersistentOutboundProxyPermissionBundle) arrayView.mo10218l(new PersistentOutboundProxyPermissionBundle(null, null, 3, null));
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OutboundProxySettingsImpExData mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            Boolean boolMo10213g = view.mo10213g(DataKey.OutboundProxyEnabled.getIdentifier());
            List listMo10219m = view.mo10219m(DataKey.OutboundProxiesList.getIdentifier(), C7729a.f6160e);
            List listM21920j0 = listMo10219m != null ? _Collections.m21920j0(listMo10219m) : null;
            Integer numMo10208b = view.mo10208b(DataKey.SelectedProxyId.getIdentifier());
            Boolean boolMo10213g2 = view.mo10213g(DataKey.OutboundProxyAllowToFilterDnsRequests.getIdentifier());
            List listMo10219m2 = view.mo10219m(DataKey.OutboundProxyPermissionsList.getIdentifier(), b.f6161e);
            return new OutboundProxySettingsImpExData(boolMo10213g, listM21920j0, numMo10208b, boolMo10213g2, listMo10219m2 != null ? _Collections.m21920j0(listMo10219m2) : null);
        }

        /* JADX INFO: renamed from: c */
        public final OutboundProxySettingsImpExData m7453c() {
            return new OutboundProxySettingsImpExData(null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OutboundProxySettingsImpExData(Boolean bool, List<OutboundProxy> list, Integer num, Boolean bool2, List<? extends PersistentOutboundProxyPermissionBundle> list2) {
        this.outboundProxyEnabled = bool;
        this.proxies = list;
        this.selectedProxyId = num;
        this.allowToFilterDnsRequests = bool2;
        this.permissionsList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ OutboundProxySettingsImpExData m7445b(OutboundProxySettingsImpExData outboundProxySettingsImpExData, Boolean bool, List list, Integer num, Boolean bool2, List list2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            bool = outboundProxySettingsImpExData.outboundProxyEnabled;
        }
        if ((i9 & 2) != 0) {
            list = outboundProxySettingsImpExData.proxies;
        }
        List list3 = list;
        if ((i9 & 4) != 0) {
            num = outboundProxySettingsImpExData.selectedProxyId;
        }
        Integer num2 = num;
        if ((i9 & 8) != 0) {
            bool2 = outboundProxySettingsImpExData.allowToFilterDnsRequests;
        }
        Boolean bool3 = bool2;
        if ((i9 & 16) != 0) {
            list2 = outboundProxySettingsImpExData.permissionsList;
        }
        return outboundProxySettingsImpExData.m7446a(bool, list3, num2, bool3, list2);
    }

    /* JADX INFO: renamed from: a */
    public final OutboundProxySettingsImpExData m7446a(Boolean outboundProxyEnabled, List<OutboundProxy> proxies, Integer selectedProxyId, Boolean allowToFilterDnsRequests, List<? extends PersistentOutboundProxyPermissionBundle> permissionsList) {
        return new OutboundProxySettingsImpExData(outboundProxyEnabled, proxies, selectedProxyId, allowToFilterDnsRequests, permissionsList);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getAllowToFilterDnsRequests() {
        return this.allowToFilterDnsRequests;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getOutboundProxyEnabled() {
        return this.outboundProxyEnabled;
    }

    /* JADX INFO: renamed from: e */
    public final List<PersistentOutboundProxyPermissionBundle> m7449e() {
        return this.permissionsList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutboundProxySettingsImpExData)) {
            return false;
        }
        OutboundProxySettingsImpExData outboundProxySettingsImpExData = (OutboundProxySettingsImpExData) other;
        return Intrinsics.m19854a(this.outboundProxyEnabled, outboundProxySettingsImpExData.outboundProxyEnabled) && Intrinsics.m19854a(this.proxies, outboundProxySettingsImpExData.proxies) && Intrinsics.m19854a(this.selectedProxyId, outboundProxySettingsImpExData.selectedProxyId) && Intrinsics.m19854a(this.allowToFilterDnsRequests, outboundProxySettingsImpExData.allowToFilterDnsRequests) && Intrinsics.m19854a(this.permissionsList, outboundProxySettingsImpExData.permissionsList);
    }

    /* JADX INFO: renamed from: f */
    public final List<OutboundProxy> m7450f() {
        return this.proxies;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getSelectedProxyId() {
        return this.selectedProxyId;
    }

    public int hashCode() {
        Boolean bool = this.outboundProxyEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<OutboundProxy> list = this.proxies;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.selectedProxyId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.allowToFilterDnsRequests;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<PersistentOutboundProxyPermissionBundle> list2 = this.permissionsList;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10246l(DataKey.OutboundProxyEnabled.getIdentifier(), this.outboundProxyEnabled);
        view.mo10241g(DataKey.SelectedProxyId.getIdentifier(), this.selectedProxyId);
        view.mo10246l(DataKey.OutboundProxyAllowToFilterDnsRequests.getIdentifier(), this.allowToFilterDnsRequests);
        List<OutboundProxy> list = this.proxies;
        if (list != null) {
            view.mo10247m(DataKey.OutboundProxiesList.getIdentifier(), list);
        }
        List<PersistentOutboundProxyPermissionBundle> list2 = this.permissionsList;
        if (list2 != null) {
            view.mo10247m(DataKey.OutboundProxyPermissionsList.getIdentifier(), list2);
        }
    }

    public String toString() {
        return "OutboundProxySettingsImpExData(outboundProxyEnabled=" + this.outboundProxyEnabled + ", proxies=" + this.proxies + ", selectedProxyId=" + this.selectedProxyId + ", allowToFilterDnsRequests=" + this.allowToFilterDnsRequests + ", permissionsList=" + this.permissionsList + ")";
    }
}
