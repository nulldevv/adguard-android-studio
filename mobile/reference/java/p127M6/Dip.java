package p127M6;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: M6.b, reason: use source file name */
/* JADX INFO: compiled from: Dip.java */
/* JADX INFO: loaded from: classes3.dex */
public class Dip {

    /* JADX INFO: renamed from: a */
    public final float f6818a;

    public Dip(float f10) {
        this.f6818a = f10;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Dip m7890a(@NonNull Context context) {
        return new Dip(context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: b */
    public int m7891b(int i10) {
        return (int) ((i10 * this.f6818a) + 0.5f);
    }
}
