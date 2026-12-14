package androidx.navigation.fragment;

/** NavHostFragment.kt */
final class NavHostFragment$navHostController$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.navigation.fragment.NavHostFragment this$0;

    public NavHostFragment$navHostController$2(androidx.navigation.fragment.NavHostFragment navHostFragment) {
        super(0);
        this.this$0 = navHostFragment;
    }

    public static android.os.Bundle a(androidx.navigation.NavHostController navHostController) {
        return androidx.navigation.fragment.NavHostFragment$navHostController$2.invoke$lambda$5$lambda$2(navHostController);
    }

    public static android.os.Bundle b(androidx.navigation.fragment.NavHostFragment navHostFragment) {
        return androidx.navigation.fragment.NavHostFragment$navHostController$2.invoke$lambda$5$lambda$4(navHostFragment);
    }

    private static final android.os.Bundle invoke$lambda$5$lambda$2(androidx.navigation.NavHostController EMPTY) {
        kotlin.jvm.internal.p.g((Object) EMPTY, "$this_apply");
        android.os.Bundle bundle = ((androidx.navigation.NavController) EMPTY).saveState();
        if (bundle != null) {
            return bundle;
        }
        android.os.Bundle bundle2 = android.os.Bundle.EMPTY;
        kotlin.jvm.internal.p.f((Object) bundle2, "EMPTY");
        return bundle2;
    }

    private static final android.os.Bundle invoke$lambda$5$lambda$4(androidx.navigation.fragment.NavHostFragment navHostFragment) {
        kotlin.jvm.internal.p.g((Object) navHostFragment, "this$0");
        int value = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment);
        if (value == 0) {
            android.os.Bundle bundle = android.os.Bundle.EMPTY;
            kotlin.jvm.internal.p.f((Object) bundle, "{\n                    Bu\u2026e.EMPTY\n                }");
            return bundle;
        }
        int value2 = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment);
        Integer integer = Integer.valueOf(value2);
        e7.n item = e7.t.a((Object) "android-support-nav:fragment:graphId", (Object) integer);
        e7.n[] array = new e7.n[] {item};
        android.os.Bundle bundle2 = androidx.core.os.BundleKt.bundleOf(array);
        return bundle2;
    }

    public final androidx.navigation.NavHostController invokeTyped() {
        androidx.navigation.fragment.NavHostFragment navHostFragment = this.this$0;
        android.content.Context context = ((androidx.fragment.app.Fragment) navHostFragment).getContext();
        if (context == null) {
            String text = "NavController cannot be created before the fragment is attached".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        kotlin.jvm.internal.p.f((Object) context, "checkNotNull(context) {\n\u2026nt is attached\"\n        }");
        androidx.navigation.NavHostController navHostController = new androidx.navigation.NavHostController(context);
        androidx.navigation.fragment.NavHostFragment navHostFragment2 = this.this$0;
        navHostController.setLifecycleOwner((androidx.lifecycle.LifecycleOwner) navHostFragment2);
        androidx.lifecycle.ViewModelStore viewModelStore = ((androidx.fragment.app.Fragment) navHostFragment2).getViewModelStore();
        kotlin.jvm.internal.p.f((Object) viewModelStore, "viewModelStore");
        navHostController.setViewModelStore(viewModelStore);
        navHostFragment2.onCreateNavHostController(navHostController);
        androidx.savedstate.SavedStateRegistry savedStateRegistry = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
        android.os.Bundle bundle = savedStateRegistry.consumeRestoredStateForKey("android-support-nav:fragment:navControllerState");
        if (bundle == null) {
            androidx.savedstate.SavedStateRegistry savedStateRegistry2 = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
            androidx.navigation.fragment.e item = new androidx.navigation.fragment.e(navHostController);
            savedStateRegistry2.registerSavedStateProvider("android-support-nav:fragment:navControllerState", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) item);
            androidx.savedstate.SavedStateRegistry savedStateRegistry3 = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
            android.os.Bundle bundle2 = savedStateRegistry3.consumeRestoredStateForKey("android-support-nav:fragment:graphId");
            if (bundle2 == null) {
                androidx.savedstate.SavedStateRegistry savedStateRegistry4 = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
                androidx.navigation.fragment.f item2 = new androidx.navigation.fragment.f(navHostFragment2);
                savedStateRegistry4.registerSavedStateProvider("android-support-nav:fragment:graphId", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) item2);
                int value = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment2);
                if (value == 0) {
                    android.os.Bundle bundle3 = ((androidx.fragment.app.Fragment) navHostFragment2).getArguments();
                    if (bundle3 == null) {
                        if (bundle3 == null) {
                            if (0 == 0) {
                                return navHostController;
                            }
                            ((androidx.navigation.NavController) navHostController).setGraph(0, (android.os.Bundle) null);
                            return navHostController;
                        }
                        android.os.Bundle bundle4 = bundle3.getBundle("android-support-nav:fragment:startDestinationArgs");
                        if (0 == 0) {
                            return navHostController;
                        }
                        ((androidx.navigation.NavController) navHostController).setGraph(0, bundle4);
                        return navHostController;
                    }
                    int value2 = ((android.os.BaseBundle) bundle3).getInt("android-support-nav:fragment:graphId");
                    if (bundle3 == null) {
                        if (value2 == 0) {
                            return navHostController;
                        }
                        ((androidx.navigation.NavController) navHostController).setGraph(value2, (android.os.Bundle) null);
                        return navHostController;
                    }
                    android.os.Bundle bundle5 = bundle3.getBundle("android-support-nav:fragment:startDestinationArgs");
                    if (value2 == 0) {
                        return navHostController;
                    }
                    ((androidx.navigation.NavController) navHostController).setGraph(value2, bundle5);
                    return navHostController;
                }
                int value3 = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment2);
                ((androidx.navigation.NavController) navHostController).setGraph(value3);
                return navHostController;
            }
            int value4 = ((android.os.BaseBundle) bundle2).getInt("android-support-nav:fragment:graphId");
            androidx.navigation.fragment.NavHostFragment.access$setGraphId$p(navHostFragment2, value4);
            androidx.savedstate.SavedStateRegistry savedStateRegistry5 = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
            androidx.navigation.fragment.f item3 = new androidx.navigation.fragment.f(navHostFragment2);
            savedStateRegistry5.registerSavedStateProvider("android-support-nav:fragment:graphId", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) item3);
            int value5 = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment2);
            if (value5 == 0) {
                android.os.Bundle bundle6 = ((androidx.fragment.app.Fragment) navHostFragment2).getArguments();
                if (bundle6 == null) {
                    if (bundle6 == null) {
                        if (0 == 0) {
                            return navHostController;
                        }
                        ((androidx.navigation.NavController) navHostController).setGraph(0, (android.os.Bundle) null);
                        return navHostController;
                    }
                    android.os.Bundle bundle7 = bundle6.getBundle("android-support-nav:fragment:startDestinationArgs");
                    if (0 == 0) {
                        return navHostController;
                    }
                    ((androidx.navigation.NavController) navHostController).setGraph(0, bundle7);
                    return navHostController;
                }
                int value6 = ((android.os.BaseBundle) bundle6).getInt("android-support-nav:fragment:graphId");
                if (bundle6 == null) {
                    if (value6 == 0) {
                        return navHostController;
                    }
                    ((androidx.navigation.NavController) navHostController).setGraph(value6, (android.os.Bundle) null);
                    return navHostController;
                }
                android.os.Bundle bundle8 = bundle6.getBundle("android-support-nav:fragment:startDestinationArgs");
                if (value6 == 0) {
                    return navHostController;
                }
                ((androidx.navigation.NavController) navHostController).setGraph(value6, bundle8);
                return navHostController;
            }
            int value7 = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment2);
            ((androidx.navigation.NavController) navHostController).setGraph(value7);
            return navHostController;
        }
        ((androidx.navigation.NavController) navHostController).restoreState(bundle);
        androidx.savedstate.SavedStateRegistry savedStateRegistry6 = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
        androidx.navigation.fragment.e item4 = new androidx.navigation.fragment.e(navHostController);
        savedStateRegistry6.registerSavedStateProvider("android-support-nav:fragment:navControllerState", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) item4);
        androidx.savedstate.SavedStateRegistry savedStateRegistry7 = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
        android.os.Bundle bundle9 = savedStateRegistry7.consumeRestoredStateForKey("android-support-nav:fragment:graphId");
        if (bundle9 == null) {
            androidx.savedstate.SavedStateRegistry savedStateRegistry8 = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
            androidx.navigation.fragment.f item5 = new androidx.navigation.fragment.f(navHostFragment2);
            savedStateRegistry8.registerSavedStateProvider("android-support-nav:fragment:graphId", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) item5);
            int value8 = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment2);
            if (value8 == 0) {
                android.os.Bundle bundle10 = ((androidx.fragment.app.Fragment) navHostFragment2).getArguments();
                if (bundle10 == null) {
                    if (bundle10 == null) {
                        if (0 == 0) {
                            return navHostController;
                        }
                        ((androidx.navigation.NavController) navHostController).setGraph(0, (android.os.Bundle) null);
                        return navHostController;
                    }
                    android.os.Bundle bundle11 = bundle10.getBundle("android-support-nav:fragment:startDestinationArgs");
                    if (0 == 0) {
                        return navHostController;
                    }
                    ((androidx.navigation.NavController) navHostController).setGraph(0, bundle11);
                    return navHostController;
                }
                int value9 = ((android.os.BaseBundle) bundle10).getInt("android-support-nav:fragment:graphId");
                if (bundle10 == null) {
                    if (value9 == 0) {
                        return navHostController;
                    }
                    ((androidx.navigation.NavController) navHostController).setGraph(value9, (android.os.Bundle) null);
                    return navHostController;
                }
                android.os.Bundle bundle12 = bundle10.getBundle("android-support-nav:fragment:startDestinationArgs");
                if (value9 == 0) {
                    return navHostController;
                }
                ((androidx.navigation.NavController) navHostController).setGraph(value9, bundle12);
                return navHostController;
            }
            int value10 = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment2);
            ((androidx.navigation.NavController) navHostController).setGraph(value10);
            return navHostController;
        }
        int value11 = ((android.os.BaseBundle) bundle9).getInt("android-support-nav:fragment:graphId");
        androidx.navigation.fragment.NavHostFragment.access$setGraphId$p(navHostFragment2, value11);
        androidx.savedstate.SavedStateRegistry savedStateRegistry9 = ((androidx.fragment.app.Fragment) navHostFragment2).getSavedStateRegistry();
        androidx.navigation.fragment.f item6 = new androidx.navigation.fragment.f(navHostFragment2);
        savedStateRegistry9.registerSavedStateProvider("android-support-nav:fragment:graphId", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) item6);
        int value12 = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment2);
        if (value12 == 0) {
            android.os.Bundle bundle13 = ((androidx.fragment.app.Fragment) navHostFragment2).getArguments();
            if (bundle13 == null) {
                if (bundle13 == null) {
                    if (0 == 0) {
                        return navHostController;
                    }
                    ((androidx.navigation.NavController) navHostController).setGraph(0, (android.os.Bundle) null);
                    return navHostController;
                }
                android.os.Bundle bundle14 = bundle13.getBundle("android-support-nav:fragment:startDestinationArgs");
                if (0 == 0) {
                    return navHostController;
                }
                ((androidx.navigation.NavController) navHostController).setGraph(0, bundle14);
                return navHostController;
            }
            int value13 = ((android.os.BaseBundle) bundle13).getInt("android-support-nav:fragment:graphId");
            if (bundle13 == null) {
                if (value13 == 0) {
                    return navHostController;
                }
                ((androidx.navigation.NavController) navHostController).setGraph(value13, (android.os.Bundle) null);
                return navHostController;
            }
            android.os.Bundle bundle15 = bundle13.getBundle("android-support-nav:fragment:startDestinationArgs");
            if (value13 == 0) {
                return navHostController;
            }
            ((androidx.navigation.NavController) navHostController).setGraph(value13, bundle15);
            return navHostController;
        }
        int value14 = androidx.navigation.fragment.NavHostFragment.access$getGraphId$p(navHostFragment2);
        ((androidx.navigation.NavController) navHostController).setGraph(value14);
        return navHostController;
    }

    public Object invoke() {
        androidx.navigation.NavHostController navHostController = this.invokeTyped();
        return navHostController;
    }
}
