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
import p136N5.LPaint;
import p166Q5.FontAssetManager;
import p166Q5.ImageAssetManager;
import p176R5.KeyPath;
import p176R5.Marker;
import p206U5.CompositionLayer;
import p226W5.LayerParser;
import p246Y5.Logger3;
import p246Y5.LottieValueAnimator;
import p246Y5.MiscUtils;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: com.airbnb.lottie.D, reason: use source file name */
/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: A */
    public boolean f25657A;

    /* JADX INFO: renamed from: B */
    public RenderMode f25658B;

    /* JADX INFO: renamed from: C */
    public boolean f25659C;

    /* JADX INFO: renamed from: D */
    public final Matrix f25660D;

    /* JADX INFO: renamed from: E */
    public Bitmap f25661E;

    /* JADX INFO: renamed from: F */
    public Canvas f25662F;

    /* JADX INFO: renamed from: G */
    public Rect f25663G;

    /* JADX INFO: renamed from: H */
    public RectF f25664H;

    /* JADX INFO: renamed from: I */
    public Paint f25665I;

    /* JADX INFO: renamed from: J */
    public Rect f25666J;

    /* JADX INFO: renamed from: K */
    public Rect f25667K;

    /* JADX INFO: renamed from: L */
    public RectF f25668L;

    /* JADX INFO: renamed from: M */
    public RectF f25669M;

    /* JADX INFO: renamed from: N */
    public Matrix f25670N;

    /* JADX INFO: renamed from: O */
    public Matrix f25671O;

    /* JADX INFO: renamed from: P */
    public boolean f25672P;

    /* JADX INFO: renamed from: e */
    public LottieComposition f25673e;

    /* JADX INFO: renamed from: i */
    public final LottieValueAnimator f25674i;

    /* JADX INFO: renamed from: j */
    public boolean f25675j;

    /* JADX INFO: renamed from: k */
    public boolean f25676k;

    /* JADX INFO: renamed from: l */
    public boolean f25677l;

    /* JADX INFO: renamed from: m */
    public c f25678m;

    /* JADX INFO: renamed from: n */
    public final ArrayList<b> f25679n;

    /* JADX INFO: renamed from: o */
    public final ValueAnimator.AnimatorUpdateListener f25680o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public ImageAssetManager f25681p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public String f25682q;

    /* JADX INFO: renamed from: r */
    @Nullable
    public FontAssetManager f25683r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public FontAssetDelegate f25684s;

    /* JADX INFO: renamed from: t */
    public boolean f25685t;

    /* JADX INFO: renamed from: u */
    public boolean f25686u;

    /* JADX INFO: renamed from: v */
    public boolean f25687v;

    /* JADX INFO: renamed from: w */
    @Nullable
    public CompositionLayer f25688w;

    /* JADX INFO: renamed from: x */
    public int f25689x;

    /* JADX INFO: renamed from: y */
    public boolean f25690y;

    /* JADX INFO: renamed from: z */
    public boolean f25691z;

    /* JADX INFO: renamed from: com.airbnb.lottie.D$a */
    /* JADX INFO: compiled from: LottieDrawable.java */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (LottieDrawable.this.f25688w != null) {
                LottieDrawable.this.f25688w.mo11803L(LottieDrawable.this.f25674i.m13830h());
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.D$b */
    /* JADX INFO: compiled from: LottieDrawable.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo24456a(LottieComposition lottieComposition);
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
        this.f25674i = lottieValueAnimator;
        this.f25675j = true;
        this.f25676k = false;
        this.f25677l = false;
        this.f25678m = c.NONE;
        this.f25679n = new ArrayList<>();
        a aVar = new a();
        this.f25680o = aVar;
        this.f25686u = false;
        this.f25687v = true;
        this.f25689x = 255;
        this.f25658B = RenderMode.AUTOMATIC;
        this.f25659C = false;
        this.f25660D = new Matrix();
        this.f25672P = false;
        lottieValueAnimator.addUpdateListener(aVar);
    }

    /* JADX INFO: renamed from: A */
    public boolean m24472A() {
        return this.f25685t;
    }

    /* JADX INFO: renamed from: A0 */
    public void m24473A0(final int i10) {
        if (this.f25673e == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.A
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition) {
                    this.f25650a.m24527f0(i10, lottieComposition);
                }
            });
        } else {
            this.f25674i.m13845w(i10);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: B */
    public void m24474B() {
        this.f25679n.clear();
        this.f25674i.m13829g();
        if (isVisible()) {
            return;
        }
        this.f25678m = c.NONE;
    }

    /* JADX INFO: renamed from: B0 */
    public void m24475B0(boolean z9) {
        this.f25676k = z9;
    }

    /* JADX INFO: renamed from: C */
    public final void m24476C(int i10, int i11) {
        Bitmap bitmap = this.f25661E;
        if (bitmap == null || bitmap.getWidth() < i10 || this.f25661E.getHeight() < i11) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            this.f25661E = bitmapCreateBitmap;
            this.f25662F.setBitmap(bitmapCreateBitmap);
            this.f25672P = true;
            return;
        }
        if (this.f25661E.getWidth() > i10 || this.f25661E.getHeight() > i11) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f25661E, 0, 0, i10, i11);
            this.f25661E = bitmapCreateBitmap2;
            this.f25662F.setBitmap(bitmapCreateBitmap2);
            this.f25672P = true;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m24477C0(ImageAssetDelegate imageAssetDelegate) {
        ImageAssetManager imageAssetManager = this.f25681p;
        if (imageAssetManager != null) {
            imageAssetManager.m10237d(imageAssetDelegate);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m24478D() {
        if (this.f25662F != null) {
            return;
        }
        this.f25662F = new Canvas();
        this.f25669M = new RectF();
        this.f25670N = new Matrix();
        this.f25671O = new Matrix();
        this.f25663G = new Rect();
        this.f25664H = new RectF();
        this.f25665I = new LPaint();
        this.f25666J = new Rect();
        this.f25667K = new Rect();
        this.f25668L = new RectF();
    }

    /* JADX INFO: renamed from: D0 */
    public void m24479D0(@Nullable String str) {
        this.f25682q = str;
    }

    @Nullable
    /* JADX INFO: renamed from: E */
    public Bitmap m24480E(String str) {
        ImageAssetManager imageAssetManagerM24492K = m24492K();
        if (imageAssetManagerM24492K != null) {
            return imageAssetManagerM24492K.m10234a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public void m24481E0(boolean z9) {
        this.f25686u = z9;
    }

    /* JADX INFO: renamed from: F */
    public boolean m24482F() {
        return this.f25687v;
    }

    /* JADX INFO: renamed from: F0 */
    public void m24483F0(final int i10) {
        if (this.f25673e == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.C
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition) {
                    this.f25655a.m24528g0(i10, lottieComposition);
                }
            });
        } else {
            this.f25674i.m13846x(i10 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: G */
    public LottieComposition m24484G() {
        return this.f25673e;
    }

    /* JADX INFO: renamed from: G0 */
    public void m24485G0(final String str) {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.v
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition2) {
                    this.f25903a.m24529h0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM24629l = lottieComposition.m24629l(str);
        if (markerM24629l != null) {
            m24483F0((int) (markerM24629l.f8883b + markerM24629l.f8884c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    @Nullable
    /* JADX INFO: renamed from: H */
    public final Context m24486H() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public void m24487H0(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) final float f10) {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.s
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition2) {
                    this.f25896a.m24530i0(f10, lottieComposition2);
                }
            });
        } else {
            this.f25674i.m13846x(MiscUtils.m13858i(lottieComposition.m24633p(), this.f25673e.m24623f(), f10));
        }
    }

    /* JADX INFO: renamed from: I */
    public final FontAssetManager m24488I() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f25683r == null) {
            this.f25683r = new FontAssetManager(getCallback(), this.f25684s);
        }
        return this.f25683r;
    }

    /* JADX INFO: renamed from: I0 */
    public void m24489I0(final int i10, final int i11) {
        if (this.f25673e == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.B
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition) {
                    this.f25652a.m24531j0(i10, i11, lottieComposition);
                }
            });
        } else {
            this.f25674i.m13847y(i10, i11 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: J */
    public int m24490J() {
        return (int) this.f25674i.m13831i();
    }

    /* JADX INFO: renamed from: J0 */
    public void m24491J0(final String str) {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.q
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition2) {
                    this.f25892a.m24532k0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM24629l = lottieComposition.m24629l(str);
        if (markerM24629l != null) {
            int i10 = (int) markerM24629l.f8883b;
            m24489I0(i10, ((int) markerM24629l.f8884c) + i10);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    /* JADX INFO: renamed from: K */
    public final ImageAssetManager m24492K() {
        if (getCallback() == null) {
            return null;
        }
        ImageAssetManager imageAssetManager = this.f25681p;
        if (imageAssetManager != null && !imageAssetManager.m10235b(m24486H())) {
            this.f25681p = null;
        }
        if (this.f25681p == null) {
            this.f25681p = new ImageAssetManager(getCallback(), this.f25682q, null, this.f25673e.m24627j());
        }
        return this.f25681p;
    }

    /* JADX INFO: renamed from: K0 */
    public void m24493K0(final int i10) {
        if (this.f25673e == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.r
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition) {
                    this.f25894a.m24533l0(i10, lottieComposition);
                }
            });
        } else {
            this.f25674i.m13848z(i10);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: L */
    public String m24494L() {
        return this.f25682q;
    }

    /* JADX INFO: renamed from: L0 */
    public void m24495L0(final String str) {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.w
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition2) {
                    this.f25905a.m24534m0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM24629l = lottieComposition.m24629l(str);
        if (markerM24629l != null) {
            m24493K0((int) markerM24629l.f8883b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    @Nullable
    /* JADX INFO: renamed from: M */
    public LottieImageAsset m24496M(String str) {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            return null;
        }
        return lottieComposition.m24627j().get(str);
    }

    /* JADX INFO: renamed from: M0 */
    public void m24497M0(final float f10) {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.y
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition2) {
                    this.f25908a.m24535n0(f10, lottieComposition2);
                }
            });
        } else {
            m24493K0((int) MiscUtils.m13858i(lottieComposition.m24633p(), this.f25673e.m24623f(), f10));
        }
    }

    /* JADX INFO: renamed from: N */
    public boolean m24498N() {
        return this.f25686u;
    }

    /* JADX INFO: renamed from: N0 */
    public void m24499N0(boolean z9) {
        if (this.f25691z == z9) {
            return;
        }
        this.f25691z = z9;
        CompositionLayer compositionLayer = this.f25688w;
        if (compositionLayer != null) {
            compositionLayer.mo11801J(z9);
        }
    }

    /* JADX INFO: renamed from: O */
    public float m24500O() {
        return this.f25674i.m13833k();
    }

    /* JADX INFO: renamed from: O0 */
    public void m24501O0(boolean z9) {
        this.f25690y = z9;
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition != null) {
            lottieComposition.m24639v(z9);
        }
    }

    /* JADX INFO: renamed from: P */
    public float m24502P() {
        return this.f25674i.m13834l();
    }

    /* JADX INFO: renamed from: P0 */
    public void m24503P0(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) final float f10) {
        if (this.f25673e == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.z
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition) {
                    this.f25910a.m24536o0(f10, lottieComposition);
                }
            });
            return;
        }
        L2.m24614a("Drawable#setProgress");
        this.f25674i.m13845w(this.f25673e.m24625h(f10));
        L2.m24615b("Drawable#setProgress");
    }

    @Nullable
    /* JADX INFO: renamed from: Q */
    public PerformanceTracker m24504Q() {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition != null) {
            return lottieComposition.m24631n();
        }
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m24505Q0(RenderMode renderMode) {
        this.f25658B = renderMode;
        m24549v();
    }

    @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
    /* JADX INFO: renamed from: R */
    public float m24506R() {
        return this.f25674i.m13830h();
    }

    /* JADX INFO: renamed from: R0 */
    public void m24507R0(int i10) {
        this.f25674i.setRepeatCount(i10);
    }

    /* JADX INFO: renamed from: S */
    public RenderMode m24508S() {
        return this.f25659C ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    /* JADX INFO: renamed from: S0 */
    public void m24509S0(int i10) {
        this.f25674i.setRepeatMode(i10);
    }

    /* JADX INFO: renamed from: T */
    public int m24510T() {
        return this.f25674i.getRepeatCount();
    }

    /* JADX INFO: renamed from: T0 */
    public void m24511T0(boolean z9) {
        this.f25677l = z9;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: U */
    public int m24512U() {
        return this.f25674i.getRepeatMode();
    }

    /* JADX INFO: renamed from: U0 */
    public void m24513U0(float f10) {
        this.f25674i.m13826A(f10);
    }

    /* JADX INFO: renamed from: V */
    public float m24514V() {
        return this.f25674i.m13835m();
    }

    /* JADX INFO: renamed from: V0 */
    public void m24515V0(Boolean bool) {
        this.f25675j = bool.booleanValue();
    }

    @Nullable
    /* JADX INFO: renamed from: W */
    public TextDelegate m24516W() {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: X */
    public Typeface m24518X(String str, String str2) {
        FontAssetManager fontAssetManagerM24488I = m24488I();
        if (fontAssetManagerM24488I != null) {
            return fontAssetManagerM24488I.m10231b(str, str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m24519X0() {
        return this.f25673e.m24620c().size() > 0;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m24520Y() {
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
    public boolean m24521Z() {
        LottieValueAnimator lottieValueAnimator = this.f25674i;
        if (lottieValueAnimator == null) {
            return false;
        }
        return lottieValueAnimator.isRunning();
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m24522a0() {
        if (isVisible()) {
            return this.f25674i.isRunning();
        }
        c cVar = this.f25678m;
        return cVar == c.PLAY || cVar == c.RESUME;
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m24523b0() {
        return this.f25657A;
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ void m24524c0(KeyPath keyPath, Object obj, LottieValueCallback lottieValueCallback, LottieComposition lottieComposition) {
        m24539q(keyPath, obj, lottieValueCallback);
    }

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ void m24525d0(LottieComposition lottieComposition) {
        m24540q0();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        L2.m24614a("Drawable#draw");
        if (this.f25677l) {
            try {
                if (this.f25659C) {
                    m24544s0(canvas, this.f25688w);
                } else {
                    m24555y(canvas);
                }
            } catch (Throwable th) {
                Logger3.m13823b("Lottie crashed in draw!", th);
            }
        } else if (this.f25659C) {
            m24544s0(canvas, this.f25688w);
        } else {
            m24555y(canvas);
        }
        this.f25672P = false;
        L2.m24615b("Drawable#draw");
    }

    /* JADX INFO: renamed from: e0 */
    public final /* synthetic */ void m24526e0(LottieComposition lottieComposition) {
        m24548u0();
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ void m24527f0(int i10, LottieComposition lottieComposition) {
        m24473A0(i10);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m24528g0(int i10, LottieComposition lottieComposition) {
        m24483F0(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f25689x;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.m24619b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.m24619b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m24529h0(String str, LottieComposition lottieComposition) {
        m24485G0(str);
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m24530i0(float f10, LottieComposition lottieComposition) {
        m24487H0(f10);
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
        if (this.f25672P) {
            return;
        }
        this.f25672P = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m24521Z();
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m24531j0(int i10, int i11, LottieComposition lottieComposition) {
        m24489I0(i10, i11);
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m24532k0(String str, LottieComposition lottieComposition) {
        m24491J0(str);
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m24533l0(int i10, LottieComposition lottieComposition) {
        m24493K0(i10);
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m24534m0(String str, LottieComposition lottieComposition) {
        m24495L0(str);
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m24535n0(float f10, LottieComposition lottieComposition) {
        m24497M0(f10);
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m24536o0(float f10, LottieComposition lottieComposition) {
        m24503P0(f10);
    }

    /* JADX INFO: renamed from: p */
    public void m24537p(Animator.AnimatorListener animatorListener) {
        this.f25674i.addListener(animatorListener);
    }

    /* JADX INFO: renamed from: p0 */
    public void m24538p0() {
        this.f25679n.clear();
        this.f25674i.m13837o();
        if (isVisible()) {
            return;
        }
        this.f25678m = c.NONE;
    }

    /* JADX INFO: renamed from: q */
    public <T> void m24539q(final KeyPath keyPath, final T t10, @Nullable final LottieValueCallback<T> lottieValueCallback) {
        CompositionLayer compositionLayer = this.f25688w;
        if (compositionLayer == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.t
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition) {
                    this.f25898a.m24524c0(keyPath, t10, lottieValueCallback, lottieComposition);
                }
            });
            return;
        }
        if (keyPath == KeyPath.f8877c) {
            compositionLayer.mo9242g(t10, lottieValueCallback);
        } else if (keyPath.m10353d() != null) {
            keyPath.m10353d().mo9242g(t10, lottieValueCallback);
        } else {
            List<KeyPath> listM24546t0 = m24546t0(keyPath);
            for (int i10 = 0; i10 < listM24546t0.size(); i10++) {
                listM24546t0.get(i10).m10353d().mo9242g(t10, lottieValueCallback);
            }
            if (!(!listM24546t0.isEmpty())) {
                return;
            }
        }
        invalidateSelf();
        if (t10 == LottieProperty.f25703E) {
            m24503P0(m24506R());
        }
    }

    @MainThread
    /* JADX INFO: renamed from: q0 */
    public void m24540q0() {
        if (this.f25688w == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.x
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition) {
                    this.f25907a.m24525d0(lottieComposition);
                }
            });
            return;
        }
        m24549v();
        if (m24541r() || m24510T() == 0) {
            if (isVisible()) {
                this.f25674i.m13838p();
                this.f25678m = c.NONE;
            } else {
                this.f25678m = c.PLAY;
            }
        }
        if (m24541r()) {
            return;
        }
        m24473A0((int) (m24514V() < 0.0f ? m24502P() : m24500O()));
        this.f25674i.m13829g();
        if (isVisible()) {
            return;
        }
        this.f25678m = c.NONE;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m24541r() {
        return this.f25675j || this.f25676k;
    }

    /* JADX INFO: renamed from: r0 */
    public void m24542r0(Animator.AnimatorListener animatorListener) {
        this.f25674i.removeListener(animatorListener);
    }

    /* JADX INFO: renamed from: s */
    public final void m24543s() {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            return;
        }
        CompositionLayer compositionLayer = new CompositionLayer(this, LayerParser.m13115b(lottieComposition), lottieComposition.m24628k(), lottieComposition);
        this.f25688w = compositionLayer;
        if (this.f25691z) {
            compositionLayer.mo11801J(true);
        }
        this.f25688w.m11823O(this.f25687v);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m24544s0(Canvas canvas, CompositionLayer compositionLayer) {
        if (this.f25673e == null || compositionLayer == null) {
            return;
        }
        m24478D();
        canvas.getMatrix(this.f25670N);
        canvas.getClipBounds(this.f25663G);
        m24551w(this.f25663G, this.f25664H);
        this.f25670N.mapRect(this.f25664H);
        m24553x(this.f25664H, this.f25663G);
        if (this.f25687v) {
            this.f25669M.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            compositionLayer.mo9240e(this.f25669M, null, false);
        }
        this.f25670N.mapRect(this.f25669M);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m24550v0(this.f25669M, fWidth, fHeight);
        if (!m24520Y()) {
            RectF rectF = this.f25669M;
            Rect rect = this.f25663G;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f25669M.width());
        int iCeil2 = (int) Math.ceil(this.f25669M.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        m24476C(iCeil, iCeil2);
        if (this.f25672P) {
            this.f25660D.set(this.f25670N);
            this.f25660D.preScale(fWidth, fHeight);
            Matrix matrix = this.f25660D;
            RectF rectF2 = this.f25669M;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f25661E.eraseColor(0);
            compositionLayer.mo9243h(this.f25662F, this.f25660D, this.f25689x);
            this.f25670N.invert(this.f25671O);
            this.f25671O.mapRect(this.f25668L, this.f25669M);
            m24553x(this.f25668L, this.f25667K);
        }
        this.f25666J.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f25661E, this.f25666J, this.f25667K, this.f25665I);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m14825to = 255) int i10) {
        this.f25689x = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        Logger3.m13824c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        boolean z11 = !isVisible();
        boolean visible = super.setVisible(z9, z10);
        if (z9) {
            c cVar = this.f25678m;
            if (cVar == c.PLAY) {
                m24540q0();
            } else if (cVar == c.RESUME) {
                m24548u0();
            }
        } else if (this.f25674i.isRunning()) {
            m24538p0();
            this.f25678m = c.RESUME;
        } else if (!z11) {
            this.f25678m = c.NONE;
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
        m24540q0();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        m24474B();
    }

    /* JADX INFO: renamed from: t */
    public void m24545t() {
        this.f25679n.clear();
        this.f25674i.cancel();
        if (isVisible()) {
            return;
        }
        this.f25678m = c.NONE;
    }

    /* JADX INFO: renamed from: t0 */
    public List<KeyPath> m24546t0(KeyPath keyPath) {
        if (this.f25688w == null) {
            Logger3.m13824c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f25688w.mo9239c(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public void m24547u() {
        if (this.f25674i.isRunning()) {
            this.f25674i.cancel();
            if (!isVisible()) {
                this.f25678m = c.NONE;
            }
        }
        this.f25673e = null;
        this.f25688w = null;
        this.f25681p = null;
        this.f25674i.m13828f();
        invalidateSelf();
    }

    @MainThread
    /* JADX INFO: renamed from: u0 */
    public void m24548u0() {
        if (this.f25688w == null) {
            this.f25679n.add(new b() { // from class: com.airbnb.lottie.u
                @Override // com.airbnb.lottie.LottieDrawable.b
                /* JADX INFO: renamed from: a */
                public final void mo24456a(LottieComposition lottieComposition) {
                    this.f25902a.m24526e0(lottieComposition);
                }
            });
            return;
        }
        m24549v();
        if (m24541r() || m24510T() == 0) {
            if (isVisible()) {
                this.f25674i.m13842t();
                this.f25678m = c.NONE;
            } else {
                this.f25678m = c.RESUME;
            }
        }
        if (m24541r()) {
            return;
        }
        m24473A0((int) (m24514V() < 0.0f ? m24502P() : m24500O()));
        this.f25674i.m13829g();
        if (isVisible()) {
            return;
        }
        this.f25678m = c.NONE;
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
    public final void m24549v() {
        LottieComposition lottieComposition = this.f25673e;
        if (lottieComposition == null) {
            return;
        }
        this.f25659C = this.f25658B.useSoftwareRendering(Build.VERSION.SDK_INT, lottieComposition.m24634q(), lottieComposition.m24630m());
    }

    /* JADX INFO: renamed from: v0 */
    public final void m24550v0(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    /* JADX INFO: renamed from: w */
    public final void m24551w(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: w0 */
    public void m24552w0(boolean z9) {
        this.f25657A = z9;
    }

    /* JADX INFO: renamed from: x */
    public final void m24553x(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: x0 */
    public void m24554x0(boolean z9) {
        if (z9 != this.f25687v) {
            this.f25687v = z9;
            CompositionLayer compositionLayer = this.f25688w;
            if (compositionLayer != null) {
                compositionLayer.m11823O(z9);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m24555y(Canvas canvas) {
        CompositionLayer compositionLayer = this.f25688w;
        LottieComposition lottieComposition = this.f25673e;
        if (compositionLayer == null || lottieComposition == null) {
            return;
        }
        this.f25660D.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.f25660D.preScale(bounds.width() / lottieComposition.m24619b().width(), bounds.height() / lottieComposition.m24619b().height());
        }
        compositionLayer.mo9243h(canvas, this.f25660D, this.f25689x);
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m24556y0(LottieComposition lottieComposition) {
        if (this.f25673e == lottieComposition) {
            return false;
        }
        this.f25672P = true;
        m24547u();
        this.f25673e = lottieComposition;
        m24543s();
        this.f25674i.m13844v(lottieComposition);
        m24503P0(this.f25674i.getAnimatedFraction());
        Iterator it = new ArrayList(this.f25679n).iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar != null) {
                bVar.mo24456a(lottieComposition);
            }
            it.remove();
        }
        this.f25679n.clear();
        lottieComposition.m24639v(this.f25690y);
        m24549v();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public void m24557z(boolean z9) {
        if (this.f25685t == z9) {
            return;
        }
        this.f25685t = z9;
        if (this.f25673e != null) {
            m24543s();
        }
    }

    /* JADX INFO: renamed from: z0 */
    public void m24558z0(FontAssetDelegate fontAssetDelegate) {
        this.f25684s = fontAssetDelegate;
        FontAssetManager fontAssetManager = this.f25683r;
        if (fontAssetManager != null) {
            fontAssetManager.m10232c(fontAssetDelegate);
        }
    }

    /* JADX INFO: renamed from: W0 */
    public void m24517W0(TextDelegate textDelegate) {
    }
}
