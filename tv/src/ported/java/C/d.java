package C;

/** FlmFilterCrudDelegate.kt */
public final class d {
    public final k2.d a;

    public d(k2.d adapters) {
        kotlin.jvm.internal.p.f((Object) adapters, "adapters");
        this.a = adapters;
    }

    public final long a(java.util.List ids, boolean flag) {
        kotlin.jvm.internal.p.f((Object) ids, "ids");
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        Long item2 = flmAdapter.enableFilterLists(ids, flag);
        if (item2 == null) {
            return 0L;
        }
        long value = item2.longValue();
        return value;
    }

    public final long b(java.util.List ids, boolean flag) {
        kotlin.jvm.internal.p.f((Object) ids, "ids");
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        Long item2 = flmAdapter.enableFilterLists(ids, flag);
        if (item2 == null) {
            return 0L;
        }
        long value = item2.longValue();
        return value;
    }

    public final java.util.List c(java.util.List ids) {
        kotlin.jvm.internal.p.f((Object) ids, "ids");
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.getActiveRulesRaw(ids);
    }

    public final java.util.List d() {
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        java.util.List list = flmAdapter.getStoredFiltersMetadata();
        if (list != null) {
            return list;
        }
        return n6.q.m();
    }

    public final java.util.List e() {
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        java.util.List list = flmAdapter.getStoredFiltersMetadata();
        if (list != null) {
            return list;
        }
        return n6.q.m();
    }

    public final boolean f(int value, String filePath) {
        kotlin.jvm.internal.p.f((Object) filePath, "filePath");
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        return flmAdapter.saveRulesToFileBlob(value, filePath);
    }

    public final boolean g(int value, String filePath) {
        kotlin.jvm.internal.p.f((Object) filePath, "filePath");
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.saveRulesToFileBlob(value, filePath);
    }
}
