package com.adguard.android.ui.activity;

/** NotificationWebsiteRedirectionActivity.kt */
public final class NotificationWebsiteRedirectionActivity extends Q3.d {
    public static final com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$a s;
    public static final F2.a t;
    public final R1.f q;
    public final m6.g r;

    static {
        com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$a item = new com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$a((kotlin.jvm.internal.h) null);
        s = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        t = item4;
    }

    public NotificationWebsiteRedirectionActivity() {
        super();
        R1.f item = new R1.f(false, false, false, 6, (kotlin.jvm.internal.h) null);
        this.q = item;
        y2.d item2 = y2.d.a;
        com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$b item3 = new com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$b((String) null);
        m6.g item4 = m6.h.a((B6.a) item3);
        this.r = item4;
    }

    public final q.b A() {
        m6.g item = this.r;
        Object object = item.getValue();
        return (q.b) object;
    }

    public R1.f B() {
        return this.q;
    }

    public void k(android.os.Bundle bundle) {
        super.k(bundle);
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
                F2.a item = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
                item.debug("No url passed");
                this.finish();
                return;
            }
            F2.a item2 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Redirecting user to the website ");
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            item2.debug(text2);
            c4.f item3 = c4.f.a;
            c4.f.m(item3, (android.content.Context) this, text, (android.view.View) null, false, 12, (Object) null);
            if (text != null) {
                this.finish();
                return;
            }
            F2.a item4 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
            item4.debug("No url passed");
            this.finish();
            return;
        }
        q.b item5 = this.A();
        item5.m1(array);
        android.content.Intent intent3 = this.getIntent();
        String text3 = intent3.getStringExtra("url");
        if (text3 == null) {
            if (0 != 0) {
                this.finish();
                return;
            }
            F2.a item6 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
            item6.debug("No url passed");
            this.finish();
            return;
        }
        F2.a item7 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Redirecting user to the website ");
        stringBuilder2.append(text3);
        String text4 = stringBuilder2.toString();
        item7.debug(text4);
        c4.f item8 = c4.f.a;
        c4.f.m(item8, (android.content.Context) this, text3, (android.view.View) null, false, 12, (Object) null);
        if (text3 != null) {
            this.finish();
            return;
        }
        F2.a item9 = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.t;
        item9.debug("No url passed");
        this.finish();
    }

    public Q3.f z() {
        R1.f item = this.B();
        return item;
    }
}
