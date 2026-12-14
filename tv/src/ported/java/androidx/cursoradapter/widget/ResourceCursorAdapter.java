package androidx.cursoradapter.widget;

/** ResourceCursorAdapter.java */
public abstract class ResourceCursorAdapter extends androidx.cursoradapter.widget.CursorAdapter {
    private int mDropDownLayout;
    private android.view.LayoutInflater mInflater;
    private int mLayout;

    public ResourceCursorAdapter(android.content.Context context, int value, android.database.Cursor cursor) {
        super(context, cursor);
        this.mDropDownLayout = value;
        this.mLayout = value;
        Object object = context.getSystemService("layout_inflater");
        android.view.LayoutInflater layoutInflater = (android.view.LayoutInflater) object;
        this.mInflater = layoutInflater;
    }

    public ResourceCursorAdapter(android.content.Context context, int value, android.database.Cursor cursor, int value2) {
        super(context, cursor, value2);
        this.mDropDownLayout = value;
        this.mLayout = value;
        Object object = context.getSystemService("layout_inflater");
        android.view.LayoutInflater layoutInflater = (android.view.LayoutInflater) object;
        this.mInflater = layoutInflater;
    }

    public ResourceCursorAdapter(android.content.Context context, int value, android.database.Cursor cursor, boolean flag) {
        super(context, cursor, flag);
        this.mDropDownLayout = value;
        this.mLayout = value;
        Object object = context.getSystemService("layout_inflater");
        android.view.LayoutInflater layoutInflater = (android.view.LayoutInflater) object;
        this.mInflater = layoutInflater;
    }

    public android.view.View newDropDownView(android.content.Context context, android.database.Cursor cursor, android.view.ViewGroup viewGroup) {
        android.view.LayoutInflater layoutInflater = this.mInflater;
        int value = this.mDropDownLayout;
        return layoutInflater.inflate(value, viewGroup, false);
    }

    public android.view.View newView(android.content.Context context, android.database.Cursor cursor, android.view.ViewGroup viewGroup) {
        android.view.LayoutInflater layoutInflater = this.mInflater;
        int value = this.mLayout;
        return layoutInflater.inflate(value, viewGroup, false);
    }

    public void setDropDownViewResource(int value) {
        this.mDropDownLayout = value;
    }

    public void setViewResource(int value) {
        this.mLayout = value;
    }
}
