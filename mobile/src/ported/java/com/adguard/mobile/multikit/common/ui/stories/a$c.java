package com.adguard.mobile.multikit.common.ui.stories;

/** DefaultStoriesPlayer.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.stories.a e;
    public final Object i;

    public a$c(com.adguard.mobile.multikit.common.ui.stories.a item, Object object) {
        super(1);
        this.e = item;
        this.i = object;
    }

    public final void a(e5.e content) {
        kotlin.jvm.internal.p.g((Object) content, "content");
        com.adguard.mobile.multikit.common.ui.stories.a item = this.e;
        Object object = this.i;
        com.adguard.mobile.multikit.common.ui.stories.a.u(item, object, content);
    }

    public Object invoke(Object object) {
        e5.e item = (e5.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
