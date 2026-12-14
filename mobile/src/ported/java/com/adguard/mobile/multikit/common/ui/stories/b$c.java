package com.adguard.mobile.multikit.common.ui.stories;

/** StoryGroupFragment.kt */
public final class b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.stories.b e;
    public final c5.h i;

    public b$c(com.adguard.mobile.multikit.common.ui.stories.b item, c5.h item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(e5.e item) {
        com.adguard.mobile.multikit.common.ui.stories.b item2 = this.e;
        com.adguard.mobile.multikit.common.ui.stories.StoryProgressView storyProgressView = com.adguard.mobile.multikit.common.ui.stories.b.C(item2);
        if (storyProgressView == null) {
            com.adguard.mobile.multikit.common.ui.stories.b item3 = this.e;
            c5.h item4 = this.i;
            androidx.lifecycle.LiveData liveData = item4.a();
            Object object = liveData.getValue();
            e5.c item5 = (e5.c) object;
            com.adguard.mobile.multikit.common.ui.stories.b.D(item3, item5);
            return;
        }
        java.util.List list = item.a();
        com.adguard.mobile.multikit.common.ui.stories.b item6 = this.e;
        int value = com.adguard.mobile.multikit.common.ui.stories.b.z(item6);
        Object object2 = f7.q.o0(list, value);
        e5.a item7 = (e5.a) object2;
        if (item7 == null) {
            storyProgressView.setSegmentsCount(0);
            com.adguard.mobile.multikit.common.ui.stories.b item8 = this.e;
            c5.h item9 = this.i;
            androidx.lifecycle.LiveData liveData2 = item9.a();
            Object object3 = liveData2.getValue();
            e5.c item10 = (e5.c) object3;
            com.adguard.mobile.multikit.common.ui.stories.b.D(item8, item10);
            return;
        }
        java.util.List list2 = item7.a();
        if (list2 == null) {
            storyProgressView.setSegmentsCount(0);
            com.adguard.mobile.multikit.common.ui.stories.b item11 = this.e;
            c5.h item12 = this.i;
            androidx.lifecycle.LiveData liveData3 = item12.a();
            Object object4 = liveData3.getValue();
            e5.c item13 = (e5.c) object4;
            com.adguard.mobile.multikit.common.ui.stories.b.D(item11, item13);
            return;
        }
        int value2 = list2.size();
        storyProgressView.setSegmentsCount(value2);
        com.adguard.mobile.multikit.common.ui.stories.b item14 = this.e;
        c5.h item15 = this.i;
        androidx.lifecycle.LiveData liveData4 = item15.a();
        Object object5 = liveData4.getValue();
        e5.c item16 = (e5.c) object5;
        com.adguard.mobile.multikit.common.ui.stories.b.D(item14, item16);
    }

    public Object invoke(Object object) {
        e5.e item = (e5.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
