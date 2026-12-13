.class public final LL0/c$c;
.super Lkotlin/jvm/internal/r;
.source "PromotionManagerImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL0/c;->f()LM0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LT2/h;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LT2/h;",
        "Lm6/E;",
        "a",
        "(LT2/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LL0/c;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LL0/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL0/c$c;->e:LL0/c;

    .line 2
    .line 3
    iput-object p2, p0, LL0/c$c;->i:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LT2/h;)V
    .locals 2

    .line 1
    const-string v0, "$this$get"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL0/c$c;->e:LL0/c;

    .line 7
    .line 8
    invoke-static {v0}, LL0/c;->c(LL0/c;)Ls1/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ls1/h;->C()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, LT2/h;->e(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LL0/c$c;->e:LL0/c;

    .line 20
    .line 21
    invoke-static {v0}, LL0/c;->d(LL0/c;)LU0/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, LU0/a;->A0()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "app_id"

    .line 30
    .line 31
    invoke-virtual {p1, v1, v0}, LT2/h;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LL0/c$c;->e:LL0/c;

    .line 35
    .line 36
    invoke-static {v0}, LL0/c;->a(LL0/c;)Ls1/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Ls1/a;->b()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "app_version"

    .line 45
    .line 46
    invoke-virtual {p1, v1, v0}, LT2/h;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v0, "locale"

    .line 50
    .line 51
    iget-object v1, p0, LL0/c$c;->i:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v0, v1}, LT2/h;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LT2/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LL0/c$c;->a(LT2/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
