package p146Q1;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: Q1.f, reason: use source file name */
/* JADX INFO: compiled from: DeepLinkHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LQ1/f;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LQ1/c;", "action", "Landroid/net/Uri;", "sourceUri", "", "flags", "LQ1/g;", "a", "(Landroid/content/Context;LQ1/c;Landroid/net/Uri;I)LQ1/g;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface DeepLinkHandler {
    /* JADX INFO: renamed from: a */
    DeepLinkHandlingResult mo5367a(Context context, DeepLinkAction action, Uri sourceUri, int flags);
}
