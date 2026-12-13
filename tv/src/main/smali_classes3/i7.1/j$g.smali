.class public final Li7/j$g;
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
.field public final synthetic e:Lj7/A;


# direct methods
.method public constructor <init>(Lj7/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li7/j$g;->e:Lj7/A;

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
.method public final a(Li7/m$a$a;)V
    .locals 3

    .line 1
    const-string v0, "$this$function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Li7/j$g;->e:Lj7/A;

    .line 7
    .line 8
    const-string v1, "Spliterator"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lj7/A;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, Li7/j;->b()Li7/e;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {}, Li7/j;->b()Li7/e;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    filled-new-array {v1, v2}, [Li7/e;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p1, v0, v1}, Li7/m$a$a;->c(Ljava/lang/String;[Li7/e;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li7/m$a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Li7/j$g;->a(Li7/m$a$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
