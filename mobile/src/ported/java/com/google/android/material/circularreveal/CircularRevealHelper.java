package com.google.android.material.circularreveal;

/** CircularRevealHelper.java */
public class CircularRevealHelper {
    public static final int BITMAP_SHADER = 0;
    public static final int CLIP_PATH = 1;
    private static final boolean DEBUG = false;
    public static final int REVEAL_ANIMATOR = 2;
    public static final int STRATEGY;
    private boolean buildingCircularRevealCache;
    private android.graphics.Paint debugPaint;
    private final com.google.android.material.circularreveal.CircularRevealHelper$Delegate delegate;
    private boolean hasCircularRevealCache;
    private android.graphics.drawable.Drawable overlayDrawable;
    private com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo;
    private final android.graphics.Paint revealPaint;
    private final android.graphics.Path revealPath;
    private final android.graphics.Paint scrimPaint;
    private final android.view.View view;

    static {
        STRATEGY = 2;
    }

    public CircularRevealHelper(com.google.android.material.circularreveal.CircularRevealHelper$Delegate delegate) {
        this.delegate = delegate;
        android.view.View view = (android.view.View) delegate;
        this.view = view;
        view.setWillNotDraw(false);
        android.graphics.Path path = new android.graphics.Path();
        this.revealPath = path;
        android.graphics.Paint paint = new android.graphics.Paint(7);
        this.revealPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        this.scrimPaint = paint2;
        paint2.setColor(0);
    }

    private void drawDebugCircle(android.graphics.Canvas canvas, int value, float value2) {
        android.graphics.Paint paint = this.debugPaint;
        paint.setColor(value);
        android.graphics.Paint paint2 = this.debugPaint;
        paint2.setStrokeWidth(value2);
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
        float value3 = revealInfo2.centerX;
        float value4 = revealInfo2.centerY;
        float value5 = revealInfo2.radius;
        float value6 = (value2 / 2.0f);
        float value7 = (value5 - value6);
        android.graphics.Paint paint3 = this.debugPaint;
        canvas.drawCircle(value3, value4, value7, paint3);
    }

    private void drawDebugMode(android.graphics.Canvas canvas) {
        com.google.android.material.circularreveal.CircularRevealHelper$Delegate delegate2 = this.delegate;
        delegate2.actualDraw(canvas);
        boolean flag = this.shouldDrawScrim();
        if (!flag) {
            boolean flag2 = this.shouldDrawCircularReveal();
            if (!flag2) {
                this.drawOverlayDrawable(canvas);
                return;
            }
            this.drawDebugCircle(canvas, -16777216, 10.0f);
            this.drawDebugCircle(canvas, -65536, 5.0f);
            this.drawOverlayDrawable(canvas);
            return;
        }
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
        float value = revealInfo2.centerX;
        float value2 = revealInfo2.centerY;
        float value3 = revealInfo2.radius;
        android.graphics.Paint paint = this.scrimPaint;
        canvas.drawCircle(value, value2, value3, paint);
        boolean flag3 = this.shouldDrawCircularReveal();
        if (!flag3) {
            this.drawOverlayDrawable(canvas);
            return;
        }
        this.drawDebugCircle(canvas, -16777216, 10.0f);
        this.drawDebugCircle(canvas, -65536, 5.0f);
        this.drawOverlayDrawable(canvas);
    }

    private void drawOverlayDrawable(android.graphics.Canvas canvas) {
        boolean flag = this.shouldDrawOverlayDrawable();
        if (!flag) {
            return;
        }
        android.graphics.drawable.Drawable drawable = this.overlayDrawable;
        android.graphics.Rect rect = drawable.getBounds();
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
        float value = revealInfo2.centerX;
        int value2 = rect.width();
        float value3 = (float) value2;
        float value4 = (value3 / 2.0f);
        float value5 = (value - value4);
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo3 = this.revealInfo;
        float value6 = revealInfo3.centerY;
        int value7 = rect.height();
        float value8 = (float) value7;
        float value9 = (value8 / 2.0f);
        float value10 = (value6 - value9);
        canvas.translate(value5, value10);
        android.graphics.drawable.Drawable drawable2 = this.overlayDrawable;
        drawable2.draw(canvas);
        float value11 = -value5;
        float value12 = -value10;
        canvas.translate(value11, value12);
    }

