.class public final Li/d$l;
.super LG2/b;
.source "ApplicationUpdateManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li/d;->o2(Lq2/d;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/CountDownLatch;)Li/d$l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li/d$l$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "i/d$l",
        "LG2/b;",
        "",
        "percent",
        "Lm6/E;",
        "a",
        "(I)V",
        "LS2/f;",
        "state",
        "b",
        "(LS2/f;)V",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:Lq2/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq2/d<",
            "Li/a;",
            "Li/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/util/concurrent/CountDownLatch;

.field public final synthetic c:Li/d;

.field public final synthetic d:Ljava/io/File;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lq2/d;Ljava/util/concurrent/CountDownLatch;Li/d;Ljava/io/File;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq2/d<",
            "Li/a;",
            "Li/a;",
            ">;",
            "Ljava/util/concurrent/CountDownLatch;",
            "Li/d;",
            "Ljava/io/File;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Li/d$l;->a:Lq2/d;

    .line 2
    .line 3
    iput-object p2, p0, Li/d$l;->b:Ljava/util/concurrent/CountDownLatch;

    .line 4
    .line 5
    iput-object p3, p0, Li/d$l;->c:Li/d;

    .line 6
    .line 7
    iput-object p4, p0, Li/d$l;->d:Ljava/io/File;

    .line 8
    .line 9
    iput-object p5, p0, Li/d$l;->e:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p0}, LG2/b;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 3

    .line 1
    invoke-static {}, Li/d;->S1()LF2/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "APK downloading progress: "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Li/d$l;->a:Lq2/d;

    .line 26
    .line 27
    new-instance v1, Li/a$c;

    .line 28
    .line 29
    invoke-direct {v1, p1}, Li/a$c;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lq2/d;->g(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public b(LS2/f;)V
    .locals 3

    .line 1
    const-string/jumbo v0, "state"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Li/d$l$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    aget v0, v0, v1

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    if-ne v0, p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Li/d$l;->a:Lq2/d;

    .line 25
    .line 26
    iget-object v0, p0, Li/d$l;->c:Li/d;

    .line 27
    .line 28
    iget-object v1, p0, Li/d$l;->d:Ljava/io/File;

    .line 29
    .line 30
    iget-object v2, p0, Li/d$l;->e:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {v0, v1, v2}, Li/d;->V1(Li/d;Ljava/io/File;Ljava/lang/String;)Li/a;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p1, v0}, Lq2/d;->g(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Li/d$l;->b:Ljava/util/concurrent/CountDownLatch;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance p1, Lm6/l;

    .line 46
    .line 47
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_1
    invoke-static {}, Li/d;->S1()LF2/n;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1}, LS2/f;->getCause()LS2/f$a;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v2, "APK downloading was canceled by cause: "

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-interface {v0, p1}, LF2/n;->info(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Li/d$l;->a:Lq2/d;

    .line 80
    .line 81
    new-instance v0, Li/a$b;

    .line 82
    .line 83
    sget-object v1, Li/a$b$a;->Canceled:Li/a$b$a;

    .line 84
    .line 85
    invoke-direct {v0, v1}, Li/a$b;-><init>(Li/a$b$a;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Lq2/d;->g(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Li/d$l;->b:Ljava/util/concurrent/CountDownLatch;

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 94
    .line 95
    .line 96
    :cond_2
    :goto_0
    return-void
.end method
