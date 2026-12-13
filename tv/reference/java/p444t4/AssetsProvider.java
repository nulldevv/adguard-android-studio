package p444t4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p003A2.CharSequenceExtensions;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t4.b, reason: use source file name */
/* JADX INFO: compiled from: AssetsProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"Lt4/b;", "Lt4/p;", "<init>", "()V", "", "filePath", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "", "removeComments", "", "e", "(Ljava/lang/String;Z)Ljava/util/List;", "LF2/n;", "b", "LF2/n;", "c", "()LF2/n;", "LOG", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AssetsProvider extends C7186p {

    /* JADX INFO: renamed from: a */
    public static final AssetsProvider f20767a = new AssetsProvider();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AssetsProvider.class));

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ List m24702f(AssetsProvider assetsProvider, String str, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return assetsProvider.m24705e(str, z9);
    }

    /* JADX INFO: renamed from: c */
    public final Logger2 m24703c() {
        return LOG;
    }

    /* JADX INFO: renamed from: d */
    public final String m24704d(String filePath) {
        Intrinsics.m19859f(filePath, "filePath");
        return m24731a(filePath);
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m24705e(String filePath, boolean removeComments) {
        Intrinsics.m19859f(filePath, "filePath");
        String strM24704d = m24704d(filePath);
        if (strM24704d == null) {
            return null;
        }
        return removeComments ? CharSequenceExtensions.m80c(strM24704d) : CharSequenceExtensions.m82e(strM24704d, "\n\r", false, 2, null);
    }
}
