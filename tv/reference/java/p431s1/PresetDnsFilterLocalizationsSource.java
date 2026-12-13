package p431s1;

import p238a3.JsonSerializer2;
import p341j1.FilterLocalizationsJson;
import p444t4.AssetsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s1.i, reason: use source file name */
/* JADX INFO: compiled from: PresetDnsFilterLocalizationsSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m19802d2 = {"Ls1/i;", "Ls1/d;", "La3/c;", "jsonSerializer", "<init>", "(La3/c;)V", "Lj1/a;", "a", "()Lj1/a;", "La3/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PresetDnsFilterLocalizationsSource implements DnsFilterLocalizationsSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public PresetDnsFilterLocalizationsSource(JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p431s1.DnsFilterLocalizationsSource
    /* JADX INFO: renamed from: a */
    public FilterLocalizationsJson mo23861a() {
        AssetsProvider assetsProvider = AssetsProvider.f20767a;
        FilterLocalizationsJson.Companion companion = FilterLocalizationsJson.INSTANCE;
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM24704d = assetsProvider.m24704d("/preset/dns_filters_i18n.json");
        FilterLocalizationsJson filterLocalizationsJson = (FilterLocalizationsJson) (strM24704d == null ? null : jsonSerializer2.mo8706a(strM24704d, companion));
        return filterLocalizationsJson == null ? new FilterLocalizationsJson(null, null, 3, null) : filterLocalizationsJson;
    }
}
