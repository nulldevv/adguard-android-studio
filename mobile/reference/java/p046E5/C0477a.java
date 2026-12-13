package p046E5;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p363i3.C8498e;
import p530x5.MemCache;
import p538y3.DrawableExtensions2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E5.a */
/* JADX INFO: compiled from: DefaultIconProvider.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \t2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LE5/a;", "Lx5/n$c;", "", "LE5/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", Action.NAME_ATTRIBUTE, "b", "(Ljava/lang/String;)LE5/b;", "a", "Landroid/content/Context;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class C0477a implements MemCache.c<String, Icon> {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f1855c = LoggerFactory.f756a.m1215b(Reflection.m34216b(C0477a.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public C0477a(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p530x5.MemCache.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Icon mo2914a(String name) {
        Drawable drawableM40378c;
        Intrinsics3.m34267g(name, "name");
        try {
            drawableM40378c = this.context.getPackageManager().getApplicationIcon(name);
        } catch (PackageManager.NameNotFoundException unused) {
            f1855c.debug("Icon not found for " + name + ", fallback to default");
            drawableM40378c = DrawableExtensions2.m40378c(this.context, R.drawable.sym_def_app_icon);
            if (drawableM40378c == null) {
                drawableM40378c = ContextCompat.getDrawable(this.context, C8498e.f33182a);
            }
        }
        if (drawableM40378c != null) {
            return new Icon(drawableM40378c);
        }
        return null;
    }
}
