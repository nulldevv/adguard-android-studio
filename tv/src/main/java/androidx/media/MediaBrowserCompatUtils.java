package androidx.media;

import android.os.Bundle;

public class MediaBrowserCompatUtils {
    private MediaBrowserCompatUtils() {
    }

    public static boolean areSameOptions(Bundle bundle, Bundle bundle2) {
        boolean flag = true;
        boolean flag2 = true;
        boolean flag3 = true;
        if (bundle == bundle2) {
            return true;
        } else if (bundle == null) {
            if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                flag = flag3;
            } else {
                flag = false;
            }

            return flag;
        } else if (bundle2 == null) {
            if (bundle.getInt("android.media.browse.extra.PAGE", -1) != -1 || bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) != -1) {
                flag = false;
            }

            return flag;
        } else {
            if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1)
                && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
                flag = flag2;
            } else {
                flag = false;
            }

            return flag;
        }
    }

    public static boolean hasDuplicatedItems(Bundle bundle, Bundle bundle2) {
        int number;
        if (bundle == null) {
            number = -1;
        } else {
            number = bundle.getInt("android.media.browse.extra.PAGE", -1);
        }

        int number2;
        if (bundle2 == null) {
            number2 = -1;
        } else {
            number2 = bundle2.getInt("android.media.browse.extra.PAGE", -1);
        }

        int number3;
        if (bundle == null) {
            number3 = -1;
        } else {
            number3 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        }

        int number4;
        if (bundle2 == null) {
            number4 = -1;
        } else {
            number4 = bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        }

        int number5 = Integer.MAX_VALUE;
        boolean flag = false;
        if (number != -1 && number3 != -1) {
            number *= number3;
            int number6 = number3 + number - 1;
            number3 = number;
            number = number6;
        } else {
            number = Integer.MAX_VALUE;
            number3 = 0;
        }

        if (number2 != -1 && number4 != -1) {
            number2 *= number4;
            number5 = number4 + number2 - 1;
            number4 = number2;
            number2 = number5;
        } else {
            number4 = 0;
            number2 = number5;
        }

        boolean flag2 = flag;
        if (number >= number4) {
            flag2 = flag;
            if (number2 >= number3) {
                flag2 = true;
            }
        }

        return flag2;
    }
}
