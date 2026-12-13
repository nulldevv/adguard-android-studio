package p570o2;

import p235X4.ColorStrategy;
import p323e7.NoWhenBranchMatchedException;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.H0, reason: use source file name */
/* JADX INFO: compiled from: SettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lo2/y0;", "Lo2/l;", "store", "Lo2/s0;", "a", "(Lo2/y0;Lo2/l;)Lo2/s0;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class SettingsCatalog2 {
    /* JADX INFO: renamed from: a */
    public static final RowSnapshot m35535a(SettingDescriptor settingDescriptor, CatalogStore store) {
        SettingBehavior.Switch r10;
        InterfaceC10177a<RowCustomContent> interfaceC10177aM36052b;
        InterfaceC10177a<RowSnack> interfaceC10177aM36056f;
        Function1<Boolean, ColorStrategy> function1M36051a;
        InterfaceC10177a<SettingText> interfaceC10177aM36055e;
        InterfaceC10177a<SettingText> interfaceC10177aM36058h;
        InterfaceC10177a<Boolean> interfaceC10177aM36137b;
        Intrinsics3.m34267g(settingDescriptor, "<this>");
        Intrinsics3.m34267g(store, "store");
        Boolean boolM35968c = store.getChoices().m35968c(settingDescriptor.getKey());
        SettingBehavior behavior = settingDescriptor.getBehavior();
        RowCustomContent rowCustomContentInvoke = null;
        if (behavior instanceof SettingBehavior.ActionWithToggle) {
            r10 = ((SettingBehavior.ActionWithToggle) behavior).getSwitch();
        } else if (behavior instanceof SettingBehavior.NavigationWithToggle) {
            r10 = ((SettingBehavior.NavigationWithToggle) behavior).getSwitch();
        } else if (behavior instanceof SettingBehavior.Toggle) {
            r10 = ((SettingBehavior.Toggle) behavior).getSwitch();
        } else {
            if (!(behavior instanceof SettingBehavior.Action) && !(behavior instanceof SettingBehavior.Navigation)) {
                throw new NoWhenBranchMatchedException();
            }
            r10 = null;
        }
        Boolean boolInvoke = boolM35968c == null ? (r10 == null || (interfaceC10177aM36137b = r10.m36137b()) == null) ? null : interfaceC10177aM36137b.invoke() : boolM35968c;
        RowDynamic dynamic = settingDescriptor.getDynamic();
        SettingText settingTextInvoke = (dynamic == null || (interfaceC10177aM36058h = dynamic.m36058h()) == null) ? null : interfaceC10177aM36058h.invoke();
        RowDynamic dynamic2 = settingDescriptor.getDynamic();
        SettingText settingTextInvoke2 = (dynamic2 == null || (interfaceC10177aM36055e = dynamic2.m36055e()) == null) ? null : interfaceC10177aM36055e.invoke();
        RowDynamic dynamic3 = settingDescriptor.getDynamic();
        ColorStrategy colorStrategyInvoke = (dynamic3 == null || (function1M36051a = dynamic3.m36051a()) == null) ? null : function1M36051a.invoke(Boolean.valueOf(Intrinsics3.m34262b(boolInvoke, Boolean.TRUE)));
        RowDynamic dynamic4 = settingDescriptor.getDynamic();
        RowSnack rowSnackInvoke = (dynamic4 == null || (interfaceC10177aM36056f = dynamic4.m36056f()) == null) ? null : interfaceC10177aM36056f.invoke();
        RowDynamic dynamic5 = settingDescriptor.getDynamic();
        if (dynamic5 != null && (interfaceC10177aM36052b = dynamic5.m36052b()) != null) {
            rowCustomContentInvoke = interfaceC10177aM36052b.invoke();
        }
        return new RowSnapshot(boolInvoke, settingTextInvoke, settingTextInvoke2, colorStrategyInvoke, rowSnackInvoke, rowCustomContentInvoke, store.getGenerations().m35986d(settingDescriptor.getKey()));
    }
}
