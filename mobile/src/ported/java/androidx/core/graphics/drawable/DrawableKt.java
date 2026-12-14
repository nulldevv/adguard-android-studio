package androidx.core.graphics.drawable;

/** Drawable.kt */
public final class DrawableKt {
    private DrawableKt() {}

    public static final android.graphics.Bitmap toBitmap(android.graphics.drawable.Drawable drawable, int value, int value2, android.graphics.Bitmap.Config config) {
        boolean flag = drawable instanceof android.graphics.drawable.BitmapDrawable;
        if (!flag) {
            android.graphics.Rect rect = drawable.getBounds();
            int value3 = rect.left;
            int value4 = rect.top;
            int value5 = rect.right;
            int value6 = rect.bottom;
            if (config != null) {
                android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(value, value2, config);
                drawable.setBounds(0, 0, value, value2);
                android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
                drawable.draw(canvas);
                drawable.setBounds(value3, value4, value5, value6);
                return bitmap;
            }
            android.graphics.Bitmap.Config config2 = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap2 = android.graphics.Bitmap.createBitmap(value, value2, config2);
            drawable.setBounds(0, 0, value, value2);
            android.graphics.Canvas canvas2 = new android.graphics.Canvas(bitmap2);
            drawable.draw(canvas2);
            drawable.setBounds(value3, value4, value5, value6);
            return bitmap2;
        }
        android.graphics.drawable.BitmapDrawable bitmapDrawable = (android.graphics.drawable.BitmapDrawable) drawable;
        android.graphics.Bitmap bitmap3 = bitmapDrawable.getBitmap();
        if (bitmap3 == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("bitmap is null");
            throw illegalArgumentException;
        }
        if (config == null) {
            android.graphics.Bitmap bitmap4 = bitmapDrawable.getBitmap();
            int value7 = bitmap4.getWidth();
            if (value != value7) {
                android.graphics.Bitmap bitmap5 = bitmapDrawable.getBitmap();
                return android.graphics.Bitmap.createScaledBitmap(bitmap5, value, value2, true);
            }
            android.graphics.Bitmap bitmap6 = bitmapDrawable.getBitmap();
            int value8 = bitmap6.getHeight();
            if (value2 != value8) {
                android.graphics.Bitmap bitmap7 = bitmapDrawable.getBitmap();
                return android.graphics.Bitmap.createScaledBitmap(bitmap7, value, value2, true);
            }
            return bitmapDrawable.getBitmap();
        }
        android.graphics.Bitmap bitmap8 = bitmapDrawable.getBitmap();
        android.graphics.Bitmap.Config config3 = bitmap8.getConfig();
        if (config3 != config) {
            android.graphics.Rect rect2 = drawable.getBounds();
            int value9 = rect2.left;
            int value10 = rect2.top;
            int value11 = rect2.right;
            int value12 = rect2.bottom;
            if (config != null) {
                android.graphics.Bitmap bitmap9 = android.graphics.Bitmap.createBitmap(value, value2, config);
                drawable.setBounds(0, 0, value, value2);
                android.graphics.Canvas canvas3 = new android.graphics.Canvas(bitmap9);
                drawable.draw(canvas3);
                drawable.setBounds(value9, value10, value11, value12);
                return bitmap9;
            }
            android.graphics.Bitmap.Config config4 = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap10 = android.graphics.Bitmap.createBitmap(value, value2, config4);
            drawable.setBounds(0, 0, value, value2);
            android.graphics.Canvas canvas4 = new android.graphics.Canvas(bitmap10);
            drawable.draw(canvas4);
            drawable.setBounds(value9, value10, value11, value12);
            return bitmap10;
        }
        android.graphics.Bitmap bitmap11 = bitmapDrawable.getBitmap();
        int value13 = bitmap11.getWidth();
        if (value != value13) {
            android.graphics.Bitmap bitmap12 = bitmapDrawable.getBitmap();
            return android.graphics.Bitmap.createScaledBitmap(bitmap12, value, value2, true);
        }
        android.graphics.Bitmap bitmap13 = bitmapDrawable.getBitmap();
        int value14 = bitmap13.getHeight();
        if (value2 != value14) {
            android.graphics.Bitmap bitmap14 = bitmapDrawable.getBitmap();
            return android.graphics.Bitmap.createScaledBitmap(bitmap14, value, value2, true);
        }
        return bitmapDrawable.getBitmap();
    }

