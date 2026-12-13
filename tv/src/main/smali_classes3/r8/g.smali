.class public Lr8/g;
.super Ljava/lang/Object;
.source "MarkerFactory.java"


# static fields
.field public static a:Lr8/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lr8/g;->a()Lr8/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lr8/g;->a:Lr8/b;
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    const-string v1, "Unexpected failure while binding MarkerFactory"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lt8/l;->d(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_1
    new-instance v0, Lt8/b;

    .line 16
    .line 17
    invoke-direct {v0}, Lt8/b;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lr8/g;->a:Lr8/b;

    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public static a()Lr8/b;
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Lu8/c;->b()Lu8/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lu8/c;->a()Lr8/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object v0

    .line 10
    :catch_0
    sget-object v0, Lu8/c;->b:Lu8/c;

    .line 11
    .line 12
    invoke-virtual {v0}, Lu8/c;->a()Lr8/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Lr8/f;
    .locals 1

    .line 1
    sget-object v0, Lr8/g;->a:Lr8/b;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lr8/b;->a(Ljava/lang/String;)Lr8/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
