.class public final LX2/c$r;
.super Lkotlin/jvm/internal/r;
.source "UserRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX2/c;->B(Ljava/lang/String;Ljava/lang/String;Z)LX2/c$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LX2/c$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LX2/c$c;",
        "a",
        "()LX2/c$c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX2/c;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LX2/c;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LX2/c$r;->e:LX2/c;

    .line 2
    .line 3
    iput-object p2, p0, LX2/c$r;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LX2/c$r;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-boolean p4, p0, LX2/c$r;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()LX2/c$c;
    .locals 8

    .line 1
    iget-object v0, p0, LX2/c$r;->e:LX2/c;

    .line 2
    .line 3
    iget-object v1, p0, LX2/c$r;->i:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LX2/c$r;->j:Ljava/lang/String;

    .line 6
    .line 7
    iget-boolean v3, p0, LX2/c$r;->k:Z

    .line 8
    .line 9
    invoke-static {v0}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-interface {v4}, Lcom/adguard/android/management/filtering/a;->a()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    iget-object v5, p0, LX2/c$r;->e:LX2/c;

    .line 18
    .line 19
    invoke-static {v5}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-interface {v5}, Lcom/adguard/android/management/filtering/a;->c()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    new-instance v6, LX2/c$r$a;

    .line 28
    .line 29
    iget-object v7, p0, LX2/c$r;->e:LX2/c;

    .line 30
    .line 31
    invoke-static {v7}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    invoke-direct {v6, v7}, LX2/c$r$a;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-static/range {v0 .. v6}, LX2/c;->d(LX2/c;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)LX2/c$c;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX2/c$r;->a()LX2/c$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
