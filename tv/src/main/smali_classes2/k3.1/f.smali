.class public final Lk3/f;
.super Ljava/lang/Object;
.source "RowImpl.kt"

# interfaces
.implements Lk3/e;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lk3/f;",
        "Lk3/e;",
        "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;",
        "stmt",
        "<init>",
        "(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V",
        "",
        "columnName",
        "",
        "b",
        "(Ljava/lang/String;)Ljava/lang/Integer;",
        "index",
        "",
        "getLong",
        "(I)Ljava/lang/Long;",
        "a",
        "(Ljava/lang/String;)Ljava/lang/Long;",
        "c",
        "(I)Ljava/lang/String;",
        "d",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;",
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
.field public final a:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V
    .locals 1

    .line 1
    const-string v0, "stmt"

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
    iput-object p1, p0, Lk3/f;->a:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/Long;
    .locals 1

    .line 1
    const-string v0, "columnName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk3/f;->a:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;->c(Ljava/lang/String;)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public b(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 1

    .line 1
    const-string v0, "columnName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk3/f;->a:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;->a(Ljava/lang/String;)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public c(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lk3/f;->a:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;->d(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "columnName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk3/f;->a:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getLong(I)Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lk3/f;->a:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;->b(I)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
