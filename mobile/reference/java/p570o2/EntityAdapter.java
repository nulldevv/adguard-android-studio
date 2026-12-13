package p570o2;

import java.util.Map;
import p323e7.NoWhenBranchMatchedException;
import p557N4.AbstractC1350S;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.q, reason: use source file name */
/* JADX INFO: compiled from: EntityAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lo2/y0;", "Lo2/z0;", "host", "Lo2/s0;", "snapshot", "LN4/S;", "a", "(Lo2/y0;Lo2/z0;Lo2/s0;)LN4/S;", "fresh", "", "b", "(LN4/S;LN4/S;)Z", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class EntityAdapter {
    /* JADX INFO: renamed from: a */
    public static final AbstractC1350S<?> m36059a(SettingDescriptor settingDescriptor, SettingHost host, RowSnapshot snapshot) {
        AbstractC1350S<?> genericRows2;
        Intrinsics3.m34267g(settingDescriptor, "<this>");
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(snapshot, "snapshot");
        SettingBehavior behavior = settingDescriptor.getBehavior();
        if (behavior instanceof SettingBehavior.Navigation) {
            genericRows2 = new GenericRows3(settingDescriptor, host, ((SettingBehavior.Navigation) behavior).getRoute(), snapshot);
        } else if (behavior instanceof SettingBehavior.Toggle) {
            genericRows2 = new GenericRows6(settingDescriptor, host, ((SettingBehavior.Toggle) behavior).getSwitch(), snapshot, null, 16, null);
        } else if (behavior instanceof SettingBehavior.NavigationWithToggle) {
            genericRows2 = new GenericRows4(settingDescriptor, host, (SettingBehavior.NavigationWithToggle) behavior, snapshot, null, 16, null);
        } else if (behavior instanceof SettingBehavior.Action) {
            genericRows2 = new GenericRows(settingDescriptor, host, ((SettingBehavior.Action) behavior).getBodyAction(), snapshot);
        } else {
            if (!(behavior instanceof SettingBehavior.ActionWithToggle)) {
                throw new NoWhenBranchMatchedException();
            }
            genericRows2 = new GenericRows2(settingDescriptor, host, (SettingBehavior.ActionWithToggle) behavior, snapshot, null, 16, null);
        }
        Map<SettingKey, AbstractC1350S<?>> mapMo36146h = host.mo36146h();
        AbstractC1350S<?> abstractC1350S = mapMo36146h.get(settingDescriptor.getKey());
        if (abstractC1350S != null && abstractC1350S.getClass() == genericRows2.getClass() && m36060b(abstractC1350S, genericRows2)) {
            return abstractC1350S;
        }
        mapMo36146h.put(settingDescriptor.getKey(), genericRows2);
        return genericRows2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final boolean m36060b(AbstractC1350S<?> abstractC1350S, AbstractC1350S<?> abstractC1350S2) {
        SettingRow settingRow = abstractC1350S instanceof SettingRow ? (SettingRow) abstractC1350S : null;
        if (settingRow == null) {
            return false;
        }
        SettingRow settingRow2 = abstractC1350S2 instanceof SettingRow ? (SettingRow) abstractC1350S2 : null;
        if (settingRow2 == null) {
            return false;
        }
        SettingDescriptor descriptor = settingRow.getDescriptor();
        SettingDescriptor descriptor2 = settingRow2.getDescriptor();
        return Intrinsics3.m34262b(descriptor.getKey(), descriptor2.getKey()) && Intrinsics3.m34262b(descriptor.getCategory(), descriptor2.getCategory()) && Intrinsics3.m34262b(descriptor.getTitle(), descriptor2.getTitle()) && Intrinsics3.m34262b(descriptor.getSummary(), descriptor2.getSummary()) && Intrinsics3.m34262b(descriptor.getNote(), descriptor2.getNote()) && Intrinsics3.m34262b(descriptor.getIcon(), descriptor2.getIcon()) && Intrinsics3.m34262b(descriptor.getNonActiveIcon(), descriptor2.getNonActiveIcon()) && descriptor.getSearchable() == descriptor2.getSearchable() && Intrinsics3.m34262b(descriptor.getBehavior(), descriptor2.getBehavior()) && Intrinsics3.m34262b(settingRow.getSnapshot(), settingRow2.getSnapshot());
    }
}
