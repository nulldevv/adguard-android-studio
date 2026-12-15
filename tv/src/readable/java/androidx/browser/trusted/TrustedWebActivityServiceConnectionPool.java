package androidx.browser.trusted;

import W4.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.Log;
import androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask;
import io.sentry.android.core.w0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

public final class TrustedWebActivityServiceConnectionPool {
    private static final String TAG = "TWAConnectionPool";
    private final Map mConnections = new HashMap();
    private final Context mContext;

    private TrustedWebActivityServiceConnectionPool(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static void a(TrustedWebActivityServiceConnectionPool trustedWebActivityServiceConnectionPool, Uri uri) {
        trustedWebActivityServiceConnectionPool.lambda$connect$0(uri);
    }

    public static TrustedWebActivityServiceConnectionPool create(Context context) {
        return new TrustedWebActivityServiceConnectionPool(context);
    }

    private Intent createServiceIntent(Context context, Uri uri, Set set, boolean flag) {
        if (set != null && set.size() != 0) {
            Intent intent = new Intent();
            intent.setData(uri);
            intent.setAction("android.intent.action.VIEW");
            Iterator packageManager = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
            String text = null;

            while (packageManager.hasNext()) {
                String text2 = ((ResolveInfo)packageManager.next()).activityInfo.packageName;
                Iterator iterator = set.iterator();

                while (iterator.hasNext()) {
                    if (((Token)iterator.next()).matches(text2, context.getPackageManager())) {
                        text = text2;
                        break;
                    }
                }
            }

            if (text == null) {
                if (flag) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("No TWA candidates for ");
                    builder.append(uri);
                    builder.append(" have been registered.");
                    w0.f("TWAConnectionPool", builder.toString());
                }

                return null;
            } else {
                Intent intent2 = new Intent();
                intent2.setPackage(text);
                intent2.setAction("android.support.customtabs.trusted.TRUSTED_WEB_ACTIVITY_SERVICE");
                ResolveInfo packageManager2 = context.getPackageManager().resolveService(intent2, 131072);
                if (packageManager2 == null) {
                    if (flag) {
                        StringBuilder builder2 = new StringBuilder();
                        builder2.append("Could not find TWAService for ");
                        builder2.append(text);
                        w0.f("TWAConnectionPool", builder2.toString());
                    }

                    return null;
                } else {
                    if (flag) {
                        StringBuilder builder3 = new StringBuilder();
                        builder3.append("Found ");
                        builder3.append(packageManager2.serviceInfo.name);
                        builder3.append(" to handle request for ");
                        builder3.append(uri);
                        Log.i("TWAConnectionPool", builder3.toString());
                    }

                    Intent intent3 = new Intent();
                    intent3.setComponent(new ComponentName(text, packageManager2.serviceInfo.name));
                    return intent3;
                }
            }
        } else {
            return null;
        }
    }

    private void lambda$connect$0(Uri uri) {
        this.mConnections.remove(uri);
    }

    public a connect(Uri uri, Set set, Executor executor) {
        ConnectionHolder connectionHolder = (ConnectionHolder)this.mConnections.get(uri);
        if (connectionHolder != null) {
            return connectionHolder.getServiceWrapper();
        } else {
            Intent intent = this.createServiceIntent(this.mContext, uri, set, true);
            if (intent == null) {
                return FutureUtils.immediateFailedFuture(new IllegalArgumentException("No service exists for scope"));
            } else {
                ConnectionHolder connectionHolder2 = new ConnectionHolder(new c(this, uri));
                this.mConnections.put(uri, connectionHolder2);
                new TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask(this.mContext, intent, connectionHolder2).executeOnExecutor(executor, new Void[0]);
                return connectionHolder2.getServiceWrapper();
            }
        }
    }

    public boolean serviceExistsForScope(Uri uri, Set set) {
        Object value = this.mConnections.get(uri);
        boolean flag = true;
        if (value != null) {
            return true;
        } else {
            if (this.createServiceIntent(this.mContext, uri, set, false) == null) {
                flag = false;
            }

            return flag;
        }
    }

    public void unbindAllConnections() {
        for (Object elementOfvar2 : this.mConnections.values()) {
            ConnectionHolder connectionHolder = (ConnectionHolder) elementOfvar2;
            this.mContext.unbindService(connectionHolder);
        }

        this.mConnections.clear();
    }
}
