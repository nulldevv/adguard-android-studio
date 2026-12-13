.class public Lq3/a;
.super Ljava/lang/Object;
.source "Adaptation.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq3/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0016\u0018\u0000 \u00072\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\t\u0010\u0008R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lq3/a;",
        "",
        "Lq3/g;",
        "adapterFactory",
        "<init>",
        "(Lq3/g;)V",
        "Lq3/b;",
        "b",
        "()Lq3/b;",
        "a",
        "Lq3/g;",
        "c",
        "()Lq3/g;",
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
.field public static final b:Lq3/a$a;

.field public static final c:LF2/n;


# instance fields
.field public final a:Lq3/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq3/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq3/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq3/a;->b:Lq3/a$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lq3/a;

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
    sput-object v0, Lq3/a;->c:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lq3/g;)V
    .locals 1

    .line 1
    const-string v0, "adapterFactory"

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
    iput-object p1, p0, Lq3/a;->a:Lq3/g;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Lq3/b;
    .locals 1

    .line 1
    sget-object v0, Lq3/b$b;->a:Lq3/b$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lq3/b;
    .locals 4

    .line 1
    sget-object v0, Lq3/b$b;->a:Lq3/b$b;

    .line 2
    .line 3
    sget-object v1, Lq3/a;->c:LF2/n;

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Lq3/a;->a()Lq3/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v2

    .line 11
    const-string v3, "Adaptation has crashed and can\'t be applied"

    .line 12
    .line 13
    invoke-interface {v1, v3, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-object v0
.end method

.method public final c()Lq3/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lq3/a;->a:Lq3/g;

    .line 2
    .line 3
    return-object v0
.end method
