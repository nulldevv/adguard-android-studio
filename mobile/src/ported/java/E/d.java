package E;

/** FlmFilterCrudDelegate.kt */
public final class d {
    public final f3.d a;

    public d(f3.d adapters) {
        kotlin.jvm.internal.p.g((Object) adapters, "adapters");
        this.a = adapters;
    }

    public final long a(java.util.List ids) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        Long item2 = flmAdapter.deleteCustomFilterLists(ids);
        if (item2 == null) {
            return 0L;
        }
        long value = item2.longValue();
        return value;
    }

    public final long b(java.util.List ids) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        Long item2 = flmAdapter.deleteCustomFilterLists(ids);
        if (item2 == null) {
            return 0L;
        }
        long value = item2.longValue();
        return value;
    }

    public final long c(java.util.List ids, boolean flag) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        Long item2 = flmAdapter.enableFilterLists(ids, flag);
        if (item2 == null) {
            return 0L;
        }
        long value = item2.longValue();
        return value;
    }

    public final long d(java.util.List ids, boolean flag) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        Long item2 = flmAdapter.enableFilterLists(ids, flag);
        if (item2 == null) {
            return 0L;
        }
        long value = item2.longValue();
        return value;
    }

    public final com.adguard.flm.protobuf.FilterListMetadataWithBody e(String url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        return flmAdapter.fetchFilterListMetadataWithBody(url);
    }

    public final com.adguard.flm.protobuf.FilterListMetadataWithBody f(String url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.fetchFilterListMetadataWithBody(url);
    }

    public final java.util.List g(java.util.List ids) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.getActiveRulesRaw(ids);
    }

    public final java.util.List h(java.util.List ids) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        java.util.List list = flmAdapter.getFilterRulesAsStrings(ids);
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }

    public final java.util.List i(java.util.List ids) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        java.util.List list = flmAdapter.getRulesCount(ids);
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }

    public final java.util.List j() {
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        java.util.List list = flmAdapter.getStoredFiltersMetadata();
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }

    public final java.util.List k(java.util.List ids) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        java.util.List list = flmAdapter.getFilterRulesAsStrings(ids);
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }

    public final java.util.List l(java.util.List ids) {
        kotlin.jvm.internal.p.g((Object) ids, "ids");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        java.util.List list = flmAdapter.getRulesCount(ids);
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }

    public final java.util.List m() {
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        java.util.List list = flmAdapter.getStoredFiltersMetadata();
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }

    public final com.adguard.flm.protobuf.FullFilterList n(String downloadUrl, boolean flag, String text, String text2) {
        kotlin.jvm.internal.p.g((Object) downloadUrl, "downloadUrl");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.installCustomFilterList(downloadUrl, flag, text, text2);
    }

    public final com.adguard.flm.protobuf.FullFilterList o(String downloadUrl, java.io.File file, long value, boolean flag, boolean flag2, String text, String text2) {
        kotlin.jvm.internal.p.g((Object) downloadUrl, "downloadUrl");
        if (file == null) {
            boolean flag3 = N8.o.y((CharSequence) downloadUrl);
            if (!flag3) {
                com.adguard.flm.protobuf.FullFilterList fullFilterList = this.n(downloadUrl, flag2, text, text2);
                if (fullFilterList == null) {
                    return null;
                }
                int value2 = fullFilterList.getId();
                Integer integer = Integer.valueOf(value2);
                java.util.List list = f7.q.e((Object) integer);
                this.d(list, flag);
                return fullFilterList;
            }
            return null;
        }
        boolean flag4 = file.exists();
        if (!flag4) {
            boolean flag5 = N8.o.y((CharSequence) downloadUrl);
            if (!flag5) {
                com.adguard.flm.protobuf.FullFilterList fullFilterList2 = this.n(downloadUrl, flag2, text, text2);
                if (fullFilterList2 == null) {
                    return null;
                }
                int value3 = fullFilterList2.getId();
                Integer integer2 = Integer.valueOf(value3);
                java.util.List list2 = f7.q.e((Object) integer2);
                this.d(list2, flag);
                return fullFilterList2;
            }
            return null;
        }
        String text3 = q7.i.f(file, (java.nio.charset.Charset) null, 1, (Object) null);
        return this.p(downloadUrl, value, flag, flag2, text3, text, text2);
    }

    public final com.adguard.flm.protobuf.FullFilterList p(String text, long value, boolean flag, boolean flag2, String text2, String text3, String text4) {
        kotlin.jvm.internal.p.g((Object) text, "downloadUrl");
        kotlin.jvm.internal.p.g((Object) text2, "filterBody");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.installCustomFilterFromString(text, value, flag, flag2, text2, text3, text4);
    }

    public final com.adguard.flm.protobuf.FullFilterList q(String downloadUrl, boolean flag, String text, String text2) {
        kotlin.jvm.internal.p.g((Object) downloadUrl, "downloadUrl");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        return flmAdapter.installCustomFilterList(downloadUrl, flag, text, text2);
    }

    public final com.adguard.flm.protobuf.FullFilterList r(String downloadUrl, java.io.File file, long value, boolean flag, boolean flag2, String text, String text2) {
        kotlin.jvm.internal.p.g((Object) downloadUrl, "downloadUrl");
        if (file == null) {
            boolean flag3 = N8.o.y((CharSequence) downloadUrl);
            if (!flag3) {
                com.adguard.flm.protobuf.FullFilterList fullFilterList = this.q(downloadUrl, false, text, text2);
                if (fullFilterList == null) {
                    return null;
                }
                int value2 = fullFilterList.getId();
                Integer integer = Integer.valueOf(value2);
                java.util.List list = f7.q.e((Object) integer);
                this.c(list, flag);
                return fullFilterList;
            }
            return null;
        }
        boolean flag4 = file.exists();
        if (!flag4) {
            boolean flag5 = N8.o.y((CharSequence) downloadUrl);
            if (!flag5) {
                com.adguard.flm.protobuf.FullFilterList fullFilterList2 = this.q(downloadUrl, false, text, text2);
                if (fullFilterList2 == null) {
                    return null;
                }
                int value3 = fullFilterList2.getId();
                Integer integer2 = Integer.valueOf(value3);
                java.util.List list2 = f7.q.e((Object) integer2);
                this.c(list2, flag);
                return fullFilterList2;
            }
            return null;
        }
        String text3 = q7.i.f(file, (java.nio.charset.Charset) null, 1, (Object) null);
        return this.s(downloadUrl, value, flag, flag2, text3, text, text2);
    }

    public final com.adguard.flm.protobuf.FullFilterList s(String text, long value, boolean flag, boolean flag2, String text2, String text3, String text4) {
        kotlin.jvm.internal.p.g((Object) text, "downloadUrl");
        kotlin.jvm.internal.p.g((Object) text2, "filterBody");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        return flmAdapter.installCustomFilterFromString(text, value, flag, flag2, text2, text3, text4);
    }

    public final boolean t(int value, String filePath) {
        kotlin.jvm.internal.p.g((Object) filePath, "filePath");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.f();
        return flmAdapter.saveRulesToFileBlob(value, filePath);
    }

    public final boolean u(int value, String filePath) {
        kotlin.jvm.internal.p.g((Object) filePath, "filePath");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        return flmAdapter.saveRulesToFileBlob(value, filePath);
    }

    public final boolean v(int value, String title, boolean flag) {
        kotlin.jvm.internal.p.g((Object) title, "title");
        f3.d item = this.a;
        com.adguard.flm.FlmAdapter flmAdapter = item.i();
        Boolean item2 = flmAdapter.updateCustomFilterMetadata(value, title, flag);
        if (item2 == null) {
            return false;
        }
        boolean flag2 = item2.booleanValue();
        return flag2;
    }
}
