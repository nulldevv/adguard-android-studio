package com.adguard.android.ui.fragment.protection.dns;

import C5.b;
import kotlin.jvm.internal.r;
import t7.a;

/** DnsCustomServerDetailsFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"},
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class DnsCustomServerDetailsFragment$m extends r implements a {
    public final b e;

    public DnsCustomServerDetailsFragment$m(b value) {
        super(0);
        this.e = value;
    }

    public final Boolean invoke() {
        L2.b$b value = (L2.b$b)this.e.a();
        Object value2 = value;
        if (value == null) {
            value2 = Boolean.FALSE;
        }

        boolean flag = value2 instanceof L2.b$b$b;
        boolean flag2 = false;
        boolean flag3 = flag2;
        if (flag) {
            flag3 = flag2;
            if (!((L2.b$b$b)value2).a()) {
                flag3 = true;
            }
        }

        return flag3;
    }

}
