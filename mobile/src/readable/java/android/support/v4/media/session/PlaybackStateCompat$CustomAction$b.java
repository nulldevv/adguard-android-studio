package android.support.v4.media.session;

import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat$CustomAction;
import android.text.TextUtils;

/** PlaybackStateCompat.java */
public final class PlaybackStateCompat$CustomAction$b {
    public final String a;
    public final CharSequence b;
    public final int c;
    public Bundle d;

    public PlaybackStateCompat$CustomAction$b(String text, CharSequence charSequence, int number) {
        if (!TextUtils.isEmpty(text)) {
            if (!TextUtils.isEmpty(charSequence)) {
                if (number != 0) {
                    this.a = text;
                    this.b = charSequence;
                    this.c = number;
                } else {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
            } else {
                throw new IllegalArgumentException("You must specify a name to build a CustomAction");
            }
        } else {
            throw new IllegalArgumentException("You must specify an action to build a CustomAction");
        }
    }

    public PlaybackStateCompat$CustomAction a() {
        return new PlaybackStateCompat$CustomAction(this.a, this.b, this.c, this.d);
    }
}
