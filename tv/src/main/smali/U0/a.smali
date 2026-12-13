.class public interface abstract LU0/a;
.super Ljava/lang/Object;
.source "SettingsManager.kt"

# interfaces
.implements Lc0/b;
.implements LE0/a$d;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\r\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u0006\"\u0004\u0008\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001c\u0010\u0006\"\u0004\u0008\u001d\u0010\u001aR\u001c\u0010!\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001f\u0010\u0006\"\u0004\u0008 \u0010\u001aR\u001c\u0010$\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\"\u0010\u0006\"\u0004\u0008#\u0010\u001aR\u0014\u0010&\u001a\u00020\n8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010\u000cR\u001e\u0010*\u001a\u0004\u0018\u00010\n8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010\u000c\"\u0004\u0008(\u0010)R\u001c\u0010-\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008+\u0010\u0006\"\u0004\u0008,\u0010\u001aR\u001c\u00100\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008.\u0010\u000c\"\u0004\u0008/\u0010)R\u001c\u00106\u001a\u0002018&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00082\u00103\"\u0004\u00084\u00105R\u0014\u00109\u001a\u00020\u00148&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u00087\u00108R\u001c\u0010<\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008:\u0010\u0006\"\u0004\u0008;\u0010\u001aR\u001c\u0010?\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008=\u0010\u000c\"\u0004\u0008>\u0010)R\u001e\u0010B\u001a\u0004\u0018\u00010\n8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010\u000c\"\u0004\u0008A\u0010)R\u001c\u0010H\u001a\u00020C8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008D\u0010E\"\u0004\u0008F\u0010GR\u001c\u0010K\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008I\u0010\u0006\"\u0004\u0008J\u0010\u001aR\u001c\u0010N\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008L\u0010\u0006\"\u0004\u0008M\u0010\u001aR\u001c\u0010T\u001a\u00020O8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u0010Q\"\u0004\u0008R\u0010SR\u001c\u0010X\u001a\u00020\u00148&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008U\u00108\"\u0004\u0008V\u0010WR\u001c\u0010[\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Y\u0010\u0006\"\u0004\u0008Z\u0010\u001aR\u001e\u0010^\u001a\u0004\u0018\u00010\n8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\\\u0010\u000c\"\u0004\u0008]\u0010)R\u0014\u0010b\u001a\u00020_8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010aR\u001c\u0010h\u001a\u00020c8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010g\u00a8\u0006i"
    }
    d2 = {
        "LU0/a;",
        "Lc0/b;",
        "",
        "LE0/a$d;",
        "",
        "e1",
        "()Z",
        "Lm6/E;",
        "P0",
        "()V",
        "",
        "N1",
        "()Ljava/lang/String;",
        "v0",
        "Lcom/adguard/android/storage/LogLevel;",
        "F",
        "()Lcom/adguard/android/storage/LogLevel;",
        "t0",
        "(Lcom/adguard/android/storage/LogLevel;)V",
        "logLevel",
        "",
        "P",
        "()Ljava/lang/Integer;",
        "couponId",
        "T",
        "w0",
        "(Z)V",
        "privacyPolicy",
        "f",
        "b1",
        "automaticCrashReporting",
        "m",
        "Q0",
        "technicalAndInteractionData",
        "s0",
        "o1",
        "onboardingFirstShown",
        "A0",
        "applicationId",
        "M",
        "setUserEmail",
        "(Ljava/lang/String;)V",
        "userEmail",
        "i0",
        "K1",
        "autoStart",
        "Q",
        "setEventsSyntheticId",
        "eventsSyntheticId",
        "Lcom/adguard/android/storage/Theme;",
        "e",
        "()Lcom/adguard/android/storage/Theme;",
        "setTheme",
        "(Lcom/adguard/android/storage/Theme;)V",
        "theme",
        "J",
        "()I",
        "watchdogPeriod",
        "d0",
        "setWatchdogEnabled",
        "watchdogEnabled",
        "a0",
        "n0",
        "languageCode",
        "Y",
        "x",
        "languageAgreedWithSystem",
        "Lcom/adguard/android/storage/AutoUpdatePeriod;",
        "W",
        "()Lcom/adguard/android/storage/AutoUpdatePeriod;",
        "setAutoUpdatePeriod",
        "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V",
        "autoUpdatePeriod",
        "B",
        "setAutoUpdateEnabled",
        "autoUpdateEnabled",
        "o0",
        "setUpdateOnlyViaWiFi",
        "updateOnlyViaWiFi",
        "Lcom/adguard/android/storage/UpdateChannel;",
        "V",
        "()Lcom/adguard/android/storage/UpdateChannel;",
        "setUpdateChannel",
        "(Lcom/adguard/android/storage/UpdateChannel;)V",
        "updateChannel",
        "c0",
        "S0",
        "(I)V",
        "updateNotificationShowsCount",
        "getUpdateBadgeActive",
        "C0",
        "updateBadgeActive",
        "k",
        "h",
        "lastSeenUpdateVersion",
        "Lcom/adguard/android/storage/TVTheme;",
        "y",
        "()Lcom/adguard/android/storage/TVTheme;",
        "tvTheme",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        "f0",
        "()Lcom/adguard/android/management/protection/PauseDuration;",
        "setPauseProtectionDuration",
        "(Lcom/adguard/android/management/protection/PauseDuration;)V",
        "pauseProtectionDuration",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract A0()Ljava/lang/String;
.end method

.method public abstract B()Z
.end method

.method public abstract C0(Z)V
.end method

.method public abstract F()Lcom/adguard/android/storage/LogLevel;
.end method

.method public abstract J()I
.end method

.method public abstract K1(Z)V
.end method

.method public abstract M()Ljava/lang/String;
.end method

.method public abstract N1()Ljava/lang/String;
.end method

.method public abstract P()Ljava/lang/Integer;
.end method

.method public abstract P0()V
.end method

.method public abstract Q()Ljava/lang/String;
.end method

.method public abstract Q0(Z)V
.end method

.method public abstract S0(I)V
.end method

.method public abstract T()Z
.end method

.method public abstract V()Lcom/adguard/android/storage/UpdateChannel;
.end method

.method public abstract W()Lcom/adguard/android/storage/AutoUpdatePeriod;
.end method

.method public abstract Y()Ljava/lang/String;
.end method

.method public abstract a0()Ljava/lang/String;
.end method

.method public abstract b1(Z)V
.end method

.method public abstract c0()I
.end method

.method public abstract d0()Z
.end method

.method public abstract e()Lcom/adguard/android/storage/Theme;
.end method

.method public abstract e1()Z
.end method

.method public abstract f()Z
.end method

.method public abstract f0()Lcom/adguard/android/management/protection/PauseDuration;
.end method

.method public abstract h(Ljava/lang/String;)V
.end method

.method public abstract i0()Z
.end method

.method public abstract k()Ljava/lang/String;
.end method

.method public abstract m()Z
.end method

.method public abstract n0(Ljava/lang/String;)V
.end method

.method public abstract o0()Z
.end method

.method public abstract o1(Z)V
.end method

.method public abstract s0()Z
.end method

.method public abstract t0(Lcom/adguard/android/storage/LogLevel;)V
.end method

.method public abstract v0()Z
.end method

.method public abstract w0(Z)V
.end method

.method public abstract x(Ljava/lang/String;)V
.end method

.method public abstract y()Lcom/adguard/android/storage/TVTheme;
.end method
