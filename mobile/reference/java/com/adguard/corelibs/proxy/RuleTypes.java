package com.adguard.corelibs.proxy;

import com.adguard.filter.NativeFilterRule;

/* JADX INFO: loaded from: classes2.dex */
public class RuleTypes {
    public static native NativeFilterRule.RuleType getRuleType(String str);

    public static native boolean isConnectionRule(String str);
}
