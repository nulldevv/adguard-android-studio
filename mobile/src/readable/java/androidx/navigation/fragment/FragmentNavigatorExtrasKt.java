package androidx.navigation.fragment;

import android.view.View;
import androidx.navigation.fragment.FragmentNavigator$Extras;
import androidx.navigation.fragment.FragmentNavigator$Extras$Builder;
import e7.n;
import kotlin.jvm.internal.p;

/** FragmentNavigatorExtras.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0006\u001a\u00020\u00052*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"", "Le7/n;", "Landroid/view/View;", "", "sharedElements", "Landroidx/navigation/fragment/FragmentNavigator$Extras;", "FragmentNavigatorExtras", "([Le7/n;)Landroidx/navigation/fragment/FragmentNavigator$Extras;", "navigation-fragment_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class FragmentNavigatorExtrasKt {
    private FragmentNavigatorExtrasKt() {}

    public static final FragmentNavigator$Extras FragmentNavigatorExtras(n... sharedElements) {
        p.g(sharedElements, "sharedElements");
        FragmentNavigator$Extras$Builder builder = new FragmentNavigator$Extras$Builder();

        for (Object elementOfvar3 : sharedElements) {
            n value = (n) elementOfvar3;
            builder.addSharedElement((View)value.a(), (String)value.b());
        }

        return builder.build();
    }
}
