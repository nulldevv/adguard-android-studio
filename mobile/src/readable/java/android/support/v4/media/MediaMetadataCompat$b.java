package android.support.v4.media;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.collection.ArrayMap;

/** MediaMetadataCompat.java */
public final class MediaMetadataCompat$b {
    public final Bundle a = new Bundle();

    public MediaMetadataCompat a() {
        return new MediaMetadataCompat(this.a);
    }

    public MediaMetadataCompat$b b(String text, Bitmap bitmap) {
        ArrayMap arrayMap = MediaMetadataCompat.j;
        if (arrayMap.containsKey(text) && (Integer)arrayMap.get(text) != 2) {
            StringBuilder builder = new StringBuilder();
            builder.append("The ");
            builder.append(text);
            builder.append(" key cannot be used to put a Bitmap");
            throw new IllegalArgumentException(builder.toString());
        } else {
            this.a.putParcelable(text, bitmap);
            return this;
        }
    }

    public MediaMetadataCompat$b c(String text, long number) {
        ArrayMap arrayMap = MediaMetadataCompat.j;
        if (arrayMap.containsKey(text) && (Integer)arrayMap.get(text) != 0) {
            StringBuilder builder = new StringBuilder();
            builder.append("The ");
            builder.append(text);
            builder.append(" key cannot be used to put a long");
            throw new IllegalArgumentException(builder.toString());
        } else {
            this.a.putLong(text, number);
            return this;
        }
    }

    public MediaMetadataCompat$b d(String text, String text2) {
        ArrayMap arrayMap = MediaMetadataCompat.j;
        if (arrayMap.containsKey(text) && (Integer)arrayMap.get(text) != 1) {
            StringBuilder builder = new StringBuilder();
            builder.append("The ");
            builder.append(text);
            builder.append(" key cannot be used to put a String");
            throw new IllegalArgumentException(builder.toString());
        } else {
            this.a.putCharSequence(text, text2);
            return this;
        }
    }
}
