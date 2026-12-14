package com.adguard.mobile.multikit.common.ui.stories;

/** DefaultStoriesPlayer.kt */
public final class a$a extends kotlin.jvm.internal.r implements t7.a {
    public final long e;
    public final com.adguard.mobile.multikit.common.ui.stories.a i;

    public a$a(long value, com.adguard.mobile.multikit.common.ui.stories.a item) {
        super(0);
        this.e = value;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        long value = this.e;
        com.adguard.mobile.multikit.common.ui.stories.a item = this.i;
        long value2 = com.adguard.mobile.multikit.common.ui.stories.a.s(item);
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.stories.a item2 = this.i;
        boolean flag = com.adguard.mobile.multikit.common.ui.stories.a.r(item2);
        if (!flag) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.stories.a item3 = this.i;
        com.adguard.mobile.multikit.common.ui.stories.c item4 = com.adguard.mobile.multikit.common.ui.stories.a.o(item3);
        com.adguard.mobile.multikit.common.ui.stories.c$a item5 = com.adguard.mobile.multikit.common.ui.stories.c$a.a;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
        if (!flag2) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.stories.a item6 = this.i;
        com.adguard.mobile.multikit.common.ui.stories.a.v(item6, 0L);
        com.adguard.mobile.multikit.common.ui.stories.a item7 = this.i;
        com.adguard.mobile.multikit.common.ui.stories.a.w(item7, false);
        com.adguard.mobile.multikit.common.ui.stories.a item8 = this.i;
        item8.next();
    }
}
