package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$j$h extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;
    public final com.adguard.android.model.filter.FilterGroup i;

    public FilterDetailsFragment$j$h(t7.a item, com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(0);
        this.e = item;
        this.i = filterGroup;
    }

    public final Boolean invokeTyped() {
        t7.a item = this.e;
        Object object = item.invoke();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        if (!flag) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.management.filtering.a$b item3 = com.adguard.android.management.filtering.a.b;
        java.util.List list = item3.f();
        com.adguard.android.model.filter.FilterGroup filterGroup = this.i;
        boolean flag2 = list.contains((Object) filterGroup);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
