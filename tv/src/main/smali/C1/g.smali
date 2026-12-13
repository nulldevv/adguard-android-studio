.class public abstract LC1/g;
.super Lv3/a;
.source "RoutingActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "LC1/g;",
        "Lv3/a;",
        "",
        "threadName",
        "<init>",
        "(Ljava/lang/String;)V",
        "Lm6/E;",
        "E",
        "()V",
        "D",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "threadName"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LC1/g$a;->e:LC1/g$a;

    .line 8
    .line 9
    invoke-direct {p0, p1, v0}, Lv3/a;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public D()V
    .locals 2

    .line 1
    sget-object v0, LZ2/f;->a:LZ2/f;

    .line 2
    .line 3
    invoke-static {p0}, LV1/a;->a(Landroid/content/Context;)LZ2/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, LZ2/f;->g(LZ2/e;)Lp2/r;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lp2/r;->c()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public E()V
    .locals 2

    .line 1
    sget-object v0, LZ2/f;->a:LZ2/f;

    .line 2
    .line 3
    invoke-static {p0}, LV1/a;->a(Landroid/content/Context;)LZ2/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, LZ2/f;->g(LZ2/e;)Lp2/r;

    .line 8
    .line 9
    .line 10
    return-void
.end method
