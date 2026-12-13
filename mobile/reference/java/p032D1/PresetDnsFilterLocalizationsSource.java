package p032D1;

import p234X3.JsonSerializer2;
import p460r1.FilterLocalizationsJson;
import p530x5.AssetsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D1.i, reason: use source file name */
/* JADX INFO: compiled from: PresetDnsFilterLocalizationsSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m34209d2 = {"LD1/i;", "LD1/d;", "LX3/c;", "jsonSerializer", "<init>", "(LX3/c;)V", "Lr1/a;", "a", "()Lr1/a;", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PresetDnsFilterLocalizationsSource implements DnsFilterLocalizationsSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public PresetDnsFilterLocalizationsSource(JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p032D1.DnsFilterLocalizationsSource
    /* JADX INFO: renamed from: a */
    public FilterLocalizationsJson mo1670a() {
        AssetsProvider assetsProvider = AssetsProvider.f41761a;
        FilterLocalizationsJson.Companion companion = FilterLocalizationsJson.INSTANCE;
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM39880d = assetsProvider.m39880d("/preset/dns_filters_i18n.json");
        FilterLocalizationsJson filterLocalizationsJson = (FilterLocalizationsJson) (strM39880d == null ? null : jsonSerializer2.mo13517b(strM39880d, companion));
        return filterLocalizationsJson == null ? new FilterLocalizationsJson(null, null, 3, null) : filterLocalizationsJson;
    }
}