    private float getDistanceToFurthestCorner(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo) {
        float value = revealInfo.centerX;
        float value2 = revealInfo.centerY;
        android.view.View view2 = this.view;
        int value3 = view2.getWidth();
        float value4 = (float) value3;
        android.view.View view3 = this.view;
        int value5 = view3.getHeight();
        float value6 = (float) value5;
        return com.google.android.material.math.MathUtils.distanceToFurthestCorner(value, value2, 0.0f, 0.0f, value4, value6);
    }

    private void invalidateRevealInfo() {
        int value = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY;
        if (value != 1) {
            android.view.View view2 = this.view;
            view2.invalidate();
            return;
        }
        android.graphics.Path path = this.revealPath;
        path.rewind();
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
        if (revealInfo2 == null) {
            android.view.View view3 = this.view;
            view3.invalidate();
            return;
        }
        android.graphics.Path path2 = this.revealPath;
        float value2 = revealInfo2.centerX;
        float value3 = revealInfo2.centerY;
        float value4 = revealInfo2.radius;
        android.graphics.Path.Direction direction = android.graphics.Path.Direction.CW;
        path2.addCircle(value2, value3, value4, direction);
        android.view.View view4 = this.view;
        view4.invalidate();
    }

    private boolean shouldDrawCircularReveal() {
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
        if (revealInfo2 == null) {
            int value = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY;
            if (value != 0) {
                int value2 = (1 ^ 1);
                return (value2 != 0);
            }
            if (1 != 0) {
                return false;
            }
            boolean flag = this.hasCircularRevealCache;
            if (!flag) {
                return false;
            }
            return true;
        }
        boolean flag2 = revealInfo2.isInvalid();
        if (!flag2) {
            int value3 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY;
            if (value3 != 0) {
                int value4 = (0 ^ 1);
                return (value4 != 0);
            }
            if (0 != 0) {
                return false;
            }
            boolean flag3 = this.hasCircularRevealCache;
            if (!flag3) {
                return false;
            }
            return true;
        }
        int value5 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY;
        if (value5 != 0) {
            int value6 = (1 ^ 1);
            return (value6 != 0);
        }
        if (1 != 0) {
            return false;
        }
        boolean flag4 = this.hasCircularRevealCache;
        if (!flag4) {
            return false;
        }
        return true;
    }

    private boolean shouldDrawOverlayDrawable() {
        boolean flag = this.buildingCircularRevealCache;
        if (flag) {
            return false;
        }
        android.graphics.drawable.Drawable drawable = this.overlayDrawable;
        if (drawable == null) {
            return false;
        }
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
        if (revealInfo2 == null) {
            return false;
        }
        return true;
    }

