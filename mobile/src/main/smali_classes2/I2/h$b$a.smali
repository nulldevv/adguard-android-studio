.class public final LI2/h$b$a;
.super LI2/h$b;
.source "AnnoyanceBlockingViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/h$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LI2/h$b$a;",
        "LI2/h$b;",
        "",
        "Lp1/d;",
        "annoyanceFiltersWithoutConsent",
        "<init>",
        "(Ljava/util/List;)V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lp1/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "annoyanceFiltersWithoutConsent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, LI2/h$b;-><init>(Ljava/util/List;Lkotlin/jvm/internal/h;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
