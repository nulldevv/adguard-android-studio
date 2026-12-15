package androidx.window.embedding;

import androidx.window.embedding.EmbeddingInterfaceCompat$EmbeddingCallbackInterface;
import androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.p;

/** ExtensionEmbeddingBackend.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016\u00a2\u0006\u0004\b\b\u0010\tR*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\t\u00a8\u0006\u000f"},
    d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$EmbeddingCallbackImpl;", "Landroidx/window/embedding/EmbeddingInterfaceCompat$EmbeddingCallbackInterface;", "<init>", "(Landroidx/window/embedding/ExtensionEmbeddingBackend;)V", "", "Landroidx/window/embedding/SplitInfo;", "splitInfo", "Le7/E;", "onSplitInfoChanged", "(Ljava/util/List;)V", "lastInfo", "Ljava/util/List;", "getLastInfo", "()Ljava/util/List;", "setLastInfo", "window_release"},
    k = 1,
    mv = {1, 6, 0}
)
public final class ExtensionEmbeddingBackend$EmbeddingCallbackImpl implements EmbeddingInterfaceCompat$EmbeddingCallbackInterface {
    private List lastInfo;
    final ExtensionEmbeddingBackend this$0;

    public ExtensionEmbeddingBackend$EmbeddingCallbackImpl(ExtensionEmbeddingBackend this$02) {
        p.g(this$02, "this$0");
        this.this$0 = this$02;
    }

    public final List getLastInfo() {
        return this.lastInfo;
    }

    public void onSplitInfoChanged(List splitInfo) {
        p.g(splitInfo, "splitInfo");
        this.lastInfo = splitInfo;
        Iterator splitChangeCallbacks = this.this$0.getSplitChangeCallbacks().iterator();

        while (splitChangeCallbacks.hasNext()) {
            ((ExtensionEmbeddingBackend$SplitListenerWrapper)splitChangeCallbacks.next()).accept(splitInfo);
        }
    }

    public final void setLastInfo(List lastInfo) {
        this.lastInfo = lastInfo;
    }
}
