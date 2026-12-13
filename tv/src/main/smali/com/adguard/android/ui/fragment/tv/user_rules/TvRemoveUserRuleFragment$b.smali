.class public final Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b;
.super LN1/c;
.source "TvRemoveUserRuleFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN1/c<",
        "Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b;",
        "LN1/c;",
        "Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;",
        "",
        "rule",
        "Lc2/a;",
        "userRulesType",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Ljava/lang/String;Lc2/a;)V",
        "g",
        "Ljava/lang/String;",
        "getRule",
        "()Ljava/lang/String;",
        "h",
        "Lc2/a;",
        "getUserRulesType",
        "()Lc2/a;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Ljava/lang/String;

.field public final h:Lc2/a;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Ljava/lang/String;Lc2/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc2/a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "rule"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "userRulesType"

    .line 7
    .line 8
    .line 9
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

    .line 13
    .line 14
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b$a;

    .line 15
    .line 16
    invoke-direct {v2, p2, p1, p3}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b$a;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Lc2/a;)V

    .line 17
    .line 18
    .line 19
    const/16 v6, 0xe

    .line 20
    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    move-object v1, p0

    .line 26
    invoke-direct/range {v1 .. v7}, LN1/c;-><init>(LB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b;->g:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b;->h:Lc2/a;

    .line 32
    .line 33
    return-void
.end method
