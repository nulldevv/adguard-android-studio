package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class Schlick extends Easing {
    private static final boolean DEBUG = false;
    double eps;

    /* JADX INFO: renamed from: mS */
    double f7389mS;

    /* JADX INFO: renamed from: mT */
    double f7390mT;

    public Schlick(String str) {
        this.str = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f7389mS = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i9 = iIndexOf2 + 1;
        this.f7390mT = Double.parseDouble(str.substring(i9, str.indexOf(44, i9)).trim());
    }

    private double dfunc(double d9) {
        double d10 = this.f7390mT;
        if (d9 < d10) {
            double d11 = this.f7389mS;
            return ((d11 * d10) * d10) / ((((d10 - d9) * d11) + d9) * ((d11 * (d10 - d9)) + d9));
        }
        double d12 = this.f7389mS;
        return (((d10 - 1.0d) * d12) * (d10 - 1.0d)) / (((((-d12) * (d10 - d9)) - d9) + 1.0d) * ((((-d12) * (d10 - d9)) - d9) + 1.0d));
    }

    private double func(double d9) {
        double d10 = this.f7390mT;
        return d9 < d10 ? (d10 * d9) / (d9 + (this.f7389mS * (d10 - d9))) : ((1.0d - d10) * (d9 - 1.0d)) / ((1.0d - d9) - (this.f7389mS * (d10 - d9)));
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double get(double d9) {
        return func(d9);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double getDiff(double d9) {
        return dfunc(d9);
    }
}
