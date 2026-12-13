package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.color.utilities.Contrast;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import p122N4.KeyPath;
import p185U4.Logger3;
import p185U4.Utils2;
import p194V4.LottieValueCallback;

/* JADX INFO: loaded from: classes2.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: v */
    public static final String f11362v = "LottieAnimationView";

    /* JADX INFO: renamed from: w */
    public static final LottieListener<Throwable> f11363w = new LottieListener() { // from class: com.airbnb.lottie.e
        @Override // com.airbnb.lottie.LottieListener
        public final void onResult(Object obj) {
            LottieAnimationView.m12608s((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: e */
    public final LottieListener<LottieComposition> f11364e;

    /* JADX INFO: renamed from: i */
    public final LottieListener<Throwable> f11365i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public LottieListener<Throwable> f11366j;

    /* JADX INFO: renamed from: k */
    @DrawableRes
    public int f11367k;

    /* JADX INFO: renamed from: l */
    public final LottieDrawable f11368l;

    /* JADX INFO: renamed from: m */
    public String f11369m;

    /* JADX INFO: renamed from: n */
    @RawRes
    public int f11370n;

    /* JADX INFO: renamed from: o */
    public boolean f11371o;

    /* JADX INFO: renamed from: p */
    public boolean f11372p;

    /* JADX INFO: renamed from: q */
    public boolean f11373q;

    /* JADX INFO: renamed from: r */
    public final Set<EnumC4471b> f11374r;

    /* JADX INFO: renamed from: s */
    public final Set<LottieOnCompositionLoadedListener> f11375s;

    /* JADX INFO: renamed from: t */
    @Nullable
    public LottieTask<LottieComposition> f11376t;

    /* JADX INFO: renamed from: u */
    @Nullable
    public LottieComposition f11377u;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4469a();

        /* JADX INFO: renamed from: e */
        public String f11378e;

        /* JADX INFO: renamed from: i */
        public int f11379i;

        /* JADX INFO: renamed from: j */
        public float f11380j;

        /* JADX INFO: renamed from: k */
        public boolean f11381k;

        /* JADX INFO: renamed from: l */
        public String f11382l;

        /* JADX INFO: renamed from: m */
        public int f11383m;

        /* JADX INFO: renamed from: n */
        public int f11384n;

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$a */
        public class C4469a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i9) {
                return new SavedState[i9];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C4470a c4470a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f11378e);
            parcel.writeFloat(this.f11380j);
            parcel.writeInt(this.f11381k ? 1 : 0);
            parcel.writeString(this.f11382l);
            parcel.writeInt(this.f11383m);
            parcel.writeInt(this.f11384n);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f11378e = parcel.readString();
            this.f11380j = parcel.readFloat();
            this.f11381k = parcel.readInt() == 1;
            this.f11382l = parcel.readString();
            this.f11383m = parcel.readInt();
            this.f11384n = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$a */
    public class C4470a implements LottieListener<Throwable> {
        public C4470a() {
        }

        @Override // com.airbnb.lottie.LottieListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            if (LottieAnimationView.this.f11367k != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f11367k);
            }
            (LottieAnimationView.this.f11366j == null ? LottieAnimationView.f11363w : LottieAnimationView.this.f11366j).onResult(th);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$b */
    public enum EnumC4471b {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11364e = new LottieListener() { // from class: com.airbnb.lottie.g
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                this.f11470a.setComposition((LottieComposition) obj);
            }
        };
        this.f11365i = new C4470a();
        this.f11367k = 0;
        this.f11368l = new LottieDrawable();
        this.f11371o = false;
        this.f11372p = false;
        this.f11373q = true;
        this.f11374r = new HashSet();
        this.f11375s = new HashSet();
        m12617o(attributeSet, C4473N.f11391a);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m12608s(Throwable th) {
        if (!Utils2.m6580k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        Logger3.m6534d("Unable to load composition.", th);
    }

    private void setCompositionTask(LottieTask<LottieComposition> lottieTask) {
        this.f11374r.add(EnumC4471b.SET_ANIMATION);
        m12613k();
        m12612j();
        this.f11376t = lottieTask.m12594d(this.f11364e).m12593c(this.f11365i);
    }

    /* JADX INFO: renamed from: g */
    public void m12609g(Animator.AnimatorListener animatorListener) {
        this.f11368l.m12560p(animatorListener);
    }

    public boolean getClipToCompositionBounds() {
        return this.f11368l.m12506F();
    }

    @Nullable
    public LottieComposition getComposition() {
        return this.f11377u;
    }

    public long getDuration() {
        LottieComposition lottieComposition = this.f11377u;
        if (lottieComposition != null) {
            return (long) lottieComposition.m12643d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f11368l.m12514J();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f11368l.m12518L();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f11368l.m12522N();
    }

    public float getMaxFrame() {
        return this.f11368l.m12524O();
    }

    public float getMinFrame() {
        return this.f11368l.m12526P();
    }

    @Nullable
    public PerformanceTracker getPerformanceTracker() {
        return this.f11368l.m12528Q();
    }

    @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN)
    public float getProgress() {
        return this.f11368l.m12530R();
    }

    public RenderMode getRenderMode() {
        return this.f11368l.m12532S();
    }

    public int getRepeatCount() {
        return this.f11368l.m12534T();
    }

    public int getRepeatMode() {
        return this.f11368l.m12536U();
    }

    public float getSpeed() {
        return this.f11368l.m12538V();
    }

    /* JADX INFO: renamed from: h */
    public <T> void m12610h(KeyPath keyPath, T t9, LottieValueCallback<T> lottieValueCallback) {
        this.f11368l.m12562q(keyPath, t9, lottieValueCallback);
    }

    @MainThread
    /* JADX INFO: renamed from: i */
    public void m12611i() {
        this.f11374r.add(EnumC4471b.PLAY_OPTION);
        this.f11368l.m12568t();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).m12532S() == RenderMode.SOFTWARE) {
            this.f11368l.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.f11368l;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12612j() {
        LottieTask<LottieComposition> lottieTask = this.f11376t;
        if (lottieTask != null) {
            lottieTask.m12600j(this.f11364e);
            this.f11376t.m12599i(this.f11365i);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12613k() {
        this.f11377u = null;
        this.f11368l.m12570u();
    }

    /* JADX INFO: renamed from: l */
    public void m12614l(boolean z9) {
        this.f11368l.m12580z(z9);
    }

    /* JADX INFO: renamed from: m */
    public final LottieTask<LottieComposition> m12615m(final String str) {
        if (isInEditMode()) {
            return new LottieTask<>(new Callable() { // from class: com.airbnb.lottie.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f11466e.m12619q(str);
                }
            }, true);
        }
        return this.f11373q ? LottieCompositionFactory.m12681j(getContext(), str) : LottieCompositionFactory.m12682k(getContext(), str, null);
    }

    /* JADX INFO: renamed from: n */
    public final LottieTask<LottieComposition> m12616n(@RawRes final int i9) {
        if (isInEditMode()) {
            return new LottieTask<>(new Callable() { // from class: com.airbnb.lottie.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f11468e.m12620r(i9);
                }
            }, true);
        }
        return this.f11373q ? LottieCompositionFactory.m12690s(getContext(), i9) : LottieCompositionFactory.m12691t(getContext(), i9, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m12617o(@Nullable AttributeSet attributeSet, @AttrRes int i9) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4474O.f11394C, i9, 0);
        this.f11373q = typedArrayObtainStyledAttributes.getBoolean(C4474O.f11396E, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C4474O.f11406O);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(C4474O.f11401J);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(C4474O.f11411T);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C4474O.f11406O, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(C4474O.f11401J);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(C4474O.f11411T)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(C4474O.f11400I, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(C4474O.f11395D, false)) {
            this.f11372p = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C4474O.f11404M, false)) {
            this.f11368l.m12529Q0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4474O.f11409R)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(C4474O.f11409R, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4474O.f11408Q)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(C4474O.f11408Q, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4474O.f11410S)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(C4474O.f11410S, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4474O.f11397F)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(C4474O.f11397F, true));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(C4474O.f11403L));
        setProgress(typedArrayObtainStyledAttributes.getFloat(C4474O.f11405N, 0.0f));
        m12614l(typedArrayObtainStyledAttributes.getBoolean(C4474O.f11399H, false));
        if (typedArrayObtainStyledAttributes.hasValue(C4474O.f11398G)) {
            m12610h(new KeyPath("**"), LottieProperty.f11322K, new LottieValueCallback(new SimpleColorFilter(AppCompatResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(C4474O.f11398G, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4474O.f11407P)) {
            int i10 = C4474O.f11407P;
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i10, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(C4474O.f11402K, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f11368l.m12537U0(Boolean.valueOf(Utils2.m6575f(getContext()) != 0.0f));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f11372p) {
            return;
        }
        this.f11368l.m12563q0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i9;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f11369m = savedState.f11378e;
        Set<EnumC4471b> set = this.f11374r;
        EnumC4471b enumC4471b = EnumC4471b.SET_ANIMATION;
        if (!set.contains(enumC4471b) && !TextUtils.isEmpty(this.f11369m)) {
            setAnimation(this.f11369m);
        }
        this.f11370n = savedState.f11379i;
        if (!this.f11374r.contains(enumC4471b) && (i9 = this.f11370n) != 0) {
            setAnimation(i9);
        }
        if (!this.f11374r.contains(EnumC4471b.SET_PROGRESS)) {
            setProgress(savedState.f11380j);
        }
        if (!this.f11374r.contains(EnumC4471b.PLAY_OPTION) && savedState.f11381k) {
            m12622u();
        }
        if (!this.f11374r.contains(EnumC4471b.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f11382l);
        }
        if (!this.f11374r.contains(EnumC4471b.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f11383m);
        }
        if (this.f11374r.contains(EnumC4471b.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f11384n);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f11378e = this.f11369m;
        savedState.f11379i = this.f11370n;
        savedState.f11380j = this.f11368l.m12530R();
        savedState.f11381k = this.f11368l.m12545a0();
        savedState.f11382l = this.f11368l.m12518L();
        savedState.f11383m = this.f11368l.m12536U();
        savedState.f11384n = this.f11368l.m12534T();
        return savedState;
    }

    /* JADX INFO: renamed from: p */
    public boolean m12618p() {
        return this.f11368l.m12544Z();
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ LottieResult m12619q(String str) {
        return this.f11373q ? LottieCompositionFactory.m12683l(getContext(), str) : LottieCompositionFactory.m12684m(getContext(), str, null);
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ LottieResult m12620r(int i9) {
        return this.f11373q ? LottieCompositionFactory.m12692u(getContext(), i9) : LottieCompositionFactory.m12693v(getContext(), i9, null);
    }

    public void setAnimation(@RawRes int i9) {
        this.f11370n = i9;
        this.f11369m = null;
        setCompositionTask(m12616n(i9));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        mo12161x(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f11373q ? LottieCompositionFactory.m12694w(getContext(), str) : LottieCompositionFactory.m12695x(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z9) {
        this.f11368l.m12573v0(z9);
    }

    public void setCacheComposition(boolean z9) {
        this.f11373q = z9;
    }

    public void setClipToCompositionBounds(boolean z9) {
        this.f11368l.m12575w0(z9);
    }

    public void setComposition(@NonNull LottieComposition lottieComposition) {
        if (L2.f11455a) {
            Log.v(f11362v, "Set Composition \n" + lottieComposition);
        }
        this.f11368l.setCallback(this);
        this.f11377u = lottieComposition;
        this.f11371o = true;
        boolean zM12577x0 = this.f11368l.m12577x0(lottieComposition);
        this.f11371o = false;
        if (getDrawable() != this.f11368l || zM12577x0) {
            if (!zM12577x0) {
                m12625y();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<LottieOnCompositionLoadedListener> it = this.f11375s.iterator();
            while (it.hasNext()) {
                it.next().m12588a(lottieComposition);
            }
        }
    }

    public void setFailureListener(@Nullable LottieListener<Throwable> lottieListener) {
        this.f11366j = lottieListener;
    }

    public void setFallbackResource(@DrawableRes int i9) {
        this.f11367k = i9;
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.f11368l.m12579y0(fontAssetDelegate);
    }

    public void setFrame(int i9) {
        this.f11368l.m12581z0(i9);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z9) {
        this.f11368l.m12497A0(z9);
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        this.f11368l.m12499B0(imageAssetDelegate);
    }

    public void setImageAssetsFolder(String str) {
        this.f11368l.m12501C0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m12612j();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m12612j();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i9) {
        m12612j();
        super.setImageResource(i9);
    }

    public void setMaintainOriginalImageBounds(boolean z9) {
        this.f11368l.m12503D0(z9);
    }

    public void setMaxFrame(int i9) {
        this.f11368l.m12505E0(i9);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        this.f11368l.m12509G0(f9);
    }

    public void setMinAndMaxFrame(String str) {
        this.f11368l.m12513I0(str);
    }

    public void setMinFrame(int i9) {
        this.f11368l.m12515J0(i9);
    }

    public void setMinProgress(float f9) {
        this.f11368l.m12519L0(f9);
    }

    public void setOutlineMasksAndMattes(boolean z9) {
        this.f11368l.m12521M0(z9);
    }

    public void setPerformanceTrackingEnabled(boolean z9) {
        this.f11368l.m12523N0(z9);
    }

    public void setProgress(@FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        this.f11374r.add(EnumC4471b.SET_PROGRESS);
        this.f11368l.m12525O0(f9);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f11368l.m12527P0(renderMode);
    }

    public void setRepeatCount(int i9) {
        this.f11374r.add(EnumC4471b.SET_REPEAT_COUNT);
        this.f11368l.m12529Q0(i9);
    }

    public void setRepeatMode(int i9) {
        this.f11374r.add(EnumC4471b.SET_REPEAT_MODE);
        this.f11368l.m12531R0(i9);
    }

    public void setSafeMode(boolean z9) {
        this.f11368l.m12533S0(z9);
    }

    public void setSpeed(float f9) {
        this.f11368l.m12535T0(f9);
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.f11368l.m12539V0(textDelegate);
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    public void m12621t() {
        this.f11372p = false;
        this.f11368l.m12561p0();
    }

    @MainThread
    /* JADX INFO: renamed from: u */
    public void m12622u() {
        this.f11374r.add(EnumC4471b.PLAY_OPTION);
        this.f11368l.m12563q0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.f11371o && drawable == (lottieDrawable = this.f11368l) && lottieDrawable.m12544Z()) {
            m12621t();
        } else if (!this.f11371o && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.m12544Z()) {
                lottieDrawable2.m12561p0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    @MainThread
    /* JADX INFO: renamed from: v */
    public void m12623v() {
        this.f11374r.add(EnumC4471b.PLAY_OPTION);
        this.f11368l.m12569t0();
    }

    /* JADX INFO: renamed from: w */
    public void m12624w(InputStream inputStream, @Nullable String str) {
        setCompositionTask(LottieCompositionFactory.m12685n(inputStream, str));
    }

    /* JADX INFO: renamed from: x */
    public void mo12161x(String str, @Nullable String str2) {
        m12624w(new ByteArrayInputStream(str.getBytes()), str2);
    }

    /* JADX INFO: renamed from: y */
    public final void m12625y() {
        boolean zM12618p = m12618p();
        setImageDrawable(null);
        setImageDrawable(this.f11368l);
        if (zM12618p) {
            this.f11368l.m12569t0();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m12626z(int i9, int i10) {
        this.f11368l.m12511H0(i9, i10);
    }

    public void setMaxFrame(String str) {
        this.f11368l.m12507F0(str);
    }

    public void setMinFrame(String str) {
        this.f11368l.m12517K0(str);
    }

    public void setAnimation(String str) {
        this.f11369m = str;
        this.f11370n = 0;
        setCompositionTask(m12615m(str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f11364e = new LottieListener() { // from class: com.airbnb.lottie.g
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                this.f11470a.setComposition((LottieComposition) obj);
            }
        };
        this.f11365i = new C4470a();
        this.f11367k = 0;
        this.f11368l = new LottieDrawable();
        this.f11371o = false;
        this.f11372p = false;
        this.f11373q = true;
        this.f11374r = new HashSet();
        this.f11375s = new HashSet();
        m12617o(attributeSet, i9);
    }
}
