package lowered.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

/** YouTubePlayerView.kt (com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b) */
public final class YouTubePlayerView$b {
    /** Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView; */
    public Object a;

    /** <init>(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b) self).a = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b) self).a;
                    o0 = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView.a(o0);
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b) self).a;
                    o0 = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView.a(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.FullscreenListener.class);
                    ((api.E5.FullscreenListener) o1).a();
                    block = 2; continue;
                case 4:
                    return;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "To enter fullscreen you need to first register a FullscreenListener.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Landroid/view/View;LB6/a;)V */
    public static void b(Object self, Object fullscreenView, Object exitFullscreen) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fullscreenView";
                    api.kotlin.jvm.internal.Intrinsics.f(fullscreenView, o0);
                    o0 = "exitFullscreen";
                    api.kotlin.jvm.internal.Intrinsics.f(exitFullscreen, o0);
                    o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b) self).a;
                    o0 = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView.a(o0);
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b) self).a;
                    o0 = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView.a(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.FullscreenListener.class);
                    ((api.E5.FullscreenListener) o1).b(fullscreenView, exitFullscreen);
                    block = 2; continue;
                case 4:
                    return;
                case 5:
                    fullscreenView = api.java.lang.IllegalStateException.$allocate();
                    exitFullscreen = "To enter fullscreen you need to first register a FullscreenListener.";
                    ((api.java.lang.IllegalStateException) fullscreenView).$init(exitFullscreen);
                    throw (Throwable) fullscreenView;
            }
        }
    }
}
