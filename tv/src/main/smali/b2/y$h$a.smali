.class public final Lb2/y$h$a;
.super Lkotlin/jvm/internal/r;
.source "TvLogInViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/y$h;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/y$h$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:Lb2/y;

.field public final synthetic j:LP1/b;


# direct methods
.method public constructor <init>(ILb2/y;LP1/b;)V
    .locals 0

    .line 1
    iput p1, p0, Lb2/y$h$a;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Lb2/y$h$a;->i:Lb2/y;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/y$h$a;->j:LP1/b;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/y$h$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget v0, p0, Lb2/y$h$a;->e:I

    iget-object v1, p0, Lb2/y$h$a;->i:Lb2/y;

    invoke-static {v1}, Lb2/y;->b(Lb2/y;)I

    move-result v1

    if-eq v0, v1, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-static {}, Lb2/y;->c()LF2/n;

    move-result-object v0

    iget-object v1, p0, Lb2/y$h$a;->j:LP1/b;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Requesting plus state, strategy: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lb2/y$h$a;->i:Lb2/y;

    invoke-static {v0}, Lb2/y;->d(Lb2/y;)LE0/a;

    move-result-object v0

    sget-object v1, LE0/a$a$b$a;->a:LE0/a$a$b$a;

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v0, v1, v2, v3, v2}, LE0/a$b;->a(LE0/a;LE0/a$a;LE0/a$e;ILjava/lang/Object;)LH0/i;

    move-result-object v0

    .line 5
    instance-of v1, v0, LH0/i$t;

    if-eqz v1, :cond_1

    goto :goto_2

    .line 6
    :cond_1
    instance-of v1, v0, LH0/i$k;

    if-eqz v1, :cond_2

    goto :goto_2

    .line 7
    :cond_2
    instance-of v1, v0, LH0/i$d;

    if-eqz v1, :cond_3

    goto :goto_2

    .line 8
    :cond_3
    instance-of v1, v0, LH0/i$i;

    if-eqz v1, :cond_4

    goto :goto_2

    .line 9
    :cond_4
    instance-of v1, v0, LH0/i$b;

    if-eqz v1, :cond_5

    goto :goto_2

    .line 10
    :cond_5
    instance-of v1, v0, LH0/i$c;

    if-eqz v1, :cond_6

    goto :goto_2

    .line 11
    :cond_6
    instance-of v1, v0, LH0/i$a;

    if-eqz v1, :cond_7

    goto :goto_2

    .line 12
    :cond_7
    instance-of v1, v0, LH0/i$j;

    if-nez v1, :cond_e

    .line 13
    instance-of v1, v0, LH0/i$s;

    if-eqz v1, :cond_8

    goto :goto_0

    .line 14
    :cond_8
    instance-of v1, v0, LH0/i$f;

    if-eqz v1, :cond_a

    :goto_0
    iget-object v1, p0, Lb2/y$h$a;->j:LP1/b;

    sget-object v2, Lb2/y$h$a$a;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    if-eq v1, v3, :cond_9

    goto :goto_2

    .line 15
    :cond_9
    iget-object v1, p0, Lb2/y$h$a;->i:Lb2/y;

    invoke-static {v1, v0}, Lb2/y;->g(Lb2/y;LH0/i;)V

    return-void

    .line 16
    :cond_a
    instance-of v1, v0, LH0/i$e;

    if-eqz v1, :cond_b

    goto :goto_1

    .line 17
    :cond_b
    instance-of v1, v0, LH0/i$n;

    if-eqz v1, :cond_c

    goto :goto_1

    .line 18
    :cond_c
    instance-of v1, v0, LH0/i$o;

    if-eqz v1, :cond_d

    goto :goto_1

    .line 19
    :cond_d
    instance-of v1, v0, LH0/i$p;

    if-eqz v1, :cond_e

    :goto_1
    iget-object v1, p0, Lb2/y$h$a;->i:Lb2/y;

    invoke-static {v1, v0}, Lb2/y;->g(Lb2/y;LH0/i;)V

    return-void

    .line 20
    :cond_e
    :goto_2
    invoke-static {}, Lb2/y;->c()LF2/n;

    move-result-object v0

    const-string v1, "Reschedule requesting plus state again, it is still free"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 21
    iget-object v0, p0, Lb2/y$h$a;->i:Lb2/y;

    iget-object v1, p0, Lb2/y$h$a;->j:LP1/b;

    invoke-static {v0, v1}, Lb2/y;->h(Lb2/y;LP1/b;)V

    return-void
.end method
