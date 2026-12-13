package p537y2;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: y2.f, reason: use source file name */
/* JADX INFO: compiled from: DeepLinkHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Ly2/f;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ly2/c;", "action", "Landroid/net/Uri;", "sourceUri", "", "flags", "Ly2/g;", "a", "(Landroid/content/Context;Ly2/c;Landroid/net/Uri;I)Ly2/g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DeepLinkHandler {
    /* JADX INFO: renamed from: a */
    DeepLinkHandlingResult mo40358a(Context context, DeepLinkAction action, Uri sourceUri, int flags);
}
