package p344j4;

import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: j4.b, reason: use source file name */
/* JADX INFO: compiled from: EndImage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lj4/b;", "", "", "drawableId", "", "startAnimation", "Lm6/E;", "e", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/drawable/Drawable;Z)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface EndImage {

    /* JADX INFO: renamed from: j4.b$a */
    /* JADX INFO: compiled from: EndImage.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m18842a(EndImage endImage, int i9, boolean z9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEndIcon");
            }
            if ((i10 & 2) != 0) {
                z9 = false;
            }
            endImage.mo12178e(i9, z9);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m18843b(EndImage endImage, Drawable drawable, boolean z9, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEndIcon");
            }
            if ((i9 & 2) != 0) {
                z9 = false;
            }
            endImage.mo12177d(drawable, z9);
        }
    }

    /* JADX INFO: renamed from: d */
    void mo12177d(Drawable icon, boolean startAnimation);

    /* JADX INFO: renamed from: e */
    void mo12178e(@DrawableRes int drawableId, boolean startAnimation);
}
