package androidx.core.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ClipData.Item;
import android.net.Uri;
import android.view.ActionProvider;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ShareActionProvider;
import androidx.core.app.ShareCompat$IntentBuilder;
import java.util.ArrayList;

public final class ShareCompat {
    public static final String EXTRA_CALLING_ACTIVITY = "androidx.core.app.EXTRA_CALLING_ACTIVITY";
    public static final String EXTRA_CALLING_ACTIVITY_INTEROP = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";
    public static final String EXTRA_CALLING_PACKAGE = "androidx.core.app.EXTRA_CALLING_PACKAGE";
    public static final String EXTRA_CALLING_PACKAGE_INTEROP = "android.support.v4.app.EXTRA_CALLING_PACKAGE";
    private static final String HISTORY_FILENAME_PREFIX = ".sharecompat_";

    private ShareCompat() {
    }

    public static void configureMenuItem(Menu menu, int number, ShareCompat$IntentBuilder intentBuilder) {
        MenuItem menuItem = menu.findItem(number);
        if (menuItem != null) {
            configureMenuItem(menuItem, intentBuilder);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Could not find menu item with id ");
            builder.append(number);
            builder.append(" in the supplied menu");
            throw new IllegalArgumentException(builder.toString());
        }
    }

    public static void configureMenuItem(MenuItem menuItem, ShareCompat$IntentBuilder intentBuilder) {
        ActionProvider actionProvider = menuItem.getActionProvider();
        ShareActionProvider shareActionProvider;
        if (!(actionProvider instanceof ShareActionProvider)) {
            shareActionProvider = new ShareActionProvider(intentBuilder.getContext());
        } else {
            shareActionProvider = (ShareActionProvider)actionProvider;
        }

        StringBuilder builder = new StringBuilder();
        builder.append(".sharecompat_");
        builder.append(intentBuilder.getContext().getClass().getName());
        shareActionProvider.setShareHistoryFileName(builder.toString());
        shareActionProvider.setShareIntent(intentBuilder.getIntent());
        menuItem.setActionProvider(shareActionProvider);
    }

    public static ComponentName getCallingActivity(Activity activity) {
        Intent intent = activity.getIntent();
        ComponentName callingActivity = activity.getCallingActivity();
        ComponentName componentName = callingActivity;
        if (callingActivity == null) {
            componentName = getCallingActivity(intent);
        }

        return componentName;
    }

    public static ComponentName getCallingActivity(Intent intent) {
        ComponentName componentName = (ComponentName)intent.getParcelableExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY");
        ComponentName componentName2 = componentName;
        if (componentName == null) {
            componentName2 = (ComponentName)intent.getParcelableExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY");
        }

        return componentName2;
    }

    public static String getCallingPackage(Activity activity) {
        Intent intent = activity.getIntent();
        String callingPackage = activity.getCallingPackage();
        String text = callingPackage;
        if (callingPackage == null) {
            text = callingPackage;
            if (intent != null) {
                text = getCallingPackage(intent);
            }
        }

        return text;
    }

    public static String getCallingPackage(Intent intent) {
        String stringExtra = intent.getStringExtra("androidx.core.app.EXTRA_CALLING_PACKAGE");
        String stringExtra2 = stringExtra;
        if (stringExtra == null) {
            stringExtra2 = intent.getStringExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE");
        }

        return stringExtra2;
    }

    public static void migrateExtraStreamToClipData(Intent intent, ArrayList arrayList) {
        CharSequence charSequenceExtra = intent.getCharSequenceExtra("android.intent.extra.TEXT");
        String stringExtra = intent.getStringExtra("android.intent.extra.HTML_TEXT");
        String type = intent.getType();
        Item item = new Item(charSequenceExtra, stringExtra, null, (Uri)arrayList.get(0));
        ClipData clipData = new ClipData(null, new String[]{type}, item);
        int number = arrayList.size();

        for (int index = 1; index < number; index++) {
            clipData.addItem(new Item((Uri)arrayList.get(index)));
        }

        intent.setClipData(clipData);
        intent.addFlags(1);
    }
}
