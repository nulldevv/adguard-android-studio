package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: renamed from: com.airbnb.lottie.E, reason: use source file name */
/* JADX INFO: compiled from: LottieImageAsset.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieImageAsset {

    /* JADX INFO: renamed from: a */
    public final int f11306a;

    /* JADX INFO: renamed from: b */
    public final int f11307b;

    /* JADX INFO: renamed from: c */
    public final String f11308c;

    /* JADX INFO: renamed from: d */
    public final String f11309d;

    /* JADX INFO: renamed from: e */
    public final String f11310e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public Bitmap f11311f;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieImageAsset(int i9, int i10, String str, String str2, String str3) {
        this.f11306a = i9;
        this.f11307b = i10;
        this.f11308c = str;
        this.f11309d = str2;
        this.f11310e = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Bitmap m12582a() {
        return this.f11311f;
    }

    /* JADX INFO: renamed from: b */
    public String m12583b() {
        return this.f11309d;
    }

    /* JADX INFO: renamed from: c */
    public int m12584c() {
        return this.f11307b;
    }

    /* JADX INFO: renamed from: d */
    public String m12585d() {
        return this.f11308c;
    }

    /* JADX INFO: renamed from: e */
    public int m12586e() {
        return this.f11306a;
    }

    /* JADX INFO: renamed from: f */
    public void m12587f(@Nullable Bitmap bitmap) {
        this.f11311f = bitmap;
    }
}
