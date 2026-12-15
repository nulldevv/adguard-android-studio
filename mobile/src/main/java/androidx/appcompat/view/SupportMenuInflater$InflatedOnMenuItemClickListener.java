package androidx.appcompat.view;

import android.view.InflateException;
import android.view.MenuItem;
import android.view.MenuItem.OnMenuItemClickListener;
import java.lang.reflect.Method;

/** SupportMenuInflater.java */
class SupportMenuInflater$InflatedOnMenuItemClickListener implements OnMenuItemClickListener {
    private static final Class[] PARAM_TYPES = new Class[]{MenuItem.class};
    private Method mMethod;
    private Object mRealOwner;

    public SupportMenuInflater$InflatedOnMenuItemClickListener(Object mRealOwner, String text) {
        this.mRealOwner = mRealOwner;
        Class type = mRealOwner.getClass();

        try {
            this.mMethod = type.getMethod(text, PARAM_TYPES);
        } catch (Exception error) {
            StringBuilder builder = new StringBuilder();
            builder.append("Couldn't resolve menu item onClick handler ");
            builder.append(text);
            builder.append(" in class ");
            builder.append(type.getName());
            InflateException inflateException = new InflateException(builder.toString());
            inflateException.initCause(error);
            throw inflateException;
        }
    }

    public boolean onMenuItemClick(MenuItem menuItem) {
        try {
            if (this.mMethod.getReturnType() == boolean.class) {
                return (Boolean)this.mMethod.invoke(this.mRealOwner, menuItem);
            } else {
                this.mMethod.invoke(this.mRealOwner, menuItem);
                return true;
            }
        } catch (Exception error) {
            throw new RuntimeException(error);
        }
    }
}
