package p530x5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x5.b, reason: use source file name */
/* JADX INFO: compiled from: AssetsProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Lx5/b;", "Lx5/p;", "<init>", "()V", "", "filePath", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "", "removeComments", "", "e", "(Ljava/lang/String;Z)Ljava/util/List;", "LC3/n;", "b", "LC3/n;", "c", "()LC3/n;", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssetsProvider extends C10615p {

    /* JADX INFO: renamed from: a */
    public static final AssetsProvider f41761a = new AssetsProvider();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(AssetsProvider.class));

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ List m39878f(AssetsProvider assetsProvider, String str, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return assetsProvider.m39881e(str, z9);
    }

    /* JADX INFO: renamed from: c */
    public final Logger2 m39879c() {
        return LOG;
    }

    /* JADX INFO: renamed from: d */
    public final String m39880d(String filePath) {
        Intrinsics3.m34267g(filePath, "filePath");
        return m39922a(filePath);
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m39881e(String filePath, boolean removeComments) {
        Intrinsics3.m34267g(filePath, "filePath");
        String strM39880d = m39880d(filePath);
        if (strM39880d == null) {
            return null;
        }
        return removeComments ? CharSequenceExtensions3.m39809c(strM39880d) : CharSequenceExtensions3.m39811e(strM39880d, "\n\r", false, 2, null);
    }
}
