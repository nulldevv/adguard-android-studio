package p442p5;

import android.text.method.MovementMethod;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: p5.j, reason: use source file name */
/* JADX INFO: compiled from: MiddleTextBlock.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0005\u0010\bJ\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0005\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0015\u0010\bJ\u0019\u0010\u0016\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u0017\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u001d\u0010\bJ\u0019\u0010\u001e\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u000bJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b#\u0010$¨\u0006%"}, m34209d2 = {"Lp5/j;", "", "", "title", "Le7/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "maxLines", "setMiddleTitleMaxLines", "", "allCaps", "setMiddleTitleAllCaps", "(Z)V", "summary", "setMiddleSummary", "setMiddleSummaryColorByAttr", "setMiddleSummaryMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleSummaryEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "noteText", "setMiddleNote", "setMiddleNoteColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleNoteMovementMethod", "(Landroid/text/method/MovementMethod;)V", "l", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface MiddleTextBlock {
    /* JADX INFO: renamed from: l */
    void mo24175l();

    void setMiddleNote(CharSequence noteText);

    void setMiddleNoteColorByAttr(@AttrRes int color);

    void setMiddleNoteMovementMethod(MovementMethod method);

    void setMiddleSummary(CharSequence summary);

    void setMiddleSummaryColorByAttr(@AttrRes int color);

    void setMiddleSummaryEllipsize(Ellipsize ellipsize);

    void setMiddleSummaryMaxLines(int maxLines);

    void setMiddleTitle(@StringRes int resId);

    void setMiddleTitle(CharSequence title);

    void setMiddleTitle(String title);

    void setMiddleTitleAllCaps(boolean allCaps);

    void setMiddleTitleColor(@ColorRes int color);

    void setMiddleTitleMaxLines(int maxLines);
}
