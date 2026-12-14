package com.adguard.mobile.multikit.common.ui.stories;

/** StoryViewerFragment.kt */
public final class StoryViewerFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment e;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer i;
    public final kotlin.jvm.internal.D j;

    public StoryViewerFragment$e(com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer, kotlin.jvm.internal.D item) {
        super(1);
        this.e = storyViewerFragment;
        this.i = storiesPagerContainer;
        this.j = item;
    }

    public final void a(e5.e item) {
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.e;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.i;
        if (storiesPagerContainer == storiesPagerContainer2) {
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment2 = this.e;
            c5.h item2 = storyViewerFragment2.D();
            androidx.lifecycle.LiveData liveData = item2.a();
            Object object = liveData.getValue();
            e5.c item3 = (e5.c) object;
            if (item3 != null) {
                com.adguard.mobile.multikit.common.ui.stories.c item4 = item3.b();
                com.adguard.mobile.multikit.common.ui.stories.c$b item5 = com.adguard.mobile.multikit.common.ui.stories.c$b.a;
                boolean flag = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                if (!flag) {
                    c5.p item6 = item3.a();
                    if (item6 != null) {
                        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment3 = this.e;
                        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.y(storyViewerFragment3);
                        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment4 = this.e;
                        int value = item6.c();
                        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer3 = this.i;
                        android.widget.FrameLayout frameLayout = storiesPagerContainer3.getCurrentPageContainer();
                        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.A(storyViewerFragment4, value, frameLayout);
                        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment5 = this.e;
                        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.B(storyViewerFragment5, item6);
                        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment6 = this.e;
                        c5.h item7 = storyViewerFragment6.D();
                        item7.start();
                        return;
                    }
                    return;
                }
                com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment7 = this.e;
                com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer4 = this.i;
                kotlin.jvm.internal.D item8 = this.j;
                com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.x(storyViewerFragment7, storiesPagerContainer4, item8);
                return;
            }
            return;
        }
    }

    public Object invoke(Object object) {
        e5.e item = (e5.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
