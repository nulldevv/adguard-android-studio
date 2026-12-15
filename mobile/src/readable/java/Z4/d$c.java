package Z4;

import W4.h;
import android.view.Menu;
import android.view.MenuItem;
import androidx.navigation.NavController;
import com.adguard.mobile.multikit.common.ui.extension.k;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import u4.b;

/** BottomNavigationFragmentActivity.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "it", "Le7/E;", "a", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class d$c extends r implements Function1 {
    public final d e;
    public final int i;
    public final Integer j;

    public d$c(d value, int number, Integer integer) {
        super(1);
        this.e = value;
        this.i = number;
        this.j = integer;
    }

    public final void a(BottomNavigationView it) {
        p.g(it, "it");
        NavController navController = this.e.K();
        if (navController != null) {
            b value = this.e.a0();
            if (value != null) {
                value.e(navController);
            }
        }

        if (this.e.Y().getMenu().findItem(this.i) != null) {
            int number = this.i;
            Integer integer = this.j;
            if (integer != null && number == integer) {
                this.e.Y().setSelectedItemId(this.i);
            } else {
                NavController navController2 = this.e.K();
                Integer integer2;
                if (navController2 != null) {
                    integer2 = k.b(navController2, this.j, h.a(this.e.Y()));
                } else {
                    integer2 = null;
                }

                Menu menu = this.e.Y().getMenu();
                if (integer2 != null) {
                    number = integer2;
                } else {
                    number = this.i;
                }

                MenuItem menuItem = menu.findItem(number);
                if (menuItem != null) {
                    menuItem.setChecked(true);
                }
            }
        }
    }

    public Object invoke(Object value) {
        this.a((BottomNavigationView)value);
        return E.a;
    }
}
