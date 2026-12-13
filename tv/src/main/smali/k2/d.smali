.class public final Lk2/d;
.super Ljava/lang/Object;
.source "FlmAdapters.kt"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk2/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u000b\u001a\u0004\u0008\u000e\u0010\r\u00a8\u0006\u0011"
    }
    d2 = {
        "Lk2/d;",
        "Ljava/lang/AutoCloseable;",
        "Lcom/adguard/flm/FlmAdapter;",
        "standard",
        "dns",
        "<init>",
        "(Lcom/adguard/flm/FlmAdapter;Lcom/adguard/flm/FlmAdapter;)V",
        "Lm6/E;",
        "close",
        "()V",
        "e",
        "Lcom/adguard/flm/FlmAdapter;",
        "i",
        "()Lcom/adguard/flm/FlmAdapter;",
        "f",
        "j",
        "a",
        "adguard_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final j:Lk2/d$a;


# instance fields
.field public final e:Lcom/adguard/flm/FlmAdapter;

.field public final i:Lcom/adguard/flm/FlmAdapter;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lk2/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lk2/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lk2/d;->j:Lk2/d$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/adguard/flm/FlmAdapter;Lcom/adguard/flm/FlmAdapter;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "standard"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "dns"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lk2/d;->e:Lcom/adguard/flm/FlmAdapter;

    .line 16
    .line 17
    iput-object p2, p0, Lk2/d;->i:Lcom/adguard/flm/FlmAdapter;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lk2/d;->e:Lcom/adguard/flm/FlmAdapter;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk2/d;->i:Lcom/adguard/flm/FlmAdapter;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    iget-object v1, p0, Lk2/d;->i:Lcom/adguard/flm/FlmAdapter;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 16
    .line 17
    .line 18
    throw v0
.end method

.method public final f()Lcom/adguard/flm/FlmAdapter;
    .locals 1

    .line 1
    iget-object v0, p0, Lk2/d;->i:Lcom/adguard/flm/FlmAdapter;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()Lcom/adguard/flm/FlmAdapter;
    .locals 1

    .line 1
    iget-object v0, p0, Lk2/d;->e:Lcom/adguard/flm/FlmAdapter;

    .line 2
    .line 3
    return-object v0
.end method
