package lowered.y6;

/** LegacyYouTubePlayerView.kt (y6.a$b) */
public final class LegacyYouTubePlayerView$b {
    /** Ly6/a; */
    public Object a;

    /** <init>(Ly6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.y6.LegacyYouTubePlayerView$b) self).a = arg1;
        ((api.v6.AbstractYouTubePlayerListener) self).$init();
        return;
    }

    /** i(Lu6/e;)V */
    public static void i(Object self, Object youTubePlayer) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayer";
                    api.kotlin.jvm.internal.Intrinsics.g(youTubePlayer, o0);
                    o0 = ((api.y6.LegacyYouTubePlayerView$b) self).a;
                    i1 = 1;
                    ((api.y6.LegacyYouTubePlayerView) o0).setIsYouTubePlayerReady(i1);
                    o0 = ((api.y6.LegacyYouTubePlayerView$b) self).a;
                    o0 = api.y6.LegacyYouTubePlayerView.c(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.v6.YouTubePlayerCallback.class);
                    ((api.v6.YouTubePlayerCallback) o1).a(youTubePlayer);
                    block = 1; continue;
                case 3:
                    o0 = ((api.y6.LegacyYouTubePlayerView$b) self).a;
                    o0 = api.y6.LegacyYouTubePlayerView.c(o0);
                    ((api.java.util.Set) o0).clear();
                    ((api.u6.YouTubePlayer) youTubePlayer).g(self);
                    return;
            }
        }
    }
}
