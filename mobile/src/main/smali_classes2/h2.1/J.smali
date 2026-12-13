.class public final Lh2/J;
.super Ljava/lang/Object;
.source "DnsServerTypeExtensions.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh2/J$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008G\u00a2\u0006\u0006\u001a\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "LI3/c;",
        "",
        "a",
        "(LI3/c;)I",
        "nameId",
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
.method public static final a(LI3/c;)I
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
    sget-object v0, Lh2/J$a;->a:[I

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
    sget p0, Le/l;->hv:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_1
    sget p0, Le/l;->Q5:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_2
    sget p0, Le/l;->R5:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_3
    sget p0, Le/l;->H5:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_4
    sget p0, Le/l;->G5:I

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_5
    sget p0, Le/l;->iv:I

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
