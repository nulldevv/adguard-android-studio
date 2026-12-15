package androidx.emoji2.text;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader;

/** FontRequestEmojiCompatConfig.java */
class FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1 extends ContentObserver {
    final FontRequestEmojiCompatConfig$FontRequestMetadataLoader this$0;

    public FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1(FontRequestEmojiCompatConfig$FontRequestMetadataLoader this$0, Handler handler) {
        super(handler);
        this.this$0 = this$0;
    }

    public void onChange(boolean flag, Uri uri) {
        this.this$0.loadInternal();
    }
}
