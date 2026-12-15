package com.google.android.material.color.utilities;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class QuantizerCelebi {
    private QuantizerCelebi() {
    }

    public static Map quantize(int[] indices, int number) {
        Set set = new QuantizerWu().quantize(indices, number).colorToCount.keySet();
        int[] indices2 = new int[set.size()];
        Iterator iterator = set.iterator();

        for (int index = 0; iterator.hasNext(); index++) {
            indices2[index] = (Integer)iterator.next();
        }

        return QuantizerWsmeans.quantize(indices, indices2, number);
    }
}
