package androidx.viewpager2.widget;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2$PageTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class CompositePageTransformer implements ViewPager2$PageTransformer {
    private final List mTransformers = new ArrayList();

    public void addTransformer(ViewPager2$PageTransformer pageTransformer) {
        this.mTransformers.add(pageTransformer);
    }

    public void removeTransformer(ViewPager2$PageTransformer pageTransformer) {
        this.mTransformers.remove(pageTransformer);
    }

    public void transformPage(View view, float amount) {
        Iterator iterator = this.mTransformers.iterator();

        while (iterator.hasNext()) {
            ((ViewPager2$PageTransformer)iterator.next()).transformPage(view, amount);
        }
    }
}
