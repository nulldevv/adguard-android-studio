package C;

/** FlmUpdateDelegate.kt */
public final class f {
    public final k2.d a;

    public f(k2.d adapters) {
        kotlin.jvm.internal.p.f((Object) adapters, "adapters");
        this.a = adapters;
    }

    public static com.adguard.flm.protobuf.UpdateResult d(C.f item, boolean flag, int value, boolean flag2, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            int value4 = (value2 & 2);
            if (value4 == 0) {
                int value5 = (value2 & 4);
                if (value5 == 0) {
                    return item.c(flag, value, flag2);
                }
                return item.c(flag, value, false);
            }
            int value6 = (value2 & 4);
            if (value6 == 0) {
                return item.c(flag, 0, flag2);
            }
            return item.c(flag, 0, false);
        }
        int value7 = (value2 & 2);
        if (value7 == 0) {
            int value8 = (value2 & 4);
            if (value8 == 0) {
                return item.c(false, value, flag2);
            }
            return item.c(false, value, false);
        }
        int value9 = (value2 & 4);
        if (value9 == 0) {
            return item.c(false, 0, flag2);
        }
        return item.c(false, 0, false);
    }

    public static com.adguard.flm.protobuf.UpdateResult f(C.f item, java.util.List list, boolean flag, int value, boolean flag2, int value2, Object object) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                int value5 = (value2 & 8);
                if (value5 == 0) {
                    return item.e(list, flag, value, flag2);
                }
                return item.e(list, flag, value, false);
            }
            int value6 = (value2 & 8);
            if (value6 == 0) {
                return item.e(list, flag, 0, flag2);
            }
            return item.e(list, flag, 0, false);
        }
        int value7 = (value2 & 4);
        if (value7 == 0) {
            int value8 = (value2 & 8);
            if (value8 == 0) {
                return item.e(list, false, value, flag2);
            }
            return item.e(list, false, value, false);
        }
        int value9 = (value2 & 8);
        if (value9 == 0) {
            return item.e(list, false, 0, flag2);
        }
        return item.e(list, false, 0, false);
    }

    public static com.adguard.flm.protobuf.UpdateResult h(C.f item, java.util.List list, boolean flag, int value, boolean flag2, int value2, Object object) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                int value5 = (value2 & 8);
                if (value5 == 0) {
                    return item.g(list, flag, value, flag2);
                }
                return item.g(list, flag, value, false);
            }
            int value6 = (value2 & 8);
            if (value6 == 0) {
                return item.g(list, flag, 0, flag2);
            }
            return item.g(list, flag, 0, false);
        }
        int value7 = (value2 & 4);
        if (value7 == 0) {
            int value8 = (value2 & 8);
            if (value8 == 0) {
                return item.g(list, false, value, flag2);
            }
            return item.g(list, false, value, false);
        }
        int value9 = (value2 & 8);
        if (value9 == 0) {
            return item.g(list, false, 0, flag2);
        }
        return item.g(list, false, 0, false);
    }

    public final com.adguard.flm.protobuf.PullMetadataResult a() {
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        return flmAdapter.pullMetadata();
    }

    public final com.adguard.flm.protobuf.PullMetadataResult b() {
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.pullMetadata();
    }

    public final com.adguard.flm.protobuf.UpdateResult c(boolean flag, int value, boolean flag2) {
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        return flmAdapter.updateFilters(flag, value, flag2);
    }

    public final com.adguard.flm.protobuf.UpdateResult e(java.util.List ids, boolean flag, int value, boolean flag2) {
        kotlin.jvm.internal.p.f((Object) ids, "ids");
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        return flmAdapter.updateFiltersByIds(ids, flag, value, flag2);
    }

    public final com.adguard.flm.protobuf.UpdateResult g(java.util.List ids, boolean flag, int value, boolean flag2) {
        kotlin.jvm.internal.p.f((Object) ids, "ids");
        k2.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.updateFiltersByIds(ids, flag, value, flag2);
    }
}
