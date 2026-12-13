package androidx.core.os;

import android.os.PersistableBundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import ch.qos.logback.core.joran.action.Action;
import p007A6.JvmPlatformAnnotations;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.os.PersistableBundleApi22ImplKt, reason: use source file name */
/* JADX INFO: compiled from: PersistableBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(22)
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Landroidx/core/os/PersistableBundleApi22ImplKt;", "", "<init>", "()V", "Landroid/os/PersistableBundle;", "persistableBundle", "", Action.KEY_ATTRIBUTE, "", "value", "Lm6/E;", "putBoolean", "(Landroid/os/PersistableBundle;Ljava/lang/String;Z)V", "", "putBooleanArray", "(Landroid/os/PersistableBundle;Ljava/lang/String;[Z)V", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 8, 0})
final class PersistableBundle2 {
    public static final PersistableBundle2 INSTANCE = new PersistableBundle2();

    private PersistableBundle2() {
    }

    @JvmPlatformAnnotations
    @DoNotInline
    public static final void putBoolean(PersistableBundle persistableBundle, String key, boolean value) {
        persistableBundle.putBoolean(key, value);
    }

    @JvmPlatformAnnotations
    @DoNotInline
    public static final void putBooleanArray(PersistableBundle persistableBundle, String key, boolean[] value) {
        persistableBundle.putBooleanArray(key, value);
    }
}