    private boolean shouldDrawScrim() {
        boolean flag = this.buildingCircularRevealCache;
        if (flag) {
            return false;
        }
        android.graphics.Paint paint = this.scrimPaint;
        int value = paint.getColor();
        int value2 = android.graphics.Color.alpha(value);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public void buildCircularRevealCache() {
        int value = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY;
        if (value != 0) {
            return;
        }
        this.buildingCircularRevealCache = true;
        this.hasCircularRevealCache = false;
        android.view.View view2 = this.view;
        view2.buildDrawingCache();
        android.view.View view3 = this.view;
        android.graphics.Bitmap bitmap = view3.getDrawingCache();
        if (bitmap != null) {
            if (bitmap == null) {
                this.buildingCircularRevealCache = false;
                this.hasCircularRevealCache = true;
                return;
            }
            android.graphics.Paint paint = this.revealPaint;
            android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
            android.graphics.BitmapShader bitmapShader = new android.graphics.BitmapShader(bitmap, tileMode, tileMode);
            paint.setShader((android.graphics.Shader) bitmapShader);
            this.buildingCircularRevealCache = false;
            this.hasCircularRevealCache = true;
            return;
        }
        android.view.View view4 = this.view;
        int value2 = view4.getWidth();
        if (value2 == 0) {
            if (bitmap == null) {
                this.buildingCircularRevealCache = false;
                this.hasCircularRevealCache = true;
                return;
            }
            android.graphics.Paint paint2 = this.revealPaint;
            android.graphics.Shader.TileMode tileMode2 = android.graphics.Shader.TileMode.CLAMP;
            android.graphics.BitmapShader bitmapShader2 = new android.graphics.BitmapShader(bitmap, tileMode2, tileMode2);
            paint2.setShader((android.graphics.Shader) bitmapShader2);
            this.buildingCircularRevealCache = false;
            this.hasCircularRevealCache = true;
            return;
        }
        android.view.View view5 = this.view;
        int value3 = view5.getHeight();
        if (value3 == 0) {
            if (bitmap == null) {
                this.buildingCircularRevealCache = false;
                this.hasCircularRevealCache = true;
                return;
            }
            android.graphics.Paint paint3 = this.revealPaint;
            android.graphics.Shader.TileMode tileMode3 = android.graphics.Shader.TileMode.CLAMP;
            android.graphics.BitmapShader bitmapShader3 = new android.graphics.BitmapShader(bitmap, tileMode3, tileMode3);
            paint3.setShader((android.graphics.Shader) bitmapShader3);
            this.buildingCircularRevealCache = false;
            this.hasCircularRevealCache = true;
            return;
        }
        android.view.View view6 = this.view;
        int value4 = view6.getWidth();
        android.view.View view7 = this.view;
        int value5 = view7.getHeight();
        android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
        android.graphics.Bitmap bitmap2 = android.graphics.Bitmap.createBitmap(value4, value5, config);
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap2);
        android.view.View view8 = this.view;
        view8.draw(canvas);
        if (bitmap2 == null) {
            this.buildingCircularRevealCache = false;
            this.hasCircularRevealCache = true;
            return;
        }
        android.graphics.Paint paint4 = this.revealPaint;
        android.graphics.Shader.TileMode tileMode4 = android.graphics.Shader.TileMode.CLAMP;
        android.graphics.BitmapShader bitmapShader4 = new android.graphics.BitmapShader(bitmap2, tileMode4, tileMode4);
        paint4.setShader((android.graphics.Shader) bitmapShader4);
        this.buildingCircularRevealCache = false;
        this.hasCircularRevealCache = true;
    }

    public void destroyCircularRevealCache() {
        int value = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY;
        if (value != 0) {
            return;
        }
        this.hasCircularRevealCache = false;
        android.view.View view2 = this.view;
        view2.destroyDrawingCache();
        android.graphics.Paint paint = this.revealPaint;
        paint.setShader((android.graphics.Shader) null);
        android.view.View view3 = this.view;
        view3.invalidate();
    }