    public static android.graphics.Bitmap toBitmap$default(android.graphics.drawable.Drawable drawable, int value, int value2, android.graphics.Bitmap.Config config, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                int value6 = (value3 & 4);
                if (value6 == 0) {
                    return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value, value2, config);
                }
                return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value, value2, (android.graphics.Bitmap.Config) null);
            }
            int value7 = drawable.getIntrinsicHeight();
            int value8 = (value3 & 4);
            if (value8 == 0) {
                return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value, value7, config);
            }
            return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value, value7, (android.graphics.Bitmap.Config) null);
        }
        int value9 = drawable.getIntrinsicWidth();
        int value10 = (value3 & 2);
        if (value10 == 0) {
            int value11 = (value3 & 4);
            if (value11 == 0) {
                return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value9, value2, config);
            }
            return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value9, value2, (android.graphics.Bitmap.Config) null);
        }
        int value12 = drawable.getIntrinsicHeight();
        int value13 = (value3 & 4);
        if (value13 == 0) {
            return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value9, value12, config);
        }
        return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value9, value12, (android.graphics.Bitmap.Config) null);
    }

    public static final android.graphics.Bitmap toBitmapOrNull(android.graphics.drawable.Drawable drawable, int value, int value2, android.graphics.Bitmap.Config config) {
        boolean flag = drawable instanceof android.graphics.drawable.BitmapDrawable;
        if (!flag) {
            return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value, value2, config);
        }
        android.graphics.drawable.BitmapDrawable bitmapDrawable = (android.graphics.drawable.BitmapDrawable) drawable;
        android.graphics.Bitmap bitmap = bitmapDrawable.getBitmap();
        if (bitmap != null) {
            return androidx.core.graphics.drawable.DrawableKt.toBitmap(drawable, value, value2, config);
        }
        return null;
    }

    public static android.graphics.Bitmap toBitmapOrNull$default(android.graphics.drawable.Drawable drawable, int value, int value2, android.graphics.Bitmap.Config config, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                int value6 = (value3 & 4);
                if (value6 == 0) {
                    return androidx.core.graphics.drawable.DrawableKt.toBitmapOrNull(drawable, value, value2, config);
                }
                return androidx.core.graphics.drawable.DrawableKt.toBitmapOrNull(drawable, value, value2, (android.graphics.Bitmap.Config) null);
            }
            int value7 = drawable.getIntrinsicHeight();
            int value8 = (value3 & 4);
            if (value8 == 0) {
                return androidx.core.graphics.drawable.DrawableKt.toBitmapOrNull(drawable, value, value7, config);
            }
            return androidx.core.graphics.drawable.DrawableKt.toBitmapOrNull(drawable, value, value7, (android.graphics.Bitmap.Config) null);
        }
        int value9 = drawable.getIntrinsicWidth();
        int value10 = (value3 & 2);
        if (value10 == 0) {
            int value11 = (value3 & 4);
            if (value11 == 0) {
                return androidx.core.graphics.drawable.DrawableKt.toBitmapOrNull(drawable, value9, value2, config);
            }
            return androidx.core.graphics.drawable.DrawableKt.toBitmapOrNull(drawable, value9, value2, (android.graphics.Bitmap.Config) null);
        }
        int value12 = drawable.getIntrinsicHeight();
        int value13 = (value3 & 4);
        if (value13 == 0) {
            return androidx.core.graphics.drawable.DrawableKt.toBitmapOrNull(drawable, value9, value12, config);
        }
        return androidx.core.graphics.drawable.DrawableKt.toBitmapOrNull(drawable, value9, value12, (android.graphics.Bitmap.Config) null);
    }

    public static final void updateBounds(android.graphics.drawable.Drawable drawable, int value, int value2, int value3, int value4) {
        drawable.setBounds(value, value2, value3, value4);
    }

    public static void updateBounds$default(android.graphics.drawable.Drawable drawable, int value, int value2, int value3, int value4, int value5, Object object) {
        int value6 = (value5 & 1);
        if (value6 == 0) {
            int value7 = (value5 & 2);
            if (value7 == 0) {
                int value8 = (value5 & 4);
                if (value8 == 0) {
                    int value9 = (value5 & 8);
                    if (value9 == 0) {
                        androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value, value2, value3, value4);
                        return;
                    }
                    android.graphics.Rect rect = drawable.getBounds();
                    int value10 = rect.bottom;
                    androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value, value2, value3, value10);
                    return;
                }
                android.graphics.Rect rect2 = drawable.getBounds();
                int value11 = rect2.right;
                int value12 = (value5 & 8);
                if (value12 == 0) {
                    androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value, value2, value11, value4);
                    return;
                }
                android.graphics.Rect rect3 = drawable.getBounds();
                int value13 = rect3.bottom;
                androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value, value2, value11, value13);
                return;
            }
            android.graphics.Rect rect4 = drawable.getBounds();
            int value14 = rect4.top;
            int value15 = (value5 & 4);
            if (value15 == 0) {
                int value16 = (value5 & 8);
                if (value16 == 0) {
                    androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value, value14, value3, value4);
                    return;
                }
                android.graphics.Rect rect5 = drawable.getBounds();
                int value17 = rect5.bottom;
                androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value, value14, value3, value17);
                return;
            }
            android.graphics.Rect rect6 = drawable.getBounds();
            int value18 = rect6.right;
            int value19 = (value5 & 8);
            if (value19 == 0) {
                androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value, value14, value18, value4);
                return;
            }
            android.graphics.Rect rect7 = drawable.getBounds();
            int value20 = rect7.bottom;
            androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value, value14, value18, value20);
            return;
        }
        android.graphics.Rect rect8 = drawable.getBounds();
        int value21 = rect8.left;
        int value22 = (value5 & 2);
        if (value22 == 0) {
            int value23 = (value5 & 4);
            if (value23 == 0) {
                int value24 = (value5 & 8);
                if (value24 == 0) {
                    androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value21, value2, value3, value4);
                    return;
                }
                android.graphics.Rect rect9 = drawable.getBounds();
                int value25 = rect9.bottom;
                androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value21, value2, value3, value25);
                return;
            }
            android.graphics.Rect rect10 = drawable.getBounds();
            int value26 = rect10.right;
            int value27 = (value5 & 8);
            if (value27 == 0) {
                androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value21, value2, value26, value4);
                return;
            }
            android.graphics.Rect rect11 = drawable.getBounds();
            int value28 = rect11.bottom;
            androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value21, value2, value26, value28);
            return;
        }
        android.graphics.Rect rect12 = drawable.getBounds();
        int value29 = rect12.top;
        int value30 = (value5 & 4);
        if (value30 == 0) {
            int value31 = (value5 & 8);
            if (value31 == 0) {
                androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value21, value29, value3, value4);
                return;
            }
            android.graphics.Rect rect13 = drawable.getBounds();
            int value32 = rect13.bottom;
            androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value21, value29, value3, value32);
            return;
        }
        android.graphics.Rect rect14 = drawable.getBounds();
        int value33 = rect14.right;
        int value34 = (value5 & 8);
        if (value34 == 0) {
            androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value21, value29, value33, value4);
            return;
        }
        android.graphics.Rect rect15 = drawable.getBounds();
        int value35 = rect15.bottom;
        androidx.core.graphics.drawable.DrawableKt.updateBounds(drawable, value21, value29, value33, value35);
    }
}
