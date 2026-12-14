package androidx.appcompat.widget;

/** AppCompatProgressBarHelper.java */
class AppCompatProgressBarHelper$Api23Impl {
    private AppCompatProgressBarHelper$Api23Impl() {}

    public static void transferLayerProperties(android.graphics.drawable.LayerDrawable layerDrawable, android.graphics.drawable.LayerDrawable layerDrawable2, int value) {
        int value2 = layerDrawable.getLayerGravity(value);
        layerDrawable2.setLayerGravity(value, value2);
        int value3 = layerDrawable.getLayerWidth(value);
        layerDrawable2.setLayerWidth(value, value3);
        int value4 = layerDrawable.getLayerHeight(value);
        layerDrawable2.setLayerHeight(value, value4);
        int value5 = layerDrawable.getLayerInsetLeft(value);
        layerDrawable2.setLayerInsetLeft(value, value5);
        int value6 = layerDrawable.getLayerInsetRight(value);
        layerDrawable2.setLayerInsetRight(value, value6);
        int value7 = layerDrawable.getLayerInsetTop(value);
        layerDrawable2.setLayerInsetTop(value, value7);
        int value8 = layerDrawable.getLayerInsetBottom(value);
        layerDrawable2.setLayerInsetBottom(value, value8);
        int value9 = layerDrawable.getLayerInsetStart(value);
        layerDrawable2.setLayerInsetStart(value, value9);
        int value10 = layerDrawable.getLayerInsetEnd(value);
        layerDrawable2.setLayerInsetEnd(value, value10);
    }
}
