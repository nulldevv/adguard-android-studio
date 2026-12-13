package p570o2;

import java.util.Map;
import p315e.C7989e;
import p323e7.Tuples3;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.o0, reason: use source file name */
/* JADX INFO: compiled from: RowCustomization.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\n\"\u0014\u0010\r\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f\" \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lo2/y0;", "Lo2/q0;", "a", "(Lo2/y0;)Lo2/q0;", "", "c", "(Lo2/y0;)I", "b", "", "Lo2/A0;", "Ljava/util/Map;", "endImages", "Lo2/q0;", "defaultRowEndImage", "summaryMaxLines", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RowCustomization {

    /* JADX INFO: renamed from: a */
    public static final Map<SettingKey, RowCustomization2> f38453a;

    /* JADX INFO: renamed from: b */
    public static final RowCustomization2 f38454b;

    /* JADX INFO: renamed from: c */
    public static final Map<SettingKey, Integer> f38455c;

    static {
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.RootExit);
        RowCustomization2.b bVar = RowCustomization2.b.f38467a;
        f38453a = Maps2.m28281k(Tuples3.m27680a(r10, bVar), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.RootAdguardProducts), new RowCustomization2.Icon(C7989e.f27334E1)), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.AutomationPinCode), bVar), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.HttpsFilteredWebsitesAllowlist), bVar), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.HttpsFilteredWebsitesBlocklist), bVar));
        f38454b = new RowCustomization2.Icon(C7989e.f27476j0);
        f38455c = MapsJVM.m28275e(Tuples3.m27680a(new SettingKey.Static(StaticSettingId.ProxyServer), 2));
    }

    /* JADX INFO: renamed from: a */
    public static final RowCustomization2 m36046a(SettingDescriptor settingDescriptor) {
        Intrinsics3.m34267g(settingDescriptor, "<this>");
        RowCustomization2 rowCustomization2 = f38453a.get(settingDescriptor.getKey());
        return rowCustomization2 == null ? f38454b : rowCustomization2;
    }

    /* JADX INFO: renamed from: b */
    public static final int m36047b(SettingDescriptor settingDescriptor) {
        Intrinsics3.m34267g(settingDescriptor, "<this>");
        Integer num = f38455c.get(settingDescriptor.getKey());
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m36048c(SettingDescriptor settingDescriptor) {
        Intrinsics3.m34267g(settingDescriptor, "<this>");
        return Intrinsics3.m34262b(settingDescriptor.getCategory().getRoute(), SettingRoutes.f37676a.m35492k()) ? 3 : 2;
    }
}
