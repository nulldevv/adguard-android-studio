package com.adguard.mobile.multikit.common.ui.stories;

/** DefaultStoriesPlayer.kt */
public final class a$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.stories.a e;
    public final long i;
    public final com.adguard.mobile.multikit.common.ui.stories.c j;

    public a$d(com.adguard.mobile.multikit.common.ui.stories.a item, long value, com.adguard.mobile.multikit.common.ui.stories.c item2) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.stories.a item = this.e;
        long value = com.adguard.mobile.multikit.common.ui.stories.a.p(item);
        long value2 = this.i;
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.stories.a item2 = this.e;
        com.adguard.mobile.multikit.common.ui.stories.c item3 = com.adguard.mobile.multikit.common.ui.stories.a.o(item2);
        com.adguard.mobile.multikit.common.ui.stories.c item4 = this.j;
        boolean flag = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
        if (!flag) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.stories.a item5 = this.e;
        com.adguard.mobile.multikit.common.ui.stories.a.t(item5);
    }
}
