.class public final Ls2/s;
.super Ljava/lang/Object;
.source "StoryFragments.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls2/s$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\" \u0010\u0005\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00020\u0001*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0006"
    }
    d2 = {
        "Ls2/q;",
        "Ljava/lang/Class;",
        "Landroidx/fragment/app/Fragment;",
        "a",
        "(Ls2/q;)Ljava/lang/Class;",
        "fragment",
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
.method public static final a(Ls2/q;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls2/q;",
            ")",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ls2/s$a;->a:[I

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
    const-class p0, Ls2/j;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_1
    const-class p0, Ls2/l;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_2
    const-class p0, Ls2/h;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_3
    const-class p0, Ls2/y;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_4
    const-class p0, Ls2/f;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_5
    const-class p0, Ls2/w;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :pswitch_6
    const-class p0, Ls2/c;

    .line 42
    .line 43
    :goto_0
    return-object p0

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
