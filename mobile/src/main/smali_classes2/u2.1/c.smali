.class public final Lu2/c;
.super LN4/S;
.source "RelatedToAnnoyanceFiltersConsentExtensions.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lu2/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lu2/c;",
        "LN4/S;",
        "",
        "filtersCount",
        "<init>",
        "(I)V",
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
.method public constructor <init>(I)V
    .locals 9

    .line 1
    sget v1, Le/g;->Y4:I

    .line 2
    .line 3
    new-instance v2, Lu2/c$a;

    .line 4
    .line 5
    invoke-direct {v2, p1}, Lu2/c$a;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sget-object v4, Lu2/c$b;->e:Lu2/c$b;

    .line 9
    .line 10
    sget-object v5, Lu2/c$c;->e:Lu2/c$c;

    .line 11
    .line 12
    const/16 v7, 0x24

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    move-object v0, p0

    .line 18
    invoke-direct/range {v0 .. v8}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
