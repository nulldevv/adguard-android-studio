package com.adguard.android.ui.preferences.catalog.flows;

/** FileExportFlow.kt */
public final class FileExportFlow {
    public final androidx.fragment.app.Fragment a;
    public final p2.b b;
    public final e7.g c;
    public final e7.g d;
    public final androidx.activity.result.ActivityResultLauncher e;
    public b5.b f;
    public boolean g;
    public com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d h;
    public final java.util.ArrayList i;

    public FileExportFlow(androidx.fragment.app.Fragment fragment, p2.b kind) {
        kotlin.jvm.internal.p.g((Object) fragment, "fragment");
        kotlin.jvm.internal.p.g((Object) kind, "kind");
        this.a = fragment;
        this.b = kind;
        v3.d item = v3.d.a;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$i item2 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$i((String) null);
        e7.g item3 = e7.h.b((t7.a) item2);
        this.c = item3;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$j item4 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$j((String) null);
        e7.g item5 = e7.h.b((t7.a) item4);
        this.d = item5;
        androidx.activity.result.contract.ActivityResultContracts$CreateDocument createDocument = new androidx.activity.result.contract.ActivityResultContracts$CreateDocument("*/*");
        p2.a item6 = new p2.a(this);
        androidx.activity.result.ActivityResultLauncher activityResultLauncher = fragment.registerForActivityResult((androidx.activity.result.contract.ActivityResultContract) createDocument, (androidx.activity.result.ActivityResultCallback) item6);
        kotlin.jvm.internal.p.f((Object) activityResultLauncher, "registerForActivityResult(...)");
        this.e = activityResultLauncher;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.i = arrayList;
        m3.e item7 = this.m();
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$a item8 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$a((Object) this);
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$b item9 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$b((Object) this);
        java.util.List list = kind.k(item7, (kotlin.jvm.functions.Function1) item8, (t7.o) item9);
        f7.q.C((java.util.Collection) arrayList, (Iterable) list);
        androidx.lifecycle.LiveData liveData = fragment.getViewLifecycleOwnerLiveData();
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$c item10 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$c(this);
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$e item11 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$e((kotlin.jvm.functions.Function1) item10);
        liveData.observe((androidx.lifecycle.LifecycleOwner) fragment, (androidx.lifecycle.Observer) item11);
        androidx.lifecycle.Lifecycle lifecycle = fragment.getLifecycle();
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$4 item12 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$4(this);
        lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) item12);
    }

    public static void a(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow, android.net.Uri uri) {
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.s(fileExportFlow, uri);
    }

    public static final void b(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        fileExportFlow.l();
    }

    public static final m3.e c(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        return fileExportFlow.m();
    }

    public static final androidx.fragment.app.Fragment d(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        return fileExportFlow.a;
    }

    public static final p2.b e(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        return fileExportFlow.b;
    }

    public static final com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d f(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        return fileExportFlow.h;
    }

    public static final java.util.ArrayList g(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        return fileExportFlow.i;
    }

    public static final void h(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow, int value) {
        fileExportFlow.o(value);
    }

    public static final void i(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow, boolean flag, String text, android.net.Uri uri) {
        fileExportFlow.p(flag, text, uri);
    }

    public static final void j(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow, com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d item) {
        fileExportFlow.h = item;
    }

    public static final void k(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow, boolean flag, String text, android.net.Uri uri) {
        fileExportFlow.t(flag, text, uri);
    }

    public static final void s(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow, android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) fileExportFlow, "this$0");
        fileExportFlow.r(uri);
    }

    public final void l() {
        b5.b item = this.f;
        if (item == null) {
            this.f = null;
            p2.b item2 = this.b;
            boolean flag = item2.d();
            if (!flag) {
                return;
            }
            androidx.fragment.app.Fragment fragment = this.a;
            android.view.View view = fragment.getView();
            if (view != null) {
                view.setEnabled(true);
                return;
            }
            return;
        }
        ((b5.c) item).a();
        this.f = null;
        p2.b item3 = this.b;
        boolean flag2 = item3.d();
        if (!flag2) {
            return;
        }
        androidx.fragment.app.Fragment fragment2 = this.a;
        android.view.View view2 = fragment2.getView();
        if (view2 != null) {
            view2.setEnabled(true);
            return;
        }
    }

    public final m3.e m() {
        e7.g item = this.c;
        Object object = item.getValue();
        return (m3.e) object;
    }

    public final q0.a n() {
        e7.g item = this.d;
        Object object = item.getValue();
        return (q0.a) object;
    }

    public final void o(int value) {
        if (value < 0) {
            this.l();
            return;
        }
        if (value >= 100) {
            this.l();
            return;
        }
        b5.b item = this.f;
        if (item != null) {
            item.f(value);
            return;
        }
        b5.b item2 = this.q(value);
        if (item2 != null) {
            item2.f(value);
            return;
        }
    }

    public final void p(boolean flag, String text, android.net.Uri uri) {
        this.g = false;
        p2.b item = this.b;
        boolean flag2 = item.d();
        if (!flag2) {
            androidx.fragment.app.Fragment fragment = this.a;
            android.view.View view = fragment.getView();
            if (view != null) {
                this.t(flag, text, uri);
                m3.e item2 = this.m();
                p2.b item3 = this.b;
                kotlin.reflect.KClass kClass = item3.g();
                item2.d((Object) kClass);
                return;
            }
            com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d item4 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d(flag, text, uri);
            this.h = item4;
            m3.e item5 = this.m();
            p2.b item6 = this.b;
            kotlin.reflect.KClass kClass2 = item6.g();
            item5.d((Object) kClass2);
            return;
        }
        androidx.fragment.app.Fragment fragment2 = this.a;
        android.view.View view2 = fragment2.getView();
        if (view2 != null) {
            view2.setEnabled(true);
            androidx.fragment.app.Fragment fragment3 = this.a;
            android.view.View view3 = fragment3.getView();
            if (view3 != null) {
                this.t(flag, text, uri);
                m3.e item7 = this.m();
                p2.b item8 = this.b;
                kotlin.reflect.KClass kClass3 = item8.g();
                item7.d((Object) kClass3);
                return;
            }
            com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d item9 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d(flag, text, uri);
            this.h = item9;
            m3.e item10 = this.m();
            p2.b item11 = this.b;
            kotlin.reflect.KClass kClass4 = item11.g();
            item10.d((Object) kClass4);
            return;
        }
        androidx.fragment.app.Fragment fragment4 = this.a;
        android.view.View view4 = fragment4.getView();
        if (view4 != null) {
            this.t(flag, text, uri);
            m3.e item12 = this.m();
            p2.b item13 = this.b;
            kotlin.reflect.KClass kClass5 = item13.g();
            item12.d((Object) kClass5);
            return;
        }
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d item14 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d(flag, text, uri);
        this.h = item14;
        m3.e item15 = this.m();
        p2.b item16 = this.b;
        kotlin.reflect.KClass kClass6 = item16.g();
        item15.d((Object) kClass6);
    }

    public final b5.b q(int value) {
        androidx.fragment.app.Fragment fragment = this.a;
        android.view.View view = fragment.getView();
        if (view == null) {
            return null;
        }
        a5.i item = new a5.i(view);
        p2.b item2 = this.b;
        int value2 = item2.f();
        a5.b item3 = ((a5.b) item).r(value2);
        a5.i item4 = (a5.i) item3;
        b5.c item5 = ((a5.b) item4).j();
        b5.b item6 = (b5.b) item5;
        if (item6 != null) {
            item6.e(value);
            this.f = item6;
            return item6;
        }
        return null;
    }

    public final void r(android.net.Uri uri) {
        androidx.fragment.app.Fragment fragment = this.a;
        android.content.Context context = fragment.getContext();
        if (context != null) {
            if (uri != null) {
                p2.b item = this.b;
                boolean flag = item.d();
                if (!flag) {
                    p2.b item2 = this.b;
                    q0.a item3 = this.n();
                    item2.b(item3, context, uri);
                    return;
                }
                androidx.fragment.app.Fragment fragment2 = this.a;
                android.view.View view = fragment2.getView();
                if (view != null) {
                    view.setEnabled(false);
                    p2.b item4 = this.b;
                    q0.a item5 = this.n();
                    item4.b(item5, context, uri);
                    return;
                }
                p2.b item6 = this.b;
                q0.a item7 = this.n();
                item6.b(item7, context, uri);
                return;
            }
            this.g = false;
            return;
        }
    }

    public final void t(boolean flag, String text, android.net.Uri uri) {
        androidx.fragment.app.Fragment fragment = this.a;
        android.view.View view = fragment.getView();
        if (view != null) {
            if (!flag) {
                a5.h item = new a5.h(view);
                p2.b item2 = this.b;
                int value = item2.e();
                a5.b item3 = ((a5.b) item).r(value);
                a5.h item4 = (a5.h) item3;
                ((a5.b) item4).y();
                return;
            }
            com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$h item5 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$h(uri, this, text, view);
            a5.h item6 = new a5.h(view);
            p2.b item7 = this.b;
            int value2 = item7.c();
            com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$f item8 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$f((t7.a) item5);
            a5.e item9 = ((a5.e) item6).D(value2, (kotlin.jvm.functions.Function1) item8);
            a5.h item10 = (a5.h) item9;
            androidx.fragment.app.Fragment fragment2 = this.a;
            p2.b item11 = this.b;
            int value3 = item11.j();
            Object[] array = new Object[] {text};
            String text2 = com.adguard.mobile.multikit.common.ui.extension.i.e(fragment2, value3, array, (String) null, 4, (Object) null);
            com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$g item12 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$g((t7.a) item5);
            a5.b item13 = ((a5.b) item10).u((CharSequence) text2, (kotlin.jvm.functions.Function1) item12);
            a5.h item14 = (a5.h) item13;
            a5.b item15 = ((a5.b) item14).k(5000);
            a5.h item16 = (a5.h) item15;
            ((a5.b) item16).y();
            return;
        }
    }

    public final void u() {
        boolean flag = this.g;
        if (!flag) {
            this.g = true;
            androidx.activity.result.ActivityResultLauncher activityResultLauncher = this.e;
            p2.b item = this.b;
            q0.a item2 = this.n();
            String text = item.a(item2);
            activityResultLauncher.launch((Object) text);
            return;
        }
    }
}
