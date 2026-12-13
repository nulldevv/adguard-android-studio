package p005A4;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import p012B2.DrawableExtensions;
import p362l2.C6504d;
import p444t4.MemCache;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A4.a */
/* JADX INFO: compiled from: DefaultIconProvider.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \t2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LA4/a;", "Lt4/n$c;", "", "LA4/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", Action.NAME_ATTRIBUTE, "b", "(Ljava/lang/String;)LA4/b;", "a", "Landroid/content/Context;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class C0037a implements MemCache.c<String, Icon> {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f96c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(C0037a.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public C0037a(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p444t4.MemCache.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Icon mo116a(String name) {
        Drawable drawableM284a;
        Intrinsics.m19859f(name, "name");
        try {
            drawableM284a = this.context.getPackageManager().getApplicationIcon(name);
        } catch (PackageManager.NameNotFoundException unused) {
            f96c.debug("Icon not found for " + name + ", fallback to default");
            drawableM284a = DrawableExtensions.m284a(this.context, R.drawable.sym_def_app_icon);
            if (drawableM284a == null) {
                drawableM284a = ContextCompat.getDrawable(this.context, C6504d.f16998a);
            }
        }
        if (drawableM284a != null) {
            return new Icon(drawableM284a);
        }
        return null;
    }
}
