.class public final LG0/c$h;
.super Lkotlin/jvm/internal/r;
.source "NotificationManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG0/c;->O(Ljava/lang/CharSequence;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:LG0/c;

.field public final synthetic i:Z

.field public final synthetic j:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(LG0/c;ZLjava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG0/c$h;->e:LG0/c;

    .line 2
    .line 3
    iput-boolean p2, p0, LG0/c$h;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, LG0/c$h;->j:Ljava/lang/CharSequence;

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
    invoke-virtual {p0}, LG0/c$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LG0/c$h;->e:LG0/c;

    new-instance v1, LG0/c$h$c;

    invoke-direct {v1, v0}, LG0/c$h$c;-><init>(LG0/c;)V

    invoke-static {v0, v1}, LG0/c;->B(LG0/c;Lt7/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    .line 3
    iget-object v1, p0, LG0/c$h;->e:LG0/c;

    invoke-static {}, LG0/c;->C()LC3/a;

    move-result-object v2

    sget-object v3, LG0/c$h$a;->e:LG0/c$h$a;

    new-instance v4, LG0/c$h$b;

    iget-boolean v5, p0, LG0/c$h;->i:Z

    iget-object v6, p0, LG0/c$h;->j:Ljava/lang/CharSequence;

    invoke-direct {v4, v5, v6, v0}, LG0/c$h$b;-><init>(ZLjava/lang/CharSequence;Landroid/content/Context;)V

    invoke-static {v1, v2, v3, v4}, LG0/c;->G(LG0/c;LC3/n;Lt7/a;Lt7/a;)V

    return-void
.end method
