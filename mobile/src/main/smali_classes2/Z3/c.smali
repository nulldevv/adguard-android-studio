.class public final LZ3/c;
.super Ljava/lang/Object;
.source "PreparsedArrayView.kt"

# interfaces
.implements Lc4/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ3/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001e\u0008\u0000\u0018\u0000 +2\u00020\u0001:\u0001\u0018B\'\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ-\u0010 \u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001eH\u0016\u00a2\u0006\u0004\u0008 \u0010!J3\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016\u00a2\u0006\u0004\u0008$\u0010%J3\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\u0008\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001eH\u0016\u00a2\u0006\u0004\u0008&\u0010\'J9\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\u0008\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008-\u0010.J%\u0010/\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u001d2\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001eH\u0016\u00a2\u0006\u0004\u0008/\u00100J+\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u001d2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016\u00a2\u0006\u0004\u00081\u00102J1\u00103\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\u0008\u0000\u0010\u001d2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u00085\u00106J\u0011\u00107\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u00087\u0010,J1\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\u0008\u0000\u0010\u001d2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016\u00a2\u0006\u0004\u00088\u00104J\u0017\u00109\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u00089\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010;R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010<R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u0010=R\u0016\u0010?\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010>\u00a8\u0006@"
    }
    d2 = {
        "LZ3/c;",
        "Lc4/a;",
        "",
        "packed",
        "",
        "LZ3/b;",
        "elements",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;",
        "jsonerDriver",
        "<init>",
        "(Ljava/lang/String;Ljava/util/List;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V",
        "entry",
        "t",
        "(LZ3/b;)Ljava/lang/String;",
        "s",
        "(LZ3/b;)Lc4/a;",
        "r",
        "key",
        "p",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "",
        "b",
        "(Ljava/lang/String;)Ljava/lang/Integer;",
        "",
        "a",
        "(Ljava/lang/String;)Ljava/lang/Long;",
        "",
        "g",
        "(Ljava/lang/String;)Ljava/lang/Boolean;",
        "T",
        "LX3/a;",
        "deserializable",
        "q",
        "(Ljava/lang/String;LX3/a;)Ljava/lang/Object;",
        "Lkotlin/Function1;",
        "block",
        "k",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "f",
        "(Ljava/lang/String;LX3/a;)Ljava/util/List;",
        "iterator",
        "m",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;",
        "e",
        "()Ljava/lang/String;",
        "d",
        "()Ljava/lang/Integer;",
        "o",
        "(LX3/a;)Ljava/lang/Object;",
        "j",
        "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "l",
        "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;",
        "n",
        "()Z",
        "c",
        "h",
        "i",
        "()Ljava/util/List;",
        "Ljava/lang/String;",
        "Ljava/util/List;",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;",
        "I",
        "cursor",
        "jsoner_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LZ3/c$a;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LZ3/b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LZ3/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LZ3/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LZ3/c;->e:LZ3/c$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LZ3/b;",
            ">;",
            "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LZ3/c;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, LZ3/c;->b:Ljava/util/List;

    .line 5
    iput-object p3, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LZ3/c;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/Long;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public b(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public d()Ljava/lang/Integer;
    .locals 4

    .line 1
    iget v0, p0, LZ3/c;->d:I

    .line 2
    .line 3
    iget-object v1, p0, LZ3/c;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    return-object v2

    .line 13
    :cond_0
    iget-object v0, p0, LZ3/c;->b:Ljava/util/List;

    .line 14
    .line 15
    iget v1, p0, LZ3/c;->d:I

    .line 16
    .line 17
    add-int/lit8 v3, v1, 0x1

    .line 18
    .line 19
    iput v3, p0, LZ3/c;->d:I

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LZ3/b;

    .line 26
    .line 27
    invoke-virtual {v0}, LZ3/b;->a()C

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/16 v3, 0x4e

    .line 32
    .line 33
    if-ne v1, v3, :cond_1

    .line 34
    .line 35
    return-object v2

    .line 36
    :cond_1
    invoke-virtual {p0, v0}, LZ3/c;->t(LZ3/b;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, LZ3/c;->d:I

    .line 2
    .line 3
    iget-object v1, p0, LZ3/c;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    return-object v2

    .line 13
    :cond_0
    iget-object v0, p0, LZ3/c;->b:Ljava/util/List;

    .line 14
    .line 15
    iget v1, p0, LZ3/c;->d:I

    .line 16
    .line 17
    add-int/lit8 v3, v1, 0x1

    .line 18
    .line 19
    iput v3, p0, LZ3/c;->d:I

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LZ3/b;

    .line 26
    .line 27
    invoke-virtual {v0}, LZ3/b;->a()C

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/16 v3, 0x4e

    .line 32
    .line 33
    if-ne v1, v3, :cond_1

    .line 34
    .line 35
    return-object v2

    .line 36
    :cond_1
    invoke-virtual {p0, v0}, LZ3/c;->t(LZ3/b;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public f(Ljava/lang/String;LX3/a;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "LX3/a<",
            "TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "deserializable"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method

.method public g(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public h(Lkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/a;",
            "+TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "iterator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-virtual {p0}, LZ3/c;->n()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-object v0
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public j(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/a;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LZ3/c;->d:I

    .line 7
    .line 8
    iget-object v1, p0, LZ3/c;->b:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    return-object v2

    .line 18
    :cond_0
    iget-object v0, p0, LZ3/c;->b:Ljava/util/List;

    .line 19
    .line 20
    iget v1, p0, LZ3/c;->d:I

    .line 21
    .line 22
    add-int/lit8 v3, v1, 0x1

    .line 23
    .line 24
    iput v3, p0, LZ3/c;->d:I

    .line 25
    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LZ3/b;

    .line 31
    .line 32
    invoke-virtual {v0}, LZ3/b;->a()C

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/16 v3, 0x4e

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    return-object v2

    .line 41
    :cond_1
    invoke-virtual {p0, v0}, LZ3/c;->s(LZ3/b;)Lc4/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    return-object v2

    .line 48
    :cond_2
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method

.method public k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/a;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "block"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method

.method public l(Lkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/a;",
            "+TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "iterator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LZ3/c;->d:I

    .line 7
    .line 8
    iget-object v1, p0, LZ3/c;->b:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    return-object v2

    .line 18
    :cond_0
    iget-object v0, p0, LZ3/c;->b:Ljava/util/List;

    .line 19
    .line 20
    iget v1, p0, LZ3/c;->d:I

    .line 21
    .line 22
    add-int/lit8 v3, v1, 0x1

    .line 23
    .line 24
    iput v3, p0, LZ3/c;->d:I

    .line 25
    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LZ3/b;

    .line 31
    .line 32
    invoke-virtual {v0}, LZ3/b;->a()C

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/16 v3, 0x4e

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    return-object v2

    .line 41
    :cond_1
    invoke-virtual {p0, v0}, LZ3/c;->r(LZ3/b;)Lc4/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    return-object v2

    .line 48
    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    :goto_0
    invoke-interface {v0}, Lc4/a;->n()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    return-object v1
.end method

.method public m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/a;",
            "+TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "iterator"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method

.method public n()Z
    .locals 2

    .line 1
    iget v0, p0, LZ3/c;->d:I

    .line 2
    .line 3
    iget-object v1, p0, LZ3/c;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public o(LX3/a;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LX3/a<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "deserializable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LZ3/c;->d:I

    .line 7
    .line 8
    iget-object v1, p0, LZ3/c;->b:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    return-object v2

    .line 18
    :cond_0
    iget-object v0, p0, LZ3/c;->b:Ljava/util/List;

    .line 19
    .line 20
    iget v1, p0, LZ3/c;->d:I

    .line 21
    .line 22
    add-int/lit8 v3, v1, 0x1

    .line 23
    .line 24
    iput v3, p0, LZ3/c;->d:I

    .line 25
    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LZ3/b;

    .line 31
    .line 32
    invoke-virtual {v0}, LZ3/b;->a()C

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/16 v3, 0x4e

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    return-object v2

    .line 41
    :cond_1
    invoke-virtual {p0, v0}, LZ3/c;->s(LZ3/b;)Lc4/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    return-object v2

    .line 48
    :cond_2
    invoke-interface {p1, v0}, LX3/a;->a(Lc4/a;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method

.method public p(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "LX3/a<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "deserializable"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method

.method public final r(LZ3/b;)Lc4/a;
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, LZ3/c;->t(LZ3/b;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LZ3/b;->a()C

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x50

    .line 10
    .line 11
    const/16 v3, 0x41

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, LZ3/b;->b()C

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-ne p1, v3, :cond_4

    .line 21
    .line 22
    sget-object p1, LZ3/c;->e:LZ3/c$a;

    .line 23
    .line 24
    iget-object v1, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, LZ3/c$a;->b(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)LZ3/c;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    goto :goto_2

    .line 31
    :cond_0
    if-ne v1, v3, :cond_4

    .line 32
    .line 33
    invoke-virtual {p1}, LZ3/b;->b()C

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    iget-object p1, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->b(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    return-object v4

    .line 48
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->c()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    const-string v0, ""

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    :goto_0
    sget-object v1, LZ3/c;->e:LZ3/c$a;

    .line 60
    .line 61
    iget-object v2, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 62
    .line 63
    invoke-virtual {v1, v0, v2}, LZ3/c$a;->b(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)LZ3/c;

    .line 64
    .line 65
    .line 66
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a()V

    .line 68
    .line 69
    .line 70
    move-object v4, v0

    .line 71
    goto :goto_2

    .line 72
    :goto_1
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a()V

    .line 73
    .line 74
    .line 75
    throw v0

    .line 76
    :cond_3
    sget-object v1, LZ3/c;->e:LZ3/c$a;

    .line 77
    .line 78
    invoke-virtual {p1}, LZ3/b;->b()C

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    iget-object v2, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 83
    .line 84
    invoke-virtual {v1, p1, v0, v2}, LZ3/c$a;->a(CLjava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)LZ3/c;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    move-object v4, p1

    .line 89
    :cond_4
    :goto_2
    return-object v4
.end method

.method public final s(LZ3/b;)Lc4/a;
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, LZ3/c;->t(LZ3/b;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LZ3/b;->a()C

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x50

    .line 10
    .line 11
    const/16 v3, 0x4f

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    if-ne v1, v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, LZ3/b;->b()C

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-ne p1, v3, :cond_0

    .line 21
    .line 22
    new-instance v4, LZ3/d;

    .line 23
    .line 24
    iget-object p1, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 25
    .line 26
    invoke-direct {v4, v0, p1}, LZ3/d;-><init>(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_0
    const/16 v1, 0x41

    .line 31
    .line 32
    if-ne p1, v1, :cond_6

    .line 33
    .line 34
    sget-object p1, LZ3/c;->e:LZ3/c$a;

    .line 35
    .line 36
    iget-object v1, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, LZ3/c$a;->b(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)LZ3/c;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    if-ne v1, v3, :cond_4

    .line 44
    .line 45
    iget-object p1, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->b(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-nez p1, :cond_2

    .line 52
    .line 53
    return-object v4

    .line 54
    :cond_2
    :try_start_0
    new-instance v4, LZ3/d;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->d()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-nez v0, :cond_3

    .line 61
    .line 62
    const-string v0, ""

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    :goto_0
    iget-object v1, p0, LZ3/c;->c:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 68
    .line 69
    invoke-direct {v4, v0, v1}, LZ3/d;-><init>(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a()V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :goto_1
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a()V

    .line 77
    .line 78
    .line 79
    throw v0

    .line 80
    :cond_4
    const/16 v2, 0x4e

    .line 81
    .line 82
    if-ne v1, v2, :cond_5

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    new-instance v4, LZ3/e;

    .line 86
    .line 87
    invoke-virtual {p1}, LZ3/b;->a()C

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-direct {v4, p1, v0}, LZ3/e;-><init>(CLjava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_6
    :goto_2
    return-object v4
.end method

.method public final t(LZ3/b;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LZ3/c;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ3/b;->d()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, LZ3/b;->c()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "substring(...)"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method
