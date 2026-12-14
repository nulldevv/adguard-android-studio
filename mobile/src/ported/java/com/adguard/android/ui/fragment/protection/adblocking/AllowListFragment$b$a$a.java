package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final kotlin.jvm.functions.Function2 i;
    public final C5.a j;

    public AllowListFragment$b$a$a(C5.a item, kotlin.jvm.functions.Function2 function2, C5.a item2) {
        super(1);
        this.e = item;
        this.i = function2;
        this.j = item2;
    }

    public final void a(boolean flag) {
        C5.a item = this.e;
        Boolean item2 = Boolean.valueOf(flag);
        item.b((Object) item2);
        kotlin.jvm.functions.Function2 function2 = this.i;
        C5.a item3 = this.j;
        Object object = item3.a();
        Boolean item4 = Boolean.valueOf(flag);
        function2.invoke(object, (Object) item4);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
