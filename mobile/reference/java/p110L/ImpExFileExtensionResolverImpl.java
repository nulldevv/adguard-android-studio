package p110L;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p160Q.ImpExFileExtension;
import p323e7.Unit;
import p455q7.Closeable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L.g, reason: use source file name */
/* JADX INFO: compiled from: ImpExFileExtensionResolverImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LL/g;", "LL/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "uri", "LL/f$a;", "a", "(Landroid/net/Uri;)LL/f$a;", "", "b", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImpExFileExtensionResolverImpl implements ImpExFileExtensionResolver {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f6200c = LoggerFactory.f756a.m1215b(Reflection.m34216b(ImpExFileExtensionResolverImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public ImpExFileExtensionResolverImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p110L.ImpExFileExtensionResolver
    /* JADX INFO: renamed from: a */
    public ImpExFileExtensionResolver.Resolution mo7317a(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        String strM7320b = m7320b(this.context, uri);
        ImpExFileExtension.Companion companion = ImpExFileExtension.INSTANCE;
        ImpExFileExtension impExFileExtensionM10116d = companion.m10116d(this.context.getContentResolver().getType(uri));
        if (impExFileExtensionM10116d == null && (impExFileExtensionM10116d = companion.m10113a(strM7320b)) == null) {
            impExFileExtensionM10116d = companion.m10115c(uri);
        }
        return new ImpExFileExtensionResolver.Resolution(impExFileExtensionM10116d, strM7320b);
    }

    /* JADX INFO: renamed from: b */
    public final String m7320b(Context context, Uri uri) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_display_name");
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        Closeable.m37581a(cursorQuery, null);
                        return string;
                    }
                    Unit unit = Unit.f31232a;
                    Closeable.m37581a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Closeable.m37581a(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            return null;
        } catch (Throwable th3) {
            f6200c.error("Failed to get column index for uri=" + uri, th3);
            return null;
        }
    }
}
