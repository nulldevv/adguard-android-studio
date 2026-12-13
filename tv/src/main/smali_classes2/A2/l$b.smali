.class public final LA2/l$b;
.super Lkotlin/jvm/internal/r;
.source "HttpResponseExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA2/l;->a(LT2/l;LF2/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LX2/e;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LX2/e;",
        "Lm6/E;",
        "a",
        "(LX2/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LT2/l;


# direct methods
.method public constructor <init>(LT2/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA2/l$b;->e:LT2/l;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LX2/e;)V
    .locals 2

    .line 1
    const-string v0, "$this$tablePrinter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Request execution status"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LX2/d;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LA2/l$b$a;

    .line 12
    .line 13
    iget-object v1, p0, LA2/l$b;->e:LT2/l;

    .line 14
    .line 15
    invoke-direct {v0, v1}, LA2/l$b$a;-><init>(LT2/l;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, LX2/e;->i(LB6/a;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, LA2/l$b$b;

    .line 22
    .line 23
    iget-object v1, p0, LA2/l$b;->e:LT2/l;

    .line 24
    .line 25
    invoke-direct {v0, v1}, LA2/l$b$b;-><init>(LT2/l;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, LX2/e;->i(LB6/a;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, LA2/l$b$c;

    .line 32
    .line 33
    iget-object v1, p0, LA2/l$b;->e:LT2/l;

    .line 34
    .line 35
    invoke-direct {v0, v1}, LA2/l$b$c;-><init>(LT2/l;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, LX2/e;->i(LB6/a;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, LA2/l$b$d;

    .line 42
    .line 43
    iget-object v1, p0, LA2/l$b;->e:LT2/l;

    .line 44
    .line 45
    invoke-direct {v0, v1}, LA2/l$b$d;-><init>(LT2/l;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, LX2/e;->i(LB6/a;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, LA2/l$b;->e:LT2/l;

    .line 52
    .line 53
    invoke-virtual {v0}, LT2/l;->b()Ljava/lang/Exception;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    new-instance v1, LA2/l$b$e;

    .line 60
    .line 61
    invoke-direct {v1, v0}, LA2/l$b$e;-><init>(Ljava/lang/Exception;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v1}, LX2/e;->i(LB6/a;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LX2/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LA2/l$b;->a(LX2/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
