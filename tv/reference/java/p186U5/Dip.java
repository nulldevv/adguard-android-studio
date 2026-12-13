package p186U5;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: U5.b, reason: use source file name */
/* JADX INFO: compiled from: Dip.java */
/* JADX INFO: loaded from: classes2.dex */
public class Dip {

    /* JADX INFO: renamed from: a */
    public final float f5621a;

    public Dip(float f9) {
        this.f5621a = f9;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Dip m6589a(@NonNull Context context) {
        return new Dip(context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: b */
    public int m6590b(int i9) {
        return (int) ((i9 * this.f5621a) + 0.5f);
    }
}
