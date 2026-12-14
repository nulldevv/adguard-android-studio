package com.adguard.mobile.multikit.common.ui.stories;

/** StoryProgressView.kt */
public final class StoryProgressView$a implements Runnable {
    public final com.adguard.mobile.multikit.common.ui.stories.StoryProgressView e;

    public StoryProgressView$a(com.adguard.mobile.multikit.common.ui.stories.StoryProgressView storyProgressView) {
        this.e = storyProgressView;
    }

    public void run() {
        com.adguard.mobile.multikit.common.ui.stories.StoryProgressView storyProgressView = this.e;
        boolean flag = com.adguard.mobile.multikit.common.ui.stories.StoryProgressView.a(storyProgressView);
        if (flag) {
            com.adguard.mobile.multikit.common.ui.stories.StoryProgressView storyProgressView2 = this.e;
            com.adguard.mobile.multikit.common.ui.stories.StoryProgressView.b(storyProgressView2);
            com.adguard.mobile.multikit.common.ui.stories.StoryProgressView storyProgressView3 = this.e;
            ((android.view.View) storyProgressView3).invalidate();
            com.adguard.mobile.multikit.common.ui.stories.StoryProgressView storyProgressView4 = this.e;
            boolean flag2 = com.adguard.mobile.multikit.common.ui.stories.StoryProgressView.a(storyProgressView4);
            if (!flag2) {
                return;
            }
            com.adguard.mobile.multikit.common.ui.stories.StoryProgressView storyProgressView5 = this.e;
            ((android.view.View) storyProgressView5).postOnAnimation((Runnable) this);
            return;
        }
    }
}
