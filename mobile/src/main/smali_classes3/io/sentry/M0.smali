.class public interface abstract Lio/sentry/M0;
.super Ljava/lang/Object;
.source "ObjectReader.java"

# interfaces
.implements Ljava/io/Closeable;


# direct methods
.method public static F0(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/util/Date;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    :try_start_0
    invoke-static {p0}, Lio/sentry/j;->e(Ljava/lang/String;)Ljava/util/Date;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    :try_start_1
    invoke-static {p0}, Lio/sentry/j;->f(Ljava/lang/String;)Ljava/util/Date;

    .line 11
    .line 12
    .line 13
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 14
    return-object p0

    .line 15
    :catch_1
    move-exception p0

    .line 16
    sget-object v1, Lio/sentry/h2;->ERROR:Lio/sentry/h2;

    .line 17
    .line 18
    const-string v2, "Error when deserializing millis timestamp format."

    .line 19
    .line 20
    invoke-interface {p1, v1, v2, p0}, Lio/sentry/ILogger;->b(Lio/sentry/h2;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method


# virtual methods
.method public abstract B(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/sentry/ILogger;",
            "Lio/sentry/h0<",
            "TT;>;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end method

.method public abstract B0()J
.end method

.method public abstract F()Ljava/lang/Long;
.end method

.method public abstract H0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/sentry/ILogger;",
            "Lio/sentry/h0<",
            "TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract L(Lio/sentry/ILogger;)Ljava/util/TimeZone;
.end method

.method public abstract M()F
.end method

.method public abstract O()D
.end method

.method public abstract P()Ljava/lang/String;
.end method

.method public abstract S(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/sentry/ILogger;",
            "Lio/sentry/h0<",
            "TT;>;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract T(Lio/sentry/ILogger;Ljava/util/Map;Ljava/lang/String;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/sentry/ILogger;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation
.end method

.method public abstract Y()Ljava/lang/Double;
.end method

.method public abstract a0()Ljava/lang/String;
.end method

.method public abstract d0(Lio/sentry/ILogger;)Ljava/util/Date;
.end method

.method public abstract e0()I
.end method

.method public abstract h(Z)V
.end method

.method public abstract h0()Ljava/lang/Boolean;
.end method

.method public abstract k()V
.end method

.method public abstract m()V
.end method

.method public abstract o0()Ljava/lang/Float;
.end method

.method public abstract peek()Lio/sentry/vendor/gson/stream/b;
.end method

.method public abstract q0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/sentry/ILogger;",
            "Lio/sentry/h0<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public abstract s()Ljava/lang/String;
.end method

.method public abstract x()V
.end method

.method public abstract y0()Ljava/lang/Object;
.end method

.method public abstract z()Ljava/lang/Integer;
.end method
