package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cursoradapter.widget.SimpleCursorAdapter$CursorToStringConverter;
import androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder;

public class SimpleCursorAdapter extends ResourceCursorAdapter {
    private SimpleCursorAdapter$CursorToStringConverter mCursorToStringConverter;
    protected int[] mFrom;
    String[] mOriginalFrom;
    private int mStringConversionColumn = -1;
    protected int[] mTo;
    private SimpleCursorAdapter$ViewBinder mViewBinder;

    public SimpleCursorAdapter(Context context, int number, Cursor cursor, String[] mOriginalFrom, int[] mTo) {
        super(context, number, cursor);
        this.mTo = mTo;
        this.mOriginalFrom = mOriginalFrom;
        this.findColumns(cursor, mOriginalFrom);
    }

    public SimpleCursorAdapter(Context context, int number, Cursor cursor, String[] mOriginalFrom, int[] mTo, int number2) {
        super(context, number, cursor, number2);
        this.mTo = mTo;
        this.mOriginalFrom = mOriginalFrom;
        this.findColumns(cursor, mOriginalFrom);
    }

    private void findColumns(Cursor cursor, String[] strings) {
        if (cursor != null) {
            int number = strings.length;
            int[] mFrom = this.mFrom;
            if (mFrom == null || mFrom.length != number) {
                this.mFrom = new int[number];
            }

            for (int index = 0; index < number; index++) {
                this.mFrom[index] = cursor.getColumnIndexOrThrow(strings[index]);
            }
        } else {
            this.mFrom = null;
        }
    }

    public void bindView(View view, Context context, Cursor cursor) {
        SimpleCursorAdapter$ViewBinder mViewBinder = this.mViewBinder;
        int[] mTo = this.mTo;
        int number = mTo.length;
        int[] mFrom = this.mFrom;

        for (int index = 0; index < number; index++) {
            View view2 = view.findViewById(mTo[index]);
            if (view2 != null && (mViewBinder == null || !mViewBinder.setViewValue(view2, cursor, mFrom[index]))) {
                String string = cursor.getString(mFrom[index]);
                String text = string;
                if (string == null) {
                    text = "";
                }

                if (view2 instanceof TextView) {
                    this.setViewText((TextView)view2, text);
                } else {
                    if (!(view2 instanceof ImageView)) {
                        StringBuilder builder = new StringBuilder();
                        builder.append(view2.getClass().getName());
                        builder.append(" is not a ");
                        builder.append(" view that can be bounds by this SimpleCursorAdapter");
                        throw new IllegalStateException(builder.toString());
                    }

                    this.setViewImage((ImageView)view2, text);
                }
            }
        }
    }

    public void changeCursorAndColumns(Cursor cursor, String[] mOriginalFrom, int[] mTo) {
        this.mOriginalFrom = mOriginalFrom;
        this.mTo = mTo;
        this.findColumns(cursor, mOriginalFrom);
        super.changeCursor(cursor);
    }

    public CharSequence convertToString(Cursor cursor) {
        SimpleCursorAdapter$CursorToStringConverter mCursorToStringConverter = this.mCursorToStringConverter;
        if (mCursorToStringConverter != null) {
            return mCursorToStringConverter.convertToString(cursor);
        } else {
            int mStringConversionColumn = this.mStringConversionColumn;
            return (CharSequence)(mStringConversionColumn > -1 ? cursor.getString(mStringConversionColumn) : super.convertToString(cursor));
        }
    }

    public SimpleCursorAdapter$CursorToStringConverter getCursorToStringConverter() {
        return this.mCursorToStringConverter;
    }

    public int getStringConversionColumn() {
        return this.mStringConversionColumn;
    }

    public SimpleCursorAdapter$ViewBinder getViewBinder() {
        return this.mViewBinder;
    }

    public void setCursorToStringConverter(SimpleCursorAdapter$CursorToStringConverter mCursorToStringConverter) {
        this.mCursorToStringConverter = mCursorToStringConverter;
    }

    public void setStringConversionColumn(int mStringConversionColumn) {
        this.mStringConversionColumn = mStringConversionColumn;
    }

    public void setViewBinder(SimpleCursorAdapter$ViewBinder mViewBinder) {
        this.mViewBinder = mViewBinder;
    }

    public void setViewImage(ImageView imageView, String text) {
        try {
            imageView.setImageResource(Integer.parseInt(text));
        } catch (NumberFormatException numberFormatException) {
            imageView.setImageURI(Uri.parse(text));
        }
    }

    public void setViewText(TextView textView, String text) {
        textView.setText(text);
    }

    public Cursor swapCursor(Cursor cursor) {
        this.findColumns(cursor, this.mOriginalFrom);
        return super.swapCursor(cursor);
    }
}
