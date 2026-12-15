package com.google.android.material.color;

import android.content.res.loader.AssetsProvider;
import android.content.res.loader.ResourcesProvider;
import android.os.ParcelFileDescriptor;

/** R8$$SyntheticClass */
public final class b {
    private b() {}

    public static ResourcesProvider a(ParcelFileDescriptor parcelFileDescriptor, AssetsProvider assetsProvider) throws java.io.IOException {
        return ResourcesProvider.loadFromTable(parcelFileDescriptor, assetsProvider);
    }
}
