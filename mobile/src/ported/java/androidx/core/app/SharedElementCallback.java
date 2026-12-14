package androidx.core.app;

/** SharedElementCallback.java */
public abstract class SharedElementCallback {
    private static final String BUNDLE_SNAPSHOT_BITMAP = "sharedElement:snapshot:bitmap";
    private static final String BUNDLE_SNAPSHOT_IMAGE_MATRIX = "sharedElement:snapshot:imageMatrix";
    private static final String BUNDLE_SNAPSHOT_IMAGE_SCALETYPE = "sharedElement:snapshot:imageScaleType";
    private static final int MAX_IMAGE_SIZE = 0x100000;
    private android.graphics.Matrix mTempMatrix;

    public SharedElementCallback() {}

    private static android.graphics.Bitmap createDrawableBitmap(android.graphics.drawable.Drawable drawable) {
        int value = drawable.getIntrinsicWidth();
        int value2 = drawable.getIntrinsicHeight();
        if (value <= 0) {
            return null;
        }
        if (value2 > 0) {
            int value3 = (value * value2);
            float value4 = (float) value3;
            float value5 = (1048576.0f / value4);
            float value6 = Math.min(1.0f, value5);
            boolean flag = drawable instanceof android.graphics.drawable.BitmapDrawable;
            if (!flag) {
                float value7 = (float) value;
                float value8 = (value7 * value6);
                int value9 = (int) value8;
                float value10 = (float) value2;
                float value11 = (value10 * value6);
                int value12 = (int) value11;
                android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
                android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(value9, value12, config);
                android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
                android.graphics.Rect rect = drawable.getBounds();
                int value13 = rect.left;
                int value14 = rect.top;
                int value15 = rect.right;
                int value16 = rect.bottom;
                drawable.setBounds(0, 0, value9, value12);
                drawable.draw(canvas);
                drawable.setBounds(value13, value14, value15, value16);
                return bitmap;
            }
            int value17 = (value6 == 1.0f ? 0 : value6 > 1.0f ? 1 : -1);
            if (value17 != 0) {
                float value18 = (float) value;
                float value19 = (value18 * value6);
                int value20 = (int) value19;
                float value21 = (float) value2;
                float value22 = (value21 * value6);
                int value23 = (int) value22;
                android.graphics.Bitmap.Config config2 = android.graphics.Bitmap.Config.ARGB_8888;
                android.graphics.Bitmap bitmap2 = android.graphics.Bitmap.createBitmap(value20, value23, config2);
                android.graphics.Canvas canvas2 = new android.graphics.Canvas(bitmap2);
                android.graphics.Rect rect2 = drawable.getBounds();
                int value24 = rect2.left;
                int value25 = rect2.top;
                int value26 = rect2.right;
                int value27 = rect2.bottom;
                drawable.setBounds(0, 0, value20, value23);
                drawable.draw(canvas2);
                drawable.setBounds(value24, value25, value26, value27);
                return bitmap2;
            }
            android.graphics.drawable.BitmapDrawable bitmapDrawable = (android.graphics.drawable.BitmapDrawable) drawable;
            return bitmapDrawable.getBitmap();
        }
        return null;
    }

