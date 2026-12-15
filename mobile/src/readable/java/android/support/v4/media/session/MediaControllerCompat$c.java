package android.support.v4.media.session;

import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesCompat$Builder;

/** MediaControllerCompat.java */
public final class MediaControllerCompat$c {
    public final int a;
    public final AudioAttributesCompat b;
    public final int c;
    public final int d;
    public final int e;

    public MediaControllerCompat$c(int number, int number2, int number3, int number4, int number5) {
        this(number, new AudioAttributesCompat$Builder().setLegacyStreamType(number2).build(), number3, number4, number5);
    }

    public MediaControllerCompat$c(int number, AudioAttributesCompat audioAttributesCompat, int number2, int number3, int number4) {
        this.a = number;
        this.b = audioAttributesCompat;
        this.c = number2;
        this.d = number3;
        this.e = number4;
    }
}
