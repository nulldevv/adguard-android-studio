.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;
.super LN4/S;
.source "FilterRequestsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000c*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g",
        "LN4/S;",
        "Ld3/a;",
        "type",
        "",
        "titleId",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V",
        "g",
        "Ld3/a;",
        "getType",
        "()Ld3/a;",
        "h",
        "I",
        "getTitleId",
        "()I",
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
.field public final g:Ld3/a;

.field public final h:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V
    .locals 10
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget v2, Le/g;->t3:I

    .line 12
    .line 13
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;

    .line 14
    .line 15
    invoke-direct {v3, p3, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;-><init>(ILcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;)V

    .line 16
    .line 17
    .line 18
    const/16 v8, 0x3c

    .line 19
    .line 20
    const/4 v9, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v7, 0x0

    .line 25
    move-object v1, p0

    .line 26
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;->g:Ld3/a;

    .line 30
    .line 31
    iput p3, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;->h:I

    .line 32
    .line 33
    return-void
.end method
