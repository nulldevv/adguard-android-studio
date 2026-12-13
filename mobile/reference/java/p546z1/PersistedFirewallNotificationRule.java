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

/* JADX INFO: renamed from: z1.k, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistedFirewallNotificationRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b\u001b\u0010%¨\u0006&"}, m34209d2 = {"Lz1/k;", "LX3/b;", "LX3/a;", "", "", "packageNames", "", "notificationEnabled", "<init>", "(Ljava/util/List;Z)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Lc4/a;", "b", "(Lc4/a;)Lz1/k;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "e", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "f", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Z", "c", "()Z", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PersistedFirewallNotificationRule implements JsonSerializable2, JsonDeserializable<PersistedFirewallNotificationRule> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<String> packageNames;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public boolean notificationEnabled;

    /* JADX INFO: renamed from: z1.k$a */
    /* JADX INFO: compiled from: PersistedFirewallNotificationRule.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final a f42301e = new a();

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

    /* JADX INFO: renamed from: z1.k$b */
    /* JADX INFO: compiled from: PersistedFirewallNotificationRule.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "packageName", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f42302e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m40654a(SerializedJsonView arrayView, String packageName) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(packageName, "packageName");
            arrayView.mo13999g(packageName);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m40654a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PersistedFirewallNotificationRule() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersistedFirewallNotificationRule mo0a(DeserializedJsonView view) {
        List listM28624m;
        Intrinsics3.m34267g(view, "view");
        Boolean boolMo13969g = view.mo13969g("notificationEnabled");
        boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : true;
        List listMo13975m = view.mo13975m("packageNames", a.f42301e);
        if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
            listM28624m = Collections4.m28624m();
        }
        return new PersistedFirewallNotificationRule(listM28624m, zBooleanValue);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getNotificationEnabled() {
        return this.notificationEnabled;
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m40650d() {
        return this.packageNames;
    }

    /* JADX INFO: renamed from: e */
    public final void m40651e(boolean z9) {
        this.notificationEnabled = z9;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistedFirewallNotificationRule)) {
            return false;
        }
        List<String> list = this.packageNames;
        PersistedFirewallNotificationRule persistedFirewallNotificationRule = (PersistedFirewallNotificationRule) other;
        List<String> list2 = persistedFirewallNotificationRule.packageNames;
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
        return this.notificationEnabled == persistedFirewallNotificationRule.notificationEnabled;
    }

    /* JADX INFO: renamed from: f */
    public final void m40652f(List<String> list) {
        Intrinsics3.m34267g(list, "<set-?>");
        this.packageNames = list;
    }

    public int hashCode() {
        return (_Collections.m28202d1(this.packageNames).hashCode() * 31) + Boolean.hashCode(this.notificationEnabled);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14000h("packageNames", this.packageNames, b.f42302e);
        view.mo14007o("notificationEnabled", Boolean.valueOf(this.notificationEnabled));
    }

    public String toString() {
        return "PersistedFirewallNotificationRule(packageNames=" + this.packageNames + ", notificationEnabled=" + this.notificationEnabled + ")";
    }

    public PersistedFirewallNotificationRule(List<String> packageNames, boolean z9) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.notificationEnabled = z9;
    }

    public /* synthetic */ PersistedFirewallNotificationRule(List list, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? true : z9);
    }
}
