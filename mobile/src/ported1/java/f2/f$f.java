package f2;

/** BrowserHomeFragment.kt */
public final class f$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.google.android.material.progressindicator.LinearProgressIndicator e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final f2.f j;
    public final android.view.ViewGroup k;
    public final android.view.ViewGroup l;
    public final android.widget.Space m;
    public final android.widget.ImageView n;
    public final android.widget.ImageView o;
    public final android.widget.ImageView p;
    public final android.widget.ImageView q;
    public final android.widget.ImageView r;

    public f$f(com.google.android.material.progressindicator.LinearProgressIndicator linearProgressIndicator, androidx.recyclerview.widget.RecyclerView recyclerView, f2.f item, android.view.ViewGroup viewGroup, android.view.ViewGroup viewGroup2, android.widget.Space space, android.widget.ImageView imageView, android.widget.ImageView imageView2, android.widget.ImageView imageView3, android.widget.ImageView imageView4, android.widget.ImageView imageView5) {
        super(1);
        this.e = linearProgressIndicator;
        this.i = recyclerView;
        this.j = item;
        this.k = viewGroup;
        this.l = viewGroup2;
        this.m = space;
        this.n = imageView;
        this.o = imageView2;
        this.p = imageView3;
        this.q = imageView4;
        this.r = imageView5;
    }

    public final void a(com.adguard.android.ui.view.ConstructIEII it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.google.android.material.progressindicator.LinearProgressIndicator linearProgressIndicator = this.e;
        ((com.google.android.material.progressindicator.BaseProgressIndicator) linearProgressIndicator).hide();
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        W4.r.b((android.view.View) recyclerView, false, 1, (Object) null);
        f2.f item = this.j;
        android.view.View view = ((f2.l) item).G();
        if (view == null) {
            android.view.ViewGroup viewGroup = this.k;
            W4.r.c((android.view.View) viewGroup);
            android.view.ViewGroup viewGroup2 = this.l;
            W4.r.b((android.view.View) viewGroup2, false, 1, (Object) null);
            android.widget.Space space = this.m;
            W4.r.c((android.view.View) space);
            android.widget.ImageView imageView = this.n;
            ((android.view.View) imageView).setEnabled(false);
            android.widget.ImageView imageView2 = this.o;
            ((android.view.View) imageView2).setEnabled(false);
            android.widget.ImageView imageView3 = this.p;
            ((android.view.View) imageView3).setEnabled(false);
            android.widget.ImageView imageView4 = this.q;
            ((android.view.View) imageView4).setEnabled(false);
            android.widget.ImageView imageView5 = this.r;
            ((android.view.View) imageView5).setEnabled(false);
            return;
        }
        W4.r.b(view, false, 1, (Object) null);
        android.view.ViewGroup viewGroup3 = this.k;
        W4.r.c((android.view.View) viewGroup3);
        android.view.ViewGroup viewGroup4 = this.l;
        W4.r.b((android.view.View) viewGroup4, false, 1, (Object) null);
        android.widget.Space space2 = this.m;
        W4.r.c((android.view.View) space2);
        android.widget.ImageView imageView6 = this.n;
        ((android.view.View) imageView6).setEnabled(false);
        android.widget.ImageView imageView7 = this.o;
        ((android.view.View) imageView7).setEnabled(false);
        android.widget.ImageView imageView8 = this.p;
        ((android.view.View) imageView8).setEnabled(false);
        android.widget.ImageView imageView9 = this.q;
        ((android.view.View) imageView9).setEnabled(false);
        android.widget.ImageView imageView10 = this.r;
        ((android.view.View) imageView10).setEnabled(false);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.view.ConstructIEII constructIEII = (com.adguard.android.ui.view.ConstructIEII) object;
        this.a(constructIEII);
        e7.E item = e7.E.a;
        return item;
    }
}
