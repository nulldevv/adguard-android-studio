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
import p176R5.Font;
import p176R5.FontCharacter;
import p176R5.Marker;
import p206U5.Layer2;
import p246Y5.Logger3;
import p246Y5.MiscUtils;

/* JADX INFO: renamed from: com.airbnb.lottie.h, reason: use source file name */
/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieComposition {

    /* JADX INFO: renamed from: c */
    public Map<String, List<Layer2>> f25860c;

    /* JADX INFO: renamed from: d */
    public Map<String, LottieImageAsset> f25861d;

    /* JADX INFO: renamed from: e */
    public Map<String, Font> f25862e;

    /* JADX INFO: renamed from: f */
    public List<Marker> f25863f;

    /* JADX INFO: renamed from: g */
    public SparseArrayCompat<FontCharacter> f25864g;

    /* JADX INFO: renamed from: h */
    public LongSparseArray<Layer2> f25865h;

    /* JADX INFO: renamed from: i */
    public List<Layer2> f25866i;

    /* JADX INFO: renamed from: j */
    public Rect f25867j;

    /* JADX INFO: renamed from: k */
    public float f25868k;

    /* JADX INFO: renamed from: l */
    public float f25869l;

    /* JADX INFO: renamed from: m */
    public float f25870m;

    /* JADX INFO: renamed from: n */
    public boolean f25871n;

    /* JADX INFO: renamed from: a */
    public final PerformanceTracker f25858a = new PerformanceTracker();

    /* JADX INFO: renamed from: b */
    public final HashSet<String> f25859b = new HashSet<>();

    /* JADX INFO: renamed from: o */
    public int f25872o = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: a */
    public void m24618a(String str) {
        Logger3.m13824c(str);
        this.f25859b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public Rect m24619b() {
        return this.f25867j;
    }

    /* JADX INFO: renamed from: c */
    public SparseArrayCompat<FontCharacter> m24620c() {
        return this.f25864g;
    }

    /* JADX INFO: renamed from: d */
    public float m24621d() {
        return (long) ((m24622e() / this.f25870m) * 1000.0f);
    }

    /* JADX INFO: renamed from: e */
    public float m24622e() {
        return this.f25869l - this.f25868k;
    }

    /* JADX INFO: renamed from: f */
    public float m24623f() {
        return this.f25869l;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, Font> m24624g() {
        return this.f25862e;
    }

    /* JADX INFO: renamed from: h */
    public float m24625h(float f10) {
        return MiscUtils.m13858i(this.f25868k, this.f25869l, f10);
    }

    /* JADX INFO: renamed from: i */
    public float m24626i() {
        return this.f25870m;
    }

    /* JADX INFO: renamed from: j */
    public Map<String, LottieImageAsset> m24627j() {
        return this.f25861d;
    }

    /* JADX INFO: renamed from: k */
    public List<Layer2> m24628k() {
        return this.f25866i;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public Marker m24629l(String str) {
        int size = this.f25863f.size();
        for (int i10 = 0; i10 < size; i10++) {
            Marker marker = this.f25863f.get(i10);
            if (marker.m10362a(str)) {
                return marker;
            }
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: m */
    public int m24630m() {
        return this.f25872o;
    }

    /* JADX INFO: renamed from: n */
    public PerformanceTracker m24631n() {
        return this.f25858a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: o */
    public List<Layer2> m24632o(String str) {
        return this.f25860c.get(str);
    }

    /* JADX INFO: renamed from: p */
    public float m24633p() {
        return this.f25868k;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: q */
    public boolean m24634q() {
        return this.f25871n;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: r */
    public void m24635r(int i10) {
        this.f25872o += i10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: s */
    public void m24636s(Rect rect, float f10, float f11, float f12, List<Layer2> list, LongSparseArray<Layer2> longSparseArray, Map<String, List<Layer2>> map, Map<String, LottieImageAsset> map2, SparseArrayCompat<FontCharacter> sparseArrayCompat, Map<String, Font> map3, List<Marker> list2) {
        this.f25867j = rect;
        this.f25868k = f10;
        this.f25869l = f11;
        this.f25870m = f12;
        this.f25866i = list;
        this.f25865h = longSparseArray;
        this.f25860c = map;
        this.f25861d = map2;
        this.f25864g = sparseArrayCompat;
        this.f25862e = map3;
        this.f25863f = list2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: t */
    public Layer2 m24637t(long j10) {
        return this.f25865h.get(j10);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer2> it = this.f25866i.iterator();
        while (it.hasNext()) {
            sb.append(it.next().m11849y(SyslogAppender.DEFAULT_STACKTRACE_PATTERN));
        }
        return sb.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: u */
    public void m24638u(boolean z9) {
        this.f25871n = z9;
    }

    /* JADX INFO: renamed from: v */
    public void m24639v(boolean z9) {
        this.f25858a.m24609b(z9);
    }
}
