package androidx.core.view;

/** ContentInfoCompat.java */
public final class ContentInfoCompat$Builder {
    private final androidx.core.view.ContentInfoCompat$BuilderCompat mBuilderCompat;

    public ContentInfoCompat$Builder(android.content.ClipData clipData, int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 31) {
            androidx.core.view.ContentInfoCompat$BuilderCompatImpl builderCompatImpl = new androidx.core.view.ContentInfoCompat$BuilderCompatImpl(clipData, value);
            this.mBuilderCompat = builderCompatImpl;
            return;
        }
        androidx.core.view.ContentInfoCompat$BuilderCompat31Impl builderCompat31Impl = new androidx.core.view.ContentInfoCompat$BuilderCompat31Impl(clipData, value);
        this.mBuilderCompat = builderCompat31Impl;
    }

    public ContentInfoCompat$Builder(androidx.core.view.ContentInfoCompat contentInfoCompat) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            androidx.core.view.ContentInfoCompat$BuilderCompatImpl builderCompatImpl = new androidx.core.view.ContentInfoCompat$BuilderCompatImpl(contentInfoCompat);
            this.mBuilderCompat = builderCompatImpl;
            return;
        }
        androidx.core.view.ContentInfoCompat$BuilderCompat31Impl builderCompat31Impl = new androidx.core.view.ContentInfoCompat$BuilderCompat31Impl(contentInfoCompat);
        this.mBuilderCompat = builderCompat31Impl;
    }

    public androidx.core.view.ContentInfoCompat build() {
        androidx.core.view.ContentInfoCompat$BuilderCompat builderCompat = this.mBuilderCompat;
        return builderCompat.build();
    }

    public androidx.core.view.ContentInfoCompat$Builder setClip(android.content.ClipData clipData) {
        androidx.core.view.ContentInfoCompat$BuilderCompat builderCompat = this.mBuilderCompat;
        builderCompat.setClip(clipData);
        return this;
    }

    public androidx.core.view.ContentInfoCompat$Builder setExtras(android.os.Bundle bundle) {
        androidx.core.view.ContentInfoCompat$BuilderCompat builderCompat = this.mBuilderCompat;
        builderCompat.setExtras(bundle);
        return this;
    }

    public androidx.core.view.ContentInfoCompat$Builder setFlags(int value) {
        androidx.core.view.ContentInfoCompat$BuilderCompat builderCompat = this.mBuilderCompat;
        builderCompat.setFlags(value);
        return this;
    }

    public androidx.core.view.ContentInfoCompat$Builder setLinkUri(android.net.Uri uri) {
        androidx.core.view.ContentInfoCompat$BuilderCompat builderCompat = this.mBuilderCompat;
        builderCompat.setLinkUri(uri);
        return this;
    }

    public androidx.core.view.ContentInfoCompat$Builder setSource(int value) {
        androidx.core.view.ContentInfoCompat$BuilderCompat builderCompat = this.mBuilderCompat;
        builderCompat.setSource(value);
        return this;
    }
}
