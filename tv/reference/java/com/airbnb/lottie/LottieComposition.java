package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import ch.qos.logback.classic.net.SyslogAppender;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p122N4.Font;
import p122N4.FontCharacter;
import p122N4.Marker;
import p149Q4.Layer2;
import p185U4.Logger3;
import p185U4.MiscUtils;

/* JADX INFO: renamed from: com.airbnb.lottie.h, reason: use source file name */
/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieComposition {

    /* JADX INFO: renamed from: c */
    public Map<String, List<Layer2>> f11473c;

    /* JADX INFO: renamed from: d */
    public Map<String, LottieImageAsset> f11474d;

    /* JADX INFO: renamed from: e */
    public Map<String, Font> f11475e;

    /* JADX INFO: renamed from: f */
    public List<Marker> f11476f;

    /* JADX INFO: renamed from: g */
    public SparseArrayCompat<FontCharacter> f11477g;

    /* JADX INFO: renamed from: h */
    public LongSparseArray<Layer2> f11478h;

    /* JADX INFO: renamed from: i */
    public List<Layer2> f11479i;

    /* JADX INFO: renamed from: j */
    public Rect f11480j;

    /* JADX INFO: renamed from: k */
    public float f11481k;

    /* JADX INFO: renamed from: l */
    public float f11482l;

    /* JADX INFO: renamed from: m */
    public float f11483m;

    /* JADX INFO: renamed from: n */
    public boolean f11484n;

    /* JADX INFO: renamed from: a */
    public final PerformanceTracker f11471a = new PerformanceTracker();

    /* JADX INFO: renamed from: b */
    public final HashSet<String> f11472b = new HashSet<>();

    /* JADX INFO: renamed from: o */
    public int f11485o = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: a */
    public void m12640a(String str) {
        Logger3.m6533c(str);
        this.f11472b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public Rect m12641b() {
        return this.f11480j;
    }

    /* JADX INFO: renamed from: c */
    public SparseArrayCompat<FontCharacter> m12642c() {
        return this.f11477g;
    }

    /* JADX INFO: renamed from: d */
    public float m12643d() {
        return (long) ((m12644e() / this.f11483m) * 1000.0f);
    }

    /* JADX INFO: renamed from: e */
    public float m12644e() {
        return this.f11482l - this.f11481k;
    }

    /* JADX INFO: renamed from: f */
    public float m12645f() {
        return this.f11482l;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, Font> m12646g() {
        return this.f11475e;
    }

    /* JADX INFO: renamed from: h */
    public float m12647h(float f9) {
        return MiscUtils.m6567i(this.f11481k, this.f11482l, f9);
    }

    /* JADX INFO: renamed from: i */
    public float m12648i() {
        return this.f11483m;
    }

    /* JADX INFO: renamed from: j */
    public Map<String, LottieImageAsset> m12649j() {
        return this.f11474d;
    }

    /* JADX INFO: renamed from: k */
    public List<Layer2> m12650k() {
        return this.f11479i;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public Marker m12651l(String str) {
        int size = this.f11476f.size();
        for (int i9 = 0; i9 < size; i9++) {
            Marker marker = this.f11476f.get(i9);
            if (marker.m4566a(str)) {
                return marker;
            }
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: m */
    public int m12652m() {
        return this.f11485o;
    }

    /* JADX INFO: renamed from: n */
    public PerformanceTracker m12653n() {
        return this.f11471a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: o */
    public List<Layer2> m12654o(String str) {
        return this.f11473c.get(str);
    }

    /* JADX INFO: renamed from: p */
    public float m12655p() {
        return this.f11481k;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: q */
    public boolean m12656q() {
        return this.f11484n;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: r */
    public void m12657r(int i9) {
        this.f11485o += i9;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: s */
    public void m12658s(Rect rect, float f9, float f10, float f11, List<Layer2> list, LongSparseArray<Layer2> longSparseArray, Map<String, List<Layer2>> map, Map<String, LottieImageAsset> map2, SparseArrayCompat<FontCharacter> sparseArrayCompat, Map<String, Font> map3, List<Marker> list2) {
        this.f11480j = rect;
        this.f11481k = f9;
        this.f11482l = f10;
        this.f11483m = f11;
        this.f11479i = list;
        this.f11478h = longSparseArray;
        this.f11473c = map;
        this.f11474d = map2;
        this.f11477g = sparseArrayCompat;
        this.f11475e = map3;
        this.f11476f = list2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: t */
    public Layer2 m12659t(long j9) {
        return this.f11478h.get(j9);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer2> it = this.f11479i.iterator();
        while (it.hasNext()) {
            sb.append(it.next().m5501y(SyslogAppender.DEFAULT_STACKTRACE_PATTERN));
        }
        return sb.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: u */
    public void m12660u(boolean z9) {
        this.f11484n = z9;
    }

    /* JADX INFO: renamed from: v */
    public void m12661v(boolean z9) {
        this.f11471a.m12631b(z9);
    }
}
