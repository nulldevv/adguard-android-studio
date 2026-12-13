.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a;
.super LN4/S;
.source "RequestDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;",
        "LT2/c;",
        "filterRuleAction",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/c;)V",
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
.field public final synthetic g:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/c;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "filterRuleAction"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a;->g:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 7
    .line 8
    invoke-interface {p2}, LT2/c;->Z()LT2/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, LT2/k;->Whitelist:LT2/k;

    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    sget v0, Le/g;->d4:I

    .line 17
    .line 18
    :goto_0
    move v2, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    sget v0, Le/g;->e4:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :goto_1
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a;

    .line 24
    .line 25
    invoke-direct {v3, p2, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a;-><init>(LT2/c;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)V

    .line 26
    .line 27
    .line 28
    const/16 v8, 0x3c

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    move-object v1, p0

    .line 36
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
