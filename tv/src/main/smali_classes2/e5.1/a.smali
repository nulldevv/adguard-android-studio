.class public final Le5/a;
.super Ljava/lang/Object;
.source "AndroidKeysetManager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le5/a$b;
    }
.end annotation


# static fields
.field public static final d:Ljava/lang/Object;

.field public static final e:Ljava/lang/String; = "a"


# instance fields
.field public final a:LX4/q;

.field public final b:LX4/a;

.field public c:LX4/o;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Le5/a;->d:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Le5/a$b;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Le5/d;

    invoke-static {p1}, Le5/a$b;->a(Le5/a$b;)Landroid/content/Context;

    move-result-object v1

    invoke-static {p1}, Le5/a$b;->b(Le5/a$b;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p1}, Le5/a$b;->c(Le5/a$b;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3}, Le5/d;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v0, p0, Le5/a;->a:LX4/q;

    .line 4
    invoke-static {p1}, Le5/a$b;->d(Le5/a$b;)LX4/a;

    move-result-object v0

    iput-object v0, p0, Le5/a;->b:LX4/a;

    .line 5
    invoke-static {p1}, Le5/a$b;->e(Le5/a$b;)LX4/o;

    move-result-object p1

    iput-object p1, p0, Le5/a;->c:LX4/o;

    return-void
.end method

.method public synthetic constructor <init>(Le5/a$b;Le5/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Le5/a;-><init>(Le5/a$b;)V

    return-void
.end method

.method public static synthetic a()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Le5/a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b()Z
    .locals 1

    .line 1
    invoke-static {}, Le5/a;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic c()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Le5/a;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static e()Z
    .locals 1
    .annotation build Landroidx/annotation/ChecksSdkIntAtLeast;
        api = 0x17
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method


# virtual methods
.method public declared-synchronized d()LX4/n;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Le5/a;->c:LX4/o;

    .line 3
    .line 4
    invoke-virtual {v0}, LX4/o;->d()LX4/n;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method
