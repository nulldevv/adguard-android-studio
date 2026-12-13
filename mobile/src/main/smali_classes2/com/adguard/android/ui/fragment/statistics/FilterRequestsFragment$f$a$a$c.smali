.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$c;
.super LN4/v;
.source "FilterRequestsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$c",
        "LN4/v;",
        "Lh/d$d;",
        "app",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ly4/b;Lh/d$d;)V",
        "g",
        "Lh/d$d;",
        "i",
        "()Lh/d$d;",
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
.field public final g:Lh/d$d;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ly4/b;Lh/d$d;)V
    .locals 9

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$dialog"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "app"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$c$a;

    .line 17
    .line 18
    invoke-direct {v2, p1, p3, p2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$c$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lh/d$d;Ly4/b;)V

    .line 19
    .line 20
    .line 21
    const/16 v7, 0x1e

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v1, p0

    .line 29
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$c;->g:Lh/d$d;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final i()Lh/d$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$c;->g:Lh/d$d;

    .line 2
    .line 3
    return-object v0
.end method
