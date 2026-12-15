package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import com.google.android.material.shadow.ShadowRenderer;
import com.google.android.material.shape.ShapePath$ShadowCompatOperation;
import java.util.Iterator;
import java.util.List;

/** ShapePath.java */
class ShapePath$1 extends ShapePath$ShadowCompatOperation {
    final ShapePath this$0;
    final List val$operations;
    final Matrix val$transformCopy;

    public ShapePath$1(ShapePath this$0, List val$operations, Matrix val$transformCopy) {
        this.this$0 = this$0;
        this.val$operations = val$operations;
        this.val$transformCopy = val$transformCopy;
    }

    public void draw(Matrix matrix, ShadowRenderer shadowRenderer, int number, Canvas canvas) {
        Iterator iterator = this.val$operations.iterator();

        while (iterator.hasNext()) {
            ((ShapePath$ShadowCompatOperation)iterator.next()).draw(this.val$transformCopy, shadowRenderer, number, canvas);
        }
    }
}
