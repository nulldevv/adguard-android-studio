package p094K3;

import android.content.Context;
import androidx.annotation.DrawableRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p294e4.TextHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K3.a, reason: use source file name */
/* JADX INFO: compiled from: ActionButtonPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"LK3/a;", "LK3/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LK3/c;", "pendingIntentReceiver", "", "requestCode", "<init>", "(Landroid/content/Context;LK3/c;I)V", "Le4/b;", "g", "Le4/b;", "j", "()Le4/b;", "text", "h", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "setIcon", "(I)V", "icon", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ActionButtonPackager extends PendingIntentPackager {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final TextHolder text;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @DrawableRes
    public int icon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionButtonPackager(Context context, PendingIntentReceiver pendingIntentReceiver, int i9) {
        super(pendingIntentReceiver, i9);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(pendingIntentReceiver, "pendingIntentReceiver");
        this.text = new TextHolder(context);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextHolder getText() {
        return this.text;
    }
}
