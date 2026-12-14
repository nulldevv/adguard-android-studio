package com.adguard.mobile.multikit.common.ui.stories;

/** StoryViewerFragment.kt */
public final class StoryViewerFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment e;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer i;
    public final kotlin.jvm.internal.D j;

    public StoryViewerFragment$f(com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer, kotlin.jvm.internal.D item) {
        super(1);
        this.e = storyViewerFragment;
        this.i = storiesPagerContainer;
        this.j = item;
    }

    public final void a(e5.c item) {
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.e;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.i;
        if (storiesPagerContainer == storiesPagerContainer2) {
            com.adguard.mobile.multikit.common.ui.stories.c item2 = item.b();
            com.adguard.mobile.multikit.common.ui.stories.c$b item3 = com.adguard.mobile.multikit.common.ui.stories.c$b.a;
            boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
            if (!flag) {
                c5.p item4 = item.a();
                if (item4 == null) {
                    return;
                }
                com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment2 = this.e;
                com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.B(storyViewerFragment2, item4);
                return;
            }
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment3 = this.e;
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer3 = this.i;
            kotlin.jvm.internal.D item5 = this.j;
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.x(storyViewerFragment3, storiesPagerContainer3, item5);
            c5.p item6 = item.a();
            if (item6 == null) {
                return;
            }
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment4 = this.e;
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.B(storyViewerFragment4, item6);
            return;
        }
    }

    public Object invoke(Object object) {
        e5.c item = (e5.c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
