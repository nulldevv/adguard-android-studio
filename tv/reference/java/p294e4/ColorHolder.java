package p294e4;

import android.content.Context;
import androidx.annotation.AttrRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p012B2.ColorExtensions;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e4.a, reason: use source file name */
/* JADX INFO: compiled from: ColorHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0086\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Le4/a;", "Ly4/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", TypedValues.Custom.S_COLOR, "Lm6/E;", "f", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ColorHolder extends OptionalHolder<Integer> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorHolder(Context context) {
        super(null, 1, null);
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: f */
    public final void m14500f(@AttrRes int color) {
        m26200e(Integer.valueOf(ColorExtensions.m275a(this.context, color)));
    }
}
