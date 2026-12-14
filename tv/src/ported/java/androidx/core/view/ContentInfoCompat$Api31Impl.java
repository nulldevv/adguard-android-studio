package androidx.core.view;

/** ContentInfoCompat.java */
final class ContentInfoCompat$Api31Impl {
    private ContentInfoCompat$Api31Impl() {}

    public static android.util.Pair partition(android.view.ContentInfo contentInfo, java.util.function.Predicate predicate) {
        android.content.ClipData clipData = contentInfo.getClip();
        int value = clipData.getItemCount();
        if (value != 1) {
            java.util.Objects.requireNonNull((Object) predicate);
            androidx.core.view.b item = new androidx.core.view.b(predicate);
            android.util.Pair pair = androidx.core.view.ContentInfoCompat.partition(clipData, (androidx.core.util.Predicate) item);
            Object object = pair.first;
            if (object != null) {
                Object object2 = pair.second;
                if (object2 != null) {
                    android.view.ContentInfo.Builder builder = new android.view.ContentInfo.Builder(contentInfo);
                    Object object3 = pair.first;
                    android.content.ClipData clipData2 = (android.content.ClipData) object3;
                    android.view.ContentInfo.Builder builder2 = builder.setClip(clipData2);
                    android.view.ContentInfo contentInfo2 = builder2.build();
                    android.view.ContentInfo.Builder builder3 = new android.view.ContentInfo.Builder(contentInfo);
                    Object object4 = pair.second;
                    android.content.ClipData clipData3 = (android.content.ClipData) object4;
                    android.view.ContentInfo.Builder builder4 = builder3.setClip(clipData3);
                    android.view.ContentInfo contentInfo3 = builder4.build();
                    return android.util.Pair.create((Object) contentInfo2, (Object) contentInfo3);
                }
                return android.util.Pair.create((Object) contentInfo, (Object) null);
            }
            return android.util.Pair.create((Object) null, (Object) contentInfo);
        }
        android.content.ClipData.Item item2 = clipData.getItemAt(0);
        boolean flag = predicate.test((Object) item2);
        if (!flag) {
            if (!flag) {
                return android.util.Pair.create((Object) null, (Object) contentInfo);
            }
            return android.util.Pair.create((Object) null, (Object) null);
        }
        if (!flag) {
            return android.util.Pair.create((Object) contentInfo, (Object) contentInfo);
        }
        return android.util.Pair.create((Object) contentInfo, (Object) null);
    }
}
