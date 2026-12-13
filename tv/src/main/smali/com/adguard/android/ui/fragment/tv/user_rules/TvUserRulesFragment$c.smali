.class public final Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;
.super LN1/b;
.source "TvUserRulesFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN1/b<",
        "Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000f\u001a\u0004\u0008\u000b\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;",
        "LN1/b;",
        "Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;",
        "Lc2/a;",
        "type",
        "",
        "rule",
        "",
        "enabled",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Lc2/a;Ljava/lang/String;Z)V",
        "g",
        "Ljava/lang/String;",
        "h",
        "()Ljava/lang/String;",
        "Z",
        "()Z",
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

.field public final h:Z

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Lc2/a;Ljava/lang/String;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc2/a;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "type"

    .line 2
    .line 3
    .line 4
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "rule"

    .line 8
    .line 9
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;->i:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 13
    .line 14
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;

    .line 15
    .line 16
    invoke-direct {v2, p3, p4, p1, p2}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;-><init>(Ljava/lang/String;ZLcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Lc2/a;)V

    .line 17
    .line 18
    .line 19
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$b;

    .line 20
    .line 21
    invoke-direct {v4, p3}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$b;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v5, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$c;

    .line 25
    .line 26
    invoke-direct {v5, p3, p4}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$c;-><init>(Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    const/4 v6, 0x2

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    move-object v1, p0

    .line 33
    invoke-direct/range {v1 .. v7}, LN1/b;-><init>(LB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 34
    .line 35
    .line 36
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;->g:Ljava/lang/String;

    .line 37
    .line 38
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;->h:Z

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
