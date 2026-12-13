.class public final Lh4/h;
.super Ljava/lang/Object;
.source "RowIteratorImpl.kt"

# interfaces
.implements Lh4/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh4/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010(\n\u0002\u0008\u000c\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\n\u001a\u00020\tH\u0096\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0011\u0010\u000c\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0016\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0010H\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0016\u00a8\u0006\u001c"
    }
    d2 = {
        "Lh4/h;",
        "Lh4/g;",
        "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;",
        "stmt",
        "<init>",
        "(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V",
        "",
        "hasNext",
        "()Z",
        "Lh4/e;",
        "N",
        "()Lh4/e;",
        "V",
        "Le7/E;",
        "close",
        "()V",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "e",
        "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;",
        "i",
        "Z",
        "closed",
        "j",
        "stepped",
        "k",
        "a",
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
.field public static final k:Lh4/h$a;

.field public static final l:LC3/n;


# instance fields
.field public final e:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

.field public i:Z

.field public j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lh4/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lh4/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lh4/h;->k:Lh4/h$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lh4/h;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lh4/h;->l:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V
    .locals 1

    .line 1
    const-string v0, "stmt"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lh4/h;->e:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public N()Lh4/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh4/h;->V()Lh4/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public V()Lh4/e;
    .locals 6

    .line 1
    iget-boolean v0, p0, Lh4/h;->i:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lh4/h;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_1
    :try_start_0
    new-instance v0, Lh4/f;

    .line 15
    .line 16
    iget-object v2, p0, Lh4/h;->e:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 17
    .line 18
    invoke-direct {v0, v2}, Lh4/f;-><init>(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    iput-boolean v2, p0, Lh4/h;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    sget-object v2, Lh4/h;->l:LC3/n;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    new-instance v4, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v5, "Error in next(): "

    .line 39
    .line 40
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-interface {v2, v3, v0}, LC3/n;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lh4/h;->close()V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-object v1
.end method

.method public close()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lh4/h;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lh4/h;->e:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;->f()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lh4/h;->i:Z

    .line 13
    .line 14
    sget-object v0, Lh4/h;->l:LC3/n;

    .line 15
    .line 16
    sget-object v1, Lh4/h$b;->e:Lh4/h$b;

    .line 17
    .line 18
    invoke-interface {v0, v1}, LC3/n;->d(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public hasNext()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lh4/h;->j:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-boolean v0, p0, Lh4/h;->i:Z

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    return v2

    .line 13
    :cond_1
    iget-object v0, p0, Lh4/h;->e:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;->g()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput-boolean v1, p0, Lh4/h;->j:Z

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    return v1

    .line 24
    :cond_2
    invoke-virtual {p0}, Lh4/h;->close()V

    .line 25
    .line 26
    .line 27
    return v2
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lh4/e;",
            ">;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh4/h;->N()Lh4/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
