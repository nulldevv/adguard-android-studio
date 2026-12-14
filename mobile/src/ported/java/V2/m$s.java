package V2;

/** StatisticsViewModel.kt */
public final class m$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.m e;
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI i;

    public m$s(V2.m item, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI) {
        super(1);
        this.e = item;
        this.i = networkTypeForUI;
    }

    public final Boolean a(h1.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        V2.m item = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.i;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = it.n();
        boolean flag = V2.m.i(item, networkTypeForUI, networkType);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        h1.a item = (h1.a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
