.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;
.super LN4/z;
.source "UserRulesFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/z<",
        "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000f\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;",
        "LN4/z;",
        "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;",
        "LX2/c$d;",
        "configuration",
        "",
        "rule",
        "",
        "enabled",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Ljava/lang/String;Z)V",
        "g",
        "LX2/c$d;",
        "i",
        "()LX2/c$d;",
        "h",
        "Ljava/lang/String;",
        "k",
        "()Ljava/lang/String;",
        "Z",
        "j",
        "()Z",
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
.field public final g:LX2/c$d;

.field public final h:Ljava/lang/String;

.field public final i:Z

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Ljava/lang/String;Z)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX2/c$d;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "rule"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 12
    .line 13
    sget v2, Le/g;->N4:I

    .line 14
    .line 15
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d$a;

    .line 16
    .line 17
    invoke-direct {v3, p3, p4, p2, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d$a;-><init>(Ljava/lang/String;ZLX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 18
    .line 19
    .line 20
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d$b;

    .line 21
    .line 22
    invoke-direct {v5, p3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d$b;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d$c;

    .line 26
    .line 27
    invoke-direct {v6, p3, p4, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d$c;-><init>(Ljava/lang/String;ZLX2/c$d;)V

    .line 28
    .line 29
    .line 30
    const/16 v8, 0x24

    .line 31
    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    move-object v1, p0

    .line 36
    invoke-direct/range {v1 .. v9}, LN4/z;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->g:LX2/c$d;

    .line 40
    .line 41
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->h:Ljava/lang/String;

    .line 42
    .line 43
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->i:Z

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final i()LX2/c$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->g:LX2/c$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
