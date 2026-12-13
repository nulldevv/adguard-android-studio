package p081J;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import p108M.ImpExFileExtension;
import p376m6.Unit;
import p496y6.Closeable;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J.f, reason: use source file name */
/* JADX INFO: compiled from: ImpExFileExtensionResolverImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LJ/f;", "LJ/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "uri", "LJ/e$a;", "a", "(Landroid/net/Uri;)LJ/e$a;", "", "b", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/Context;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImpExFileExtensionResolverImpl implements ImpExFileExtensionResolver {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f2369c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ImpExFileExtensionResolverImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public ImpExFileExtensionResolverImpl(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p081J.ImpExFileExtensionResolver
    /* JADX INFO: renamed from: a */
    public ImpExFileExtensionResolver.Resolution mo2876a(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        String strM2879b = m2879b(this.context, uri);
        ImpExFileExtension.Companion companion = ImpExFileExtension.INSTANCE;
        ImpExFileExtension impExFileExtensionM3991d = companion.m3991d(this.context.getContentResolver().getType(uri));
        if (impExFileExtensionM3991d == null && (impExFileExtensionM3991d = companion.m3988a(strM2879b)) == null) {
            impExFileExtensionM3991d = companion.m3990c(uri);
        }
        return new ImpExFileExtensionResolver.Resolution(impExFileExtensionM3991d, strM2879b);
    }

    /* JADX INFO: renamed from: b */
    public final String m2879b(Context context, Uri uri) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_display_name");
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        Closeable.m26207a(cursorQuery, null);
                        return string;
                    }
                    Unit unit = Unit.f18551a;
                    Closeable.m26207a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Closeable.m26207a(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            return null;
        } catch (Throwable th3) {
            f2369c.error("Failed to get column index for uri=" + uri, th3);
            return null;
        }
    }
}
