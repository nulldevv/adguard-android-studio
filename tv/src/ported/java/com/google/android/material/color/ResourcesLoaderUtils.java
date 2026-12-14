package com.google.android.material.color;

/** ResourcesLoaderUtils.java */
final class ResourcesLoaderUtils {
    private ResourcesLoaderUtils() {}

    public static boolean addResourcesLoaderToContext(android.content.Context context, java.util.Map map) {
        android.content.res.loader.ResourcesLoader resourcesLoader = com.google.android.material.color.ColorResourcesLoaderCreator.create(context, map);
        if (resourcesLoader == null) {
            return false;
        }
        android.content.res.Resources resources = context.getResources();
        android.content.res.loader.ResourcesLoader[] array = new android.content.res.loader.ResourcesLoader[1];
        array[0] = resourcesLoader;
        com.google.android.material.color.f.a(resources, array);
        return true;
    }

    public static boolean isColorResource(int value) {
        if (28 > value) {
            return false;
        }
        if (value > 31) {
            return false;
        }
        return true;
    }
}
