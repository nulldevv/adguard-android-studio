package androidx.navigation;

/** NavGraph.kt */
public final class NavGraphKt {
    private NavGraphKt() {}

    public static final boolean contains(androidx.navigation.NavGraph navGraph, int value) {
        kotlin.jvm.internal.p.f((Object) navGraph, "<this>");
        androidx.navigation.NavDestination navDestination = navGraph.findNode(value);
        if (navDestination == null) {
            return false;
        }
        return true;
    }

    public static final boolean contains(androidx.navigation.NavGraph navGraph, String route) {
        kotlin.jvm.internal.p.f((Object) navGraph, "<this>");
        kotlin.jvm.internal.p.f((Object) route, "route");
        androidx.navigation.NavDestination navDestination = navGraph.findNode(route);
        if (navDestination == null) {
            return false;
        }
        return true;
    }

    public static final androidx.navigation.NavDestination get(androidx.navigation.NavGraph navGraph, int value) {
        kotlin.jvm.internal.p.f((Object) navGraph, "<this>");
        androidx.navigation.NavDestination navDestination = navGraph.findNode(value);
        if (navDestination == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No destination for ");
            stringBuilder.append(value);
            stringBuilder.append(" was found in ");
            stringBuilder.append((Object) navGraph);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return navDestination;
    }

    public static final androidx.navigation.NavDestination get(androidx.navigation.NavGraph navGraph, String route) {
        kotlin.jvm.internal.p.f((Object) navGraph, "<this>");
        kotlin.jvm.internal.p.f((Object) route, "route");
        androidx.navigation.NavDestination navDestination = navGraph.findNode(route);
        if (navDestination == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No destination for ");
            stringBuilder.append(route);
            stringBuilder.append(" was found in ");
            stringBuilder.append((Object) navGraph);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return navDestination;
    }

    public static final void minusAssign(androidx.navigation.NavGraph navGraph, androidx.navigation.NavDestination node) {
        kotlin.jvm.internal.p.f((Object) navGraph, "<this>");
        kotlin.jvm.internal.p.f((Object) node, "node");
        navGraph.remove(node);
    }

    public static final void plusAssign(androidx.navigation.NavGraph navGraph, androidx.navigation.NavDestination node) {
        kotlin.jvm.internal.p.f((Object) navGraph, "<this>");
        kotlin.jvm.internal.p.f((Object) node, "node");
        navGraph.addDestination(node);
    }

    public static final void plusAssign(androidx.navigation.NavGraph navGraph, androidx.navigation.NavGraph other) {
        kotlin.jvm.internal.p.f((Object) navGraph, "<this>");
        kotlin.jvm.internal.p.f((Object) other, "other");
        navGraph.addAll(other);
    }
}
