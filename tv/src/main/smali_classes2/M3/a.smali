.class public final LM3/a;
.super Ljava/lang/Object;
.source "DataDeliveryBlock.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM3/a$a;,
        LM3/a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0018B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u00030\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J-\u0010\r\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u000c0\u00022\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\'\u0010\u0015\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u000c*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u0003H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R$\u0010\u001a\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u00030\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R(\u0010\u001e\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u0012\u0004\u0008\u001d\u0010\u0011\u00a8\u0006 "
    }
    d2 = {
        "LM3/a;",
        "",
        "Lkotlin/Function0;",
        "",
        "LL3/p;",
        "getUserEntities",
        "<init>",
        "(LB6/a;)V",
        "LM3/b;",
        "strategy",
        "",
        "synchronizationAllowed",
        "",
        "i",
        "(LM3/b;Z)LB6/a;",
        "Lm6/E;",
        "l",
        "()V",
        "k",
        "()Ljava/util/List;",
        "j",
        "h",
        "(Ljava/util/List;)Ljava/util/List;",
        "Lm2/a;",
        "a",
        "Lm2/a;",
        "primaryUserEntities",
        "b",
        "Ljava/util/List;",
        "getActualUserEntities$annotations",
        "actualUserEntities",
        "c",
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
.field public static final c:LM3/a$a;

.field public static final d:LF2/a;


# instance fields
.field public final a:Lm2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm2/a<",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;>;"
        }
    .end annotation
.end field

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LM3/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM3/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM3/a;->c:LM3/a$a;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, LM3/a;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LM3/a;->d:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(LB6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB6/a<",
            "+",
            "Ljava/util/List<",
            "+",
            "LL3/p<",
            "*>;>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "getUserEntities"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lm2/a;

    .line 10
    .line 11
    sget-object v2, Lm2/b$b;->b:Lm2/b$b;

    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v1, v0

    .line 18
    move-object v5, p1

    .line 19
    invoke-direct/range {v1 .. v7}, Lm2/a;-><init>(Lm2/b;ZZLB6/a;ILkotlin/jvm/internal/h;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LM3/a;->a:Lm2/a;

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic a(LM3/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM3/a;->h(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LM3/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LM3/a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c()LF2/a;
    .locals 1

    .line 1
    sget-object v0, LM3/a;->d:LF2/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(LM3/a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM3/a;->j()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(LM3/a;)Lm2/a;
    .locals 0

    .line 1
    iget-object p0, p0, LM3/a;->a:Lm2/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LM3/a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM3/a;->k()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(LM3/a;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM3/a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final h(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LL3/p<",
            "*>;>;)",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LL3/p;

    .line 21
    .line 22
    invoke-virtual {v1}, LL3/p;->d()LB6/a;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v2}, LB6/a;->invoke()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, LL3/p;

    .line 33
    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    move-object v1, v2

    .line 38
    :cond_1
    :goto_1
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-object v0
.end method

.method public final i(LM3/b;Z)LB6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM3/b;",
            "Z)",
            "LB6/a<",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;>;"
        }
    .end annotation

    .line 1
    const-string v0, "strategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LM3/a$b;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-ne p1, v0, :cond_0

    .line 22
    .line 23
    new-instance p1, LM3/a$e;

    .line 24
    .line 25
    invoke-direct {p1, p0, p2}, LM3/a$e;-><init>(LM3/a;Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p1, Lm6/l;

    .line 30
    .line 31
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    new-instance p1, LM3/a$d;

    .line 36
    .line 37
    invoke-direct {p1, p0, p2}, LM3/a$d;-><init>(LM3/a;Z)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    new-instance p1, LM3/a$c;

    .line 42
    .line 43
    invoke-direct {p1, p0, p2}, LM3/a$c;-><init>(LM3/a;Z)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-object p1
.end method

.method public final j()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM3/a;->a:Lm2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm2/a;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LM3/a;->h(Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return-object v0
.end method

.method public final k()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LM3/a;->j()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput-object v0, p0, LM3/a;->b:Ljava/util/List;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public final l()V
    .locals 1

    .line 1
    iget-object v0, p0, LM3/a;->a:Lm2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm2/a;->g()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LM3/a;->b:Ljava/util/List;

    .line 8
    .line 9
    return-void
.end method
