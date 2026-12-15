package androidx.emoji2.text;

import android.content.Context;
import android.os.Handler;
import androidx.core.provider.FontRequest;
import androidx.emoji2.text.EmojiCompat$Config;
import androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper;
import androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader;
import androidx.emoji2.text.FontRequestEmojiCompatConfig$RetryPolicy;
import java.util.concurrent.Executor;

public class FontRequestEmojiCompatConfig extends EmojiCompat$Config {
    private static final FontRequestEmojiCompatConfig$FontProviderHelper DEFAULT_FONTS_CONTRACT = new FontRequestEmojiCompatConfig$FontProviderHelper();

    public FontRequestEmojiCompatConfig(Context context, FontRequest fontRequest) {
        super(new FontRequestEmojiCompatConfig$FontRequestMetadataLoader(context, fontRequest, DEFAULT_FONTS_CONTRACT));
    }

    public FontRequestEmojiCompatConfig(Context context, FontRequest fontRequest, FontRequestEmojiCompatConfig$FontProviderHelper fontProviderHelper) {
        super(new FontRequestEmojiCompatConfig$FontRequestMetadataLoader(context, fontRequest, fontProviderHelper));
    }

    public FontRequestEmojiCompatConfig setHandler(Handler handler) {
        if (handler == null) {
            return this;
        } else {
            this.setLoadingExecutor(ConcurrencyHelpers.convertHandlerToExecutor(handler));
            return this;
        }
    }

    public FontRequestEmojiCompatConfig setLoadingExecutor(Executor executor) {
        ((FontRequestEmojiCompatConfig$FontRequestMetadataLoader)this.getMetadataRepoLoader()).setExecutor(executor);
        return this;
    }

    public FontRequestEmojiCompatConfig setRetryPolicy(FontRequestEmojiCompatConfig$RetryPolicy retryPolicy) {
        ((FontRequestEmojiCompatConfig$FontRequestMetadataLoader)this.getMetadataRepoLoader()).setRetryPolicy(retryPolicy);
        return this;
    }
}
