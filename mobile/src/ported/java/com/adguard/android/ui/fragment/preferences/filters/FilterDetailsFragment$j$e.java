package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$j$e extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;
    public final C5.b i;
    public final com.adguard.android.model.filter.FilterGroup j;

    public FilterDetailsFragment$j$e(t7.a item, C5.b item2, com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = filterGroup;
    }

    public final Boolean invokeTyped() {
        t7.a item = this.e;
        Object object = item.invoke();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        if (flag) {
            return Boolean.valueOf(false);
        }
        C5.b item3 = this.i;
        Object object2 = item3.a();
        I2.x$a item4 = (I2.x$a) object2;
        if (item4 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = item4.j();
        if (flag2) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.management.filtering.a$b item5 = com.adguard.android.management.filtering.a.b;
        java.util.List list = item5.g();
        com.adguard.android.model.filter.FilterGroup filterGroup = this.j;
        boolean flag3 = list.contains((Object) filterGroup);
        if (!flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
