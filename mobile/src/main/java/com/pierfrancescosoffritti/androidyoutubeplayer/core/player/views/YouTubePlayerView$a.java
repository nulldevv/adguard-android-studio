package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import androidx.lifecycle.Lifecycle$Event;

/** YouTubePlayerView.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class YouTubePlayerView$a {
    private YouTubePlayerView$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Lifecycle$Event.values().length];

        try {
            caseByOrdinal[Lifecycle$Event.ON_RESUME.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_DESTROY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_CREATE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_START.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_PAUSE.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_ANY.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        a = caseByOrdinal;
    }
}
