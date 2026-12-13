package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: renamed from: com.airbnb.lottie.E, reason: use source file name */
/* JADX INFO: compiled from: LottieImageAsset.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieImageAsset {

    /* JADX INFO: renamed from: a */
    public final int f25693a;

    /* JADX INFO: renamed from: b */
    public final int f25694b;

    /* JADX INFO: renamed from: c */
    public final String f25695c;

    /* JADX INFO: renamed from: d */
    public final String f25696d;

    /* JADX INFO: renamed from: e */
    public final String f25697e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public Bitmap f25698f;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieImageAsset(int i10, int i11, String str, String str2, String str3) {
        this.f25693a = i10;
        this.f25694b = i11;
        this.f25695c = str;
        this.f25696d = str2;
        this.f25697e = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Bitmap m24559a() {
        return this.f25698f;
    }

    /* JADX INFO: renamed from: b */
    public String m24560b() {
        return this.f25696d;
    }

    /* JADX INFO: renamed from: c */
    public int m24561c() {
        return this.f25694b;
    }

    /* JADX INFO: renamed from: d */
    public String m24562d() {
        return this.f25695c;
    }

    /* JADX INFO: renamed from: e */
    public int m24563e() {
        return this.f25693a;
    }

    /* JADX INFO: renamed from: f */
    public void m24564f(@Nullable Bitmap bitmap) {
        this.f25698f = bitmap;
    }
}
