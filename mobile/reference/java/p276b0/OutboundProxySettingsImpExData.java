package p276b0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p081I0.OutboundProxy;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7._Collections;
import p546z1.PersistentOutboundProxyPermissionBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: OutboundProxySettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001\u0013BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JX\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b\u001e\u0010%¨\u0006."}, m34209d2 = {"Lb0/a;", "LX3/b;", "", "outboundProxyEnabled", "", "LI0/c;", "proxies", "", "selectedProxyId", "allowToFilterDnsRequests", "Lz1/n;", "permissionsList", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)Lb0/a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "f", "()Ljava/util/List;", "j", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "k", "c", "l", "m", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: b0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OutboundProxySettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lb0/a$a;", "LX3/a;", "Lb0/a;", "<init>", "()V", "c", "()Lb0/a;", "Lc4/a;", "view", "b", "(Lc4/a;)Lb0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<OutboundProxySettingsImpExData> {

        /* JADX INFO: renamed from: b0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OutboundProxySettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LI0/c;", "a", "(Lc4/a;)LI0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11031a extends Lambda implements Function1<DeserializedJsonView, OutboundProxy> {

            /* JADX INFO: renamed from: e */
            public static final C11031a f13656e = new C11031a();

            public C11031a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final OutboundProxy invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return (OutboundProxy) arrayView.mo13977o(new OutboundProxy(null, null, null, false, 15, null));
            }
        }

        /* JADX INFO: renamed from: b0.a$a$b */
        /* JADX INFO: compiled from: OutboundProxySettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Lz1/n;", "a", "(Lc4/a;)Lz1/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, PersistentOutboundProxyPermissionBundle> {

            /* JADX INFO: renamed from: e */
            public static final b f13657e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PersistentOutboundProxyPermissionBundle invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return (PersistentOutboundProxyPermissionBundle) arrayView.mo13977o(new PersistentOutboundProxyPermissionBundle(null, null, 3, null));
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OutboundProxySettingsImpExData mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Boolean boolMo13969g = view.mo13969g(DataKey.OutboundProxyEnabled.getIdentifier());
            List listMo13975m = view.mo13975m(DataKey.OutboundProxiesList.getIdentifier(), C11031a.f13656e);
            List listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            Integer numMo13964b = view.mo13964b(DataKey.SelectedProxyId.getIdentifier());
            Boolean boolMo13969g2 = view.mo13969g(DataKey.OutboundProxyAllowToFilterDnsRequests.getIdentifier());
            List listMo13975m2 = view.mo13975m(DataKey.OutboundProxyPermissionsList.getIdentifier(), b.f13657e);
            return new OutboundProxySettingsImpExData(boolMo13969g, listM28211i0, numMo13964b, boolMo13969g2, listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null);
        }

        /* JADX INFO: renamed from: c */
        public final OutboundProxySettingsImpExData m15237c() {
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
    public static /* synthetic */ OutboundProxySettingsImpExData m15229b(OutboundProxySettingsImpExData outboundProxySettingsImpExData, Boolean bool, List list, Integer num, Boolean bool2, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = outboundProxySettingsImpExData.outboundProxyEnabled;
        }
        if ((i10 & 2) != 0) {
            list = outboundProxySettingsImpExData.proxies;
        }
        List list3 = list;
        if ((i10 & 4) != 0) {
            num = outboundProxySettingsImpExData.selectedProxyId;
        }
        Integer num2 = num;
        if ((i10 & 8) != 0) {
            bool2 = outboundProxySettingsImpExData.allowToFilterDnsRequests;
        }
        Boolean bool3 = bool2;
        if ((i10 & 16) != 0) {
            list2 = outboundProxySettingsImpExData.permissionsList;
        }
        return outboundProxySettingsImpExData.m15230a(bool, list3, num2, bool3, list2);
    }

    /* JADX INFO: renamed from: a */
    public final OutboundProxySettingsImpExData m15230a(Boolean outboundProxyEnabled, List<OutboundProxy> proxies, Integer selectedProxyId, Boolean allowToFilterDnsRequests, List<? extends PersistentOutboundProxyPermissionBundle> permissionsList) {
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
    public final List<PersistentOutboundProxyPermissionBundle> m15233e() {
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
        return Intrinsics3.m34262b(this.outboundProxyEnabled, outboundProxySettingsImpExData.outboundProxyEnabled) && Intrinsics3.m34262b(this.proxies, outboundProxySettingsImpExData.proxies) && Intrinsics3.m34262b(this.selectedProxyId, outboundProxySettingsImpExData.selectedProxyId) && Intrinsics3.m34262b(this.allowToFilterDnsRequests, outboundProxySettingsImpExData.allowToFilterDnsRequests) && Intrinsics3.m34262b(this.permissionsList, outboundProxySettingsImpExData.permissionsList);
    }

    /* JADX INFO: renamed from: f */
    public final List<OutboundProxy> m15234f() {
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

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.OutboundProxyEnabled.getIdentifier(), this.outboundProxyEnabled);
        view.mo14002j(DataKey.SelectedProxyId.getIdentifier(), this.selectedProxyId);
        view.mo14007o(DataKey.OutboundProxyAllowToFilterDnsRequests.getIdentifier(), this.allowToFilterDnsRequests);
        List<OutboundProxy> list = this.proxies;
        if (list != null) {
            view.mo14008p(DataKey.OutboundProxiesList.getIdentifier(), list);
        }
        List<PersistentOutboundProxyPermissionBundle> list2 = this.permissionsList;
        if (list2 != null) {
            view.mo14008p(DataKey.OutboundProxyPermissionsList.getIdentifier(), list2);
        }
    }

    public String toString() {
        return "OutboundProxySettingsImpExData(outboundProxyEnabled=" + this.outboundProxyEnabled + ", proxies=" + this.proxies + ", selectedProxyId=" + this.selectedProxyId + ", allowToFilterDnsRequests=" + this.allowToFilterDnsRequests + ", permissionsList=" + this.permissionsList + ")";
    }
}