    public android.os.Parcelable onCaptureSharedElementSnapshot(android.view.View view, android.graphics.Matrix matrix, android.graphics.RectF rectF) {
        boolean flag = view instanceof android.widget.ImageView;
        if (!flag) {
            float value = rectF.width();
            int value2 = Math.round(value);
            float value3 = rectF.height();
            int value4 = Math.round(value3);
            if (value2 <= 0) {
                return null;
            }
            if (value4 <= 0) {
                return null;
            }
            int value5 = (value2 * value4);
            float value6 = (float) value5;
            float value7 = (1048576.0f / value6);
            float value8 = Math.min(1.0f, value7);
            float value9 = (float) value2;
            float value10 = (value9 * value8);
            int value11 = (int) value10;
            float value12 = (float) value4;
            float value13 = (value12 * value8);
            int value14 = (int) value13;
            android.graphics.Matrix matrix2 = this.mTempMatrix;
            if (matrix2 != null) {
                android.graphics.Matrix matrix3 = this.mTempMatrix;
                matrix3.set(matrix);
                android.graphics.Matrix matrix4 = this.mTempMatrix;
                float value15 = rectF.left;
                float value16 = -value15;
                float value17 = rectF.top;
                float value18 = -value17;
                matrix4.postTranslate(value16, value18);
                android.graphics.Matrix matrix5 = this.mTempMatrix;
                matrix5.postScale(value8, value8);
                android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
                android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(value11, value14, config);
                android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
                android.graphics.Matrix matrix6 = this.mTempMatrix;
                canvas.concat(matrix6);
                view.draw(canvas);
                return bitmap;
            }
            android.graphics.Matrix matrix7 = new android.graphics.Matrix();
            this.mTempMatrix = matrix7;
            android.graphics.Matrix matrix8 = this.mTempMatrix;
            matrix8.set(matrix);
            android.graphics.Matrix matrix9 = this.mTempMatrix;
            float value19 = rectF.left;
            float value20 = -value19;
            float value21 = rectF.top;
            float value22 = -value21;
            matrix9.postTranslate(value20, value22);
            android.graphics.Matrix matrix10 = this.mTempMatrix;
            matrix10.postScale(value8, value8);
            android.graphics.Bitmap.Config config2 = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap2 = android.graphics.Bitmap.createBitmap(value11, value14, config2);
            android.graphics.Canvas canvas2 = new android.graphics.Canvas(bitmap2);
            android.graphics.Matrix matrix11 = this.mTempMatrix;
            canvas2.concat(matrix11);
            view.draw(canvas2);
            return bitmap2;
        }
        android.widget.ImageView imageView = (android.widget.ImageView) view;
        android.graphics.drawable.Drawable drawable = imageView.getDrawable();
        android.graphics.drawable.Drawable drawable2 = ((android.view.View) imageView).getBackground();
        if (drawable == null) {
            float value23 = rectF.width();
            int value24 = Math.round(value23);
            float value25 = rectF.height();
            int value26 = Math.round(value25);
            if (value24 <= 0) {
                return null;
            }
            if (value26 <= 0) {
                return null;
            }
            int value27 = (value24 * value26);
            float value28 = (float) value27;
            float value29 = (1048576.0f / value28);
            float value30 = Math.min(1.0f, value29);
            float value31 = (float) value24;
            float value32 = (value31 * value30);
            int value33 = (int) value32;
            float value34 = (float) value26;
            float value35 = (value34 * value30);
            int value36 = (int) value35;
            android.graphics.Matrix matrix12 = this.mTempMatrix;
            if (matrix12 != null) {
                android.graphics.Matrix matrix13 = this.mTempMatrix;
                matrix13.set(matrix);
                android.graphics.Matrix matrix14 = this.mTempMatrix;
                float value37 = rectF.left;
                float value38 = -value37;
                float value39 = rectF.top;
                float value40 = -value39;
                matrix14.postTranslate(value38, value40);
                android.graphics.Matrix matrix15 = this.mTempMatrix;
                matrix15.postScale(value30, value30);
                android.graphics.Bitmap.Config config3 = android.graphics.Bitmap.Config.ARGB_8888;
                android.graphics.Bitmap bitmap3 = android.graphics.Bitmap.createBitmap(value33, value36, config3);
                android.graphics.Canvas canvas3 = new android.graphics.Canvas(bitmap3);
                android.graphics.Matrix matrix16 = this.mTempMatrix;
                canvas3.concat(matrix16);
                view.draw(canvas3);
                return bitmap3;
            }
            android.graphics.Matrix matrix17 = new android.graphics.Matrix();
            this.mTempMatrix = matrix17;
            android.graphics.Matrix matrix18 = this.mTempMatrix;
            matrix18.set(matrix);
            android.graphics.Matrix matrix19 = this.mTempMatrix;
            float value41 = rectF.left;
            float value42 = -value41;
            float value43 = rectF.top;
            float value44 = -value43;
            matrix19.postTranslate(value42, value44);
            android.graphics.Matrix matrix20 = this.mTempMatrix;
            matrix20.postScale(value30, value30);
            android.graphics.Bitmap.Config config4 = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap4 = android.graphics.Bitmap.createBitmap(value33, value36, config4);
            android.graphics.Canvas canvas4 = new android.graphics.Canvas(bitmap4);
            android.graphics.Matrix matrix21 = this.mTempMatrix;
            canvas4.concat(matrix21);
            view.draw(canvas4);
            return bitmap4;
        }
        if (drawable2 != null) {
            float value45 = rectF.width();
            int value46 = Math.round(value45);
            float value47 = rectF.height();
            int value48 = Math.round(value47);
            if (value46 <= 0) {
                return null;
            }
            if (value48 <= 0) {
                return null;
            }
            int value49 = (value46 * value48);
            float value50 = (float) value49;
            float value51 = (1048576.0f / value50);
            float value52 = Math.min(1.0f, value51);
            float value53 = (float) value46;
            float value54 = (value53 * value52);
            int value55 = (int) value54;
            float value56 = (float) value48;
            float value57 = (value56 * value52);
            int value58 = (int) value57;
            android.graphics.Matrix matrix22 = this.mTempMatrix;
            if (matrix22 != null) {
                android.graphics.Matrix matrix23 = this.mTempMatrix;
                matrix23.set(matrix);
                android.graphics.Matrix matrix24 = this.mTempMatrix;
                float value59 = rectF.left;
                float value60 = -value59;
                float value61 = rectF.top;
                float value62 = -value61;
                matrix24.postTranslate(value60, value62);
                android.graphics.Matrix matrix25 = this.mTempMatrix;
                matrix25.postScale(value52, value52);
                android.graphics.Bitmap.Config config5 = android.graphics.Bitmap.Config.ARGB_8888;
                android.graphics.Bitmap bitmap5 = android.graphics.Bitmap.createBitmap(value55, value58, config5);
                android.graphics.Canvas canvas5 = new android.graphics.Canvas(bitmap5);
                android.graphics.Matrix matrix26 = this.mTempMatrix;
                canvas5.concat(matrix26);
                view.draw(canvas5);
                return bitmap5;
            }
            android.graphics.Matrix matrix27 = new android.graphics.Matrix();
            this.mTempMatrix = matrix27;
            android.graphics.Matrix matrix28 = this.mTempMatrix;
            matrix28.set(matrix);
            android.graphics.Matrix matrix29 = this.mTempMatrix;
            float value63 = rectF.left;
            float value64 = -value63;
            float value65 = rectF.top;
            float value66 = -value65;
            matrix29.postTranslate(value64, value66);
            android.graphics.Matrix matrix30 = this.mTempMatrix;
            matrix30.postScale(value52, value52);
            android.graphics.Bitmap.Config config6 = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap6 = android.graphics.Bitmap.createBitmap(value55, value58, config6);
            android.graphics.Canvas canvas6 = new android.graphics.Canvas(bitmap6);
            android.graphics.Matrix matrix31 = this.mTempMatrix;
            canvas6.concat(matrix31);
            view.draw(canvas6);
            return bitmap6;
        }
        android.graphics.Bitmap bitmap7 = androidx.core.app.SharedElementCallback.createDrawableBitmap(drawable);
        if (bitmap7 == null) {
            float value67 = rectF.width();
            int value68 = Math.round(value67);
            float value69 = rectF.height();
            int value70 = Math.round(value69);
            if (value68 <= 0) {
                return null;
            }
            if (value70 <= 0) {
                return null;
            }
            int value71 = (value68 * value70);
            float value72 = (float) value71;
            float value73 = (1048576.0f / value72);
            float value74 = Math.min(1.0f, value73);
            float value75 = (float) value68;
            float value76 = (value75 * value74);
            int value77 = (int) value76;
            float value78 = (float) value70;
            float value79 = (value78 * value74);
            int value80 = (int) value79;
            android.graphics.Matrix matrix32 = this.mTempMatrix;
            if (matrix32 != null) {
                android.graphics.Matrix matrix33 = this.mTempMatrix;
                matrix33.set(matrix);
                android.graphics.Matrix matrix34 = this.mTempMatrix;
                float value81 = rectF.left;
                float value82 = -value81;
                float value83 = rectF.top;
                float value84 = -value83;
                matrix34.postTranslate(value82, value84);
                android.graphics.Matrix matrix35 = this.mTempMatrix;
                matrix35.postScale(value74, value74);
                android.graphics.Bitmap.Config config7 = android.graphics.Bitmap.Config.ARGB_8888;
                android.graphics.Bitmap bitmap8 = android.graphics.Bitmap.createBitmap(value77, value80, config7);
                android.graphics.Canvas canvas7 = new android.graphics.Canvas(bitmap8);
                android.graphics.Matrix matrix36 = this.mTempMatrix;
                canvas7.concat(matrix36);
                view.draw(canvas7);
                return bitmap8;
            }
            android.graphics.Matrix matrix37 = new android.graphics.Matrix();
            this.mTempMatrix = matrix37;
            android.graphics.Matrix matrix38 = this.mTempMatrix;
            matrix38.set(matrix);
            android.graphics.Matrix matrix39 = this.mTempMatrix;
            float value85 = rectF.left;
            float value86 = -value85;
            float value87 = rectF.top;
            float value88 = -value87;
            matrix39.postTranslate(value86, value88);
            android.graphics.Matrix matrix40 = this.mTempMatrix;
            matrix40.postScale(value74, value74);
            android.graphics.Bitmap.Config config8 = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap9 = android.graphics.Bitmap.createBitmap(value77, value80, config8);
            android.graphics.Canvas canvas8 = new android.graphics.Canvas(bitmap9);
            android.graphics.Matrix matrix41 = this.mTempMatrix;
            canvas8.concat(matrix41);
            view.draw(canvas8);
            return bitmap9;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putParcelable("sharedElement:snapshot:bitmap", (android.os.Parcelable) bitmap7);
        android.widget.ImageView.ScaleType scaleType = imageView.getScaleType();
        String text = scaleType.toString();
        ((android.os.BaseBundle) bundle).putString("sharedElement:snapshot:imageScaleType", text);
        android.widget.ImageView.ScaleType scaleType2 = imageView.getScaleType();
        android.widget.ImageView.ScaleType scaleType3 = android.widget.ImageView.ScaleType.MATRIX;
        if (scaleType2 != scaleType3) {
            return bundle;
        }
        android.graphics.Matrix matrix42 = imageView.getImageMatrix();
        float[] array = new float[9];
        matrix42.getValues(array);
        bundle.putFloatArray("sharedElement:snapshot:imageMatrix", array);
        return bundle;
    }

    public android.view.View onCreateSnapshotView(android.content.Context context, android.os.Parcelable parcelable) {
        boolean flag = parcelable instanceof android.os.Bundle;
        if (!flag) {
            boolean flag2 = parcelable instanceof android.graphics.Bitmap;
            if (!flag2) {
                return null;
            }
            android.graphics.Bitmap bitmap = (android.graphics.Bitmap) parcelable;
            android.widget.ImageView imageView = new android.widget.ImageView(context);
            imageView.setImageBitmap(bitmap);
            return imageView;
        }
        android.os.Bundle bundle = (android.os.Bundle) parcelable;
        android.os.Parcelable parcelable2 = bundle.getParcelable("sharedElement:snapshot:bitmap");
        android.graphics.Bitmap bitmap2 = (android.graphics.Bitmap) parcelable2;
        if (bitmap2 != null) {
            android.widget.ImageView imageView2 = new android.widget.ImageView(context);
            imageView2.setImageBitmap(bitmap2);
            String text = ((android.os.BaseBundle) bundle).getString("sharedElement:snapshot:imageScaleType");
            android.widget.ImageView.ScaleType scaleType = android.widget.ImageView.ScaleType.valueOf(text);
            imageView2.setScaleType(scaleType);
            android.widget.ImageView.ScaleType scaleType2 = imageView2.getScaleType();
            android.widget.ImageView.ScaleType scaleType3 = android.widget.ImageView.ScaleType.MATRIX;
            if (scaleType2 != scaleType3) {
                return imageView2;
            }
            float[] array = bundle.getFloatArray("sharedElement:snapshot:imageMatrix");
            android.graphics.Matrix matrix = new android.graphics.Matrix();
            matrix.setValues(array);
            imageView2.setImageMatrix(matrix);
            return imageView2;
        }
        return null;
    }

    public void onMapSharedElements(java.util.List list, java.util.Map map) {

    }

    public void onRejectSharedElements(java.util.List list) {

    }

    public void onSharedElementEnd(java.util.List list, java.util.List list2, java.util.List list3) {

    }

    public void onSharedElementStart(java.util.List list, java.util.List list2, java.util.List list3) {

    }

    public void onSharedElementsArrived(java.util.List list, java.util.List list2, androidx.core.app.SharedElementCallback$OnSharedElementsReadyListener onSharedElementsReadyListener) {
        onSharedElementsReadyListener.onSharedElementsReady();
    }
}
