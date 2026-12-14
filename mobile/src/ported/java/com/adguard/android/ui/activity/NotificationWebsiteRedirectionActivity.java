package com.adguard.android.ui.activity;

/** NotificationWebsiteRedirectionActivity.kt */
public final class NotificationWebsiteRedirectionActivity extends T4.d {
    public static final com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$a s;
    public static final C3.a t;
    public final C2.g q;
    public final e7.g r;

    static {
        com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$a item = new com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$a((kotlin.jvm.internal.h) null);
        s = item;
        C3.q item2 = C3.q.a;
        Class type = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        t = item4;
    }

    public NotificationWebsiteRedirectionActivity() {
        super();
        C2.g item = new C2.g(false, false, false, 6, (kotlin.jvm.internal.h) null);
        this.q = item;
        v3.d item2 = v3.d.a;
        com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$b item3 = new com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$b((String) null);
        e7.g item4 = e7.h.b((t7.a) item3);
        this.r = item4;
    }

    public T4.f G() {
        C2.g item = this.J();
        return item;
    }

    public final s.b I() {
        e7.g item = this.r;
        Object object = item.getValue();
        return (s.b) object;
    }

    public C2.g J() {
        return this.q;
    }

    public void r(android.os.Bundle bundle) {
        super.r(bundle);
        android.content.Intent intent = this.getIntent();
        String[] array = intent.getStringArrayExtra("extra_package_name");
        if (array == null) {
            android.content.Intent intent2 = this.getIntent();
            String text = intent2.getStringExtra("url");
            if (text == null) {
                if (0 != 0) {
                    this.finish();
                    return;
                }
                C3.a item = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
                item.debug("No url passed");
                this.finish();
                return;
            }
            C3.a item2 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Redirecting user to the website ");
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            item2.debug(text2);
            g5.k item3 = g5.k.a;
            g5.k.F(item3, (android.content.Context) this, text, (android.view.View) null, false, 12, (Object) null);
            if (text != null) {
                this.finish();
                return;
            }
            C3.a item4 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
            item4.debug("No url passed");
            this.finish();
            return;
        }
        s.b item5 = this.I();
        item5.U7(array);
        android.content.Intent intent3 = this.getIntent();
        String text3 = intent3.getStringExtra("url");
        if (text3 == null) {
            if (0 != 0) {
                this.finish();
                return;
            }
            C3.a item6 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
            item6.debug("No url passed");
            this.finish();
            return;
        }
        C3.a item7 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Redirecting user to the website ");
        stringBuilder2.append(text3);
        String text4 = stringBuilder2.toString();
        item7.debug(text4);
        g5.k item8 = g5.k.a;
        g5.k.F(item8, (android.content.Context) this, text3, (android.view.View) null, false, 12, (Object) null);
        if (text3 != null) {
            this.finish();
            return;
        }
        C3.a item9 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
        item9.debug("No url passed");
        this.finish();
    }
}
