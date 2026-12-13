package p444t4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.Map;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Maps2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.k, reason: use source file name */
/* JADX INFO: compiled from: DexChecksumBuildAuthenticity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lt4/k;", "Lt4/c;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "assetsName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "a", "()Ljava/lang/Boolean;", "", "b", "()Ljava/util/Map;", "", "c", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DexChecksumBuildAuthenticity implements BuildAuthenticity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String assetsName;

    public DexChecksumBuildAuthenticity(Context context, String assetsName) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(assetsName, "assetsName");
        this.context = context;
        this.assetsName = assetsName;
    }

    @Override // p444t4.BuildAuthenticity
    /* JADX INFO: renamed from: a */
    public Boolean mo24706a() {
        return BuildAuthenticity2.m24708a(m24715c(), m24716d());
    }

    @Override // p444t4.BuildAuthenticity
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo24707b() {
        return Maps2.m21989k(Tuples3.m21624a("The current serial codes", m24715c().toString()), Tuples3.m21624a("The initial serial codes", m24716d().toString()));
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m24715c() {
        Android2 android2 = Android2.f20764a;
        ApplicationInfo applicationInfo = this.context.getApplicationInfo();
        Intrinsics.m19858e(applicationInfo, "getApplicationInfo(...)");
        return android2.m24699a(applicationInfo);
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m24716d() {
        List<String> listM24702f = AssetsProvider.m24702f(AssetsProvider.f20767a, this.assetsName, false, 2, null);
        return listM24702f == null ? Collections5.m22325m() : listM24702f;
    }
}
