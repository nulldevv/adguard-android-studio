package com.adguard.android.ui.fragment.assistant;
import t7.o;
import t1.c;
import e7.E;
import e.l;
import Q1.i;
import N4.e0$a;
import N4.P$b;
import I2.m;

/** AssistantWebsiteActionsFragment.kt */
public final class AssistantWebsiteActionsFragment$f$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment e;
    public final String i;
    public final c j;
    public final long k;

    public AssistantWebsiteActionsFragment$f$a(com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String text, c item, long value) {
        super(3);
        this.e = assistantWebsiteActionsFragment;
        this.i = text;
        this.j = item;
        this.k = value;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.e;
        m item3 = com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment.y(assistantWebsiteActionsFragment);
        String text = this.i;
        c item4 = this.j;
        com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$f$a$a item5 = new com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$f$a$a(view);
        item3.E(text, item4, (kotlin.jvm.functions.Function1) item5);
        String text2 = this.i;
        view.setMiddleTitle(text2);
        com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment assistantWebsiteActionsFragment2 = this.e;
        int value = l.m3;
        long value2 = this.k;
        String text3 = ((i) assistantWebsiteActionsFragment2).x(value2);
        Object[] array = new Object[] {text3};
        String text4 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) assistantWebsiteActionsFragment2, value, array, (String) null, 4, (Object) null);
        view.setMiddleSummary(text4);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructITI, item2);
        E item3 = E.a;
        return item3;
    }
}
