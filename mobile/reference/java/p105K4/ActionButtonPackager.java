package p105K4;

import android.content.Context;
import androidx.annotation.DrawableRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p365i5.TextHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K4.a, reason: use source file name */
/* JADX INFO: compiled from: ActionButtonPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"LK4/a;", "LK4/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LK4/c;", "pendingIntentReceiver", "", "requestCode", "<init>", "(Landroid/content/Context;LK4/c;I)V", "Li5/c;", "g", "Li5/c;", "j", "()Li5/c;", "text", "h", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "k", "(I)V", "icon", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ActionButtonPackager extends PendingIntentPackager {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final TextHolder text;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @DrawableRes
    public int icon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionButtonPackager(Context context, PendingIntentReceiver pendingIntentReceiver, int i10) {
        super(pendingIntentReceiver, i10);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(pendingIntentReceiver, "pendingIntentReceiver");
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

    /* JADX INFO: renamed from: k */
    public final void m7183k(int i10) {
        this.icon = i10;
    }
}
