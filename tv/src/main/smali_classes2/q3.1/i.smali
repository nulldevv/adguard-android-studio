.class public final Lq3/i;
.super Ljava/lang/Object;
.source "MigrationManagerImpl.kt"

# interfaces
.implements Lq3/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq3/i$a;,
        Lq3/i$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u001b\u0018\u0000 O2\u00020\u0001:\u0002\u0019\u0016BA\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011BA\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0010\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001aJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J3\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0)2\u001a\u0010,\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010+0*0)H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u001f\u00103\u001a\u00020 2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020#H\u0002\u00a2\u0006\u0004\u00083\u00104J\u001f\u00108\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000200H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010:\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008:\u0010&J/\u0010>\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010;\u001a\u0002052\u0006\u0010<\u001a\u0002052\u0006\u0010=\u001a\u000205H\u0002\u00a2\u0006\u0004\u0008>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010M\u00a8\u0006P"
    }
    d2 = {
        "Lq3/i;",
        "Lq3/h;",
        "Lp2/e;",
        "bus",
        "Lp3/a;",
        "ipcLocker",
        "Lq3/j;",
        "migrationRequisite",
        "Lq3/m;",
        "timeline",
        "Lq3/f;",
        "hansel",
        "Lq3/e;",
        "cleanSlateExecutor",
        "Lp2/K;",
        "serial",
        "<init>",
        "(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/K;)V",
        "Lp2/M;",
        "threading",
        "(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/M;)V",
        "Lq3/k;",
        "b",
        "()Lq3/k;",
        "Lq3/k$a;",
        "a",
        "()Lq3/k$a;",
        "Lq3/i$b;",
        "n",
        "()Lq3/i$b;",
        "m",
        "state",
        "Lm6/E;",
        "r",
        "(Lq3/k;)V",
        "Lq3/n;",
        "point",
        "s",
        "(Lq3/n;)V",
        "j",
        "()V",
        "",
        "Lm6/n;",
        "Lq3/a;",
        "path",
        "Lq3/b;",
        "k",
        "(Ljava/util/List;)Ljava/util/List;",
        "",
        "crumbId",
        "newestTimelinePoint",
        "p",
        "(ILq3/n;)V",
        "",
        "title",
        "pointId",
        "l",
        "(Ljava/lang/String;I)Ljava/lang/String;",
        "q",
        "status",
        "timelinePoint",
        "comment",
        "o",
        "(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "Lp2/e;",
        "Lp3/a;",
        "c",
        "Lq3/j;",
        "d",
        "Lq3/m;",
        "e",
        "Lq3/f;",
        "f",
        "Lq3/e;",
        "g",
        "Lp2/K;",
        "h",
        "Lq3/k;",
        "reportedState",
        "i",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final i:Lq3/i$a;

.field public static final j:LF2/n;


# instance fields
.field public final a:Lp2/e;

.field public final b:Lp3/a;

.field public final c:Lq3/j;

.field public final d:Lq3/m;

.field public final e:Lq3/f;

.field public final f:Lq3/e;

.field public final g:Lp2/K;

.field public volatile h:Lq3/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq3/i$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq3/i$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq3/i;->i:Lq3/i$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lq3/i;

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
    sput-object v0, Lq3/i;->j:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lq3/i;->a:Lp2/e;

    .line 3
    iput-object p2, p0, Lq3/i;->b:Lp3/a;

    .line 4
    iput-object p3, p0, Lq3/i;->c:Lq3/j;

    .line 5
    iput-object p4, p0, Lq3/i;->d:Lq3/m;

    .line 6
    iput-object p5, p0, Lq3/i;->e:Lq3/f;

    .line 7
    iput-object p6, p0, Lq3/i;->f:Lq3/e;

    .line 8
    iput-object p7, p0, Lq3/i;->g:Lp2/K;

    return-void
.end method

.method public constructor <init>(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/M;)V
    .locals 10

    move-object/from16 v0, p7

    const-string v1, "bus"

    move-object v3, p1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "ipcLocker"

    move-object v4, p2

    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "migrationRequisite"

    move-object v5, p3

    invoke-static {p3, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "timeline"

    move-object v6, p4

    invoke-static {p4, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "hansel"

    move-object v7, p5

    invoke-static {p5, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "cleanSlateExecutor"

    move-object/from16 v8, p6

    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "threading"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    const-string v1, "migration-manager"

    invoke-interface {v0, v1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object v9

    move-object v2, p0

    .line 10
    invoke-direct/range {v2 .. v9}, Lq3/i;-><init>(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/K;)V

    return-void
.end method

.method public static final synthetic c(Lq3/i;)Lp3/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lq3/i;->b:Lp3/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->j:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e(Lq3/i;)Lq3/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lq3/i;->c:Lq3/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lq3/i;)Lq3/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lq3/i;->h:Lq3/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(Lq3/i;)Lq3/m;
    .locals 0

    .line 1
    iget-object p0, p0, Lq3/i;->d:Lq3/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lq3/i;)Lq3/k$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lq3/i;->m()Lq3/k$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic i(Lq3/i;Lq3/k;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq3/i;->r(Lq3/k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Lq3/k$a;
    .locals 2

    .line 1
    iget-object v0, p0, Lq3/i;->g:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lq3/i$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lq3/i$e;-><init>(Lq3/i;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lp2/E;->a(Lp2/K;LB6/a;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lq3/k$a;

    .line 13
    .line 14
    return-object v0
.end method

.method public b()Lq3/k;
    .locals 2

    .line 1
    iget-object v0, p0, Lq3/i;->h:Lq3/k;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lq3/i;->n()Lq3/i$b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lq3/i$b$b;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lq3/i$b$b;

    .line 14
    .line 15
    invoke-virtual {v0}, Lq3/i$b$b;->a()Lq3/k$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of v0, v0, Lq3/i$b$a;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lq3/k$a$e;->b:Lq3/k$a$e;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    sget-object v0, Lq3/k$c;->b:Lq3/k$c;

    .line 28
    .line 29
    :cond_2
    :goto_0
    return-object v0
.end method

.method public final j()V
    .locals 2

    .line 1
    sget-object v0, Lq3/i;->j:LF2/n;

    .line 2
    .line 3
    const-string v1, "Request \'activate the Clean Slate protocol\' received"

    .line 4
    .line 5
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lq3/i;->f:Lq3/e;

    .line 9
    .line 10
    invoke-interface {v1}, Lq3/e;->a()V

    .line 11
    .line 12
    .line 13
    const-string v1, "The Clean Slate protocol has been completed"

    .line 14
    .line 15
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final k(Ljava/util/List;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lm6/n<",
            "+",
            "Lq3/n;",
            "+",
            "Lq3/a;",
            ">;>;)",
            "Ljava/util/List<",
            "Lq3/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lq3/i;->j:LF2/n;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "The difference in Timeline between the point here we are and the point we should be is "

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "."

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "Let\'s apply adaptations for all Timeline points"

    .line 33
    .line 34
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/4 v2, 0x0

    .line 47
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_6

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    add-int/lit8 v4, v2, 0x1

    .line 58
    .line 59
    if-gez v2, :cond_0

    .line 60
    .line 61
    invoke-static {}, Ln6/q;->w()V

    .line 62
    .line 63
    .line 64
    :cond_0
    check-cast v3, Lm6/n;

    .line 65
    .line 66
    invoke-virtual {v3}, Lm6/n;->a()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    check-cast v5, Lq3/n;

    .line 71
    .line 72
    invoke-virtual {v3}, Lm6/n;->b()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Lq3/a;

    .line 77
    .line 78
    new-instance v6, Lq3/k$b$a;

    .line 79
    .line 80
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    invoke-direct {v6, v5, v2, v7}, Lq3/k$b$a;-><init>(Lq3/n;II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v6}, Lq3/i;->r(Lq3/k;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v5}, Lq3/i;->q(Lq3/n;)V

    .line 91
    .line 92
    .line 93
    if-eqz v3, :cond_1

    .line 94
    .line 95
    invoke-virtual {v3}, Lq3/a;->b()Lq3/b;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    const/4 v2, 0x0

    .line 101
    :goto_1
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    instance-of v3, v2, Lq3/b$a;

    .line 105
    .line 106
    const-string v6, "#"

    .line 107
    .line 108
    if-eqz v3, :cond_2

    .line 109
    .line 110
    invoke-virtual {v5}, Lq3/n;->b()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    new-instance v3, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    const-string v3, "Adaptation applied successfully"

    .line 130
    .line 131
    const-string v6, "All Okay"

    .line 132
    .line 133
    invoke-virtual {p0, v5, v6, v2, v3}, Lq3/i;->o(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_2
    instance-of v3, v2, Lq3/b$c;

    .line 138
    .line 139
    if-eqz v3, :cond_3

    .line 140
    .line 141
    invoke-virtual {v5}, Lq3/n;->b()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    new-instance v3, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    const-string v3, "Something was wrong, but we can continue"

    .line 161
    .line 162
    const-string v6, "Applied with some problems"

    .line 163
    .line 164
    invoke-virtual {p0, v5, v6, v2, v3}, Lq3/i;->o(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_3
    instance-of v3, v2, Lq3/b$b;

    .line 169
    .line 170
    if-eqz v3, :cond_4

    .line 171
    .line 172
    const-string p1, "unknown"

    .line 173
    .line 174
    const-string v1, "\'Clean State\' protocol should be activated"

    .line 175
    .line 176
    const-string v2, "Has not been applied"

    .line 177
    .line 178
    invoke-virtual {p0, v5, v2, p1, v1}, Lq3/i;->o(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Lq3/i;->j()V

    .line 182
    .line 183
    .line 184
    return-object v0

    .line 185
    :cond_4
    if-nez v2, :cond_5

    .line 186
    .line 187
    invoke-virtual {v5}, Lq3/n;->b()I

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    new-instance v3, Ljava/lang/StringBuilder;

    .line 192
    .line 193
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    const-string v3, "No adaptation, but we can continue"

    .line 207
    .line 208
    const-string v6, "No adaptation specified for this point"

    .line 209
    .line 210
    invoke-virtual {p0, v5, v6, v2, v3}, Lq3/i;->o(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    :cond_5
    :goto_2
    move v2, v4

    .line 214
    goto/16 :goto_0

    .line 215
    .line 216
    :cond_6
    sget-object p1, Lq3/i;->j:LF2/n;

    .line 217
    .line 218
    const-string v1, "Adaptations have been finished, Timeline is normalized"

    .line 219
    .line 220
    invoke-interface {p1, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    return-object v0
.end method

.method public final l(Ljava/lang/String;I)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    iput-object v1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 9
    .line 10
    const-string v1, "Name"

    .line 11
    .line 12
    const-string v2, "Value"

    .line 13
    .line 14
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Lq3/i$c;

    .line 23
    .line 24
    invoke-direct {v2, v0}, Lq3/i$c;-><init>(Lkotlin/jvm/internal/F;)V

    .line 25
    .line 26
    .line 27
    new-instance v3, Lq3/i$d;

    .line 28
    .line 29
    invoke-direct {v3, p1, p2, p0}, Lq3/i$d;-><init>(Ljava/lang/String;ILq3/i;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v1, v2, v3}, LX2/f;->a(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, Ljava/lang/String;

    .line 38
    .line 39
    return-object p1
.end method

.method public final m()Lq3/k$a;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lq3/i;->n()Lq3/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lq3/i$b$b;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Lq3/i;->j:LF2/n;

    .line 10
    .line 11
    check-cast v0, Lq3/i$b$b;

    .line 12
    .line 13
    invoke-virtual {v0}, Lq3/i$b$b;->a()Lq3/k$a;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lq3/k;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v4, "No migration to run: "

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lq3/i$b$b;->a()Lq3/k$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :cond_0
    instance-of v1, v0, Lq3/i$b$a;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    sget-object v1, Lq3/i;->j:LF2/n;

    .line 52
    .line 53
    const-string v2, "The point on Timeline not found, maybe application has been started just now, migration is not required"

    .line 54
    .line 55
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    check-cast v0, Lq3/i$b$a;

    .line 59
    .line 60
    invoke-virtual {v0}, Lq3/i$b$a;->a()Lq3/n;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, v0}, Lq3/i;->s(Lq3/n;)V

    .line 65
    .line 66
    .line 67
    sget-object v0, Lq3/k$a$e;->b:Lq3/k$a$e;

    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_1
    instance-of v1, v0, Lq3/i$b$d;

    .line 72
    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    sget-object v1, Lq3/i;->j:LF2/n;

    .line 76
    .line 77
    check-cast v0, Lq3/i$b$d;

    .line 78
    .line 79
    invoke-virtual {v0}, Lq3/i$b$d;->a()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    new-instance v3, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v4, "\n                The point #"

    .line 89
    .line 90
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v2, " the data claims to be at is not on this Timeline.\n\n                The migration of the app from unregistered point is too dangerous for entire application, the \'Clean Slate\' protocol should be activated.\n                "

    .line 97
    .line 98
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static {v2}, LV7/o;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Lq3/i;->j()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0}, Lq3/i$b$d;->b()Lq3/n;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {p0, v0}, Lq3/i;->s(Lq3/n;)V

    .line 120
    .line 121
    .line 122
    sget-object v0, Lq3/k$a$e;->b:Lq3/k$a$e;

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_2
    instance-of v1, v0, Lq3/i$b$c;

    .line 126
    .line 127
    if-eqz v1, :cond_6

    .line 128
    .line 129
    check-cast v0, Lq3/i$b$c;

    .line 130
    .line 131
    invoke-virtual {v0}, Lq3/i$b$c;->a()I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-virtual {v0}, Lq3/i$b$c;->c()Lq3/n;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {p0, v1, v2}, Lq3/i;->p(ILq3/n;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Lq3/i$b$c;->b()Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {p0, v1}, Lq3/i;->k(Ljava/util/List;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v0}, Lq3/i$b$c;->c()Lq3/n;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {p0, v2}, Lq3/i;->s(Lq3/n;)V

    .line 155
    .line 156
    .line 157
    instance-of v2, v1, Ljava/util/Collection;

    .line 158
    .line 159
    if-eqz v2, :cond_3

    .line 160
    .line 161
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_3

    .line 166
    .line 167
    goto :goto_0

    .line 168
    :cond_3
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-eqz v2, :cond_5

    .line 177
    .line 178
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    check-cast v2, Lq3/b;

    .line 183
    .line 184
    instance-of v2, v2, Lq3/b$b;

    .line 185
    .line 186
    if-eqz v2, :cond_4

    .line 187
    .line 188
    sget-object v0, Lq3/k$a$a;->b:Lq3/k$a$a;

    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_5
    :goto_0
    new-instance v1, Lq3/k$a$c;

    .line 192
    .line 193
    invoke-virtual {v0}, Lq3/i$b$c;->c()Lq3/n;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-direct {v1, v0}, Lq3/k$a$c;-><init>(Lq3/n;)V

    .line 198
    .line 199
    .line 200
    move-object v0, v1

    .line 201
    :goto_1
    return-object v0

    .line 202
    :cond_6
    new-instance v0, Lm6/l;

    .line 203
    .line 204
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 205
    .line 206
    .line 207
    throw v0
.end method

.method public final n()Lq3/i$b;
    .locals 4

    .line 1
    iget-object v0, p0, Lq3/i;->d:Lq3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq3/m;->a()Lq3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lq3/i$b$b;

    .line 10
    .line 11
    sget-object v1, Lq3/k$a$b;->b:Lq3/k$a$b;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lq3/i$b$b;-><init>(Lq3/k$a;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    iget-object v1, p0, Lq3/i;->e:Lq3/f;

    .line 18
    .line 19
    invoke-interface {v1}, Lq3/f;->a()Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-object v2, p0, Lq3/i;->d:Lq3/m;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Lq3/m;->b(I)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    new-instance v2, Lq3/i$b$d;

    .line 38
    .line 39
    invoke-direct {v2, v0, v1}, Lq3/i$b$d;-><init>(Lq3/n;I)V

    .line 40
    .line 41
    .line 42
    return-object v2

    .line 43
    :cond_1
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    new-instance v0, Lq3/i$b$b;

    .line 50
    .line 51
    sget-object v1, Lq3/k$a$d;->b:Lq3/k$a$d;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lq3/i$b$b;-><init>(Lq3/k$a;)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    new-instance v3, Lq3/i$b$c;

    .line 58
    .line 59
    invoke-direct {v3, v2, v0, v1}, Lq3/i$b$c;-><init>(Ljava/util/List;Lq3/n;I)V

    .line 60
    .line 61
    .line 62
    return-object v3

    .line 63
    :cond_3
    new-instance v1, Lq3/i$b$a;

    .line 64
    .line 65
    invoke-direct {v1, v0}, Lq3/i$b$a;-><init>(Lq3/n;)V

    .line 66
    .line 67
    .line 68
    return-object v1
.end method

.method public final o(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lq3/n;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lq3/n;->a()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "#"

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v0, " "

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "Point"

    .line 35
    .line 36
    filled-new-array {v0, p1}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v0, Lq3/i$f;

    .line 45
    .line 46
    sget-object v1, Lq3/i;->j:LF2/n;

    .line 47
    .line 48
    invoke-direct {v0, v1}, Lq3/i$f;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance v1, Lq3/i$g;

    .line 52
    .line 53
    invoke-direct {v1, p2, p3, p4}, Lq3/i$g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p1, v0, v1}, LX2/f;->a(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final p(ILq3/n;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Migration is needed."

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "append(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/16 v2, 0xa

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v3, "The Timeline point here we are"

    .line 25
    .line 26
    invoke-virtual {p0, v3, p1}, Lq3/i;->l(Ljava/lang/String;I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string p1, "The newest Timeline point we should be"

    .line 49
    .line 50
    invoke-virtual {p2}, Lq3/n;->b()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-virtual {p0, p1, p2}, Lq3/i;->l(Ljava/lang/String;I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    sget-object p1, Lq3/i;->j:LF2/n;

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const-string v0, "toString(...)"

    .line 77
    .line 78
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, p2}, LF2/n;->info(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final q(Lq3/n;)V
    .locals 3

    .line 1
    const-string v0, "Name"

    .line 2
    .line 3
    const-string v1, "Value"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lq3/i$h;

    .line 14
    .line 15
    sget-object v2, Lq3/i;->j:LF2/n;

    .line 16
    .line 17
    invoke-direct {v1, v2}, Lq3/i$h;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lq3/i$i;

    .line 21
    .line 22
    invoke-direct {v2, p1}, Lq3/i$i;-><init>(Lq3/n;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1, v2}, LX2/f;->a(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final r(Lq3/k;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq3/i;->h:Lq3/k;

    .line 2
    .line 3
    sget-object v0, Lq3/i;->j:LF2/n;

    .line 4
    .line 5
    invoke-virtual {p1}, Lq3/k;->a()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "Migration state: "

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lq3/i;->a:Lp2/e;

    .line 30
    .line 31
    const-class v1, Lq3/k;

    .line 32
    .line 33
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v0, v1, p1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final s(Lq3/n;)V
    .locals 4

    .line 1
    sget-object v0, Lq3/i;->j:LF2/n;

    .line 2
    .line 3
    invoke-virtual {p1}, Lq3/n;->b()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "The data has reached the point #"

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, ", let\'s save it as a bread crumb"

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lq3/i;->e:Lq3/f;

    .line 33
    .line 34
    invoke-virtual {p1}, Lq3/n;->b()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-interface {v0, p1}, Lq3/f;->b(I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
