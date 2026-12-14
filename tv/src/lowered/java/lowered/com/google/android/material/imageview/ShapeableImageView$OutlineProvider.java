package lowered.com.google.android.material.imageview;

/** com.google.android.material.imageview.ShapeableImageView$OutlineProvider */
public final class ShapeableImageView$OutlineProvider {
    /** Landroid/graphics/Rect; */
    public Object rect;
    /** Lcom/google/android/material/imageview/ShapeableImageView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/imageview/ShapeableImageView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).this$0 = arg1;
        ((api.android.view.ViewOutlineProvider) self).$init();
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).rect = arg1;
        return;
    }

    /** getOutline(Landroid/view/View;Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).this$0;
                    arg1 = api.com.google.android.material.imageview.ShapeableImageView.access$000(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).this$0;
                    arg1 = api.com.google.android.material.imageview.ShapeableImageView.access$100(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).this$0;
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    o1 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).this$0;
                    o1 = api.com.google.android.material.imageview.ShapeableImageView.access$000(o1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(o1);
                    api.com.google.android.material.imageview.ShapeableImageView.access$102(arg1, o0);
                case 4:
                    arg1 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).this$0;
                    arg1 = api.com.google.android.material.imageview.ShapeableImageView.access$200(arg1);
                    o0 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).rect;
                    ((api.android.graphics.RectF) arg1).round(o0);
                    arg1 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).this$0;
                    arg1 = api.com.google.android.material.imageview.ShapeableImageView.access$100(arg1);
                    o0 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).rect;
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(o0);
                    arg1 = ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) self).this$0;
                    arg1 = api.com.google.android.material.imageview.ShapeableImageView.access$100(arg1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).getOutline(arg2);
                    return;
            }
        }
    }
}
