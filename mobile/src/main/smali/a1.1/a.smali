.class public interface abstract La1/a;
.super Ljava/lang/Object;
.source "SettingsManager.kt"

# interfaces
.implements Lg0/c;
.implements Lg0/b;
.implements LK0/a$d;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008$\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u001a\u0010\rJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001f\u0010\u0006R\u001c\u0010%\u001a\u00020 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010\u00078&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010\'R\u001c\u0010,\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\u0006\"\u0004\u0008*\u0010+R\u001c\u0010/\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010\u0006\"\u0004\u0008.\u0010+R\u001c\u00102\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u0010\u0006\"\u0004\u00081\u0010+R\u001c\u00105\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00083\u0010\u0006\"\u0004\u00084\u0010+R\u0014\u00107\u001a\u00020\u001b8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u00086\u0010\u001dR\u001e\u0010;\u001a\u0004\u0018\u00010\u001b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u0010\u001d\"\u0004\u00089\u0010:R\u001c\u0010>\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010\u0006\"\u0004\u0008=\u0010+R\u001c\u0010A\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008?\u0010\u0006\"\u0004\u0008@\u0010+R\u001c\u0010D\u001a\u00020\u001b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008B\u0010\u001d\"\u0004\u0008C\u0010:R\u001c\u0010J\u001a\u00020E8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR\u0014\u0010M\u001a\u00020\u00078&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010LR\u001c\u0010P\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008N\u0010\u0006\"\u0004\u0008O\u0010+R\u001c\u0010S\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Q\u0010\u0006\"\u0004\u0008R\u0010+R\u001c\u0010V\u001a\u00020\u001b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008T\u0010\u001d\"\u0004\u0008U\u0010:R\u001e\u0010Y\u001a\u0004\u0018\u00010\u001b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008W\u0010\u001d\"\u0004\u0008X\u0010:R\u001c\u0010_\u001a\u00020Z8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008[\u0010\\\"\u0004\u0008]\u0010^R\u001c\u0010b\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008`\u0010\u0006\"\u0004\u0008a\u0010+R\u001c\u0010e\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008c\u0010\u0006\"\u0004\u0008d\u0010+R\u001c\u0010k\u001a\u00020f8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008g\u0010h\"\u0004\u0008i\u0010jR\u001c\u0010o\u001a\u00020\u00078&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008l\u0010L\"\u0004\u0008m\u0010nR\u001c\u0010r\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008p\u0010\u0006\"\u0004\u0008q\u0010+R\u001e\u0010u\u001a\u0004\u0018\u00010\u001b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008s\u0010\u001d\"\u0004\u0008t\u0010:R\u001c\u0010{\u001a\u00020v8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008w\u0010x\"\u0004\u0008y\u0010z\u00a8\u0006|"
    }
    d2 = {
        "La1/a;",
        "Lg0/c;",
        "Lg0/b;",
        "LK0/a$d;",
        "",
        "r7",
        "()Z",
        "",
        "value",
        "Le7/E;",
        "c3",
        "(Ljava/lang/Integer;)V",
        "x7",
        "()V",
        "x4",
        "t7",
        "k6",
        "B9",
        "T5",
        "W3",
        "o5",
        "L7",
        "o8",
        "E9",
        "la",
        "l8",
        "H5",
        "",
        "jb",
        "()Ljava/lang/String;",
        "P3",
        "kb",
        "Lcom/adguard/android/storage/LogLevel;",
        "l1",
        "()Lcom/adguard/android/storage/LogLevel;",
        "C3",
        "(Lcom/adguard/android/storage/LogLevel;)V",
        "logLevel",
        "Z1",
        "()Ljava/lang/Integer;",
        "couponId",
        "h2",
        "Y3",
        "(Z)V",
        "privacyPolicy",
        "f",
        "h7",
        "automaticCrashReporting",
        "N",
        "p6",
        "technicalAndInteractionData",
        "z3",
        "d8",
        "onboardingFirstShown",
        "I4",
        "applicationId",
        "P1",
        "setUserEmail",
        "(Ljava/lang/String;)V",
        "userEmail",
        "e3",
        "Za",
        "autoStart",
        "J3",
        "M4",
        "highContrastTheme",
        "a2",
        "setEventsSyntheticId",
        "eventsSyntheticId",
        "Lcom/adguard/android/storage/Theme;",
        "e",
        "()Lcom/adguard/android/storage/Theme;",
        "r2",
        "(Lcom/adguard/android/storage/Theme;)V",
        "theme",
        "I1",
        "()I",
        "watchdogPeriod",
        "P2",
        "M9",
        "watchdogEnabled",
        "g2",
        "e6",
        "protectionHasBeenStartedOnce",
        "C2",
        "l3",
        "languageCode",
        "y2",
        "I0",
        "languageAgreedWithSystem",
        "Lcom/adguard/android/storage/AutoUpdatePeriod;",
        "q2",
        "()Lcom/adguard/android/storage/AutoUpdatePeriod;",
        "E2",
        "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V",
        "autoUpdatePeriod",
        "c1",
        "j5",
        "autoUpdateEnabled",
        "s3",
        "Ja",
        "updateOnlyViaWiFi",
        "Lcom/adguard/android/storage/UpdateChannel;",
        "k2",
        "()Lcom/adguard/android/storage/UpdateChannel;",
        "q3",
        "(Lcom/adguard/android/storage/UpdateChannel;)V",
        "updateChannel",
        "K2",
        "v6",
        "(I)V",
        "updateNotificationShowsCount",
        "a0",
        "Y4",
        "updateBadgeActive",
        "I",
        "p",
        "lastSeenUpdateVersion",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        "T2",
        "()Lcom/adguard/android/management/protection/PauseDuration;",
        "F0",
        "(Lcom/adguard/android/management/protection/PauseDuration;)V",
        "pauseProtectionDuration",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract B9()V
.end method

.method public abstract C2()Ljava/lang/String;
.end method

.method public abstract C3(Lcom/adguard/android/storage/LogLevel;)V
.end method

.method public abstract E2(Lcom/adguard/android/storage/AutoUpdatePeriod;)V
.end method

.method public abstract E9()V
.end method

.method public abstract F0(Lcom/adguard/android/management/protection/PauseDuration;)V
.end method

.method public abstract H5()V
.end method

.method public abstract I()Ljava/lang/String;
.end method

.method public abstract I0(Ljava/lang/String;)V
.end method

.method public abstract I1()I
.end method

.method public abstract I4()Ljava/lang/String;
.end method

.method public abstract J3()Z
.end method

.method public abstract Ja(Z)V
.end method

.method public abstract K2()I
.end method

.method public abstract L7()V
.end method

.method public abstract M4(Z)V
.end method

.method public abstract M9(Z)V
.end method

.method public abstract N()Z
.end method

.method public abstract P1()Ljava/lang/String;
.end method

.method public abstract P2()Z
.end method

.method public abstract P3()Z
.end method

.method public abstract T2()Lcom/adguard/android/management/protection/PauseDuration;
.end method

.method public abstract T5()V
.end method

.method public abstract W3()V
.end method

.method public abstract Y3(Z)V
.end method

.method public abstract Y4(Z)V
.end method

.method public abstract Z1()Ljava/lang/Integer;
.end method

.method public abstract Za(Z)V
.end method

.method public abstract a0()Z
.end method

.method public abstract a2()Ljava/lang/String;
.end method

.method public abstract c1()Z
.end method

.method public abstract c3(Ljava/lang/Integer;)V
.end method

.method public abstract d8(Z)V
.end method

.method public abstract e()Lcom/adguard/android/storage/Theme;
.end method

.method public abstract e3()Z
.end method

.method public abstract e6(Z)V
.end method

.method public abstract f()Z
.end method

.method public abstract g2()Z
.end method

.method public abstract h2()Z
.end method

.method public abstract h7(Z)V
.end method

.method public abstract j5(Z)V
.end method

.method public abstract jb()Ljava/lang/String;
.end method

.method public abstract k2()Lcom/adguard/android/storage/UpdateChannel;
.end method

.method public abstract k6()V
.end method

.method public abstract kb()Z
.end method

.method public abstract l1()Lcom/adguard/android/storage/LogLevel;
.end method

.method public abstract l3(Ljava/lang/String;)V
.end method

.method public abstract l8()V
.end method

.method public abstract la()V
.end method

.method public abstract o5()V
.end method

.method public abstract o8()V
.end method

.method public abstract p(Ljava/lang/String;)V
.end method

.method public abstract p6(Z)V
.end method

.method public abstract q2()Lcom/adguard/android/storage/AutoUpdatePeriod;
.end method

.method public abstract q3(Lcom/adguard/android/storage/UpdateChannel;)V
.end method

.method public abstract r2(Lcom/adguard/android/storage/Theme;)V
.end method

.method public abstract r7()Z
.end method

.method public abstract s3()Z
.end method

.method public abstract t7()V
.end method

.method public abstract v6(I)V
.end method

.method public abstract x4()V
.end method

.method public abstract x7()V
.end method

.method public abstract y2()Ljava/lang/String;
.end method

.method public abstract z3()Z
.end method
