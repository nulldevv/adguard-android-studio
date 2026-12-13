package p442p5;

import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import p235X4.ColorStrategy;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: p5.l, reason: use source file name */
/* JADX INFO: compiled from: StartImage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lp5/l;", "", "", "drawableId", "", "startAnimation", "Le7/E;", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "setStartIconVisibility", "(I)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface StartImage {

    /* JADX INFO: renamed from: p5.l$a */
    /* JADX INFO: compiled from: StartImage.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m37260a(StartImage startImage, int i10, boolean z9, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStartIcon");
            }
            if ((i11 & 2) != 0) {
                z9 = false;
            }
            startImage.mo23412b(i10, z9);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m37261b(StartImage startImage, Drawable drawable, boolean z9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStartIcon");
            }
            if ((i10 & 2) != 0) {
                z9 = false;
            }
            startImage.mo23414g(drawable, z9);
        }
    }

    /* JADX INFO: renamed from: b */
    void mo23412b(@DrawableRes int drawableId, boolean startAnimation);

    /* JADX INFO: renamed from: g */
    void mo23414g(Drawable icon, boolean startAnimation);

    void setStartIconTintByColorStrategy(ColorStrategy colorStrategy);

    void setStartIconVisibility(int visibility);
}
