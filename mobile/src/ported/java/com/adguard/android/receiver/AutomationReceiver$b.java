package com.adguard.android.receiver;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/** Background work scheduled by AutomationReceiver. */
public final class AutomationReceiver$b extends kotlin.jvm.internal.r implements t7.a {
    public final Intent e;
    public final Context i;
    public final AutomationReceiver j;

    public AutomationReceiver$b(Intent intent, Context context, AutomationReceiver receiver) {
        super(0);
        this.e = intent;
        this.i = context;
        this.j = receiver;
    }

    @Override
    public Object invoke() {
        invokeTyped();
        return e7.E.a;
    }

    public final void invokeTyped() {
        C3.n log = AutomationReceiver.b();
        Intent intent = e;
        Context context = i;
        if (intent == null || context == null) return;

        try {
            W3.f.a.g(G2.c.a(context));
            AutomationReceiver.b().debug("Receiver got an action " + intent.getAction());
            String action = intent.getAction();
            if (action == null) return;
            kotlin.jvm.internal.p.d(action);

            Bundle extras = intent.getExtras();
            Object value = extras == null ? null : extras.get("password");
            String password;
            if (value instanceof String) {
                password = (String) value;
            } else if (value instanceof Integer) {
                password = String.valueOf(((Number) value).intValue());
            } else {
                AutomationReceiver.b().n("No password extra specified in intent");
                return;
            }

            boolean quiet = intent.getBooleanExtra("quiet", false);
            m.b handler = AutomationReceiver.a(j);
            Bundle args = intent.getExtras();
            n.a parameters = null;
            if (args != null) {
                kotlin.jvm.internal.p.d(args);
                parameters = new n.a(args);
            }
            handler.Z3(action, password, quiet, parameters);
        } catch (Throwable failure) {
            log.error("Error occurred while method running safe", failure);
        }
    }
}
