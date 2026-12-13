package androidx.core.os;

import android.util.Size;
import android.util.SizeF;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import ch.qos.logback.core.joran.action.Action;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.os.BundleApi21ImplKt, reason: use source file name */
/* JADX INFO: compiled from: Bundle.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Landroidx/core/os/BundleApi21ImplKt;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", Action.KEY_ATTRIBUTE, "Landroid/util/Size;", "value", "Le7/E;", "putSize", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/Size;)V", "Landroid/util/SizeF;", "putSizeF", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/SizeF;)V", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 8, 0})
final class Bundle {
    public static final Bundle INSTANCE = new Bundle();

    private Bundle() {
    }

    @DoNotInline
    @JvmPlatformAnnotations
    public static final void putSize(android.os.Bundle bundle, String key, Size value) {
        bundle.putSize(key, value);
    }

    @DoNotInline
    @JvmPlatformAnnotations
    public static final void putSizeF(android.os.Bundle bundle, String key, SizeF value) {
        bundle.putSizeF(key, value);
    }
}
