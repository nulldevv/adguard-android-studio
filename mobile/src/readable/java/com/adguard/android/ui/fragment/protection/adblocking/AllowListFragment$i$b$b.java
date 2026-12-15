package com.adguard.android.ui.fragment.protection.adblocking;

import C5.a;
import N4.S;
import N8.o;
import com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** AllowListFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"},
    d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class AllowListFragment$i$b$b extends r implements Function2 {
    public static final AllowListFragment$i$b$b e = new AllowListFragment$i$b$b();

    public AllowListFragment$i$b$b() {
        super(2);
    }

    public final Boolean a(S value, String it) {
        p.g(value, "$this$filterWithNormalizedQuery");
        p.g(it, "it");
        AllowListFragment$b value2;
        if (value instanceof AllowListFragment$b) {
            value2 = (AllowListFragment$b)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            a value3 = value2.k();
            if (value3 != null) {
                String text = (String)value3.a();
                if (text != null) {
                    boolean flag = o.N(text, it, true);
                    return flag;
                }
            }
        }

        boolean flag2 = false;
        return flag2;
    }

    public Object invoke(Object value, Object value2) {
        return this.a((S)value, (String)value2);
    }
}
