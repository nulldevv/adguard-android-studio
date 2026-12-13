.class public final LI2/v$k$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionEditorViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/v$k;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/v$b;",
        "LI2/v$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LI2/v$b;",
        "configuration",
        "a",
        "(LI2/v$b;)LI2/v$b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LI2/v;


# direct methods
.method public constructor <init>(Ljava/lang/String;LI2/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/v$k$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LI2/v$k$a;->i:LI2/v;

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
.method public final a(LI2/v$b;)LI2/v$b;
    .locals 3

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/v$k$a;->e:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, LI2/v$k$a;->i:LI2/v;

    .line 13
    .line 14
    iget-object v2, p0, LI2/v$k$a;->e:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v1, v2}, LI2/v;->v(LI2/v;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LI2/v$k$a;->i:LI2/v;

    .line 20
    .line 21
    invoke-static {v1}, LI2/v;->q(LI2/v;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, LN8/o;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, LI2/v$k$a;->e:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v2}, LN8/o;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    xor-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    invoke-virtual {p1}, LI2/v$b;->d()LI2/v$g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    instance-of v0, v0, LI2/v$g$b;

    .line 50
    .line 51
    if-nez v0, :cond_0

    .line 52
    .line 53
    iget-object v0, p0, LI2/v$k$a;->e:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p1, v0}, LI2/v$b;->h(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    sget-object v0, LI2/v$f$d;->a:LI2/v$f$d;

    .line 59
    .line 60
    invoke-virtual {p1, v0}, LI2/v$b;->g(LI2/v$f;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    sget-object v0, LI2/v$f$b;->a:LI2/v$f$b;

    .line 65
    .line 66
    invoke-virtual {p1, v0}, LI2/v$b;->g(LI2/v$f;)V

    .line 67
    .line 68
    .line 69
    :goto_0
    iget-object v0, p0, LI2/v$k$a;->i:LI2/v;

    .line 70
    .line 71
    invoke-static {v0, p1}, LI2/v;->m(LI2/v;LI2/v$b;)LI2/v$b;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/v$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/v$k$a;->a(LI2/v$b;)LI2/v$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
