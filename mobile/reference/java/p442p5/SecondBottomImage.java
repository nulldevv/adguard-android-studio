package p442p5;

import androidx.annotation.DrawableRes;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: p5.k, reason: use source file name */
/* JADX INFO: compiled from: SecondBottomImage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lp5/k;", "", "", "drawableId", "", "startAnimation", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(IZ)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SecondBottomImage {

    /* JADX INFO: renamed from: p5.k$a */
    /* JADX INFO: compiled from: SecondBottomImage.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m37259a(SecondBottomImage secondBottomImage, int i10, boolean z9, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSecondBottomIcon");
            }
            if ((i11 & 2) != 0) {
                z9 = false;
            }
            secondBottomImage.mo24285i(i10, z9);
        }
    }

    /* JADX INFO: renamed from: i */
    void mo24285i(@DrawableRes int drawableId, boolean startAnimation);
}
