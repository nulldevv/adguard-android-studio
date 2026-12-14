package androidx.core.view;

/** ContentInfoCompat.java */
final class ContentInfoCompat$Compat31Impl implements androidx.core.view.ContentInfoCompat$Compat {
    private final android.view.ContentInfo mWrapped;

    public ContentInfoCompat$Compat31Impl(android.view.ContentInfo contentInfo) {
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) contentInfo);
        android.view.ContentInfo contentInfo2 = androidx.core.view.a.a(object);
        this.mWrapped = contentInfo2;
    }

    public android.content.ClipData getClip() {
        android.view.ContentInfo contentInfo = this.mWrapped;
        return androidx.core.view.l.a(contentInfo);
    }

    public android.os.Bundle getExtras() {
        android.view.ContentInfo contentInfo = this.mWrapped;
        return androidx.core.view.o.a(contentInfo);
    }

    public int getFlags() {
        android.view.ContentInfo contentInfo = this.mWrapped;
        return androidx.core.view.m.a(contentInfo);
    }

    public android.net.Uri getLinkUri() {
        android.view.ContentInfo contentInfo = this.mWrapped;
        return androidx.core.view.n.a(contentInfo);
    }

    public int getSource() {
        android.view.ContentInfo contentInfo = this.mWrapped;
        return androidx.core.view.p.a(contentInfo);
    }

    public android.view.ContentInfo getWrapped() {
        return this.mWrapped;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ContentInfoCompat{");
        android.view.ContentInfo contentInfo = this.mWrapped;
        stringBuilder.append((Object) contentInfo);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
