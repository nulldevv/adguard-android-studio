package p365i5;

import android.content.Context;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p026C5.OptionalHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i5.c, reason: use source file name */
/* JADX INFO: compiled from: TextHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0086\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0086\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Li5/c;", "LC5/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "id", "Le7/E;", "g", "(I)V", "text", "h", "(Ljava/lang/CharSequence;)V", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TextHolder extends OptionalHolder<CharSequence> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextHolder(Context context) {
        super(null, 1, null);
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: g */
    public final void m29801g(@StringRes int id) {
        m1368f(this.context.getString(id));
    }

    /* JADX INFO: renamed from: h */
    public final void m29802h(CharSequence text) {
        Intrinsics3.m34267g(text, "text");
        m1368f(text);
    }
}
