package com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final String j;
    public final V2.l$j k;
    public final long l;
    public final boolean m;
    public final boolean n;

    public RecentActivityFragment$b$c(String text, String text2, String text3, V2.l$j item, long value, boolean flag, boolean flag2) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = text3;
        this.k = item;
        this.l = value;
        this.m = flag;
        this.n = flag2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.k();
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = it.n();
        String text4 = this.i;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        String text5 = it.m();
        String text6 = this.j;
        boolean flag3 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
        if (!flag3) {
            return Boolean.valueOf(false);
        }
        V2.l$j item = it.o();
        V2.l$j item2 = this.k;
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        long value = it.l();
        long value2 = this.l;
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        boolean flag4 = it.j();
        boolean flag5 = this.m;
        if (flag4 != flag5) {
            return Boolean.valueOf(false);
        }
        boolean flag6 = it.p();
        boolean flag7 = this.n;
        if (flag6 != flag7) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b item = (com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
