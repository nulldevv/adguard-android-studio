package g0;

import L.c;
import X3.a;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.UpdateChannel;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** SettingsImpExData.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"Lg0/a$a;", "LX3/a;", "Lg0/a;", "<init>", "()V", "c", "()Lg0/a;", "Lc4/a;", "view", "b", "(Lc4/a;)Lg0/a;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a$a implements a {
    public a$a() {
    }

    public a$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public g0.a b(c4.a view) {
        p.g(view, "view");
        String text = view.p(c.LogLevel.getIdentifier());
        byte octet = 0;
        Object value = null;
        LogLevel logLevel;
        if (text != null) {
            LogLevel[] values = LogLevel.values();
            int number = values.length;
            int number2 = 0;

            LogLevel logLevel2;
            while (true) {
                if (number2 >= number) {
                    logLevel2 = null;
                    break;
                }

                logLevel2 = values[number2];
                if (p.b(logLevel2.name(), text)) {
                    break;
                }

                number2++;
            }

            logLevel = logLevel2;
        } else {
            logLevel = null;
        }

        Boolean value2 = view.g(c.PrivacyPolicy.getIdentifier());
        Boolean value3 = view.g(c.AutomaticCrashReporting.getIdentifier());
        Boolean value4 = view.g(c.TechnicalAndInteractionData.getIdentifier());
        Boolean value5 = view.g(c.OnboardingFirstShown.getIdentifier());
        Boolean value6 = view.g(c.OnboardingSecondShown.getIdentifier());
        Boolean value7 = view.g(c.ProtectionHasBeenStartedOnce.getIdentifier());
        String text2 = view.p(c.UserEmail.getIdentifier());
        Boolean value8 = view.g(c.AutoStart.getIdentifier());
        Boolean value9 = view.g(c.HighContrastTheme.getIdentifier());
        String text3 = view.p(c.Theme.getIdentifier());
        Theme theme;
        if (text3 != null) {
            Theme[] values2 = Theme.values();
            int number3 = values2.length;
            int number4 = 0;

            Theme theme2;
            while (true) {
                if (number4 >= number3) {
                    theme2 = null;
                    break;
                }

                theme2 = values2[number4];
                if (p.b(theme2.name(), text3)) {
                    break;
                }

                number4++;
            }

            theme = theme2;
        } else {
            theme = null;
        }

        Integer integer = view.b(c.WatchdogPeriod.getIdentifier());
        Boolean value10 = view.g(c.WatchdogEnabled.getIdentifier());
        String text4 = view.p(c.LanguageCode.getIdentifier());
        text3 = view.p(c.AutoUpdatePeriod.getIdentifier());
        AutoUpdatePeriod autoUpdatePeriod;
        if (text3 != null) {
            AutoUpdatePeriod[] values3 = AutoUpdatePeriod.values();
            int number5 = values3.length;
            int number6 = 0;

            AutoUpdatePeriod autoUpdatePeriod2;
            while (true) {
                if (number6 >= number5) {
                    autoUpdatePeriod2 = null;
                    break;
                }

                autoUpdatePeriod2 = values3[number6];
                if (p.b(autoUpdatePeriod2.name(), text3)) {
                    break;
                }

                number6++;
            }

            autoUpdatePeriod = autoUpdatePeriod2;
        } else {
            autoUpdatePeriod = null;
        }

        String text5 = view.p(c.UpdateChannel.getIdentifier());
        UpdateChannel updateChannel;
        if (text5 != null) {
            UpdateChannel[] values4 = UpdateChannel.values();
            int number7 = values4.length;
            int number8 = 0;

            while (true) {
                if (number8 >= number7) {
                    updateChannel = null;
                    break;
                }

                updateChannel = values4[number8];
                if (p.b(updateChannel.name(), text5)) {
                    break;
                }

                number8++;
            }
        } else {
            updateChannel = null;
        }

        Boolean value11 = view.g(c.AutoUpdateEnabled.getIdentifier());
        Integer integer2 = view.b(c.UpdateNotificationShowsCount.getIdentifier());
        Boolean value12 = view.g(c.UpdateOnlyViaWiFi.getIdentifier());
        Boolean value13 = view.g(c.UseSimplifiedUiMode.getIdentifier());
        String text6 = view.p(c.PauseProtectionDuration.getIdentifier());
        PauseDuration pauseDuration = (PauseDuration)value;
        if (text6 != null) {
            PauseDuration[] values5 = PauseDuration.values();
            int number9 = values5.length;
            int number10 = octet;

            while (true) {
                pauseDuration = (PauseDuration)value;
                if (number10 >= number9) {
                    break;
                }

                pauseDuration = values5[number10];
                if (p.b(pauseDuration.name(), text6)) {
                    break;
                }

                number10++;
            }
        }

        return new g0.a(
            logLevel, value2, value3, value4, value5, value6, value7, text2, value8, value9, theme, integer, value10, text4, autoUpdatePeriod, updateChannel, value11, integer2, value12, value13, pauseDuration
        );
    }

    public final g0.a c() {
        return new g0.a(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
