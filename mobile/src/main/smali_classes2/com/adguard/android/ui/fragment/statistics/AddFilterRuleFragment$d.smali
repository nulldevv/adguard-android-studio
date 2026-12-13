.class public final Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;
.super LN4/y;
.source "AddFilterRuleFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/y<",
        "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;",
        "LN4/y;",
        "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;",
        "LI2/f$d;",
        "item",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$d;)V",
        "g",
        "LI2/f$d;",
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
.field public final g:LI2/f$d;

.field public final synthetic h:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$d;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/f$d;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;->h:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 7
    .line 8
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d$a;

    .line 9
    .line 10
    invoke-direct {v2, p2, p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d$a;-><init>(LI2/f$d;Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)V

    .line 11
    .line 12
    .line 13
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d$b;

    .line 14
    .line 15
    invoke-direct {v4, p2}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d$b;-><init>(LI2/f$d;)V

    .line 16
    .line 17
    .line 18
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d$c;

    .line 19
    .line 20
    invoke-direct {v5, p2}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d$c;-><init>(LI2/f$d;)V

    .line 21
    .line 22
    .line 23
    const/16 v7, 0x12

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v1, p0

    .line 29
    invoke-direct/range {v1 .. v8}, LN4/y;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;->g:LI2/f$d;

    .line 33
    .line 34
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;)LI2/f$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;->g:LI2/f$d;

    .line 2
    .line 3
    return-object p0
.end method
