.class public final Lcom/adguard/android/ui/fragment/b;
.super Ljava/lang/Object;
.source "HomeFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a/\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00080\n2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adguard/android/model/Card;",
        "",
        "hidden",
        "Lz/d;",
        "a",
        "(Lcom/adguard/android/model/Card;Z)Lz/d;",
        "Lkotlin/Function2;",
        "Lz/e;",
        "Le7/E;",
        "sendPageView",
        "Lkotlin/Function0;",
        "b",
        "(Lkotlin/jvm/functions/Function2;)Lt7/a;",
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
.method public static final a(Lcom/adguard/android/model/Card;Z)Lz/d;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/model/Card;->MorePrivacyTools:Lcom/adguard/android/model/Card;

    .line 7
    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    sget-object p0, Lz/d;->HideCrossPromoStoryClick:Lz/d;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    sget-object p0, Lz/d;->CrossPromoStoryClick:Lz/d;

    .line 18
    .line 19
    :goto_0
    return-object p0
.end method

.method public static final b(Lkotlin/jvm/functions/Function2;)Lt7/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lz/e;",
            "-",
            "Lz/e;",
            "Le7/E;",
            ">;)",
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "sendPageView"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/D;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/adguard/android/ui/fragment/b$a;

    .line 12
    .line 13
    invoke-direct {v1, v0, p0}, Lcom/adguard/android/ui/fragment/b$a;-><init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function2;)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method
