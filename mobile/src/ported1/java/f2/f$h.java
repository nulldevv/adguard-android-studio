package f2;

/** BrowserHomeFragment.kt */
public final class f$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.f e;
    public final com.google.android.material.progressindicator.LinearProgressIndicator i;
    public final androidx.recyclerview.widget.RecyclerView j;
    public final android.view.ViewGroup k;
    public final android.widget.ImageView l;
    public final android.widget.ImageView m;
    public final android.widget.ImageView n;
    public final android.widget.ImageView o;
    public final android.widget.ImageView p;

    public f$h(f2.f item, com.google.android.material.progressindicator.LinearProgressIndicator linearProgressIndicator, androidx.recyclerview.widget.RecyclerView recyclerView, android.view.ViewGroup viewGroup, android.widget.ImageView imageView, android.widget.ImageView imageView2, android.widget.ImageView imageView3, android.widget.ImageView imageView4, android.widget.ImageView imageView5) {
        super(1);
        this.e = item;
        this.i = linearProgressIndicator;
        this.j = recyclerView;
        this.k = viewGroup;
        this.l = imageView;
        this.m = imageView2;
        this.n = imageView3;
        this.o = imageView4;
        this.p = imageView5;
    }

    public final void a(com.adguard.android.ui.view.ConstructIEII it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        f2.f item = this.e;
        android.view.View view = f2.f.Z(item);
        if (view == null) {
            com.google.android.material.progressindicator.LinearProgressIndicator linearProgressIndicator = this.i;
            ((com.google.android.material.progressindicator.BaseProgressIndicator) linearProgressIndicator).hide();
            androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
            W4.r.c((android.view.View) recyclerView);
            android.view.ViewGroup viewGroup = this.k;
            W4.r.b((android.view.View) viewGroup, false, 1, (Object) null);
            android.widget.ImageView imageView = this.l;
            ((android.view.View) imageView).setEnabled(true);
            android.widget.ImageView imageView2 = this.m;
            ((android.view.View) imageView2).setEnabled(false);
            android.widget.ImageView imageView3 = this.n;
            ((android.view.View) imageView3).setEnabled(false);
            android.widget.ImageView imageView4 = this.o;
            ((android.view.View) imageView4).setEnabled(false);
            android.widget.ImageView imageView5 = this.p;
            ((android.view.View) imageView5).setEnabled(true);
            return;
        }
        W4.r.b(view, false, 1, (Object) null);
        com.google.android.material.progressindicator.LinearProgressIndicator linearProgressIndicator2 = this.i;
        ((com.google.android.material.progressindicator.BaseProgressIndicator) linearProgressIndicator2).hide();
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.j;
        W4.r.c((android.view.View) recyclerView2);
        android.view.ViewGroup viewGroup2 = this.k;
        W4.r.b((android.view.View) viewGroup2, false, 1, (Object) null);
        android.widget.ImageView imageView6 = this.l;
        ((android.view.View) imageView6).setEnabled(true);
        android.widget.ImageView imageView7 = this.m;
        ((android.view.View) imageView7).setEnabled(false);
        android.widget.ImageView imageView8 = this.n;
        ((android.view.View) imageView8).setEnabled(false);
        android.widget.ImageView imageView9 = this.o;
        ((android.view.View) imageView9).setEnabled(false);
        android.widget.ImageView imageView10 = this.p;
        ((android.view.View) imageView10).setEnabled(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.view.ConstructIEII constructIEII = (com.adguard.android.ui.view.ConstructIEII) object;
        this.a(constructIEII);
        e7.E item = e7.E.a;
        return item;
    }
}
