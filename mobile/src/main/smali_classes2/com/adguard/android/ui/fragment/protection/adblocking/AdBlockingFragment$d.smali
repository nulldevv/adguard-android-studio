.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;
.super LN4/v;
.source "AdBlockingFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;",
        "LN4/v;",
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;",
        "",
        "Lp1/d;",
        "enabledFilters",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;LX4/a;)V",
        "g",
        "Ljava/util/List;",
        "h",
        "LX4/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp1/d;",
            ">;"
        }
    .end annotation
.end field

.field public final h:LX4/a;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;LX4/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lp1/d;",
            ">;",
            "LX4/a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "enabledFilters"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "colorStrategy"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

    .line 12
    .line 13
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;

    .line 14
    .line 15
    invoke-direct {v2, p3, p1, p2}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;-><init>(LX4/a;Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    sget-object v4, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$b;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$b;

    .line 19
    .line 20
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$c;

    .line 21
    .line 22
    invoke-direct {v5, p2, p3}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$c;-><init>(Ljava/util/List;LX4/a;)V

    .line 23
    .line 24
    .line 25
    const/16 v7, 0x12

    .line 26
    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    move-object v1, p0

    .line 31
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 32
    .line 33
    .line 34
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;->g:Ljava/util/List;

    .line 35
    .line 36
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;->h:LX4/a;

    .line 37
    .line 38
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;)LX4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;->h:LX4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
