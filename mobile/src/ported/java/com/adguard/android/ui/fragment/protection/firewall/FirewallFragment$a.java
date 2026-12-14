package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt */
public abstract class FirewallFragment$a {
    public final int a;

    public FirewallFragment$a(int value) {
        this.a = value;
    }

    public FirewallFragment$a(int value, kotlin.jvm.internal.h item) {
        this(value);
    }

    public final String a(kotlin.jvm.functions.Function1 stringInflater) {
        kotlin.jvm.internal.p.g((Object) stringInflater, "stringInflater");
        int value = this.a;
        Integer integer = Integer.valueOf(value);
        Object object = stringInflater.invoke((Object) integer);
        return (String) object;
    }
}
