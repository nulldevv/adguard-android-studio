package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.R.id;

class ItemTouchUIUtilImpl implements ItemTouchUIUtil {
    static final ItemTouchUIUtil INSTANCE = new ItemTouchUIUtilImpl();

    public ItemTouchUIUtilImpl() {
    }

    private static float findMaxElevation(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float amount = 0.0F;
        int number = 0;

        while (number < childCount) {
            View childAt = recyclerView.getChildAt(number);
            float amount2;
            if (childAt == view) {
                amount2 = amount;
            } else {
                float elevation = ViewCompat.getElevation(childAt);
                amount2 = amount;
                if (elevation > amount) {
                    amount2 = elevation;
                }
            }

            number++;
            amount = amount2;
        }

        return amount;
    }

    public void clearView(View view) {
        Object tag = view.getTag(id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            ViewCompat.setElevation(view, (Float)tag);
        }

        view.setTag(id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0F);
        view.setTranslationY(0.0F);
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, View view, float amount, float amount2, int number, boolean flag) {
        if (flag && view.getTag(id.item_touch_helper_previous_elevation) == null) {
            float elevation = ViewCompat.getElevation(view);
            ViewCompat.setElevation(view, findMaxElevation(recyclerView, view) + 1.0F);
            view.setTag(id.item_touch_helper_previous_elevation, elevation);
        }

        view.setTranslationX(amount);
        view.setTranslationY(amount2);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, View view, float amount, float amount2, int number, boolean flag) {
    }

    public void onSelected(View view) {
    }
}
