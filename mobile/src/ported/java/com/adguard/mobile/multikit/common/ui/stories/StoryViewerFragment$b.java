package com.adguard.mobile.multikit.common.ui.stories;

/** StoryViewerFragment.kt */
public final class StoryViewerFragment$b implements com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c {
    public final com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment a;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer b;

    public StoryViewerFragment$b(com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer) {
        this.a = storyViewerFragment;
        this.b = storiesPagerContainer;
    }

    public void a(int value) {
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.b;
        if (storiesPagerContainer == storiesPagerContainer2) {
            storiesPagerContainer2.K();
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment2 = this.a;
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer3 = this.b;
            android.widget.FrameLayout frameLayout = storiesPagerContainer3.getAdjacentPageContainer();
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.z(storyViewerFragment2, frameLayout);
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment3 = this.a;
            c5.h item = storyViewerFragment3.D();
            if (value != -1) {
                d5.a item2 = d5.a.Previous;
                item.k(item2);
                return;
            }
            d5.a item3 = d5.a.Next;
            item.k(item3);
            return;
        }
    }

    public void b() {
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.b;
        if (storiesPagerContainer == storiesPagerContainer2) {
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment2 = this.a;
            c5.h item = storyViewerFragment2.D();
            c5.l item2 = c5.l.PagerDrag;
            item.l(item2);
            return;
        }
    }

    public void c(int value) {
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.b;
        if (storiesPagerContainer == storiesPagerContainer2) {
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment2 = this.a;
            c5.h item = storyViewerFragment2.D();
            d5.b item2 = d5.b.SwipeBeyondBoundary;
            item.i(item2);
            return;
        }
    }

    public void d(boolean flag) {
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.b;
        if (storiesPagerContainer == storiesPagerContainer2) {
            if (!flag) {
                com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment2 = this.a;
                c5.h item = storyViewerFragment2.D();
                item.e();
                return;
            }
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment3 = this.a;
            c5.h item2 = storyViewerFragment3.D();
            d5.b item3 = d5.b.VerticalDismiss;
            item2.i(item3);
            return;
        }
    }

    public void e() {
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.b;
        if (storiesPagerContainer == storiesPagerContainer2) {
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment2 = this.a;
            android.widget.FrameLayout frameLayout = storiesPagerContainer2.getAdjacentPageContainer();
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.z(storyViewerFragment2, frameLayout);
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment3 = this.a;
            c5.h item = storyViewerFragment3.D();
            item.e();
            return;
        }
    }

    public void f(int value) {
        com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.w(storyViewerFragment);
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.b;
        if (storiesPagerContainer == storiesPagerContainer2) {
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment2 = this.a;
            c5.h item = storyViewerFragment2.D();
            c5.l item2 = c5.l.PagerDrag;
            item.l(item2);
            com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment3 = this.a;
            c5.h item3 = storyViewerFragment3.D();
            androidx.lifecycle.LiveData liveData = item3.a();
            Object object = liveData.getValue();
            e5.c item4 = (e5.c) object;
            if (item4 == null) {
                return;
            }
            c5.p item5 = item4.a();
            if (item5 != null) {
                if (value != -1) {
                    int value2 = item5.c();
                    int value3 = (value2 + -1);
                    com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment4 = this.a;
                    com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer3 = this.b;
                    android.widget.FrameLayout frameLayout = storiesPagerContainer3.getAdjacentPageContainer();
                    com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.A(storyViewerFragment4, value3, frameLayout);
                    return;
                }
                int value4 = item5.c();
                int value5 = (value4 + 1);
                com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment storyViewerFragment5 = this.a;
                com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer4 = this.b;
                android.widget.FrameLayout frameLayout2 = storiesPagerContainer4.getAdjacentPageContainer();
                com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.A(storyViewerFragment5, value5, frameLayout2);
                return;
            }
            return;
        }
    }

    public void g(float value, float value2) {

    }
}
