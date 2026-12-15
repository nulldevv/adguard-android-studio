package lowered.s2;

/** StoriesViewerSetup.kt (s2.p) */
public final class StoriesViewerSetup {
    /** LJ3/t; */
    public Object eventsManager;
    /** LI/a; */
    public Object homeStoryCardsManager;
    /** Ls2/m; */
    public Object groupMapper;

    /** <init>(LJ3/t;LI/a;Ls2/m;)V */
    public static void initialize(Object self, Object eventsManager, Object homeStoryCardsManager, Object groupMapper) throws Throwable {
        Object o0 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "homeStoryCardsManager";
        api.kotlin.jvm.internal.Intrinsics.g(homeStoryCardsManager, o0);
        o0 = "groupMapper";
        api.kotlin.jvm.internal.Intrinsics.g(groupMapper, o0);
        ((api.java.lang.Object) self).$init();
        ((api.s2.StoriesViewerSetup) self).eventsManager = eventsManager;
        ((api.s2.StoriesViewerSetup) self).homeStoryCardsManager = homeStoryCardsManager;
        ((api.s2.StoriesViewerSetup) self).groupMapper = groupMapper;
        return;
    }

    /** <init>(LJ3/t;LI/a;Ls2/m;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.s2.DefaultStoriesGroupMapper.$allocate();
                    ((api.s2.DefaultStoriesGroupMapper) arg3).$init();
                case 2:
                    ((api.s2.StoriesViewerSetup) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Ls2/p;)LJ3/t; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.s2.StoriesViewerSetup) arg1).eventsManager;
        return arg1;
    }

    /** b(Ls2/p;)Ls2/m; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.s2.StoriesViewerSetup) arg1).groupMapper;
        return arg1;
    }

    /** c(Ls2/p;)LI/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.s2.StoriesViewerSetup) arg1).homeStoryCardsManager;
        return arg1;
    }

    /** d(Ls2/p;Ls2/q;Ljava/util/Map;)Landroid/os/Bundle; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.s2.StoriesViewerSetup) arg1).f(arg2, arg3);
        return arg1;
    }

    /** e()Lc5/r; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o2 = api.s2.StoriesViewerSetup$a.$allocate();
        ((api.s2.StoriesViewerSetup$a) o2).$init(self);
        o6 = api.c5.StoryViewerIntegration.$allocate();
        o1 = api.s2.StoriesViewerSetup$c.$allocate();
        ((api.s2.StoriesViewerSetup$c) o1).$init(o2);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.c5.StoryViewerIntegration) o0).$init(o1, o2, o3, i4, o5);
        return o6;
    }

    /** f(Ls2/q;Ljava/util/Map;)Landroid/os/Bundle; */
    public static Object f(Object self, Object story, Object storiesArgs) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s2.StoriesViewerSetup$b.a;
                    iA1 = ((api.java.lang.Enum) story).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    story = api.s2.StoryArgs$b.UnlockFeaturesArgKey;
                    block = 9; continue;
                case 6:
                    story = api.s2.StoryArgs$b.SavedDataArgKey;
                    block = 9; continue;
                case 7:
                    story = api.s2.StoryArgs$b.TrackersBlockedArgKey;
                    block = 9; continue;
                case 8:
                    story = api.s2.StoryArgs$b.AdsBlockedArgKey;
                case 9:
                    if (storiesArgs == null) { block = 22; continue; }
                case 10:
                    story = ((api.java.lang.Enum) story).name();
                    story = ((api.java.util.Map) storiesArgs).get(story);
                    story = bridge.Runtime.cast(story, api.s2.StoryArgs.class);
                    if (story != null) { block = 12; continue; }
                case 11:
                    block = 22; continue;
                case 12:
                    iA2 = (story instanceof api.s2.StoryArgs$a ? 1 : 0);
                    o0 = "arg_count";
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    story = bridge.Runtime.cast(story, api.s2.StoryArgs$a.class);
                    lA1 = ((api.s2.StoryArgs$a) story).getCount();
                    story = api.java.lang.Long.valueOf(lA1);
                    story = api.e7.Tuples$t.a(o0, story);
                    story = new api.e7.Tuples$n[] {(api.e7.Tuples$n) story};
                    story = api.androidx.core.os.BundleKt.bundleOf(story);
                    block = 20; continue;
                case 14:
                    iA2 = (story instanceof api.s2.StoryArgs$d ? 1 : 0);
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    story = bridge.Runtime.cast(story, api.s2.StoryArgs$d.class);
                    lA1 = ((api.s2.StoryArgs$d) story).getCount();
                    story = api.java.lang.Long.valueOf(lA1);
                    story = api.e7.Tuples$t.a(o0, story);
                    story = new api.e7.Tuples$n[] {(api.e7.Tuples$n) story};
                    story = api.androidx.core.os.BundleKt.bundleOf(story);
                    block = 20; continue;
                case 16:
                    iA2 = (story instanceof api.s2.StoryArgs$c ? 1 : 0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    story = bridge.Runtime.cast(story, api.s2.StoryArgs$c.class);
                    lA1 = ((api.s2.StoryArgs$c) story).getBytes();
                    story = api.java.lang.Long.valueOf(lA1);
                    storiesArgs = "arg_bytes";
                    story = api.e7.Tuples$t.a(storiesArgs, story);
                    story = new api.e7.Tuples$n[] {(api.e7.Tuples$n) story};
                    story = api.androidx.core.os.BundleKt.bundleOf(story);
                    block = 20; continue;
                case 18:
                    iA2 = (story instanceof api.s2.StoryArgs$e ? 1 : 0);
                    if (iA2 == 0) { block = 21; continue; }
                case 19:
                    story = bridge.Runtime.cast(story, api.s2.StoryArgs$e.class);
                    story = ((api.s2.StoryArgs$e) story).getVariant();
                    storiesArgs = "arg_unlock_button_variant";
                    story = api.e7.Tuples$t.a(storiesArgs, story);
                    story = new api.e7.Tuples$n[] {(api.e7.Tuples$n) story};
                    story = api.androidx.core.os.BundleKt.bundleOf(story);
                case 20:
                    return story;
                case 21:
                    story = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) story).$init();
                    throw (Throwable) story;
                case 22:
                    return o1;
            }
        }
    }
}
