package androidx.appcompat.widget;

/** SuggestionsAdapter.java */
final class SuggestionsAdapter$ChildViewCache {
    public final android.widget.ImageView mIcon1;
    public final android.widget.ImageView mIcon2;
    public final android.widget.ImageView mIconRefine;
    public final android.widget.TextView mText1;
    public final android.widget.TextView mText2;

    public SuggestionsAdapter$ChildViewCache(android.view.View view) {
        android.view.View view2 = view.findViewById(0x1020014);
        android.widget.TextView textView = (android.widget.TextView) view2;
        this.mText1 = textView;
        android.view.View view3 = view.findViewById(0x1020015);
        android.widget.TextView textView2 = (android.widget.TextView) view3;
        this.mText2 = textView2;
        android.view.View view4 = view.findViewById(0x1020007);
        android.widget.ImageView imageView = (android.widget.ImageView) view4;
        this.mIcon1 = imageView;
        android.view.View view5 = view.findViewById(0x1020008);
        android.widget.ImageView imageView2 = (android.widget.ImageView) view5;
        this.mIcon2 = imageView2;
        int value = androidx.appcompat.R.id.edit_query;
        android.view.View view6 = view.findViewById(value);
        android.widget.ImageView imageView3 = (android.widget.ImageView) view6;
        this.mIconRefine = imageView3;
    }
}
