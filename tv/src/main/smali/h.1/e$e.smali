.class public final Lh/e$e;
.super Ljava/lang/Object;
.source "CRLiteManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh/e$e$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \'2\u00020\u0001:\u0001\u0019B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\"0!j\u0008\u0012\u0004\u0012\u00020\"`#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%\u00a8\u0006("
    }
    d2 = {
        "Lh/e$e;",
        "",
        "Le1/d;",
        "updateManager",
        "Lp2/e;",
        "bus",
        "Lp2/M;",
        "threading",
        "",
        "retryOnFailure",
        "<init>",
        "(Le1/d;Lp2/e;Lp2/M;Z)V",
        "LI2/g;",
        "state",
        "Lm6/E;",
        "h",
        "(LI2/g;)V",
        "LP2/d;",
        "updateState",
        "Lp2/j;",
        "latch",
        "g",
        "(LP2/d;Lp2/j;)V",
        "a",
        "Le1/d;",
        "b",
        "Lp2/e;",
        "c",
        "Z",
        "Lp2/K;",
        "d",
        "Lp2/K;",
        "singleThread",
        "Ljava/util/ArrayList;",
        "Ls2/a;",
        "Lkotlin/collections/ArrayList;",
        "e",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "f",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:Lh/e$e$b;

.field public static final g:LF2/n;


# instance fields
.field public final a:Le1/d;

.field public final b:Lp2/e;

.field public final c:Z

.field public final d:Lp2/K;

.field public final e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ls2/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lh/e$e$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lh/e$e$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lh/e$e;->f:Lh/e$e$b;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lh/e$e;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lh/e$e;->g:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Le1/d;Lp2/e;Lp2/M;Z)V
    .locals 6

    const-string/jumbo v0, "updateManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bus"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "threading"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lh/e$e;->a:Le1/d;

    .line 3
    iput-object p2, p0, Lh/e$e;->b:Lp2/e;

    .line 4
    iput-boolean p4, p0, Lh/e$e;->c:Z

    .line 5
    const-string p1, "initial-crlite-update"

    invoke-interface {p3, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object p1

    iput-object p1, p0, Lh/e$e;->d:Lp2/K;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lh/e$e;->e:Ljava/util/ArrayList;

    .line 7
    new-instance v5, Lh/e$e$a;

    invoke-direct {v5, p0}, Lh/e$e$a;-><init>(Ljava/lang/Object;)V

    .line 8
    const-class p3, LI2/g;

    invoke-static {p3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x1

    move-object v0, p2

    invoke-interface/range {v0 .. v5}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    sget-object p1, Lh/e$e;->g:LF2/n;

    const-string p2, "InitialCRLiteUpdateAssistant is initialized"

    invoke-interface {p1, p2}, LF2/n;->info(Ljava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(Le1/d;Lp2/e;Lp2/M;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lh/e$e;-><init>(Le1/d;Lp2/e;Lp2/M;Z)V

    return-void
.end method

.method public static final synthetic a(Lh/e$e;)Lp2/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/e$e;->b:Lp2/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lh/e$e;->g:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic c(Lh/e$e;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/e$e;->e:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lh/e$e;)Le1/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/e$e;->a:Le1/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lh/e$e;LP2/d;Lp2/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lh/e$e;->g(LP2/d;Lp2/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lh/e$e;LI2/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lh/e$e;->h(LI2/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final g(LP2/d;Lp2/j;)V
    .locals 7

    .line 1
    instance-of v0, p1, Lh/e$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lh/e$c;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, v1

    .line 11
    :goto_0
    const/4 v2, 0x2

    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    sget-object v0, Lh/e$e;->g:LF2/n;

    .line 16
    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v5, "An unexpected state \'"

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, "\' was received"

    .line 31
    .line 32
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {v0, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Lp2/j;->c()V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lh/e$e;->b:Lp2/e;

    .line 46
    .line 47
    iget-object p2, p0, Lh/e$e;->e:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-static {p1, p2, v3, v2, v1}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    sget-object p1, Lh/e$c$b;->a:Lh/e$c$b;

    .line 54
    .line 55
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    sget-object p1, Lh/e$e;->g:LF2/n;

    .line 62
    .line 63
    const-string p2, "CRLite DB update is in progress"

    .line 64
    .line 65
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    instance-of p1, v0, Lh/e$c$a;

    .line 70
    .line 71
    if-eqz p1, :cond_5

    .line 72
    .line 73
    sget-object p1, Lh/e$e;->g:LF2/n;

    .line 74
    .line 75
    check-cast v0, Lh/e$c$a;

    .line 76
    .line 77
    invoke-virtual {v0}, Lh/e$c$a;->a()Lh/e$b;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    new-instance v5, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v6, "CRLite DB update finished with state: \'"

    .line 87
    .line 88
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v4, "\'"

    .line 95
    .line 96
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-interface {p1, v4}, LF2/n;->debug(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Lh/e$c$a;->a()Lh/e$b;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    instance-of p1, p1, Lh/e$b$a;

    .line 111
    .line 112
    xor-int/lit8 p1, p1, 0x1

    .line 113
    .line 114
    if-nez p1, :cond_3

    .line 115
    .line 116
    iget-boolean p1, p0, Lh/e$e;->c:Z

    .line 117
    .line 118
    if-nez p1, :cond_4

    .line 119
    .line 120
    :cond_3
    iget-object p1, p0, Lh/e$e;->b:Lp2/e;

    .line 121
    .line 122
    iget-object v0, p0, Lh/e$e;->e:Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-static {p1, v0, v3, v2, v1}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    invoke-virtual {p2}, Lp2/j;->c()V

    .line 128
    .line 129
    .line 130
    :cond_5
    return-void
.end method

.method public final h(LI2/g;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lh/e$e;->d:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lh/e$e$c;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lh/e$e$c;-><init>(LI2/g;Lh/e$e;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
