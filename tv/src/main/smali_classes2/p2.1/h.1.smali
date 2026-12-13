.class public final Lp2/h;
.super Ljava/lang/Object;
.source "ChannelReceiver.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0003\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J]\u0010\u0015\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000c\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lp2/h;",
        "",
        "T",
        "Lp2/e;",
        "bus",
        "Lp2/O;",
        "executor",
        "<init>",
        "(Lp2/e;Lp2/O;)V",
        "",
        "timeMillis",
        "",
        "eventTypes",
        "",
        "receiveLastEvent",
        "useDebugLog",
        "Lkotlin/Function1;",
        "finishIf",
        "Lkotlin/Function0;",
        "Lm6/E;",
        "block",
        "c",
        "(J[Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;LB6/a;)Ljava/lang/Object;",
        "a",
        "Lp2/e;",
        "b",
        "Lp2/O;",
        "Ljava/lang/Object;",
        "result",
        "",
        "d",
        "Ljava/lang/Throwable;",
        "throwable",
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
.field public final a:Lp2/e;

.field public final b:Lp2/O;

.field public volatile c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public volatile d:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Lp2/e;Lp2/O;)V
    .locals 1

    .line 1
    const-string v0, "bus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "executor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lp2/h;->a:Lp2/e;

    .line 15
    .line 16
    iput-object p2, p0, Lp2/h;->b:Lp2/O;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic a(Lp2/h;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp2/h;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic b(Lp2/h;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp2/h;->d:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final c(J[Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;LB6/a;)Ljava/lang/Object;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[",
            "Ljava/lang/Object;",
            "ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;",
            "LB6/a<",
            "Lm6/E;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p3

    .line 3
    .line 4
    const-string v2, "eventTypes"

    .line 5
    .line 6
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v3, Lp2/j;

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    invoke-direct {v3, v4}, Lp2/j;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v4, Lkotlin/jvm/internal/D;

    .line 21
    .line 22
    invoke-direct {v4}, Lkotlin/jvm/internal/D;-><init>()V

    .line 23
    .line 24
    .line 25
    array-length v5, v1

    .line 26
    const/4 v6, 0x0

    .line 27
    move v7, v6

    .line 28
    :goto_0
    if-ge v7, v5, :cond_0

    .line 29
    .line 30
    aget-object v9, v1, v7

    .line 31
    .line 32
    iget-object v8, v0, Lp2/h;->a:Lp2/e;

    .line 33
    .line 34
    new-instance v13, Lp2/h$a;

    .line 35
    .line 36
    move-object/from16 v14, p6

    .line 37
    .line 38
    invoke-direct {v13, v3, p0, v14, v4}, Lp2/h$a;-><init>(Lp2/j;Lp2/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/D;)V

    .line 39
    .line 40
    .line 41
    const/4 v10, 0x0

    .line 42
    move/from16 v11, p4

    .line 43
    .line 44
    move/from16 v12, p5

    .line 45
    .line 46
    invoke-interface/range {v8 .. v13}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    invoke-interface {v2, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    add-int/lit8 v7, v7, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object v1, v0, Lp2/h;->b:Lp2/O;

    .line 57
    .line 58
    new-instance v4, Lp2/h$b;

    .line 59
    .line 60
    move-object/from16 v5, p7

    .line 61
    .line 62
    invoke-direct {v4, v5, p0}, Lp2/h$b;-><init>(LB6/a;Lp2/h;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v1, v4}, Lp2/O;->a(LB6/a;)V

    .line 66
    .line 67
    .line 68
    iget-object v1, v0, Lp2/h;->d:Ljava/lang/Throwable;

    .line 69
    .line 70
    if-nez v1, :cond_1

    .line 71
    .line 72
    move-wide/from16 v4, p1

    .line 73
    .line 74
    invoke-virtual {v3, v4, v5}, Lp2/j;->b(J)Z

    .line 75
    .line 76
    .line 77
    iget-object v1, v0, Lp2/h;->a:Lp2/e;

    .line 78
    .line 79
    const/4 v3, 0x2

    .line 80
    const/4 v4, 0x0

    .line 81
    invoke-static {v1, v2, v6, v3, v4}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object v1, v0, Lp2/h;->c:Ljava/lang/Object;

    .line 85
    .line 86
    return-object v1

    .line 87
    :cond_1
    invoke-virtual {v3}, Lp2/j;->c()V

    .line 88
    .line 89
    .line 90
    throw v1
.end method
