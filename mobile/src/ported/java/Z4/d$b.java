package Z4;

/** BottomNavigationFragmentActivity.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Z4.d e;

    public d$b(Z4.d item) {
        super(1);
        this.e = item;
    }

    public final void a(com.google.android.material.bottomnavigation.BottomNavigationView it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Z4.d item = this.e;
        u4.b item2 = item.a0();
        if (item2 == null) {
            Z4.d item3 = this.e;
            android.view.View view = item3.Z();
            Z4.d item4 = this.e;
            com.google.android.material.bottomnavigation.BottomNavigationView bottomNavigationView = item4.Y();
            Z4.d item5 = this.e;
            u4.a item6 = Z4.d.X(item5);
            u4.b item7 = new u4.b(view, bottomNavigationView, item6);
            Z4.d item8 = this.e;
            androidx.navigation.NavController navController = ((Z4.l) item8).K();
            if (navController == null) {
                item3.f0(item7);
                return;
            }
            navController.addOnDestinationChangedListener((androidx.navigation.NavController$OnDestinationChangedListener) item7);
            item3.f0(item7);
            return;
        }
        Z4.d item9 = this.e;
        androidx.navigation.NavController navController2 = ((Z4.l) item9).K();
        if (navController2 == null) {
            Z4.d item10 = this.e;
            android.view.View view2 = item10.Z();
            Z4.d item11 = this.e;
            com.google.android.material.bottomnavigation.BottomNavigationView bottomNavigationView2 = item11.Y();
            Z4.d item12 = this.e;
            u4.a item13 = Z4.d.X(item12);
            u4.b item14 = new u4.b(view2, bottomNavigationView2, item13);
            Z4.d item15 = this.e;
            androidx.navigation.NavController navController3 = ((Z4.l) item15).K();
            if (navController3 == null) {
                item10.f0(item14);
                return;
            }
            navController3.addOnDestinationChangedListener((androidx.navigation.NavController$OnDestinationChangedListener) item14);
            item10.f0(item14);
            return;
        }
        navController2.removeOnDestinationChangedListener((androidx.navigation.NavController$OnDestinationChangedListener) item2);
        Z4.d item16 = this.e;
        android.view.View view3 = item16.Z();
        Z4.d item17 = this.e;
        com.google.android.material.bottomnavigation.BottomNavigationView bottomNavigationView3 = item17.Y();
        Z4.d item18 = this.e;
        u4.a item19 = Z4.d.X(item18);
        u4.b item20 = new u4.b(view3, bottomNavigationView3, item19);
        Z4.d item21 = this.e;
        androidx.navigation.NavController navController4 = ((Z4.l) item21).K();
        if (navController4 == null) {
            item16.f0(item20);
            return;
        }
        navController4.addOnDestinationChangedListener((androidx.navigation.NavController$OnDestinationChangedListener) item20);
        item16.f0(item20);
    }

    public Object invoke(Object object) {
        com.google.android.material.bottomnavigation.BottomNavigationView bottomNavigationView = (com.google.android.material.bottomnavigation.BottomNavigationView) object;
        this.a(bottomNavigationView);
        e7.E item = e7.E.a;
        return item;
    }
}
