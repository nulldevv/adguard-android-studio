package androidx.core.view;

/** ContentInfoCompat.java */
final class ContentInfoCompat$BuilderCompat31Impl implements androidx.core.view.ContentInfoCompat$BuilderCompat {
    private final android.view.ContentInfo.Builder mPlatformBuilder;

    public ContentInfoCompat$BuilderCompat31Impl(android.content.ClipData clipData, int value) {
        android.view.ContentInfo.Builder builder = androidx.core.view.i.a(clipData, value);
        this.mPlatformBuilder = builder;
    }

    public ContentInfoCompat$BuilderCompat31Impl(androidx.core.view.ContentInfoCompat contentInfoCompat) {
        androidx.core.view.k.a();
        android.view.ContentInfo contentInfo = contentInfoCompat.toContentInfo();
        android.view.ContentInfo.Builder builder = androidx.core.view.j.a(contentInfo);
        this.mPlatformBuilder = builder;
    }

    public androidx.core.view.ContentInfoCompat build() {
        android.view.ContentInfo.Builder builder = this.mPlatformBuilder;
        android.view.ContentInfo contentInfo = androidx.core.view.d.a(builder);
        androidx.core.view.ContentInfoCompat$Compat31Impl compat31Impl = new androidx.core.view.ContentInfoCompat$Compat31Impl(contentInfo);
        return new androidx.core.view.ContentInfoCompat((androidx.core.view.ContentInfoCompat$Compat) compat31Impl);
    }

    public void setClip(android.content.ClipData clipData) {
        android.view.ContentInfo.Builder builder = this.mPlatformBuilder;
        androidx.core.view.f.a(builder, clipData);
    }

    public void setExtras(android.os.Bundle bundle) {
        android.view.ContentInfo.Builder builder = this.mPlatformBuilder;
        androidx.core.view.h.a(builder, bundle);
    }

    public void setFlags(int value) {
        android.view.ContentInfo.Builder builder = this.mPlatformBuilder;
        androidx.core.view.e.a(builder, value);
    }

    public void setLinkUri(android.net.Uri uri) {
        android.view.ContentInfo.Builder builder = this.mPlatformBuilder;
        androidx.core.view.g.a(builder, uri);
    }

    public void setSource(int value) {
        android.view.ContentInfo.Builder builder = this.mPlatformBuilder;
        androidx.core.view.c.a(builder, value);
    }
}
