.class public final Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;
.super Lcom/adguard/mobile/multikit/common/storage/ipc/a;
.source "IpcLockerAndroidImpl.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 \u00a2\u0006\u0004\u0008\t\u0010\nJ\u0018\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\u0008H\u0082 \u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0012\u001a\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;",
        "Lcom/adguard/mobile/multikit/common/storage/ipc/a;",
        "Ll4/c;",
        "fsAdapter",
        "<init>",
        "(Ll4/c;)V",
        "",
        "path",
        "",
        "nativeLock",
        "(Ljava/lang/String;)I",
        "fd",
        "nativeUnlock",
        "(I)I",
        "Le7/E;",
        "b",
        "(I)V",
        "Ll4/e;",
        "url",
        "c",
        "(Ll4/e;)Ljava/lang/Integer;",
        "d",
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
.field public static final d:Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$a;

.field public static final e:LC3/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;->d:Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;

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
    sput-object v0, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;->e:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Ll4/c;)V
    .locals 1

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/adguard/mobile/multikit/common/storage/ipc/a;-><init>(Ll4/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final native nativeLock(Ljava/lang/String;)I
.end method

.method private final native nativeUnlock(I)I
.end method


# virtual methods
.method public b(I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;->nativeUnlock(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;->e:LC3/n;

    .line 8
    .line 9
    new-instance v1, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$d;

    .line 10
    .line 11
    invoke-direct {v1, p1}, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$d;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, LC3/n;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;->e:LC3/n;

    .line 19
    .line 20
    new-instance v1, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$e;

    .line 21
    .line 22
    invoke-direct {v1, p1}, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$e;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, LC3/n;->e(Lt7/a;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public c(Ll4/e;)Ljava/lang/Integer;
    .locals 3

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ll4/e;->a()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, v0}, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;->nativeLock(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, -0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    sget-object v0, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;->e:LC3/n;

    .line 18
    .line 19
    new-instance v1, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$b;

    .line 20
    .line 21
    invoke-direct {v1, p1}, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$b;-><init>(Ll4/e;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v1}, LC3/n;->e(Lt7/a;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    return-object p1

    .line 29
    :cond_0
    sget-object v1, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;->e:LC3/n;

    .line 30
    .line 31
    new-instance v2, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$c;

    .line 32
    .line 33
    invoke-direct {v2, p1, v0}, Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl$c;-><init>(Ll4/e;I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v1, v2}, LC3/n;->d(Lt7/a;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method
