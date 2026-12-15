package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.emoji2.text.flatbuffer.MetadataItem;

public class TypefaceEmojiRasterizer {
    static final int HAS_GLYPH_ABSENT = 1;
    static final int HAS_GLYPH_EXISTS = 2;
    static final int HAS_GLYPH_UNKNOWN = 0;
    private static final ThreadLocal sMetadataItem = new ThreadLocal();
    private volatile int mCache = 0;
    private final int mIndex;
    private final MetadataRepo mMetadataRepo;

    public TypefaceEmojiRasterizer(MetadataRepo mMetadataRepo, int mIndex) {
        this.mMetadataRepo = mMetadataRepo;
        this.mIndex = mIndex;
    }

    private MetadataItem getMetadataItem() {
        ThreadLocal sMetadataItem2 = sMetadataItem;
        MetadataItem metadataItem = (MetadataItem)sMetadataItem2.get();
        MetadataItem metadataItem2 = metadataItem;
        if (metadataItem == null) {
            metadataItem2 = new MetadataItem();
            sMetadataItem2.set(metadataItem2);
        }

        this.mMetadataRepo.getMetadataList().list(metadataItem2, this.mIndex);
        return metadataItem2;
    }

    public void draw(Canvas canvas, float amount, float amount2, Paint paint) {
        Typeface typeface = this.mMetadataRepo.getTypeface();
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        int mIndex = this.mIndex;
        canvas.drawText(this.mMetadataRepo.getEmojiCharArray(), mIndex * 2, 2, amount, amount2, paint);
        paint.setTypeface(typeface2);
    }

    public int getCodepointAt(int number) {
        return this.getMetadataItem().codepoints(number);
    }

    public int getCodepointsLength() {
        return this.getMetadataItem().codepointsLength();
    }

    public short getCompatAdded() {
        return this.getMetadataItem().compatAdded();
    }

    public int getHasGlyph() {
        return this.mCache & 3;
    }

    public int getHeight() {
        return this.getMetadataItem().height();
    }

    public int getId() {
        return this.getMetadataItem().id();
    }

    public short getSdkAdded() {
        return this.getMetadataItem().sdkAdded();
    }

    public Typeface getTypeface() {
        return this.mMetadataRepo.getTypeface();
    }

    public int getWidth() {
        return this.getMetadataItem().width();
    }

    public boolean isDefaultEmoji() {
        return this.getMetadataItem().emojiStyle();
    }

    public boolean isPreferredSystemRender() {
        boolean flag = (this.mCache & 4) > 0;

        return flag;
    }

    public void resetHasGlyphCache() {
        if (this.isPreferredSystemRender()) {
            this.mCache = 4;
        } else {
            this.mCache = 0;
        }
    }

    public void setExclusion(boolean flag) {
        int hasGlyph = this.getHasGlyph();
        if (flag) {
            this.mCache = hasGlyph | 4;
        } else {
            this.mCache = hasGlyph;
        }
    }

    public void setHasGlyph(boolean flag) {
        int number = this.mCache & 4;
        if (flag) {
            number |= 2;
        } else {
            number |= 1;
        }

        this.mCache = number;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(super.toString());
        builder.append(", id:");
        builder.append(Integer.toHexString(this.getId()));
        builder.append(", codepoints:");
        int codepointsLength = this.getCodepointsLength();

        for (int index = 0; index < codepointsLength; index++) {
            builder.append(Integer.toHexString(this.getCodepointAt(index)));
            builder.append(" ");
        }

        return builder.toString();
    }
}
