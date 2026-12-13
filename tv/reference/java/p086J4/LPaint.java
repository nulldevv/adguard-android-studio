package p086J4;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import p185U4.MiscUtils;

/* JADX INFO: renamed from: J4.a, reason: use source file name */
/* JADX INFO: compiled from: LPaint.java */
/* JADX INFO: loaded from: classes2.dex */
public class LPaint extends Paint {
    public LPaint() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i9) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(MiscUtils.m6561c(i9, 0, 255));
        } else {
            setColor((MiscUtils.m6561c(i9, 0, 255) << 24) | (getColor() & ViewCompat.MEASURED_SIZE_MASK));
        }
    }

    public LPaint(int i9) {
        super(i9);
    }

    public LPaint(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public LPaint(int i9, PorterDuff.Mode mode) {
        super(i9);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(@NonNull LocaleList localeList) {
    }
}
