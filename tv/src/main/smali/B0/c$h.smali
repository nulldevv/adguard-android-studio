.class public final LB0/c$h;
.super Lkotlin/jvm/internal/r;
.source "NotificationManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB0/c;->M(Ljava/lang/CharSequence;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic e:LB0/c;

.field public final synthetic i:Z

.field public final synthetic j:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(LB0/c;ZLjava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB0/c$h;->e:LB0/c;

    .line 2
    .line 3
    iput-boolean p2, p0, LB0/c$h;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, LB0/c$h;->j:Ljava/lang/CharSequence;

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
    invoke-virtual {p0}, LB0/c$h;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LB0/c$h;->e:LB0/c;

    new-instance v1, LB0/c$h$c;

    invoke-direct {v1, v0}, LB0/c$h$c;-><init>(LB0/c;)V

    invoke-static {v0, v1}, LB0/c;->B(LB0/c;LB6/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    .line 3
    iget-object v1, p0, LB0/c$h;->e:LB0/c;

    invoke-static {}, LB0/c;->C()LF2/a;

    move-result-object v2

    sget-object v3, LB0/c$h$a;->e:LB0/c$h$a;

    new-instance v4, LB0/c$h$b;

    iget-boolean v5, p0, LB0/c$h;->i:Z

    iget-object v6, p0, LB0/c$h;->j:Ljava/lang/CharSequence;

    invoke-direct {v4, v5, v6, v0}, LB0/c$h$b;-><init>(ZLjava/lang/CharSequence;Landroid/content/Context;)V

    invoke-static {v1, v2, v3, v4}, LB0/c;->G(LB0/c;LF2/n;LB6/a;LB6/a;)V

    return-void
.end method
