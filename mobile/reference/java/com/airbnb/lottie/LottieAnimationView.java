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
import p176R5.KeyPath;
import p246Y5.Logger3;
import p246Y5.Utils2;
import p256Z5.LottieValueCallback;

/* JADX INFO: loaded from: classes2.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: v */
    public static final String f25749v = "LottieAnimationView";

    /* JADX INFO: renamed from: w */
    public static final LottieListener<Throwable> f25750w = new LottieListener() { // from class: com.airbnb.lottie.e
        @Override // com.airbnb.lottie.LottieListener
        public final void onResult(Object obj) {
            LottieAnimationView.m24585s((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: e */
    public final LottieListener<LottieComposition> f25751e;

    /* JADX INFO: renamed from: i */
    public final LottieListener<Throwable> f25752i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public LottieListener<Throwable> f25753j;

    /* JADX INFO: renamed from: k */
    @DrawableRes
    public int f25754k;

    /* JADX INFO: renamed from: l */
    public final LottieDrawable f25755l;

    /* JADX INFO: renamed from: m */
    public String f25756m;

    /* JADX INFO: renamed from: n */
    @RawRes
    public int f25757n;

    /* JADX INFO: renamed from: o */
    public boolean f25758o;

    /* JADX INFO: renamed from: p */
    public boolean f25759p;

    /* JADX INFO: renamed from: q */
    public boolean f25760q;

    /* JADX INFO: renamed from: r */
    public final Set<EnumC7069b> f25761r;

    /* JADX INFO: renamed from: s */
    public final Set<LottieOnCompositionLoadedListener> f25762s;

    /* JADX INFO: renamed from: t */
    @Nullable
    public LottieTask<LottieComposition> f25763t;

    /* JADX INFO: renamed from: u */
    @Nullable
    public LottieComposition f25764u;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C7067a();

        /* JADX INFO: renamed from: e */
        public String f25765e;

        /* JADX INFO: renamed from: i */
        public int f25766i;

        /* JADX INFO: renamed from: j */
        public float f25767j;

        /* JADX INFO: renamed from: k */
        public boolean f25768k;

        /* JADX INFO: renamed from: l */
        public String f25769l;

        /* JADX INFO: renamed from: m */
        public int f25770m;

        /* JADX INFO: renamed from: n */
        public int f25771n;

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$a */
        public class C7067a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C7068a c7068a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f25765e);
            parcel.writeFloat(this.f25767j);
            parcel.writeInt(this.f25768k ? 1 : 0);
            parcel.writeString(this.f25769l);
            parcel.writeInt(this.f25770m);
            parcel.writeInt(this.f25771n);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f25765e = parcel.readString();
            this.f25767j = parcel.readFloat();
            this.f25768k = parcel.readInt() == 1;
            this.f25769l = parcel.readString();
            this.f25770m = parcel.readInt();
            this.f25771n = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$a */
    public class C7068a implements LottieListener<Throwable> {
        public C7068a() {
        }

        @Override // com.airbnb.lottie.LottieListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            if (LottieAnimationView.this.f25754k != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f25754k);
            }
            (LottieAnimationView.this.f25753j == null ? LottieAnimationView.f25750w : LottieAnimationView.this.f25753j).onResult(th);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$b */
    public enum EnumC7069b {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25751e = new LottieListener() { // from class: com.airbnb.lottie.g
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                this.f25857a.setComposition((LottieComposition) obj);
            }
        };
        this.f25752i = new C7068a();
        this.f25754k = 0;
        this.f25755l = new LottieDrawable();
        this.f25758o = false;
        this.f25759p = false;
        this.f25760q = true;
        this.f25761r = new HashSet();
        this.f25762s = new HashSet();
        m24595o(attributeSet, C7071N.f25778a);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m24585s(Throwable th) {
        if (!Utils2.m13871k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        Logger3.m13825d("Unable to load composition.", th);
    }

    private void setCompositionTask(LottieTask<LottieComposition> lottieTask) {
        this.f25761r.add(EnumC7069b.SET_ANIMATION);
        m24591k();
        m24590j();
        this.f25763t = lottieTask.m24571d(this.f25751e).m24570c(this.f25752i);
    }

    /* JADX INFO: renamed from: A */
    public void m24586A(int i10, int i11) {
        this.f25755l.m24489I0(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public void m24587g(Animator.AnimatorListener animatorListener) {
        this.f25755l.m24537p(animatorListener);
    }

    public boolean getClipToCompositionBounds() {
        return this.f25755l.m24482F();
    }

    @Nullable
    public LottieComposition getComposition() {
        return this.f25764u;
    }

    public long getDuration() {
        LottieComposition lottieComposition = this.f25764u;
        if (lottieComposition != null) {
            return (long) lottieComposition.m24621d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f25755l.m24490J();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f25755l.m24494L();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f25755l.m24498N();
    }

    public float getMaxFrame() {
        return this.f25755l.m24500O();
    }

    public float getMinFrame() {
        return this.f25755l.m24502P();
    }

    @Nullable
    public PerformanceTracker getPerformanceTracker() {
        return this.f25755l.m24504Q();
    }

    @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
    public float getProgress() {
        return this.f25755l.m24506R();
    }

    public RenderMode getRenderMode() {
        return this.f25755l.m24508S();
    }

    public int getRepeatCount() {
        return this.f25755l.m24510T();
    }

    public int getRepeatMode() {
        return this.f25755l.m24512U();
    }

    public float getSpeed() {
        return this.f25755l.m24514V();
    }

    /* JADX INFO: renamed from: h */
    public <T> void m24588h(KeyPath keyPath, T t10, LottieValueCallback<T> lottieValueCallback) {
        this.f25755l.m24539q(keyPath, t10, lottieValueCallback);
    }

    @MainThread
    /* JADX INFO: renamed from: i */
    public void m24589i() {
        this.f25761r.add(EnumC7069b.PLAY_OPTION);
        this.f25755l.m24545t();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).m24508S() == RenderMode.SOFTWARE) {
            this.f25755l.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.f25755l;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m24590j() {
        LottieTask<LottieComposition> lottieTask = this.f25763t;
        if (lottieTask != null) {
            lottieTask.m24577j(this.f25751e);
            this.f25763t.m24576i(this.f25752i);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m24591k() {
        this.f25764u = null;
        this.f25755l.m24547u();
    }

    /* JADX INFO: renamed from: l */
    public void m24592l(boolean z9) {
        this.f25755l.m24557z(z9);
    }

    /* JADX INFO: renamed from: m */
    public final LottieTask<LottieComposition> m24593m(final String str) {
        if (isInEditMode()) {
            return new LottieTask<>(new Callable() { // from class: com.airbnb.lottie.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f25853e.m24597q(str);
                }
            }, true);
        }
        return this.f25760q ? LottieCompositionFactory.m24660j(getContext(), str) : LottieCompositionFactory.m24661k(getContext(), str, null);
    }

    /* JADX INFO: renamed from: n */
    public final LottieTask<LottieComposition> m24594n(@RawRes final int i10) {
        if (isInEditMode()) {
            return new LottieTask<>(new Callable() { // from class: com.airbnb.lottie.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f25855e.m24598r(i10);
                }
            }, true);
        }
        return this.f25760q ? LottieCompositionFactory.m24670t(getContext(), i10) : LottieCompositionFactory.m24671u(getContext(), i10, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m24595o(@Nullable AttributeSet attributeSet, @AttrRes int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C7072O.f25781C, i10, 0);
        this.f25760q = typedArrayObtainStyledAttributes.getBoolean(C7072O.f25783E, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C7072O.f25793O);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(C7072O.f25788J);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(C7072O.f25798T);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C7072O.f25793O, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(C7072O.f25788J);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(C7072O.f25798T)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(C7072O.f25787I, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(C7072O.f25782D, false)) {
            this.f25759p = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C7072O.f25791M, false)) {
            this.f25755l.m24507R0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C7072O.f25796R)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(C7072O.f25796R, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C7072O.f25795Q)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(C7072O.f25795Q, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C7072O.f25797S)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(C7072O.f25797S, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C7072O.f25784F)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(C7072O.f25784F, true));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(C7072O.f25790L));
        setProgress(typedArrayObtainStyledAttributes.getFloat(C7072O.f25792N, 0.0f));
        m24592l(typedArrayObtainStyledAttributes.getBoolean(C7072O.f25786H, false));
        if (typedArrayObtainStyledAttributes.hasValue(C7072O.f25785G)) {
            m24588h(new KeyPath("**"), LottieProperty.f25709K, new LottieValueCallback(new SimpleColorFilter(AppCompatResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(C7072O.f25785G, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C7072O.f25794P)) {
            int i11 = C7072O.f25794P;
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(C7072O.f25789K, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f25755l.m24515V0(Boolean.valueOf(Utils2.m13866f(getContext()) != 0.0f));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f25759p) {
            return;
        }
        this.f25755l.m24540q0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f25756m = savedState.f25765e;
        Set<EnumC7069b> set = this.f25761r;
        EnumC7069b enumC7069b = EnumC7069b.SET_ANIMATION;
        if (!set.contains(enumC7069b) && !TextUtils.isEmpty(this.f25756m)) {
            setAnimation(this.f25756m);
        }
        this.f25757n = savedState.f25766i;
        if (!this.f25761r.contains(enumC7069b) && (i10 = this.f25757n) != 0) {
            setAnimation(i10);
        }
        if (!this.f25761r.contains(EnumC7069b.SET_PROGRESS)) {
            setProgress(savedState.f25767j);
        }
        if (!this.f25761r.contains(EnumC7069b.PLAY_OPTION) && savedState.f25768k) {
            m24600u();
        }
        if (!this.f25761r.contains(EnumC7069b.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f25769l);
        }
        if (!this.f25761r.contains(EnumC7069b.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f25770m);
        }
        if (this.f25761r.contains(EnumC7069b.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f25771n);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f25765e = this.f25756m;
        savedState.f25766i = this.f25757n;
        savedState.f25767j = this.f25755l.m24506R();
        savedState.f25768k = this.f25755l.m24522a0();
        savedState.f25769l = this.f25755l.m24494L();
        savedState.f25770m = this.f25755l.m24512U();
        savedState.f25771n = this.f25755l.m24510T();
        return savedState;
    }

    /* JADX INFO: renamed from: p */
    public boolean m24596p() {
        return this.f25755l.m24521Z();
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ LottieResult m24597q(String str) {
        return this.f25760q ? LottieCompositionFactory.m24662l(getContext(), str) : LottieCompositionFactory.m24663m(getContext(), str, null);
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ LottieResult m24598r(int i10) {
        return this.f25760q ? LottieCompositionFactory.m24672v(getContext(), i10) : LottieCompositionFactory.m24673w(getContext(), i10, null);
    }

    public void setAnimation(@RawRes int i10) {
        this.f25757n = i10;
        this.f25756m = null;
        setCompositionTask(m24594n(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        mo24204y(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f25760q ? LottieCompositionFactory.m24674x(getContext(), str) : LottieCompositionFactory.m24675y(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z9) {
        this.f25755l.m24552w0(z9);
    }

    public void setCacheComposition(boolean z9) {
        this.f25760q = z9;
    }

    public void setClipToCompositionBounds(boolean z9) {
        this.f25755l.m24554x0(z9);
    }

    public void setComposition(@NonNull LottieComposition lottieComposition) {
        if (L2.f25842a) {
            Log.v(f25749v, "Set Composition \n" + lottieComposition);
        }
        this.f25755l.setCallback(this);
        this.f25764u = lottieComposition;
        this.f25758o = true;
        boolean zM24556y0 = this.f25755l.m24556y0(lottieComposition);
        this.f25758o = false;
        if (getDrawable() != this.f25755l || zM24556y0) {
            if (!zM24556y0) {
                m24604z();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<LottieOnCompositionLoadedListener> it = this.f25762s.iterator();
            while (it.hasNext()) {
                it.next().m24565a(lottieComposition);
            }
        }
    }

    public void setFailureListener(@Nullable LottieListener<Throwable> lottieListener) {
        this.f25753j = lottieListener;
    }

    public void setFallbackResource(@DrawableRes int i10) {
        this.f25754k = i10;
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.f25755l.m24558z0(fontAssetDelegate);
    }

    public void setFrame(int i10) {
        this.f25755l.m24473A0(i10);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z9) {
        this.f25755l.m24475B0(z9);
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        this.f25755l.m24477C0(imageAssetDelegate);
    }

    public void setImageAssetsFolder(String str) {
        this.f25755l.m24479D0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m24590j();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m24590j();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        m24590j();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z9) {
        this.f25755l.m24481E0(z9);
    }

    public void setMaxFrame(int i10) {
        this.f25755l.m24483F0(i10);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10) {
        this.f25755l.m24487H0(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f25755l.m24491J0(str);
    }

    public void setMinFrame(int i10) {
        this.f25755l.m24493K0(i10);
    }

    public void setMinProgress(float f10) {
        this.f25755l.m24497M0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z9) {
        this.f25755l.m24499N0(z9);
    }

    public void setPerformanceTrackingEnabled(boolean z9) {
        this.f25755l.m24501O0(z9);
    }

    public void setProgress(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10) {
        this.f25761r.add(EnumC7069b.SET_PROGRESS);
        this.f25755l.m24503P0(f10);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f25755l.m24505Q0(renderMode);
    }

    public void setRepeatCount(int i10) {
        this.f25761r.add(EnumC7069b.SET_REPEAT_COUNT);
        this.f25755l.m24507R0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f25761r.add(EnumC7069b.SET_REPEAT_MODE);
        this.f25755l.m24509S0(i10);
    }

    public void setSafeMode(boolean z9) {
        this.f25755l.m24511T0(z9);
    }

    public void setSpeed(float f10) {
        this.f25755l.m24513U0(f10);
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.f25755l.m24517W0(textDelegate);
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    public void m24599t() {
        this.f25759p = false;
        this.f25755l.m24538p0();
    }

    @MainThread
    /* JADX INFO: renamed from: u */
    public void m24600u() {
        this.f25761r.add(EnumC7069b.PLAY_OPTION);
        this.f25755l.m24540q0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.f25758o && drawable == (lottieDrawable = this.f25755l) && lottieDrawable.m24521Z()) {
            m24599t();
        } else if (!this.f25758o && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.m24521Z()) {
                lottieDrawable2.m24538p0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* JADX INFO: renamed from: v */
    public void m24601v(Animator.AnimatorListener animatorListener) {
        this.f25755l.m24542r0(animatorListener);
    }

    @MainThread
    /* JADX INFO: renamed from: w */
    public void m24602w() {
        this.f25761r.add(EnumC7069b.PLAY_OPTION);
        this.f25755l.m24548u0();
    }

    /* JADX INFO: renamed from: x */
    public void m24603x(InputStream inputStream, @Nullable String str) {
        setCompositionTask(LottieCompositionFactory.m24664n(inputStream, str));
    }

    /* JADX INFO: renamed from: y */
    public void mo24204y(String str, @Nullable String str2) {
        m24603x(new ByteArrayInputStream(str.getBytes()), str2);
    }

    /* JADX INFO: renamed from: z */
    public final void m24604z() {
        boolean zM24596p = m24596p();
        setImageDrawable(null);
        setImageDrawable(this.f25755l);
        if (zM24596p) {
            this.f25755l.m24548u0();
        }
    }

    public void setMaxFrame(String str) {
        this.f25755l.m24485G0(str);
    }

    public void setMinFrame(String str) {
        this.f25755l.m24495L0(str);
    }

    public void setAnimation(String str) {
        this.f25756m = str;
        this.f25757n = 0;
        setCompositionTask(m24593m(str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25751e = new LottieListener() { // from class: com.airbnb.lottie.g
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                this.f25857a.setComposition((LottieComposition) obj);
            }
        };
        this.f25752i = new C7068a();
        this.f25754k = 0;
        this.f25755l = new LottieDrawable();
        this.f25758o = false;
        this.f25759p = false;
        this.f25760q = true;
        this.f25761r = new HashSet();
        this.f25762s = new HashSet();
        m24595o(attributeSet, i10);
    }
}
