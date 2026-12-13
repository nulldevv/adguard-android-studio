package p156P5;

import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L2;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.List;
import p256Z5.Keyframe;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.a, reason: use source file name */
/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseKeyframeAnimation<K, A> {

    /* JADX INFO: renamed from: c */
    public final d<K> f8333c;

    /* JADX INFO: renamed from: e */
    @Nullable
    public LottieValueCallback<A> f8335e;

    /* JADX INFO: renamed from: a */
    public final List<b> f8331a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    public boolean f8332b = false;

    /* JADX INFO: renamed from: d */
    public float f8334d = 0.0f;

    /* JADX INFO: renamed from: f */
    @Nullable
    public A f8336f = null;

    /* JADX INFO: renamed from: g */
    public float f8337g = -1.0f;

    /* JADX INFO: renamed from: h */
    public float f8338h = -1.0f;

    /* JADX INFO: renamed from: P5.a$b */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo9237a();
    }

    /* JADX INFO: renamed from: P5.a$c */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public static final class c<T> implements d<T> {
        public c() {
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: a */
        public boolean mo9627a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: b */
        public Keyframe<T> mo9628b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: c */
        public boolean mo9629c(float f10) {
            return false;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: d */
        public float mo9630d() {
            return 1.0f;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: e */
        public float mo9631e() {
            return 0.0f;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: renamed from: P5.a$d */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface d<T> {
        /* JADX INFO: renamed from: a */
        boolean mo9627a(float f10);

        /* JADX INFO: renamed from: b */
        Keyframe<T> mo9628b();

        /* JADX INFO: renamed from: c */
        boolean mo9629c(float f10);

        @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
        /* JADX INFO: renamed from: d */
        float mo9630d();

        @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
        /* JADX INFO: renamed from: e */
        float mo9631e();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: P5.a$e */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a */
        public final List<? extends Keyframe<T>> f8339a;

        /* JADX INFO: renamed from: c */
        public Keyframe<T> f8341c = null;

        /* JADX INFO: renamed from: d */
        public float f8342d = -1.0f;

        /* JADX INFO: renamed from: b */
        @NonNull
        public Keyframe<T> f8340b = m9632f(0.0f);

        public e(List<? extends Keyframe<T>> list) {
            this.f8339a = list;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: a */
        public boolean mo9627a(float f10) {
            Keyframe<T> keyframe = this.f8341c;
            Keyframe<T> keyframe2 = this.f8340b;
            if (keyframe == keyframe2 && this.f8342d == f10) {
                return true;
            }
            this.f8341c = keyframe2;
            this.f8342d = f10;
            return false;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        @NonNull
        /* JADX INFO: renamed from: b */
        public Keyframe<T> mo9628b() {
            return this.f8340b;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: c */
        public boolean mo9629c(float f10) {
            if (this.f8340b.m14063a(f10)) {
                return !this.f8340b.m14070h();
            }
            this.f8340b = m9632f(f10);
            return true;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: d */
        public float mo9630d() {
            List<? extends Keyframe<T>> list = this.f8339a;
            return list.get(list.size() - 1).m14064b();
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: e */
        public float mo9631e() {
            return this.f8339a.get(0).m14067e();
        }

        /* JADX INFO: renamed from: f */
        public final Keyframe<T> m9632f(float f10) {
            List<? extends Keyframe<T>> list = this.f8339a;
            Keyframe<T> keyframe = list.get(list.size() - 1);
            if (f10 >= keyframe.m14067e()) {
                return keyframe;
            }
            for (int size = this.f8339a.size() - 2; size >= 1; size--) {
                Keyframe<T> keyframe2 = this.f8339a.get(size);
                if (this.f8340b != keyframe2 && keyframe2.m14063a(f10)) {
                    return keyframe2;
                }
            }
            return this.f8339a.get(0);
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: renamed from: P5.a$f */
    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final Keyframe<T> f8343a;

        /* JADX INFO: renamed from: b */
        public float f8344b = -1.0f;

        public f(List<? extends Keyframe<T>> list) {
            this.f8343a = list.get(0);
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: a */
        public boolean mo9627a(float f10) {
            if (this.f8344b == f10) {
                return true;
            }
            this.f8344b = f10;
            return false;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: b */
        public Keyframe<T> mo9628b() {
            return this.f8343a;
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: c */
        public boolean mo9629c(float f10) {
            return !this.f8343a.m14070h();
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: d */
        public float mo9630d() {
            return this.f8343a.m14064b();
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        /* JADX INFO: renamed from: e */
        public float mo9631e() {
            return this.f8343a.m14067e();
        }

        @Override // p156P5.BaseKeyframeAnimation.d
        public boolean isEmpty() {
            return false;
        }
    }

    public BaseKeyframeAnimation(List<? extends Keyframe<K>> list) {
        this.f8333c = m9612o(list);
    }

    /* JADX INFO: renamed from: o */
    public static <T> d<T> m9612o(List<? extends Keyframe<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    /* JADX INFO: renamed from: a */
    public void m9613a(b bVar) {
        this.f8331a.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public Keyframe<K> m9614b() {
        L2.m24614a("BaseKeyframeAnimation#getCurrentKeyframe");
        Keyframe<K> keyframeMo9628b = this.f8333c.mo9628b();
        L2.m24615b("BaseKeyframeAnimation#getCurrentKeyframe");
        return keyframeMo9628b;
    }

    @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
    /* JADX INFO: renamed from: c */
    public float mo9615c() {
        if (this.f8338h == -1.0f) {
            this.f8338h = this.f8333c.mo9630d();
        }
        return this.f8338h;
    }

    /* JADX INFO: renamed from: d */
    public float m9616d() {
        Keyframe<K> keyframeM9614b = m9614b();
        if (keyframeM9614b == null || keyframeM9614b.m14070h()) {
            return 0.0f;
        }
        return keyframeM9614b.f12710d.getInterpolation(m9617e());
    }

    /* JADX INFO: renamed from: e */
    public float m9617e() {
        if (this.f8332b) {
            return 0.0f;
        }
        Keyframe<K> keyframeM9614b = m9614b();
        if (keyframeM9614b.m14070h()) {
            return 0.0f;
        }
        return (this.f8334d - keyframeM9614b.m14067e()) / (keyframeM9614b.m14064b() - keyframeM9614b.m14067e());
    }

    /* JADX INFO: renamed from: f */
    public float m9618f() {
        return this.f8334d;
    }

    @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
    /* JADX INFO: renamed from: g */
    public final float m9619g() {
        if (this.f8337g == -1.0f) {
            this.f8337g = this.f8333c.mo9631e();
        }
        return this.f8337g;
    }

    /* JADX INFO: renamed from: h */
    public A mo9620h() {
        float fM9617e = m9617e();
        if (this.f8335e == null && this.f8333c.mo9627a(fM9617e)) {
            return this.f8336f;
        }
        Keyframe<K> keyframeM9614b = m9614b();
        Interpolator interpolator = keyframeM9614b.f12711e;
        A aMo9621i = (interpolator == null || keyframeM9614b.f12712f == null) ? mo9621i(keyframeM9614b, m9616d()) : mo9622j(keyframeM9614b, fM9617e, interpolator.getInterpolation(fM9617e), keyframeM9614b.f12712f.getInterpolation(fM9617e));
        this.f8336f = aMo9621i;
        return aMo9621i;
    }

    /* JADX INFO: renamed from: i */
    public abstract A mo9621i(Keyframe<K> keyframe, float f10);

    /* JADX INFO: renamed from: j */
    public A mo9622j(Keyframe<K> keyframe, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: k */
    public void mo9623k() {
        for (int i10 = 0; i10 < this.f8331a.size(); i10++) {
            this.f8331a.get(i10).mo9237a();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m9624l() {
        this.f8332b = true;
    }

    /* JADX INFO: renamed from: m */
    public void mo9625m(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10) {
        if (this.f8333c.isEmpty()) {
            return;
        }
        if (f10 < m9619g()) {
            f10 = m9619g();
        } else if (f10 > mo9615c()) {
            f10 = mo9615c();
        }
        if (f10 == this.f8334d) {
            return;
        }
        this.f8334d = f10;
        if (this.f8333c.mo9629c(f10)) {
            mo9623k();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m9626n(@Nullable LottieValueCallback<A> lottieValueCallback) {
        LottieValueCallback<A> lottieValueCallback2 = this.f8335e;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m14080c(null);
        }
        this.f8335e = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m14080c(this);
        }
    }
}
