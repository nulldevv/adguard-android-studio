package Y5;

import android.view.Choreographer;
import android.view.Choreographer.FrameCallback;
import com.airbnb.lottie.c;
import com.airbnb.lottie.h;

/** LottieValueAnimator.java */
public class e extends a implements FrameCallback {
    public float j = 1.0F;
    public boolean k = false;
    public long l = 0L;
    public float m = 0.0F;
    public int n = 0;
    public float o = -2.1474836E9F;
    public float p = 2.1474836E9F;
    public h q;
    public boolean r = false;

    public void A(float amount) {
        this.j = amount;
    }

    public final void B() {
        if (this.q != null) {
            float amount = this.m;
            if (amount < this.o || amount > this.p) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", this.o, this.p, this.m));
            }
        }
    }

    public void a() {
        super.a();
        this.b(this.n());
    }

    public void cancel() {
        this.a();
        this.r();
    }

    public void doFrame(long number) {
        this.q();
        if (this.q != null && this.isRunning()) {
            c.a("LottieValueAnimator#doFrame");
            long number2 = this.l;
            long number3 = 0L;
            if (number2 != 0L) {
                number3 = number - number2;
            }

            float amount = this.j();
            float amount2 = (float)number3 / amount;
            float amount3 = this.m;
            amount = amount2;
            if (this.n()) {
                amount = -amount2;
            }

            amount = amount3 + amount;
            this.m = amount;
            boolean flag = g.d(amount, this.l(), this.k());
            this.m = g.b(this.m, this.l(), this.k());
            this.l = number;
            this.e();
            if (flag ^ true) {
                if (this.getRepeatCount() != -1 && this.n >= this.getRepeatCount()) {
                    if (this.j < 0.0F) {
                        amount = this.l();
                    } else {
                        amount = this.k();
                    }

                    this.m = amount;
                    this.r();
                    this.b(this.n());
                } else {
                    this.c();
                    this.n++;
                    if (this.getRepeatMode() == 2) {
                        this.k ^= true;
                        this.u();
                    } else {
                        if (this.n()) {
                            amount = this.k();
                        } else {
                            amount = this.l();
                        }

                        this.m = amount;
                    }

                    this.l = number;
                }
            }

            this.B();
            c.b("LottieValueAnimator#doFrame");
        }
    }

    public void f() {
        this.q = null;
        this.o = -2.1474836E9F;
        this.p = 2.1474836E9F;
    }

    public void g() {
        this.r();
        this.b(this.n());
    }

    public float getAnimatedFraction() {
        if (this.q == null) {
            return 0.0F;
        } else {
            float amount;
            float amount2;
            float amount3;
            if (this.n()) {
                amount2 = this.k() - this.m;
                amount3 = this.k();
                amount = this.l();
            } else {
                amount2 = this.m - this.l();
                amount3 = this.k();
                amount = this.l();
            }

            return amount2 / (amount3 - amount);
        }
    }

    public Object getAnimatedValue() {
        return this.h();
    }

    public long getDuration() {
        h value = this.q;
        long number;
        if (value == null) {
            number = 0L;
        } else {
            number = (long)value.d();
        }

        return number;
    }

    public float h() {
        h value = this.q;
        return value == null ? 0.0F : (this.m - value.p()) / (this.q.f() - this.q.p());
    }

    public float i() {
        return this.m;
    }

    public boolean isRunning() {
        return this.r;
    }

    public final float j() {
        h value = this.q;
        return value == null ? Float.MAX_VALUE : 1.0E9F / value.i() / Math.abs(this.j);
    }

    public float k() {
        h value = this.q;
        if (value == null) {
            return 0.0F;
        } else {
            float amount = this.p;
            float amount2 = amount;
            if (amount == 2.1474836E9F) {
                amount2 = value.f();
            }

            return amount2;
        }
    }

    public float l() {
        h value = this.q;
        if (value == null) {
            return 0.0F;
        } else {
            float amount = this.o;
            float amount2 = amount;
            if (amount == -2.1474836E9F) {
                amount2 = value.p();
            }

            return amount2;
        }
    }

    public float m() {
        return this.j;
    }

    public final boolean n() {
        boolean flag = this.m() < 0.0F;

        return flag;
    }

    public void o() {
        this.r();
    }

    public void p() {
        this.r = true;
        this.d(this.n());
        float amount;
        if (this.n()) {
            amount = this.k();
        } else {
            amount = this.l();
        }

        this.w((int)amount);
        this.l = 0L;
        this.n = 0;
        this.q();
    }

    public void q() {
        if (this.isRunning()) {
            this.s(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void r() {
        this.s(true);
    }

    public void s(boolean flag) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (flag) {
            this.r = false;
        }
    }

    public void setRepeatMode(int number) {
        super.setRepeatMode(number);
        if (number != 2 && this.k) {
            this.k = false;
            this.u();
        }
    }

    public void t() {
        this.r = true;
        this.q();
        this.l = 0L;
        if (this.n() && this.i() == this.l()) {
            this.m = this.k();
        } else if (!this.n() && this.i() == this.k()) {
            this.m = this.l();
        }
    }

    public void u() {
        this.A(-this.m());
    }

    public void v(h value) {
        boolean flag = this.q == null;

        this.q = value;
        if (flag) {
            this.y(Math.max(this.o, value.p()), Math.min(this.p, value.f()));
        } else {
            this.y((int)value.p(), (int)value.f());
        }

        float amount = this.m;
        this.m = 0.0F;
        this.w((int)amount);
        this.e();
    }

    public void w(float amount) {
        if (this.m != amount) {
            this.m = g.b(amount, this.l(), this.k());
            this.l = 0L;
            this.e();
        }
    }

    public void x(float amount) {
        this.y(this.o, amount);
    }

    public void y(float amount, float amount2) {
        if (!(amount > amount2)) {
            h value = this.q;
            float amount3;
            if (value == null) {
                amount3 = -Float.MAX_VALUE;
            } else {
                amount3 = value.p();
            }

            value = this.q;
            float amount4;
            if (value == null) {
                amount4 = Float.MAX_VALUE;
            } else {
                amount4 = value.f();
            }

            amount = g.b(amount, amount3, amount4);
            amount2 = g.b(amount2, amount3, amount4);
            if (amount != this.o || amount2 != this.p) {
                this.o = amount;
                this.p = amount2;
                this.w((int)g.b(this.m, amount, amount2));
            }
        } else {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", amount, amount2));
        }
    }

    public void z(int number) {
        this.y(number, (int)this.p);
    }
}
