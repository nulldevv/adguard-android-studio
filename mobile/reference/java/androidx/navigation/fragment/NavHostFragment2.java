package androidx.navigation.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.core.os.Bundle2;
import androidx.navigation.NavHostController;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p564savedstate.SavedStateRegistry;
import p323e7.Tuples3;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.fragment.NavHostFragment$navHostController$2, reason: use source file name */
/* JADX INFO: compiled from: NavHostFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "Landroidx/navigation/NavHostController;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class NavHostFragment2 extends Lambda implements InterfaceC10177a<NavHostController> {
    final /* synthetic */ NavHostFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavHostFragment2(NavHostFragment navHostFragment) {
        super(0);
        this.this$0 = navHostFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle invoke$lambda$5$lambda$2(NavHostController this_apply) {
        Intrinsics3.m34267g(this_apply, "$this_apply");
        Bundle bundleSaveState = this_apply.saveState();
        if (bundleSaveState != null) {
            return bundleSaveState;
        }
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics3.m34266f(EMPTY, "EMPTY");
        return EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle invoke$lambda$5$lambda$4(NavHostFragment this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (this$0.graphId != 0) {
            return Bundle2.bundleOf(Tuples3.m27680a(NavHostFragment.KEY_GRAPH_ID, Integer.valueOf(this$0.graphId)));
        }
        Bundle bundle = Bundle.EMPTY;
        Intrinsics3.m34266f(bundle, "{\n                    Bu…e.EMPTY\n                }");
        return bundle;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p488t7.InterfaceC10177a
    public final NavHostController invoke() {
        Context context = this.this$0.getContext();
        if (context == null) {
            throw new IllegalStateException("NavController cannot be created before the fragment is attached".toString());
        }
        Intrinsics3.m34266f(context, "checkNotNull(context) {\n…nt is attached\"\n        }");
        final NavHostController navHostController = new NavHostController(context);
        final NavHostFragment navHostFragment = this.this$0;
        navHostController.setLifecycleOwner(navHostFragment);
        ViewModelStore viewModelStore = navHostFragment.getViewModelStore();
        Intrinsics3.m34266f(viewModelStore, "viewModelStore");
        navHostController.setViewModelStore(viewModelStore);
        navHostFragment.onCreateNavHostController(navHostController);
        Bundle bundleConsumeRestoredStateForKey = navHostFragment.getSavedStateRegistry().consumeRestoredStateForKey("android-support-nav:fragment:navControllerState");
        if (bundleConsumeRestoredStateForKey != null) {
            navHostController.restoreState(bundleConsumeRestoredStateForKey);
        }
        navHostFragment.getSavedStateRegistry().registerSavedStateProvider("android-support-nav:fragment:navControllerState", new SavedStateRegistry.SavedStateProvider() { // from class: androidx.navigation.fragment.e
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            public final Bundle saveState() {
                return NavHostFragment2.invoke$lambda$5$lambda$2(navHostController);
            }
        });
        Bundle bundleConsumeRestoredStateForKey2 = navHostFragment.getSavedStateRegistry().consumeRestoredStateForKey(NavHostFragment.KEY_GRAPH_ID);
        if (bundleConsumeRestoredStateForKey2 != null) {
            navHostFragment.graphId = bundleConsumeRestoredStateForKey2.getInt(NavHostFragment.KEY_GRAPH_ID);
        }
        navHostFragment.getSavedStateRegistry().registerSavedStateProvider(NavHostFragment.KEY_GRAPH_ID, new SavedStateRegistry.SavedStateProvider() { // from class: androidx.navigation.fragment.f
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            public final Bundle saveState() {
                return NavHostFragment2.invoke$lambda$5$lambda$4(navHostFragment);
            }
        });
        if (navHostFragment.graphId != 0) {
            navHostController.setGraph(navHostFragment.graphId);
        } else {
            Bundle arguments = navHostFragment.getArguments();
            int i10 = arguments != null ? arguments.getInt(NavHostFragment.KEY_GRAPH_ID) : 0;
            Bundle bundle = arguments != null ? arguments.getBundle(NavHostFragment.KEY_START_DESTINATION_ARGS) : null;
            if (i10 != 0) {
                navHostController.setGraph(i10, bundle);
            }
        }
        return navHostController;
    }
}
