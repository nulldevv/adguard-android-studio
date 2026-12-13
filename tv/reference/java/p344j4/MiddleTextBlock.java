package p344j4;

import androidx.annotation.ColorRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: j4.c, reason: use source file name */
/* JADX INFO: compiled from: MiddleTextBlock.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lj4/c;", "", "", "title", "Lm6/E;", "setMiddleTitle", "(Ljava/lang/CharSequence;)V", "", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "(I)V", "maxLines", "setMiddleTitleMaxLines", "", "allCaps", "setMiddleTitleAllCaps", "(Z)V", "f", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface MiddleTextBlock {
    /* JADX INFO: renamed from: f */
    void mo12179f();

    void setMiddleTitle(CharSequence title);

    void setMiddleTitleAllCaps(boolean allCaps);

    void setMiddleTitleColor(@ColorRes int color);

    void setMiddleTitleMaxLines(int maxLines);
}
