package p450q2;

import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.UpdateChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p032D1.Configurations;
import p315e.C7996l;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p411m7.EnumEntries;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p570o2.GeneralSettingActions;
import p570o2.SettingKey;
import p570o2.SettingText;
import p570o2.StaticSettingId;
import p570o2.UpdatesSettingsCatalog2;

/* JADX INFO: renamed from: q2.d, reason: use source file name */
/* JADX INFO: compiled from: SettingsSearchOverlay.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R)\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lq2/d;", "", "LD1/a;", "configurations", "<init>", "(LD1/a;)V", "", "Lo2/A0;", "", "Lo2/F0;", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "byKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingsSearchOverlay {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<SettingKey, List<SettingText>> byKey;

    public SettingsSearchOverlay(Configurations configurations) {
        Intrinsics3.m34267g(configurations, "configurations");
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.GeneralColorTheme);
        EnumEntries<Theme> entries = Theme.getEntries();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(entries, 10));
        Iterator<Theme> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(new SettingText.Resource(GeneralSettingActions.f38594a.m36179e(it.next()), null, 2, null));
        }
        Tuples tuplesM27680a = Tuples3.m27680a(r10, arrayList);
        SettingKey.Static r11 = new SettingKey.Static(StaticSettingId.GeneralLanguage);
        Collection<Integer> collectionValues = configurations.mo1606q().values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues) {
            if (((Number) obj).intValue() != C7996l.f29426V1) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new SettingText.Resource(((Number) it2.next()).intValue(), null, 2, null));
        }
        Tuples tuplesM27680a2 = Tuples3.m27680a(r11, arrayList3);
        SettingKey.Static r12 = new SettingKey.Static(StaticSettingId.UpdatesAutoUpdateFilters);
        EnumEntries<AutoUpdatePeriod> entries2 = AutoUpdatePeriod.getEntries();
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(entries2, 10));
        Iterator<AutoUpdatePeriod> it3 = entries2.iterator();
        while (it3.hasNext()) {
            arrayList4.add(new SettingText.Resource(UpdatesSettingsCatalog2.m35714a(it3.next()), null, 2, null));
        }
        Tuples tuplesM27680a3 = Tuples3.m27680a(r12, arrayList4);
        SettingKey.Static r13 = new SettingKey.Static(StaticSettingId.UpdatesChannel);
        EnumEntries<UpdateChannel> entries3 = UpdateChannel.getEntries();
        ArrayList arrayList5 = new ArrayList();
        for (UpdateChannel updateChannel : entries3) {
            MutableCollections.m28640C(arrayList5, Collections4.m28627p(new SettingText.Resource(UpdatesSettingsCatalog2.m35716c(updateChannel), null, 2, null), new SettingText.Resource(UpdatesSettingsCatalog2.m35715b(updateChannel), null, 2, null)));
        }
        this.byKey = Maps2.m28281k(tuplesM27680a, tuplesM27680a2, tuplesM27680a3, Tuples3.m27680a(r13, arrayList5), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.AdvancedWatchdog), CollectionsJVM.m28616e(new SettingText.Resource(C7996l.f28954Js, null, 2, null))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.LowLevelDnsFallbackUpstreams), Collections4.m28627p(new SettingText.Resource(C7996l.f29285Rn, null, 2, null), new SettingText.Resource(C7996l.f29495Wn, null, 2, null), new SettingText.Resource(C7996l.f29327Sn, null, 2, null))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.LowLevelDnsBootstrapUpstreams), Collections4.m28627p(new SettingText.Resource(C7996l.f28737En, null, 2, null), new SettingText.Resource(C7996l.f29327Sn, null, 2, null))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.LowLevelDnsAdBlockRulesBlockingMode), Collections4.m28627p(new SettingText.Resource(C7996l.f29032Lm, null, 2, null), new SettingText.Resource(C7996l.f28990Km, null, 2, null), new SettingText.Resource(C7996l.f29158Om, null, 2, null), new SettingText.Resource(C7996l.f28906Im, null, 2, null))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.LowLevelDnsHostsRulesBlockingMode), Collections4.m28627p(new SettingText.Resource(C7996l.f29032Lm, null, 2, null), new SettingText.Resource(C7996l.f28990Km, null, 2, null), new SettingText.Resource(C7996l.f29158Om, null, 2, null), new SettingText.Resource(C7996l.f28906Im, null, 2, null))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.LowLevelDnsFilterSecureDns), Collections4.m28627p(new SettingText.Resource(C7996l.f29708bo, null, 2, null), new SettingText.Resource(C7996l.f29538Xo, null, 2, null), new SettingText.Resource(C7996l.f29750co, null, 2, null), new SettingText.Resource(C7996l.f29709bp, null, 2, null))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.LowLevelDnsRequestTimeout), CollectionsJVM.m28616e(new SettingText.Resource(C7996l.f30050jo, null, 2, null))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.LowLevelProtectionTcpKeepAlive), Collections4.m28627p(new SettingText.Resource(C7996l.f28610Bp, null, 2, null), new SettingText.Resource(C7996l.f28782Fp, null, 2, null))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.AdvancedLoggingLevel), Collections4.m28627p(new SettingText.Resource(C7996l.f30387rh, null, 2, null), new SettingText.Resource(C7996l.f30344qh, null, 2, null), new SettingText.Resource(C7996l.f30258oh, null, 2, null), new SettingText.Resource(C7996l.f30215nh, CollectionsJVM.m28616e("")))), Tuples3.m27680a(new SettingKey.Static(StaticSettingId.NetworkRoutingMode), Collections4.m28627p(new SettingText.Resource(C7996l.f28834Gy, null, 2, null), new SettingText.Resource(C7996l.f28876Hy, null, 2, null), new SettingText.Resource(C7996l.f28705Dy, null, 2, null), new SettingText.Resource(C7996l.f28791Fy, null, 2, null), new SettingText.Resource(C7996l.f28918Iy, null, 2, null), new SettingText.Resource(C7996l.f29044Ly, null, 2, null), new SettingText.Resource(C7996l.f29086My, null, 2, null))));
    }

    /* JADX INFO: renamed from: a */
    public final Map<SettingKey, List<SettingText>> m37467a() {
        return this.byKey;
    }
}
