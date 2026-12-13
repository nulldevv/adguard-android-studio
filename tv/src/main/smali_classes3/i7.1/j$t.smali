.class public final Li7/j$t;
.super Lkotlin/jvm/internal/r;
.source "predefinedEnhancementInfo.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li7/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Li7/m$a$a;",
        "Lm6/E;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li7/j$t;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Li7/j$t;->i:Ljava/lang/String;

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
.method public final a(Li7/m$a$a;)V
    .locals 5

    .line 1
    const-string v0, "$this$function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Li7/j$t;->e:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, Li7/j;->b()Li7/e;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    filled-new-array {v1}, [Li7/e;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v0, v1}, Li7/m$a$a;->b(Ljava/lang/String;[Li7/e;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Li7/j$t;->e:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {}, Li7/j;->a()Li7/e;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    filled-new-array {v1}, [Li7/e;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p1, v0, v1}, Li7/m$a$a;->b(Ljava/lang/String;[Li7/e;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Li7/j$t;->i:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {}, Li7/j;->b()Li7/e;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {}, Li7/j;->a()Li7/e;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-static {}, Li7/j;->a()Li7/e;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-static {}, Li7/j;->c()Li7/e;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    filled-new-array {v1, v2, v3, v4}, [Li7/e;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p1, v0, v1}, Li7/m$a$a;->b(Ljava/lang/String;[Li7/e;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Li7/j$t;->e:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {}, Li7/j;->c()Li7/e;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    filled-new-array {v1}, [Li7/e;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p1, v0, v1}, Li7/m$a$a;->c(Ljava/lang/String;[Li7/e;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li7/m$a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Li7/j$t;->a(Li7/m$a$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
