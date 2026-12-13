package p530x5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.Map;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Maps2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.k, reason: use source file name */
/* JADX INFO: compiled from: DexChecksumBuildAuthenticity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lx5/k;", "Lx5/c;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "assetsName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "a", "()Ljava/lang/Boolean;", "", "b", "()Ljava/util/Map;", "", "c", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DexChecksumBuildAuthenticity implements BuildAuthenticity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String assetsName;

    public DexChecksumBuildAuthenticity(Context context, String assetsName) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(assetsName, "assetsName");
        this.context = context;
        this.assetsName = assetsName;
    }

    @Override // p530x5.BuildAuthenticity
    /* JADX INFO: renamed from: a */
    public Boolean mo39882a() {
        return BuildAuthenticity2.m39884a(m39891c(), m39892d());
    }

    @Override // p530x5.BuildAuthenticity
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo39883b() {
        return Maps2.m28281k(Tuples3.m27680a("The current serial codes", m39891c().toString()), Tuples3.m27680a("The initial serial codes", m39892d().toString()));
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m39891c() {
        Android2 android2 = Android2.f41758a;
        ApplicationInfo applicationInfo = this.context.getApplicationInfo();
        Intrinsics3.m34266f(applicationInfo, "getApplicationInfo(...)");
        return android2.m39875a(applicationInfo);
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m39892d() {
        List<String> listM39878f = AssetsProvider.m39878f(AssetsProvider.f41761a, this.assetsName, false, 2, null);
        return listM39878f == null ? Collections4.m28624m() : listM39878f;
    }
}