    public void draw(android.graphics.Canvas canvas) {
        boolean flag = this.shouldDrawCircularReveal();
        if (!flag) {
            com.google.android.material.circularreveal.CircularRevealHelper$Delegate delegate2 = this.delegate;
            delegate2.actualDraw(canvas);
            boolean flag2 = this.shouldDrawScrim();
            if (!flag2) {
                this.drawOverlayDrawable(canvas);
                return;
            }
            android.view.View view2 = this.view;
            int value = view2.getWidth();
            float value2 = (float) value;
            android.view.View view3 = this.view;
            int value3 = view3.getHeight();
            float value4 = (float) value3;
            android.graphics.Paint paint = this.scrimPaint;
            canvas.drawRect(0.0f, 0.0f, value2, value4, paint);
            this.drawOverlayDrawable(canvas);
            return;
        }
        int value5 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY;
        if (value5 == 0) {
            com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
            float value6 = revealInfo2.centerX;
            float value7 = revealInfo2.centerY;
            float value8 = revealInfo2.radius;
            android.graphics.Paint paint2 = this.revealPaint;
            canvas.drawCircle(value6, value7, value8, paint2);
            boolean flag3 = this.shouldDrawScrim();
            if (!flag3) {
                this.drawOverlayDrawable(canvas);
                return;
            }
            com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo3 = this.revealInfo;
            float value9 = revealInfo3.centerX;
            float value10 = revealInfo3.centerY;
            float value11 = revealInfo3.radius;
            android.graphics.Paint paint3 = this.scrimPaint;
            canvas.drawCircle(value9, value10, value11, paint3);
            this.drawOverlayDrawable(canvas);
            return;
        }
        if (value5 == 1) {
            int value12 = canvas.save();
            android.graphics.Path path = this.revealPath;
            canvas.clipPath(path);
            com.google.android.material.circularreveal.CircularRevealHelper$Delegate delegate3 = this.delegate;
            delegate3.actualDraw(canvas);
            boolean flag4 = this.shouldDrawScrim();
            if (!flag4) {
                canvas.restoreToCount(value12);
                this.drawOverlayDrawable(canvas);
                return;
            }
            android.view.View view4 = this.view;
            int value13 = view4.getWidth();
            float value14 = (float) value13;
            android.view.View view5 = this.view;
            int value15 = view5.getHeight();
            float value16 = (float) value15;
            android.graphics.Paint paint4 = this.scrimPaint;
            canvas.drawRect(0.0f, 0.0f, value14, value16, paint4);
            canvas.restoreToCount(value12);
            this.drawOverlayDrawable(canvas);
            return;
        }
        if (value5 != 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported strategy ");
            stringBuilder.append(value5);
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        com.google.android.material.circularreveal.CircularRevealHelper$Delegate delegate4 = this.delegate;
        delegate4.actualDraw(canvas);
        boolean flag5 = this.shouldDrawScrim();
        if (!flag5) {
            this.drawOverlayDrawable(canvas);
            return;
        }
        android.view.View view6 = this.view;
        int value17 = view6.getWidth();
        float value18 = (float) value17;
        android.view.View view7 = this.view;
        int value19 = view7.getHeight();
        float value20 = (float) value19;
        android.graphics.Paint paint5 = this.scrimPaint;
        canvas.drawRect(0.0f, 0.0f, value18, value20, paint5);
        this.drawOverlayDrawable(canvas);
    }

    public android.graphics.drawable.Drawable getCircularRevealOverlayDrawable() {
        return this.overlayDrawable;
    }

    public int getCircularRevealScrimColor() {
        android.graphics.Paint paint = this.scrimPaint;
        return paint.getColor();
    }

    public com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo getRevealInfo() {
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
        if (revealInfo2 != null) {
            com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo3 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(revealInfo2);
            boolean flag = revealInfo3.isInvalid();
            if (!flag) {
                return revealInfo3;
            }
            float value = this.getDistanceToFurthestCorner(revealInfo3);
            revealInfo3.radius = value;
            return revealInfo3;
        }
        return null;
    }

    public boolean isOpaque() {
        com.google.android.material.circularreveal.CircularRevealHelper$Delegate delegate2 = this.delegate;
        boolean flag = delegate2.actualIsOpaque();
        if (!flag) {
            return false;
        }
        boolean flag2 = this.shouldDrawCircularReveal();
        if (flag2) {
            return false;
        }
        return true;
    }

    public void setCircularRevealOverlayDrawable(android.graphics.drawable.Drawable drawable) {
        this.overlayDrawable = drawable;
        android.view.View view2 = this.view;
        view2.invalidate();
    }

    public void setCircularRevealScrimColor(int value) {
        android.graphics.Paint paint = this.scrimPaint;
        paint.setColor(value);
        android.view.View view2 = this.view;
        view2.invalidate();
    }

    public void setRevealInfo(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo) {
        if (revealInfo != null) {
            com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = this.revealInfo;
            if (revealInfo2 != null) {
                revealInfo2.set(revealInfo);
                float value = revealInfo.radius;
                float value2 = this.getDistanceToFurthestCorner(revealInfo);
                boolean flag = com.google.android.material.math.MathUtils.geq(value, value2, 9.999999747378752e-05f);
                if (!flag) {
                    this.invalidateRevealInfo();
                    return;
                }
                com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo3 = this.revealInfo;
                revealInfo3.radius = 3.4028234663852886e+38f;
                this.invalidateRevealInfo();
                return;
            }
            com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo4 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(revealInfo);
            this.revealInfo = revealInfo4;
            float value3 = revealInfo.radius;
            float value4 = this.getDistanceToFurthestCorner(revealInfo);
            boolean flag2 = com.google.android.material.math.MathUtils.geq(value3, value4, 9.999999747378752e-05f);
            if (!flag2) {
                this.invalidateRevealInfo();
                return;
            }
            com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo5 = this.revealInfo;
            revealInfo5.radius = 3.4028234663852886e+38f;
            this.invalidateRevealInfo();
            return;
        }
        this.revealInfo = null;
        this.invalidateRevealInfo();
    }
}
