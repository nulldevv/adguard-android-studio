package p104L4;

import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L2;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.List;
import p194V4.Keyframe;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.a, reason: use source file name */
/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseKeyframeAnimation<K, A> {

    /* JADX INFO: renamed from: c */
    public final d<K> f2948c;

    /* JADX INFO: renamed from: e */
    @Nullable
    public LottieValueCallback<A> f2950e;

    /* JADX INFO: renamed from: a */
    public final List<b> f2946a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    public boolean f2947b = false;

    /* JADX INFO: renamed from: d */
    public float f2949d = 0.0f;

    /* JADX INFO: renamed from: f */
    @Nullable
    public A f2951f = null;

    /* JADX INFO: renamed from: g */
    public float f2952g = -1.0f;

    /* JADX INFO: renamed from: h */
    public float f2953h = -1.0f;

    /* JADX INFO: renamed from: L4.a$b */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo3324a();
    }

    /* JADX INFO: renamed from: L4.a$c */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public static final class c<T> implements d<T> {
        public c() {
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: a */
        public boolean mo3614a(float f9) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: b */
        public Keyframe<T> mo3615b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: c */
        public boolean mo3616c(float f9) {
            return false;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: d */
        public float mo3617d() {
            return 1.0f;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: e */
        public float mo3618e() {
            return 0.0f;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: renamed from: L4.a$d */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface d<T> {
        /* JADX INFO: renamed from: a */
        boolean mo3614a(float f9);

        /* JADX INFO: renamed from: b */
        Keyframe<T> mo3615b();

        /* JADX INFO: renamed from: c */
        boolean mo3616c(float f9);

        @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN)
        /* JADX INFO: renamed from: d */
        float mo3617d();

        @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN)
        /* JADX INFO: renamed from: e */
        float mo3618e();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: L4.a$e */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a */
        public final List<? extends Keyframe<T>> f2954a;

        /* JADX INFO: renamed from: c */
        public Keyframe<T> f2956c = null;

        /* JADX INFO: renamed from: d */
        public float f2957d = -1.0f;

        /* JADX INFO: renamed from: b */
        @NonNull
        public Keyframe<T> f2955b = m3619f(0.0f);

        public e(List<? extends Keyframe<T>> list) {
            this.f2954a = list;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: a */
        public boolean mo3614a(float f9) {
            Keyframe<T> keyframe = this.f2956c;
            Keyframe<T> keyframe2 = this.f2955b;
            if (keyframe == keyframe2 && this.f2957d == f9) {
                return true;
            }
            this.f2956c = keyframe2;
            this.f2957d = f9;
            return false;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        @NonNull
        /* JADX INFO: renamed from: b */
        public Keyframe<T> mo3615b() {
            return this.f2955b;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: c */
        public boolean mo3616c(float f9) {
            if (this.f2955b.m6951a(f9)) {
                return !this.f2955b.m6958h();
            }
            this.f2955b = m3619f(f9);
            return true;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: d */
        public float mo3617d() {
            List<? extends Keyframe<T>> list = this.f2954a;
            return list.get(list.size() - 1).m6952b();
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: e */
        public float mo3618e() {
            return this.f2954a.get(0).m6955e();
        }

        /* JADX INFO: renamed from: f */
        public final Keyframe<T> m3619f(float f9) {
            List<? extends Keyframe<T>> list = this.f2954a;
            Keyframe<T> keyframe = list.get(list.size() - 1);
            if (f9 >= keyframe.m6955e()) {
                return keyframe;
            }
            for (int size = this.f2954a.size() - 2; size >= 1; size--) {
                Keyframe<T> keyframe2 = this.f2954a.get(size);
                if (this.f2955b != keyframe2 && keyframe2.m6951a(f9)) {
                    return keyframe2;
                }
            }
            return this.f2954a.get(0);
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: renamed from: L4.a$f */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final Keyframe<T> f2958a;

        /* JADX INFO: renamed from: b */
        public float f2959b = -1.0f;

        public f(List<? extends Keyframe<T>> list) {
            this.f2958a = list.get(0);
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: a */
        public boolean mo3614a(float f9) {
            if (this.f2959b == f9) {
                return true;
            }
            this.f2959b = f9;
            return false;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: b */
        public Keyframe<T> mo3615b() {
            return this.f2958a;
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: c */
        public boolean mo3616c(float f9) {
            return !this.f2958a.m6958h();
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: d */
        public float mo3617d() {
            return this.f2958a.m6952b();
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: e */
        public float mo3618e() {
            return this.f2958a.m6955e();
        }

        @Override // p104L4.BaseKeyframeAnimation.d
        public boolean isEmpty() {
            return false;
        }
    }

    public BaseKeyframeAnimation(List<? extends Keyframe<K>> list) {
        this.f2948c = m3599o(list);
    }

    /* JADX INFO: renamed from: o */
    public static <T> d<T> m3599o(List<? extends Keyframe<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    /* JADX INFO: renamed from: a */
    public void m3600a(b bVar) {
        this.f2946a.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public Keyframe<K> m3601b() {
        L2.m12636a("BaseKeyframeAnimation#getCurrentKeyframe");
        Keyframe<K> keyframeMo3615b = this.f2948c.mo3615b();
        L2.m12637b("BaseKeyframeAnimation#getCurrentKeyframe");
        return keyframeMo3615b;
    }

    @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN)
    /* JADX INFO: renamed from: c */
    public float mo3602c() {
        if (this.f2953h == -1.0f) {
            this.f2953h = this.f2948c.mo3617d();
        }
        return this.f2953h;
    }

    /* JADX INFO: renamed from: d */
    public float m3603d() {
        Keyframe<K> keyframeM3601b = m3601b();
        if (keyframeM3601b == null || keyframeM3601b.m6958h()) {
            return 0.0f;
        }
        return keyframeM3601b.f5923d.getInterpolation(m3604e());
    }

    /* JADX INFO: renamed from: e */
    public float m3604e() {
        if (this.f2947b) {
            return 0.0f;
        }
        Keyframe<K> keyframeM3601b = m3601b();
        if (keyframeM3601b.m6958h()) {
            return 0.0f;
        }
        return (this.f2949d - keyframeM3601b.m6955e()) / (keyframeM3601b.m6952b() - keyframeM3601b.m6955e());
    }

    /* JADX INFO: renamed from: f */
    public float m3605f() {
        return this.f2949d;
    }

    @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN)
    /* JADX INFO: renamed from: g */
    public final float m3606g() {
        if (this.f2952g == -1.0f) {
            this.f2952g = this.f2948c.mo3618e();
        }
        return this.f2952g;
    }

    /* JADX INFO: renamed from: h */
    public A mo3607h() {
        float fM3604e = m3604e();
        if (this.f2950e == null && this.f2948c.mo3614a(fM3604e)) {
            return this.f2951f;
        }
        Keyframe<K> keyframeM3601b = m3601b();
        Interpolator interpolator = keyframeM3601b.f5924e;
        A aMo3608i = (interpolator == null || keyframeM3601b.f5925f == null) ? mo3608i(keyframeM3601b, m3603d()) : mo3609j(keyframeM3601b, fM3604e, interpolator.getInterpolation(fM3604e), keyframeM3601b.f5925f.getInterpolation(fM3604e));
        this.f2951f = aMo3608i;
        return aMo3608i;
    }

    /* JADX INFO: renamed from: i */
    public abstract A mo3608i(Keyframe<K> keyframe, float f9);

    /* JADX INFO: renamed from: j */
    public A mo3609j(Keyframe<K> keyframe, float f9, float f10, float f11) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: k */
    public void mo3610k() {
        for (int i9 = 0; i9 < this.f2946a.size(); i9++) {
            this.f2946a.get(i9).mo3324a();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m3611l() {
        this.f2947b = true;
    }

    /* JADX INFO: renamed from: m */
    public void mo3612m(@FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        if (this.f2948c.isEmpty()) {
            return;
        }
        if (f9 < m3606g()) {
            f9 = m3606g();
        } else if (f9 > mo3602c()) {
            f9 = mo3602c();
        }
        if (f9 == this.f2949d) {
            return;
        }
        this.f2949d = f9;
        if (this.f2948c.mo3616c(f9)) {
            mo3610k();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m3613n(@Nullable LottieValueCallback<A> lottieValueCallback) {
        LottieValueCallback<A> lottieValueCallback2 = this.f2950e;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m6968c(null);
        }
        this.f2950e = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m6968c(this);
        }
    }
}
