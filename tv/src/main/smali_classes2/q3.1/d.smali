.class public final Lq3/d;
.super Ljava/lang/Object;
.source "AndroidPlatformMigrationAdapterFactoryImpl.kt"

# interfaces
.implements Lq3/g;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001B%\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tB!\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0008\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0018R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lq3/d;",
        "Lq3/g;",
        "Lo3/a;",
        "fsAdapter",
        "Lkotlin/Function1;",
        "Lk3/c;",
        "Lk3/a;",
        "createDatabase",
        "<init>",
        "(Lo3/a;Lkotlin/jvm/functions/Function1;)V",
        "Lh3/f;",
        "systemCallConfiguration",
        "Lp2/M;",
        "threading",
        "(Lo3/a;Lh3/f;Lp2/M;)V",
        "Lr3/c;",
        "info",
        "Lr3/b;",
        "a",
        "(Lr3/c;)Lr3/b;",
        "c",
        "(Lk3/c;)Lk3/a;",
        "d",
        "()Lo3/a;",
        "Lo3/a;",
        "b",
        "Lkotlin/jvm/functions/Function1;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lo3/a;

.field public final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lk3/c;",
            "Lk3/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo3/a;Lh3/f;Lp2/M;)V
    .locals 1

    const-string v0, "fsAdapter"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "systemCallConfiguration"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lq3/d$a;

    invoke-direct {v0, p1, p2, p3}, Lq3/d$a;-><init>(Lo3/a;Lh3/f;Lp2/M;)V

    .line 5
    invoke-direct {p0, p1, v0}, Lq3/d;-><init>(Lo3/a;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public constructor <init>(Lo3/a;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo3/a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lk3/c;",
            "+",
            "Lk3/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lq3/d;->a:Lo3/a;

    .line 3
    iput-object p2, p0, Lq3/d;->b:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public a(Lr3/c;)Lr3/b;
    .locals 2

    .line 1
    const-string v0, "info"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lr3/c$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lr3/e;

    .line 11
    .line 12
    check-cast p1, Lr3/c$a;

    .line 13
    .line 14
    sget-object v1, Lq3/d$b;->e:Lq3/d$b;

    .line 15
    .line 16
    invoke-direct {v0, p1, v1}, Lr3/e;-><init>(Lr3/c$a;Lkotlin/jvm/functions/Function1;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance p1, Lm6/l;

    .line 21
    .line 22
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public c(Lk3/c;)Lk3/a;
    .locals 1

    .line 1
    const-string v0, "info"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq3/d;->b:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lk3/a;

    .line 13
    .line 14
    return-object p1
.end method

.method public d()Lo3/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lq3/d;->a:Lo3/a;

    .line 2
    .line 3
    return-object v0
.end method
