.class public interface abstract LQ6/b;
.super Ljava/lang/Object;
.source "Disposable.java"


# direct methods
.method public static d(Ljava/lang/Runnable;)LQ6/b;
    .locals 1

    .line 1
    const-string v0, "run is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LQ6/e;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LQ6/e;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static e()LQ6/b;
    .locals 1

    .line 1
    sget-object v0, LT6/b;->INSTANCE:LT6/b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public abstract dispose()V
.end method
