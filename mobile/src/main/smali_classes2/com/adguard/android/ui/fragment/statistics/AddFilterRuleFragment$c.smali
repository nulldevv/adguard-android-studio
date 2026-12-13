.class public final Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;
.super LN4/S;
.source "AddFilterRuleFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;",
        "LN4/S;",
        "",
        "text",
        "<init>",
        "(I)V",
        "g",
        "I",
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
.field public final g:I


# direct methods
.method public constructor <init>(I)V
    .locals 9
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    sget v1, Le/g;->v3:I

    .line 2
    .line 3
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c$a;

    .line 4
    .line 5
    invoke-direct {v2, p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c$a;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c$b;

    .line 9
    .line 10
    invoke-direct {v4, p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c$b;-><init>(I)V

    .line 11
    .line 12
    .line 13
    const/16 v7, 0x34

    .line 14
    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    move-object v0, p0

    .line 20
    invoke-direct/range {v0 .. v8}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 21
    .line 22
    .line 23
    iput p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;->g:I

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;->g:I

    .line 2
    .line 3
    return p0
.end method
