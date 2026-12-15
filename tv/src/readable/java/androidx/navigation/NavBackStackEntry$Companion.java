package androidx.navigation;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle$State;
import java.util.UUID;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** NavBackStackEntry.kt */
@kotlin.Metadata(
    d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0007\u00a8\u0006\u0012"},
    d2 = {"Landroidx/navigation/NavBackStackEntry$Companion;", "", "()V", "create", "Landroidx/navigation/NavBackStackEntry;", "context", "Landroid/content/Context;", "destination", "Landroidx/navigation/NavDestination;", "arguments", "Landroid/os/Bundle;", "hostLifecycleState", "Landroidx/lifecycle/Lifecycle$State;", "viewModelStoreProvider", "Landroidx/navigation/NavViewModelStoreProvider;", "id", "", "savedState", "navigation-common_release"},
    k = 1,
    mv = {1, 8, 0},
    xi = 48
)
public final class NavBackStackEntry$Companion {
    private NavBackStackEntry$Companion() {
    }

    public NavBackStackEntry$Companion(h value) {
        this();
    }

    public static NavBackStackEntry create$default(
        NavBackStackEntry$Companion var0,
        Context var1,
        NavDestination var2,
        Bundle var3,
        Lifecycle$State var4,
        NavViewModelStoreProvider var5,
        String var6,
        Bundle var7,
        int var8,
        Object var9
    ) {
        if ((var8 & 4) != 0) {
            var3 = null;
        }

        if ((var8 & 8) != 0) {
            var4 = Lifecycle$State.CREATED;
        }

        if ((var8 & 16) != 0) {
            var5 = null;
        }

        if ((var8 & 32) != 0) {
            var6 = UUID.randomUUID().toString();
            p.e(var6, "randomUUID().toString()");
        }

        if ((var8 & 64) != 0) {
            var7 = null;
        }

        return var0.create(var1, var2, var3, var4, var5, var6, var7);
    }

    public final NavBackStackEntry create(Context context, NavDestination destination, Bundle arguments, Lifecycle$State hostLifecycleState, NavViewModelStoreProvider viewModelStoreProvider, String id, Bundle savedState) {
        p.f(destination, "destination");
        p.f(hostLifecycleState, "hostLifecycleState");
        p.f(id, "id");
        return new NavBackStackEntry(context, destination, arguments, hostLifecycleState, viewModelStoreProvider, id, savedState, null);
    }
}
