.class public final Lo2/P0;
.super Ljava/lang/Object;
.source "UpdatesSettingsCatalog.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo2/P0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/storage/UpdateChannel;",
        "channel",
        "",
        "c",
        "(Lcom/adguard/android/storage/UpdateChannel;)I",
        "b",
        "Lcom/adguard/android/storage/AutoUpdatePeriod;",
        "a",
        "(Lcom/adguard/android/storage/AutoUpdatePeriod;)I",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Lcom/adguard/android/storage/AutoUpdatePeriod;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo2/P0$a;->b:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    packed-switch p0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance p0, Le7/l;

    .line 18
    .line 19
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :pswitch_0
    sget p0, Le/l;->K4:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_1
    sget p0, Le/l;->G4:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_2
    sget p0, Le/l;->J4:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_3
    sget p0, Le/l;->H4:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_4
    sget p0, Le/l;->I4:I

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_5
    sget p0, Le/l;->F4:I

    .line 39
    .line 40
    :goto_0
    return p0

    .line 41
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final b(Lcom/adguard/android/storage/UpdateChannel;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    const-string v0, "channel"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo2/P0$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p0, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p0, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-ne p0, v0, :cond_0

    .line 22
    .line 23
    sget p0, Le/l;->S4:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p0, Le7/l;

    .line 27
    .line 28
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    sget p0, Le/l;->R4:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    sget p0, Le/l;->T4:I

    .line 36
    .line 37
    :goto_0
    return p0
.end method

.method public static final c(Lcom/adguard/android/storage/UpdateChannel;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    const-string v0, "channel"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo2/P0$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p0, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p0, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-ne p0, v0, :cond_0

    .line 22
    .line 23
    sget p0, Le/l;->V4:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p0, Le7/l;

    .line 27
    .line 28
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    sget p0, Le/l;->Q4:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    sget p0, Le/l;->W4:I

    .line 36
    .line 37
    :goto_0
    return p0
.end method
