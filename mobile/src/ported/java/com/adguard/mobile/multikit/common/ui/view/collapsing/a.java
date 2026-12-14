package com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingViewOrchestrator.kt */
public final class a {
    public static final com.adguard.mobile.multikit.common.ui.view.collapsing.a a;

    static {
        com.adguard.mobile.multikit.common.ui.view.collapsing.a item = new com.adguard.mobile.multikit.common.ui.view.collapsing.a();
        a = item;
    }

    public a() {}

    public final void a(com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2, java.util.Map expandedViewsStrategies, java.util.Map collapsedViewsStrategies) {
        kotlin.jvm.internal.p.g((Object) expandedViewsStrategies, "expandedViewsStrategies");
        kotlin.jvm.internal.p.g((Object) collapsedViewsStrategies, "collapsedViewsStrategies");
        com.adguard.mobile.multikit.common.ui.view.collapsing.a$d item = new com.adguard.mobile.multikit.common.ui.view.collapsing.a$d(constructLEIT);
        if (constructLEIT == null) {
            if (constructLEIT2 == null) {
                if (collapsingView == null) {
                    if (constructLEIT2 == null) {
                        return;
                    }
                    constructLEIT2.k((android.text.TextWatcher) item);
                    return;
                }
                com.adguard.mobile.multikit.common.ui.view.collapsing.a$c item2 = new com.adguard.mobile.multikit.common.ui.view.collapsing.a$c(constructLEIT, constructLEIT2);
                collapsingView.j((kotlin.jvm.functions.Function2) item2);
                collapsingView.i(collapsedViewsStrategies, expandedViewsStrategies);
                if (constructLEIT2 == null) {
                    return;
                }
                constructLEIT2.k((android.text.TextWatcher) item);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.collapsing.a$b item3 = new com.adguard.mobile.multikit.common.ui.view.collapsing.a$b(constructLEIT2, constructLEIT);
            constructLEIT2.setEndIconClickListener((t7.a) item3);
            if (collapsingView == null) {
                if (constructLEIT2 == null) {
                    return;
                }
                constructLEIT2.k((android.text.TextWatcher) item);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.collapsing.a$c item4 = new com.adguard.mobile.multikit.common.ui.view.collapsing.a$c(constructLEIT, constructLEIT2);
            collapsingView.j((kotlin.jvm.functions.Function2) item4);
            collapsingView.i(collapsedViewsStrategies, expandedViewsStrategies);
            if (constructLEIT2 == null) {
                return;
            }
            constructLEIT2.k((android.text.TextWatcher) item);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.collapsing.a$a item5 = new com.adguard.mobile.multikit.common.ui.view.collapsing.a$a(constructLEIT, constructLEIT2);
        constructLEIT.setEndIconClickListener((t7.a) item5);
        if (constructLEIT2 == null) {
            if (collapsingView == null) {
                if (constructLEIT2 == null) {
                    return;
                }
                constructLEIT2.k((android.text.TextWatcher) item);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.collapsing.a$c item6 = new com.adguard.mobile.multikit.common.ui.view.collapsing.a$c(constructLEIT, constructLEIT2);
            collapsingView.j((kotlin.jvm.functions.Function2) item6);
            collapsingView.i(collapsedViewsStrategies, expandedViewsStrategies);
            if (constructLEIT2 == null) {
                return;
            }
            constructLEIT2.k((android.text.TextWatcher) item);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.collapsing.a$b item7 = new com.adguard.mobile.multikit.common.ui.view.collapsing.a$b(constructLEIT2, constructLEIT);
        constructLEIT2.setEndIconClickListener((t7.a) item7);
        if (collapsingView == null) {
            if (constructLEIT2 == null) {
                return;
            }
            constructLEIT2.k((android.text.TextWatcher) item);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.collapsing.a$c item8 = new com.adguard.mobile.multikit.common.ui.view.collapsing.a$c(constructLEIT, constructLEIT2);
        collapsingView.j((kotlin.jvm.functions.Function2) item8);
        collapsingView.i(collapsedViewsStrategies, expandedViewsStrategies);
        if (constructLEIT2 == null) {
            return;
        }
        constructLEIT2.k((android.text.TextWatcher) item);
    }

    public final void b(android.text.Editable editable, android.text.Editable editable2) {
        if (editable != null) {
            int value = android.text.Selection.getSelectionEnd((CharSequence) editable2);
            if (value < 0) {
                return;
            }
            int value2 = ((CharSequence) editable).length();
            int value3 = z7.l.f(value, value2);
            android.text.Selection.setSelection((android.text.Spannable) editable, value3);
            return;
        }
    }
}
