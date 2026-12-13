package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p086J4.LPaint;
import p113M4.FontAssetManager;
import p113M4.ImageAssetManager;
import p122N4.KeyPath;
import p122N4.Marker;
import p149Q4.CompositionLayer;
import p167S4.LayerParser;
import p185U4.Logger3;
import p185U4.LottieValueAnimator;
import p185U4.MiscUtils;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: com.airbnb.lottie.D, reason: use source file name */
/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: A */
    public boolean f11270A;

    /* JADX INFO: renamed from: B */
    public RenderMode f11271B;

    /* JADX INFO: renamed from: C */
    public boolean f11272C;

    /* JADX INFO: renamed from: D */
    public final Matrix f11273D;

    /* JADX INFO: renamed from: E */
    public Bitmap f11274E;

    /* JADX INFO: renamed from: F */
    public Canvas f11275F;

    /* JADX INFO: renamed from: G */
    public Rect f11276G;

    /* JADX INFO: renamed from: H */
    public RectF f11277H;

    /* JADX INFO: renamed from: I */
    public Paint f11278I;

    /* JADX INFO: renamed from: J */
    public Rect f11279J;

    /* JADX INFO: renamed from: K */
    public Rect f11280K;

    /* JADX INFO: renamed from: L */
    public RectF f11281L;

    /* JADX INFO: renamed from: M */
    public RectF f11282M;

    /* JADX INFO: renamed from: N */
    public Matrix f11283N;

    /* JADX INFO: renamed from: O */
    public Matrix f11284O;

    /* JADX INFO: renamed from: P */
    public boolean f11285P;

    /* JADX INFO: renamed from: e */
    public LottieComposition f11286e;

    /* JADX INFO: renamed from: i */
    public final LottieValueAnimator f11287i;

    /* JADX INFO: renamed from: j */
    public boolean f11288j;

    /* JADX INFO: renamed from: k */
    public boolean f11289k;

    /* JADX INFO: renamed from: l */
    public boolean f11290l;

    /* JADX INFO: renamed from: m */
    public c f11291m;

    /* JADX INFO: renamed from: n */
    public final ArrayList<b> f11292n;

    /* JADX INFO: renamed from: o */
    public final ValueAnimator.AnimatorUpdateListener f11293o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public ImageAssetManager f11294p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public String f11295q;

    /* JADX INFO: renamed from: r */
    @Nullable
    public FontAssetManager f11296r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public FontAssetDelegate f11297s;

    /* JADX INFO: renamed from: t */
    public boolean f11298t;

    /* JADX INFO: renamed from: u */
    public boolean f11299u;

    /* JADX INFO: renamed from: v */
    public boolean f11300v;

    /* JADX INFO: renamed from: w */
    @Nullable
    public CompositionLayer f11301w;

    /* JADX INFO: renamed from: x */
    public int f11302x;

    /* JADX INFO: renamed from: y */
    public boolean f11303y;

    /* JADX INFO: renamed from: z */
    public boolean f11304z;

    /* JADX INFO: renamed from: com.airbnb.lottie.D$a */
    /* JADX INFO: compiled from: LottieDrawable.java */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (LottieDrawable.this.f11301w != null) {
                LottieDrawable.this.f11301w.mo5455L(LottieDrawable.this.f11287i.m6539h());
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.D$b */
    /* JADX INFO: compiled from: LottieDrawable.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo12480a(LottieComposition lottieComposition);
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.D$c */
    /* JADX INFO: compiled from: LottieDrawable.java */
    public enum c {
        NONE,
        PLAY,
        RESUME
    }

    public LottieDrawable() {
        LottieValueAnimator lottieValueAnimator = new LottieValueAnimator();
        this.f11287i = lottieValueAnimator;
        this.f11288j = true;
        this.f11289k = false;
        this.f11290l = false;
        this.f11291m = c.NONE;
        this.f11292n = new ArrayList<>();
        a aVar = new a();
        this.f11293o = aVar;
        this.f11299u = false;
        this.f11300v = true;
        this.f11302x = 255;
        this.f11271B = RenderMode.AUTOMATIC;
        this.f11272C = false;
        this.f11273D = new Matrix();
        this.f11285P = false;
        lottieValueAnimator.addUpdateListener(aVar);
    }

    /* JADX INFO: renamed from: A */
    public boolean m12496A() {
        return this.f11298t;
    }

    /* JADX INFO: renamed from: A0 */
    public void m12497A0(boolean z9) {
        this.f11289k = z9;
    }

    @MainThread
    /* JADX INFO: renamed from: B */
    public void m12498B() {
        this.f11292n.clear();
        this.f11287i.m6538g();
        if (isVisible()) {
            return;
        }
        this.f11291m = c.NONE;
    }

    /* JADX INFO: renamed from: B0 */
    public void m12499B0(ImageAssetDelegate imageAssetDelegate) {
        ImageAssetManager imageAssetManager = this.f11294p;
        if (imageAssetManager != null) {
            imageAssetManager.m4117d(imageAssetDelegate);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m12500C(int i9, int i10) {
        Bitmap bitmap = this.f11274E;
        if (bitmap == null || bitmap.getWidth() < i9 || this.f11274E.getHeight() < i10) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i9, i10, Bitmap.Config.ARGB_8888);
            this.f11274E = bitmapCreateBitmap;
            this.f11275F.setBitmap(bitmapCreateBitmap);
            this.f11285P = true;
            return;
        }
        if (this.f11274E.getWidth() > i9 || this.f11274E.getHeight() > i10) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f11274E, 0, 0, i9, i10);
            this.f11274E = bitmapCreateBitmap2;
            this.f11275F.setBitmap(bitmapCreateBitmap2);
            this.f11285P = true;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m12501C0(@Nullable String str) {
        this.f11295q = str;
    }

    /* JADX INFO: renamed from: D */
    public final void m12502D() {
        if (this.f11275F != null) {
            return;
        }
        this.f11275F = new Canvas();
        this.f11282M = new RectF();
        this.f11283N = new Matrix();
        this.f11284O = new Matrix();
        this.f11276G = new Rect();
        this.f11277H = new RectF();
        this.f11278I = new LPaint();
        this.f11279J = new Rect();
        this.f11280K = new Rect();
        this.f11281L = new RectF();
    }

    /* JADX INFO: renamed from: D0 */
    public void m12503D0(boolean z9) {
        this.f11299u = z9;
    }

    @Nullable
    /* JADX INFO: renamed from: E */
    public Bitmap m12504E(String str) {
        ImageAssetManager imageAssetManagerM12516K = m12516K();
        if (imageAssetManagerM12516K != null) {
            return imageAssetManagerM12516K.m4114a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public void m12505E0(final int i9) {
        if (this.f11286e == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.C
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition) {
                    this.f11268a.m12551g0(i9, lottieComposition);
                }
            });
        } else {
            this.f11287i.m6555x(i9 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m12506F() {
        return this.f11300v;
    }

    /* JADX INFO: renamed from: F0 */
    public void m12507F0(final String str) {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.v
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition2) {
                    this.f11516a.m12552h0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM12651l = lottieComposition.m12651l(str);
        if (markerM12651l != null) {
            m12505E0((int) (markerM12651l.f3832b + markerM12651l.f3833c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: G */
    public LottieComposition m12508G() {
        return this.f11286e;
    }

    /* JADX INFO: renamed from: G0 */
    public void m12509G0(@FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) final float f9) {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.s
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition2) {
                    this.f11509a.m12553i0(f9, lottieComposition2);
                }
            });
        } else {
            this.f11287i.m6555x(MiscUtils.m6567i(lottieComposition.m12655p(), this.f11286e.m12645f(), f9));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: H */
    public final Context m12510H() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public void m12511H0(final int i9, final int i10) {
        if (this.f11286e == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.B
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition) {
                    this.f11265a.m12554j0(i9, i10, lottieComposition);
                }
            });
        } else {
            this.f11287i.m6556y(i9, i10 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: I */
    public final FontAssetManager m12512I() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f11296r == null) {
            this.f11296r = new FontAssetManager(getCallback(), this.f11297s);
        }
        return this.f11296r;
    }

    /* JADX INFO: renamed from: I0 */
    public void m12513I0(final String str) {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.q
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition2) {
                    this.f11505a.m12555k0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM12651l = lottieComposition.m12651l(str);
        if (markerM12651l != null) {
            int i9 = (int) markerM12651l.f3832b;
            m12511H0(i9, ((int) markerM12651l.f3833c) + i9);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    /* JADX INFO: renamed from: J */
    public int m12514J() {
        return (int) this.f11287i.m6540i();
    }

    /* JADX INFO: renamed from: J0 */
    public void m12515J0(final int i9) {
        if (this.f11286e == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.r
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition) {
                    this.f11507a.m12556l0(i9, lottieComposition);
                }
            });
        } else {
            this.f11287i.m6557z(i9);
        }
    }

    /* JADX INFO: renamed from: K */
    public final ImageAssetManager m12516K() {
        if (getCallback() == null) {
            return null;
        }
        ImageAssetManager imageAssetManager = this.f11294p;
        if (imageAssetManager != null && !imageAssetManager.m4115b(m12510H())) {
            this.f11294p = null;
        }
        if (this.f11294p == null) {
            this.f11294p = new ImageAssetManager(getCallback(), this.f11295q, null, this.f11286e.m12649j());
        }
        return this.f11294p;
    }

    /* JADX INFO: renamed from: K0 */
    public void m12517K0(final String str) {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.w
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition2) {
                    this.f11518a.m12557m0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM12651l = lottieComposition.m12651l(str);
        if (markerM12651l != null) {
            m12515J0((int) markerM12651l.f3832b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    @Nullable
    /* JADX INFO: renamed from: L */
    public String m12518L() {
        return this.f11295q;
    }

    /* JADX INFO: renamed from: L0 */
    public void m12519L0(final float f9) {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.y
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition2) {
                    this.f11521a.m12558n0(f9, lottieComposition2);
                }
            });
        } else {
            m12515J0((int) MiscUtils.m6567i(lottieComposition.m12655p(), this.f11286e.m12645f(), f9));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: M */
    public LottieImageAsset m12520M(String str) {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            return null;
        }
        return lottieComposition.m12649j().get(str);
    }

    /* JADX INFO: renamed from: M0 */
    public void m12521M0(boolean z9) {
        if (this.f11304z == z9) {
            return;
        }
        this.f11304z = z9;
        CompositionLayer compositionLayer = this.f11301w;
        if (compositionLayer != null) {
            compositionLayer.mo5453J(z9);
        }
    }

    /* JADX INFO: renamed from: N */
    public boolean m12522N() {
        return this.f11299u;
    }

    /* JADX INFO: renamed from: N0 */
    public void m12523N0(boolean z9) {
        this.f11303y = z9;
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition != null) {
            lottieComposition.m12661v(z9);
        }
    }

    /* JADX INFO: renamed from: O */
    public float m12524O() {
        return this.f11287i.m6542k();
    }

    /* JADX INFO: renamed from: O0 */
    public void m12525O0(@FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) final float f9) {
        if (this.f11286e == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.z
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition) {
                    this.f11523a.m12559o0(f9, lottieComposition);
                }
            });
            return;
        }
        L2.m12636a("Drawable#setProgress");
        this.f11287i.m6554w(this.f11286e.m12647h(f9));
        L2.m12637b("Drawable#setProgress");
    }

    /* JADX INFO: renamed from: P */
    public float m12526P() {
        return this.f11287i.m6543l();
    }

    /* JADX INFO: renamed from: P0 */
    public void m12527P0(RenderMode renderMode) {
        this.f11271B = renderMode;
        m12572v();
    }

    @Nullable
    /* JADX INFO: renamed from: Q */
    public PerformanceTracker m12528Q() {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition != null) {
            return lottieComposition.m12653n();
        }
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m12529Q0(int i9) {
        this.f11287i.setRepeatCount(i9);
    }

    @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN)
    /* JADX INFO: renamed from: R */
    public float m12530R() {
        return this.f11287i.m6539h();
    }

    /* JADX INFO: renamed from: R0 */
    public void m12531R0(int i9) {
        this.f11287i.setRepeatMode(i9);
    }

    /* JADX INFO: renamed from: S */
    public RenderMode m12532S() {
        return this.f11272C ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    /* JADX INFO: renamed from: S0 */
    public void m12533S0(boolean z9) {
        this.f11290l = z9;
    }

    /* JADX INFO: renamed from: T */
    public int m12534T() {
        return this.f11287i.getRepeatCount();
    }

    /* JADX INFO: renamed from: T0 */
    public void m12535T0(float f9) {
        this.f11287i.m6535A(f9);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: U */
    public int m12536U() {
        return this.f11287i.getRepeatMode();
    }

    /* JADX INFO: renamed from: U0 */
    public void m12537U0(Boolean bool) {
        this.f11288j = bool.booleanValue();
    }

    /* JADX INFO: renamed from: V */
    public float m12538V() {
        return this.f11287i.m6544m();
    }

    @Nullable
    /* JADX INFO: renamed from: W */
    public TextDelegate m12540W() {
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m12541W0() {
        return this.f11286e.m12642c().size() > 0;
    }

    @Nullable
    /* JADX INFO: renamed from: X */
    public Typeface m12542X(String str, String str2) {
        FontAssetManager fontAssetManagerM12512I = m12512I();
        if (fontAssetManagerM12512I != null) {
            return fontAssetManagerM12512I.m4111b(str, str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m12543Y() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m12544Z() {
        LottieValueAnimator lottieValueAnimator = this.f11287i;
        if (lottieValueAnimator == null) {
            return false;
        }
        return lottieValueAnimator.isRunning();
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m12545a0() {
        if (isVisible()) {
            return this.f11287i.isRunning();
        }
        c cVar = this.f11291m;
        return cVar == c.PLAY || cVar == c.RESUME;
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m12546b0() {
        return this.f11270A;
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ void m12547c0(KeyPath keyPath, Object obj, LottieValueCallback lottieValueCallback, LottieComposition lottieComposition) {
        m12562q(keyPath, obj, lottieValueCallback);
    }

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ void m12548d0(LottieComposition lottieComposition) {
        m12563q0();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        L2.m12636a("Drawable#draw");
        if (this.f11290l) {
            try {
                if (this.f11272C) {
                    m12565r0(canvas, this.f11301w);
                } else {
                    m12578y(canvas);
                }
            } catch (Throwable th) {
                Logger3.m6532b("Lottie crashed in draw!", th);
            }
        } else if (this.f11272C) {
            m12565r0(canvas, this.f11301w);
        } else {
            m12578y(canvas);
        }
        this.f11285P = false;
        L2.m12637b("Drawable#draw");
    }

    /* JADX INFO: renamed from: e0 */
    public final /* synthetic */ void m12549e0(LottieComposition lottieComposition) {
        m12569t0();
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ void m12550f0(int i9, LottieComposition lottieComposition) {
        m12581z0(i9);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m12551g0(int i9, LottieComposition lottieComposition) {
        m12505E0(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11302x;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.m12641b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.m12641b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m12552h0(String str, LottieComposition lottieComposition) {
        m12507F0(str);
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m12553i0(float f9, LottieComposition lottieComposition) {
        m12509G0(f9);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f11285P) {
            return;
        }
        this.f11285P = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m12544Z();
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m12554j0(int i9, int i10, LottieComposition lottieComposition) {
        m12511H0(i9, i10);
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m12555k0(String str, LottieComposition lottieComposition) {
        m12513I0(str);
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m12556l0(int i9, LottieComposition lottieComposition) {
        m12515J0(i9);
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m12557m0(String str, LottieComposition lottieComposition) {
        m12517K0(str);
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m12558n0(float f9, LottieComposition lottieComposition) {
        m12519L0(f9);
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m12559o0(float f9, LottieComposition lottieComposition) {
        m12525O0(f9);
    }

    /* JADX INFO: renamed from: p */
    public void m12560p(Animator.AnimatorListener animatorListener) {
        this.f11287i.addListener(animatorListener);
    }

    /* JADX INFO: renamed from: p0 */
    public void m12561p0() {
        this.f11292n.clear();
        this.f11287i.m6546o();
        if (isVisible()) {
            return;
        }
        this.f11291m = c.NONE;
    }

    /* JADX INFO: renamed from: q */
    public <T> void m12562q(final KeyPath keyPath, final T t9, @Nullable final LottieValueCallback<T> lottieValueCallback) {
        CompositionLayer compositionLayer = this.f11301w;
        if (compositionLayer == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.t
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition) {
                    this.f11511a.m12547c0(keyPath, t9, lottieValueCallback, lottieComposition);
                }
            });
            return;
        }
        if (keyPath == KeyPath.f3826c) {
            compositionLayer.mo3329g(t9, lottieValueCallback);
        } else if (keyPath.m4557d() != null) {
            keyPath.m4557d().mo3329g(t9, lottieValueCallback);
        } else {
            List<KeyPath> listM12567s0 = m12567s0(keyPath);
            for (int i9 = 0; i9 < listM12567s0.size(); i9++) {
                listM12567s0.get(i9).m4557d().mo3329g(t9, lottieValueCallback);
            }
            if (!(!listM12567s0.isEmpty())) {
                return;
            }
        }
        invalidateSelf();
        if (t9 == LottieProperty.f11316E) {
            m12525O0(m12530R());
        }
    }

    @MainThread
    /* JADX INFO: renamed from: q0 */
    public void m12563q0() {
        if (this.f11301w == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.x
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition) {
                    this.f11520a.m12548d0(lottieComposition);
                }
            });
            return;
        }
        m12572v();
        if (m12564r() || m12534T() == 0) {
            if (isVisible()) {
                this.f11287i.m6547p();
                this.f11291m = c.NONE;
            } else {
                this.f11291m = c.PLAY;
            }
        }
        if (m12564r()) {
            return;
        }
        m12581z0((int) (m12538V() < 0.0f ? m12526P() : m12524O()));
        this.f11287i.m6538g();
        if (isVisible()) {
            return;
        }
        this.f11291m = c.NONE;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m12564r() {
        return this.f11288j || this.f11289k;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m12565r0(Canvas canvas, CompositionLayer compositionLayer) {
        if (this.f11286e == null || compositionLayer == null) {
            return;
        }
        m12502D();
        canvas.getMatrix(this.f11283N);
        canvas.getClipBounds(this.f11276G);
        m12574w(this.f11276G, this.f11277H);
        this.f11283N.mapRect(this.f11277H);
        m12576x(this.f11277H, this.f11276G);
        if (this.f11300v) {
            this.f11282M.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            compositionLayer.mo3327e(this.f11282M, null, false);
        }
        this.f11283N.mapRect(this.f11282M);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m12571u0(this.f11282M, fWidth, fHeight);
        if (!m12543Y()) {
            RectF rectF = this.f11282M;
            Rect rect = this.f11276G;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f11282M.width());
        int iCeil2 = (int) Math.ceil(this.f11282M.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        m12500C(iCeil, iCeil2);
        if (this.f11285P) {
            this.f11273D.set(this.f11283N);
            this.f11273D.preScale(fWidth, fHeight);
            Matrix matrix = this.f11273D;
            RectF rectF2 = this.f11282M;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f11274E.eraseColor(0);
            compositionLayer.mo3330h(this.f11275F, this.f11273D, this.f11302x);
            this.f11283N.invert(this.f11284O);
            this.f11284O.mapRect(this.f11281L, this.f11282M);
            m12576x(this.f11281L, this.f11280K);
        }
        this.f11279J.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f11274E, this.f11279J, this.f11280K, this.f11278I);
    }

    /* JADX INFO: renamed from: s */
    public final void m12566s() {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            return;
        }
        CompositionLayer compositionLayer = new CompositionLayer(this, LayerParser.m6123b(lottieComposition), lottieComposition.m12650k(), lottieComposition);
        this.f11301w = compositionLayer;
        if (this.f11304z) {
            compositionLayer.mo5453J(true);
        }
        this.f11301w.m5475O(this.f11300v);
    }

    /* JADX INFO: renamed from: s0 */
    public List<KeyPath> m12567s0(KeyPath keyPath) {
        if (this.f11301w == null) {
            Logger3.m6533c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f11301w.mo3326c(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j9) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m9175to = 255) int i9) {
        this.f11302x = i9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        Logger3.m6533c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        boolean z11 = !isVisible();
        boolean visible = super.setVisible(z9, z10);
        if (z9) {
            c cVar = this.f11291m;
            if (cVar == c.PLAY) {
                m12563q0();
            } else if (cVar == c.RESUME) {
                m12569t0();
            }
        } else if (this.f11287i.isRunning()) {
            m12561p0();
            this.f11291m = c.RESUME;
        } else if (!z11) {
            this.f11291m = c.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m12563q0();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        m12498B();
    }

    /* JADX INFO: renamed from: t */
    public void m12568t() {
        this.f11292n.clear();
        this.f11287i.cancel();
        if (isVisible()) {
            return;
        }
        this.f11291m = c.NONE;
    }

    @MainThread
    /* JADX INFO: renamed from: t0 */
    public void m12569t0() {
        if (this.f11301w == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.u
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition) {
                    this.f11515a.m12549e0(lottieComposition);
                }
            });
            return;
        }
        m12572v();
        if (m12564r() || m12534T() == 0) {
            if (isVisible()) {
                this.f11287i.m6551t();
                this.f11291m = c.NONE;
            } else {
                this.f11291m = c.RESUME;
            }
        }
        if (m12564r()) {
            return;
        }
        m12581z0((int) (m12538V() < 0.0f ? m12526P() : m12524O()));
        this.f11287i.m6538g();
        if (isVisible()) {
            return;
        }
        this.f11291m = c.NONE;
    }

    /* JADX INFO: renamed from: u */
    public void m12570u() {
        if (this.f11287i.isRunning()) {
            this.f11287i.cancel();
            if (!isVisible()) {
                this.f11291m = c.NONE;
            }
        }
        this.f11286e = null;
        this.f11301w = null;
        this.f11294p = null;
        this.f11287i.m6537f();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: u0 */
    public final void m12571u0(RectF rectF, float f9, float f10) {
        rectF.set(rectF.left * f9, rectF.top * f10, rectF.right * f9, rectF.bottom * f10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: v */
    public final void m12572v() {
        LottieComposition lottieComposition = this.f11286e;
        if (lottieComposition == null) {
            return;
        }
        this.f11272C = this.f11271B.useSoftwareRendering(Build.VERSION.SDK_INT, lottieComposition.m12656q(), lottieComposition.m12652m());
    }

    /* JADX INFO: renamed from: v0 */
    public void m12573v0(boolean z9) {
        this.f11270A = z9;
    }

    /* JADX INFO: renamed from: w */
    public final void m12574w(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: w0 */
    public void m12575w0(boolean z9) {
        if (z9 != this.f11300v) {
            this.f11300v = z9;
            CompositionLayer compositionLayer = this.f11301w;
            if (compositionLayer != null) {
                compositionLayer.m5475O(z9);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m12576x(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m12577x0(LottieComposition lottieComposition) {
        if (this.f11286e == lottieComposition) {
            return false;
        }
        this.f11285P = true;
        m12570u();
        this.f11286e = lottieComposition;
        m12566s();
        this.f11287i.m6553v(lottieComposition);
        m12525O0(this.f11287i.getAnimatedFraction());
        Iterator it = new ArrayList(this.f11292n).iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar != null) {
                bVar.mo12480a(lottieComposition);
            }
            it.remove();
        }
        this.f11292n.clear();
        lottieComposition.m12661v(this.f11303y);
        m12572v();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    public final void m12578y(Canvas canvas) {
        CompositionLayer compositionLayer = this.f11301w;
        LottieComposition lottieComposition = this.f11286e;
        if (compositionLayer == null || lottieComposition == null) {
            return;
        }
        this.f11273D.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.f11273D.preScale(bounds.width() / lottieComposition.m12641b().width(), bounds.height() / lottieComposition.m12641b().height());
        }
        compositionLayer.mo3330h(canvas, this.f11273D, this.f11302x);
    }

    /* JADX INFO: renamed from: y0 */
    public void m12579y0(FontAssetDelegate fontAssetDelegate) {
        this.f11297s = fontAssetDelegate;
        FontAssetManager fontAssetManager = this.f11296r;
        if (fontAssetManager != null) {
            fontAssetManager.m4112c(fontAssetDelegate);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m12580z(boolean z9) {
        if (this.f11298t == z9) {
            return;
        }
        this.f11298t = z9;
        if (this.f11286e != null) {
            m12566s();
        }
    }

    /* JADX INFO: renamed from: z0 */
    public void m12581z0(final int i9) {
        if (this.f11286e == null) {
            this.f11292n.add(new b() { // from class: com.airbnb.lottie.A
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo12480a(LottieComposition lottieComposition) {
                    this.f11263a.m12550f0(i9, lottieComposition);
                }
            });
        } else {
            this.f11287i.m6554w(i9);
        }
    }

    /* JADX INFO: renamed from: V0 */
    public void m12539V0(TextDelegate textDelegate) {
    }
}
