package com.adguard.mobile.multikit.common.ui.stories;

/** StoryViewerFragment.kt */
public final class StoryViewerFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment e;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer i;

    public StoryViewerFragment$d(com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer) {
        super(1);
        this.e = storyViewerFragment;
        this.i = storiesPagerContainer;
    }

    public final void a(d5.a direction) {
        kotlin.jvm.internal.p.g((Object) direction, "direction");
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.e;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.i;
        if (storiesPagerContainer == storiesPagerContainer2) {
            d5.a item = d5.a.Next;
            if (direction != item) {
                storiesPagerContainer2.n(1);
                return;
            }
            storiesPagerContainer2.n(-1);
            return;
        }
    }

    public Object invoke(Object object) {
        d5.a item = (d5.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
