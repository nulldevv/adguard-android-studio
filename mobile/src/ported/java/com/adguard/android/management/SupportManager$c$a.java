package com.adguard.android.management;

/** SupportManager.kt */
public final class SupportManager$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.management.SupportManager e;
    public final String i;
    public final com.adguard.android.management.SupportManager$FeedbackType j;
    public final String k;
    public final java.io.File l;

    public SupportManager$c$a(com.adguard.android.management.SupportManager supportManager, String text, com.adguard.android.management.SupportManager$FeedbackType feedbackType, String text2, java.io.File file) {
        super(1);
        this.e = supportManager;
        this.i = text;
        this.j = feedbackType;
        this.k = text2;
        this.l = file;
    }

    public final void a(Q3.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$post");
        com.adguard.android.management.SupportManager supportManager = this.e;
        D1.h item2 = com.adguard.android.management.SupportManager.e(supportManager);
        String text = item2.Y();
        item.e(text);
        com.adguard.android.management.SupportManager supportManager2 = this.e;
        a1.a item3 = com.adguard.android.management.SupportManager.h(supportManager2);
        String text2 = item3.I4();
        item.g("applicationId", text2);
        com.adguard.android.management.SupportManager supportManager3 = this.e;
        D1.a item4 = com.adguard.android.management.SupportManager.b(supportManager3);
        String text3 = item4.c();
        item.g("version", text3);
        String text4 = this.i;
        item.g("email", text4);
        com.adguard.android.management.SupportManager supportManager4 = this.e;
        F5.f item5 = com.adguard.android.management.SupportManager.f(supportManager4);
        F5.e item6 = item5.a();
        String text5 = item6.c();
        item.g("language", text5);
        com.adguard.android.management.SupportManager$FeedbackType feedbackType = this.j;
        String text6 = feedbackType.getType();
        item.g("subject", text6);
        String text7 = this.k;
        item.g("description", text7);
        java.io.File file = this.l;
        if (file == null) {
            item.d();
            return;
        }
        String text8 = file.getName();
        kotlin.jvm.internal.p.f((Object) text8, "getName(...)");
        String text9 = file.getAbsolutePath();
        kotlin.jvm.internal.p.f((Object) text9, "getAbsolutePath(...)");
        item.f("app_logs", text8, text9);
        item.d();
    }

    public Object invoke(Object object) {
        Q3.h item = (Q3.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
