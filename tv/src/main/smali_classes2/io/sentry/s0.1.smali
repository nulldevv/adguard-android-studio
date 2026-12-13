.class public final Lio/sentry/s0;
.super Ljava/lang/Object;
.source "JsonSerializer.java"

# interfaces
.implements Lio/sentry/Z;


# static fields
.field public static final c:Ljava/nio/charset/Charset;


# instance fields
.field public final a:Lio/sentry/q2;

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lio/sentry/h0<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "UTF-8"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lio/sentry/s0;->c:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lio/sentry/q2;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 3
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lio/sentry/s0;->b:Ljava/util/Map;

    .line 4
    new-instance v0, Lio/sentry/protocol/a$a;

    invoke-direct {v0}, Lio/sentry/protocol/a$a;-><init>()V

    const-class v1, Lio/sentry/protocol/a;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    new-instance v0, Lio/sentry/e$a;

    invoke-direct {v0}, Lio/sentry/e$a;-><init>()V

    const-class v1, Lio/sentry/e;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/sentry/protocol/b$a;

    invoke-direct {v0}, Lio/sentry/protocol/b$a;-><init>()V

    const-class v1, Lio/sentry/protocol/b;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    new-instance v0, Lio/sentry/protocol/c$a;

    invoke-direct {v0}, Lio/sentry/protocol/c$a;-><init>()V

    const-class v1, Lio/sentry/protocol/c;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance v0, Lio/sentry/protocol/DebugImage$a;

    invoke-direct {v0}, Lio/sentry/protocol/DebugImage$a;-><init>()V

    const-class v1, Lio/sentry/protocol/DebugImage;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    new-instance v0, Lio/sentry/protocol/d$a;

    invoke-direct {v0}, Lio/sentry/protocol/d$a;-><init>()V

    const-class v1, Lio/sentry/protocol/d;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    new-instance v0, Lio/sentry/protocol/e$a;

    invoke-direct {v0}, Lio/sentry/protocol/e$a;-><init>()V

    const-class v1, Lio/sentry/protocol/e;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/sentry/protocol/e$b$a;

    invoke-direct {v0}, Lio/sentry/protocol/e$b$a;-><init>()V

    const-class v1, Lio/sentry/protocol/e$b;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    new-instance v0, Lio/sentry/protocol/g$a;

    invoke-direct {v0}, Lio/sentry/protocol/g$a;-><init>()V

    const-class v1, Lio/sentry/protocol/g;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    new-instance v0, Lio/sentry/protocol/h$a;

    invoke-direct {v0}, Lio/sentry/protocol/h$a;-><init>()V

    const-class v1, Lio/sentry/protocol/h;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    new-instance v0, Lio/sentry/protocol/i$a;

    invoke-direct {v0}, Lio/sentry/protocol/i$a;-><init>()V

    const-class v1, Lio/sentry/protocol/i;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    new-instance v0, Lio/sentry/protocol/j$a;

    invoke-direct {v0}, Lio/sentry/protocol/j$a;-><init>()V

    const-class v1, Lio/sentry/protocol/j;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/sentry/protocol/k$a;

    invoke-direct {v0}, Lio/sentry/protocol/k$a;-><init>()V

    const-class v1, Lio/sentry/protocol/k;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    new-instance v0, Lio/sentry/protocol/l$a;

    invoke-direct {v0}, Lio/sentry/protocol/l$a;-><init>()V

    const-class v1, Lio/sentry/protocol/l;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    new-instance v0, Lio/sentry/V0$b;

    invoke-direct {v0}, Lio/sentry/V0$b;-><init>()V

    const-class v1, Lio/sentry/V0;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    new-instance v0, Lio/sentry/W0$a;

    invoke-direct {v0}, Lio/sentry/W0$a;-><init>()V

    const-class v1, Lio/sentry/W0;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    new-instance v0, Lio/sentry/profilemeasurements/a$a;

    invoke-direct {v0}, Lio/sentry/profilemeasurements/a$a;-><init>()V

    const-class v1, Lio/sentry/profilemeasurements/a;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    new-instance v0, Lio/sentry/profilemeasurements/b$a;

    invoke-direct {v0}, Lio/sentry/profilemeasurements/b$a;-><init>()V

    const-class v1, Lio/sentry/profilemeasurements/b;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    new-instance v0, Lio/sentry/protocol/m$a;

    invoke-direct {v0}, Lio/sentry/protocol/m$a;-><init>()V

    const-class v1, Lio/sentry/protocol/m;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    new-instance v0, Lio/sentry/a1$b;

    invoke-direct {v0}, Lio/sentry/a1$b;-><init>()V

    const-class v1, Lio/sentry/a1;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    new-instance v0, Lio/sentry/rrweb/a$a;

    invoke-direct {v0}, Lio/sentry/rrweb/a$a;-><init>()V

    const-class v1, Lio/sentry/rrweb/a;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    new-instance v0, Lio/sentry/rrweb/c$a;

    invoke-direct {v0}, Lio/sentry/rrweb/c$a;-><init>()V

    const-class v1, Lio/sentry/rrweb/c;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    new-instance v0, Lio/sentry/rrweb/e$a;

    invoke-direct {v0}, Lio/sentry/rrweb/e$a;-><init>()V

    const-class v1, Lio/sentry/rrweb/e;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    new-instance v0, Lio/sentry/rrweb/f$a;

    invoke-direct {v0}, Lio/sentry/rrweb/f$a;-><init>()V

    const-class v1, Lio/sentry/rrweb/f;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    new-instance v0, Lio/sentry/rrweb/g$a;

    invoke-direct {v0}, Lio/sentry/rrweb/g$a;-><init>()V

    const-class v1, Lio/sentry/rrweb/g;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    new-instance v0, Lio/sentry/rrweb/h$a;

    invoke-direct {v0}, Lio/sentry/rrweb/h$a;-><init>()V

    const-class v1, Lio/sentry/rrweb/h;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    new-instance v0, Lio/sentry/rrweb/i$a;

    invoke-direct {v0}, Lio/sentry/rrweb/i$a;-><init>()V

    const-class v1, Lio/sentry/rrweb/i;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    new-instance v0, Lio/sentry/protocol/o$a;

    invoke-direct {v0}, Lio/sentry/protocol/o$a;-><init>()V

    const-class v1, Lio/sentry/protocol/o;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    new-instance v0, Lio/sentry/protocol/p$a;

    invoke-direct {v0}, Lio/sentry/protocol/p$a;-><init>()V

    const-class v1, Lio/sentry/protocol/p;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    new-instance v0, Lio/sentry/C1$a;

    invoke-direct {v0}, Lio/sentry/C1$a;-><init>()V

    const-class v1, Lio/sentry/C1;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    new-instance v0, Lio/sentry/Z1$a;

    invoke-direct {v0}, Lio/sentry/Z1$a;-><init>()V

    const-class v1, Lio/sentry/Z1;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    new-instance v0, Lio/sentry/a2$a;

    invoke-direct {v0}, Lio/sentry/a2$a;-><init>()V

    const-class v1, Lio/sentry/a2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    new-instance v0, Lio/sentry/protocol/q$a;

    invoke-direct {v0}, Lio/sentry/protocol/q$a;-><init>()V

    const-class v1, Lio/sentry/protocol/q;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    new-instance v0, Lio/sentry/g2$a;

    invoke-direct {v0}, Lio/sentry/g2$a;-><init>()V

    const-class v1, Lio/sentry/g2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    new-instance v0, Lio/sentry/h2$a;

    invoke-direct {v0}, Lio/sentry/h2$a;-><init>()V

    const-class v1, Lio/sentry/h2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    new-instance v0, Lio/sentry/i2$a;

    invoke-direct {v0}, Lio/sentry/i2$a;-><init>()V

    const-class v1, Lio/sentry/i2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    new-instance v0, Lio/sentry/protocol/s$a;

    invoke-direct {v0}, Lio/sentry/protocol/s$a;-><init>()V

    const-class v1, Lio/sentry/protocol/s;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    new-instance v0, Lio/sentry/protocol/t$a;

    invoke-direct {v0}, Lio/sentry/protocol/t$a;-><init>()V

    const-class v1, Lio/sentry/protocol/t;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    new-instance v0, Lio/sentry/r2$a;

    invoke-direct {v0}, Lio/sentry/r2$a;-><init>()V

    const-class v1, Lio/sentry/r2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    new-instance v0, Lio/sentry/protocol/u$a;

    invoke-direct {v0}, Lio/sentry/protocol/u$a;-><init>()V

    const-class v1, Lio/sentry/protocol/u;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    new-instance v0, Lio/sentry/protocol/v$a;

    invoke-direct {v0}, Lio/sentry/protocol/v$a;-><init>()V

    const-class v1, Lio/sentry/protocol/v;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    new-instance v0, Lio/sentry/protocol/w$a;

    invoke-direct {v0}, Lio/sentry/protocol/w$a;-><init>()V

    const-class v1, Lio/sentry/protocol/w;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    new-instance v0, Lio/sentry/s1$a;

    invoke-direct {v0}, Lio/sentry/s1$a;-><init>()V

    const-class v1, Lio/sentry/s1;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    new-instance v0, Lio/sentry/protocol/x$a;

    invoke-direct {v0}, Lio/sentry/protocol/x$a;-><init>()V

    const-class v1, Lio/sentry/protocol/x;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    new-instance v0, Lio/sentry/protocol/y$a;

    invoke-direct {v0}, Lio/sentry/protocol/y$a;-><init>()V

    const-class v1, Lio/sentry/protocol/y;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    new-instance v0, Lio/sentry/F2$a;

    invoke-direct {v0}, Lio/sentry/F2$a;-><init>()V

    const-class v1, Lio/sentry/F2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    new-instance v0, Lio/sentry/L2$a;

    invoke-direct {v0}, Lio/sentry/L2$a;-><init>()V

    const-class v1, Lio/sentry/L2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    new-instance v0, Lio/sentry/N2$a;

    invoke-direct {v0}, Lio/sentry/N2$a;-><init>()V

    const-class v1, Lio/sentry/N2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    new-instance v0, Lio/sentry/P2$a;

    invoke-direct {v0}, Lio/sentry/P2$a;-><init>()V

    const-class v1, Lio/sentry/P2;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    new-instance v0, Lio/sentry/protocol/B$a;

    invoke-direct {v0}, Lio/sentry/protocol/B$a;-><init>()V

    const-class v1, Lio/sentry/protocol/B;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    new-instance v0, Lio/sentry/protocol/f$a;

    invoke-direct {v0}, Lio/sentry/protocol/f$a;-><init>()V

    const-class v1, Lio/sentry/protocol/f;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    new-instance v0, Lio/sentry/d3$a;

    invoke-direct {v0}, Lio/sentry/d3$a;-><init>()V

    const-class v1, Lio/sentry/d3;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    new-instance v0, Lio/sentry/clientreport/c$a;

    invoke-direct {v0}, Lio/sentry/clientreport/c$a;-><init>()V

    const-class v1, Lio/sentry/clientreport/c;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    new-instance v0, Lio/sentry/protocol/D$a;

    invoke-direct {v0}, Lio/sentry/protocol/D$a;-><init>()V

    const-class v1, Lio/sentry/protocol/D;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    new-instance v0, Lio/sentry/protocol/C$a;

    invoke-direct {v0}, Lio/sentry/protocol/C$a;-><init>()V

    const-class v1, Lio/sentry/protocol/C;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/io/Writer;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/io/Writer;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "The entity is required."

    .line 2
    .line 3
    invoke-static {p1, v0}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The Writer object is required."

    .line 7
    .line 8
    invoke-static {p2, v0}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 12
    .line 13
    invoke-virtual {v0}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Lio/sentry/ILogger;->d(Lio/sentry/h2;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 26
    .line 27
    invoke-virtual {v0}, Lio/sentry/q2;->isEnablePrettySerializationOutput()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0, p1, v0}, Lio/sentry/s0;->h(Ljava/lang/Object;Z)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v2, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 36
    .line 37
    invoke-virtual {v2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v3, "Serializing object: %s"

    .line 42
    .line 43
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v2, v1, v3, v0}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    new-instance v0, Lio/sentry/p0;

    .line 51
    .line 52
    iget-object v1, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 53
    .line 54
    invoke-virtual {v1}, Lio/sentry/q2;->getMaxDepth()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-direct {v0, p2, v1}, Lio/sentry/p0;-><init>(Ljava/io/Writer;I)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 62
    .line 63
    invoke-virtual {v1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v0, v1, p1}, Lio/sentry/p0;->y(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p0;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/io/Writer;->flush()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public b(Lio/sentry/B1;Ljava/io/OutputStream;)V
    .locals 6

    .line 1
    const-string v0, "\n"

    .line 2
    .line 3
    const-string v1, "The SentryEnvelope object is required."

    .line 4
    .line 5
    invoke-static {p1, v1}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const-string v1, "The Stream object is required."

    .line 9
    .line 10
    invoke-static {p2, v1}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    new-instance v1, Ljava/io/BufferedOutputStream;

    .line 14
    .line 15
    invoke-direct {v1, p2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Ljava/io/BufferedWriter;

    .line 19
    .line 20
    new-instance v3, Ljava/io/OutputStreamWriter;

    .line 21
    .line 22
    sget-object v4, Lio/sentry/s0;->c:Ljava/nio/charset/Charset;

    .line 23
    .line 24
    invoke-direct {v3, v1, v4}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v2, v3}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 28
    .line 29
    .line 30
    :try_start_0
    invoke-virtual {p1}, Lio/sentry/B1;->b()Lio/sentry/C1;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v3, Lio/sentry/p0;

    .line 35
    .line 36
    iget-object v4, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 37
    .line 38
    invoke-virtual {v4}, Lio/sentry/q2;->getMaxDepth()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    invoke-direct {v3, v2, v4}, Lio/sentry/p0;-><init>(Ljava/io/Writer;I)V

    .line 43
    .line 44
    .line 45
    iget-object v4, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 46
    .line 47
    invoke-virtual {v4}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v1, v3, v4}, Lio/sentry/C1;->serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Lio/sentry/B1;->c()Ljava/lang/Iterable;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_0

    .line 70
    .line 71
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Lio/sentry/Y1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    :try_start_1
    invoke-virtual {v1}, Lio/sentry/Y1;->E()[B

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v1}, Lio/sentry/Y1;->F()Lio/sentry/Z1;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance v4, Lio/sentry/p0;

    .line 86
    .line 87
    iget-object v5, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 88
    .line 89
    invoke-virtual {v5}, Lio/sentry/q2;->getMaxDepth()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    invoke-direct {v4, v2, v5}, Lio/sentry/p0;-><init>(Ljava/io/Writer;I)V

    .line 94
    .line 95
    .line 96
    iget-object v5, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 97
    .line 98
    invoke-virtual {v5}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-virtual {v1, v4, v5}, Lio/sentry/Z1;->serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/io/Writer;->flush()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2, v3}, Ljava/io/OutputStream;->write([B)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :catchall_0
    move-exception p1

    .line 119
    goto :goto_1

    .line 120
    :catch_0
    move-exception v1

    .line 121
    :try_start_2
    iget-object v3, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 122
    .line 123
    invoke-virtual {v3}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    sget-object v4, Lio/sentry/h2;->ERROR:Lio/sentry/h2;

    .line 128
    .line 129
    const-string v5, "Failed to create envelope item. Dropping it."

    .line 130
    .line 131
    invoke-interface {v3, v4, v5, v1}, Lio/sentry/ILogger;->b(Lio/sentry/h2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_0
    invoke-virtual {v2}, Ljava/io/Writer;->flush()V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :goto_1
    invoke-virtual {v2}, Ljava/io/Writer;->flush()V

    .line 140
    .line 141
    .line 142
    throw p1
.end method

.method public c(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lio/sentry/n0;

    .line 3
    .line 4
    invoke-direct {v1, p1}, Lio/sentry/n0;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    .line 6
    .line 7
    :try_start_1
    iget-object p1, p0, Lio/sentry/s0;->b:Ljava/util/Map;

    .line 8
    .line 9
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lio/sentry/h0;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 18
    .line 19
    invoke-virtual {v2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {p1, v1, v2}, Lio/sentry/h0;->a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    :try_start_2
    invoke-virtual {v1}, Lio/sentry/n0;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 32
    .line 33
    .line 34
    return-object p1

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    :try_start_3
    invoke-virtual {p0, p2}, Lio/sentry/s0;->g(Ljava/lang/Class;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Lio/sentry/n0;->w0()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 49
    :try_start_4
    invoke-virtual {v1}, Lio/sentry/n0;->close()V

    .line 50
    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_1
    invoke-virtual {v1}, Lio/sentry/n0;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :goto_0
    :try_start_5
    invoke-virtual {v1}, Lio/sentry/n0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catchall_1
    move-exception p2

    .line 62
    :try_start_6
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    :goto_1
    throw p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 66
    :goto_2
    iget-object p2, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 67
    .line 68
    invoke-virtual {p2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    sget-object v1, Lio/sentry/h2;->ERROR:Lio/sentry/h2;

    .line 73
    .line 74
    const-string v2, "Error when deserializing"

    .line 75
    .line 76
    invoke-interface {p2, v1, v2, p1}, Lio/sentry/ILogger;->b(Lio/sentry/h2;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method public d(Ljava/io/InputStream;)Lio/sentry/B1;
    .locals 3

    .line 1
    const-string v0, "The InputStream object is required."

    .line 2
    .line 3
    invoke-static {p1, v0}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 7
    .line 8
    invoke-virtual {v0}, Lio/sentry/q2;->getEnvelopeReader()Lio/sentry/M;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lio/sentry/M;->a(Ljava/io/InputStream;)Lio/sentry/B1;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-object p1

    .line 17
    :catch_0
    move-exception p1

    .line 18
    iget-object v0, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 19
    .line 20
    invoke-virtual {v0}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lio/sentry/h2;->ERROR:Lio/sentry/h2;

    .line 25
    .line 26
    const-string v2, "Error deserializing envelope."

    .line 27
    .line 28
    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->b(Lio/sentry/h2;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method

.method public e(Ljava/io/Reader;Ljava/lang/Class;Lio/sentry/h0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lio/sentry/h0<",
            "TR;>;)TT;"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lio/sentry/n0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lio/sentry/n0;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    :try_start_1
    const-class p1, Ljava/util/Collection;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    if-nez p3, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lio/sentry/n0;->w0()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 20
    :try_start_2
    invoke-virtual {v0}, Lio/sentry/n0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_2

    .line 26
    :catchall_1
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_3
    iget-object p1, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 29
    .line 30
    invoke-virtual {p1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1, p3}, Lio/sentry/n0;->C0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 38
    :try_start_4
    invoke-virtual {v0}, Lio/sentry/n0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 39
    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_1
    :try_start_5
    invoke-virtual {v0}, Lio/sentry/n0;->w0()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 46
    :try_start_6
    invoke-virtual {v0}, Lio/sentry/n0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :goto_0
    :try_start_7
    invoke-virtual {v0}, Lio/sentry/n0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catchall_2
    move-exception p2

    .line 55
    :try_start_8
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :goto_1
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 59
    :goto_2
    iget-object p2, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 60
    .line 61
    invoke-virtual {p2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    sget-object p3, Lio/sentry/h2;->ERROR:Lio/sentry/h2;

    .line 66
    .line 67
    const-string v0, "Error when deserializing"

    .line 68
    .line 69
    invoke-interface {p2, p3, v0, p1}, Lio/sentry/ILogger;->b(Lio/sentry/h2;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    const/4 p1, 0x0

    .line 73
    return-object p1
.end method

.method public f(Ljava/util/Map;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/sentry/s0;->h(Ljava/lang/Object;Z)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final g(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const-class v0, Ljava/util/Collection;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const-class v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-class v0, Ljava/util/Map;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 35
    :goto_1
    return p1
.end method

.method public final h(Ljava/lang/Object;Z)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lio/sentry/p0;

    .line 7
    .line 8
    iget-object v2, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 9
    .line 10
    invoke-virtual {v2}, Lio/sentry/q2;->getMaxDepth()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-direct {v1, v0, v2}, Lio/sentry/p0;-><init>(Ljava/io/Writer;I)V

    .line 15
    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    const-string p2, "\t"

    .line 20
    .line 21
    invoke-virtual {v1, p2}, Lio/sentry/p0;->v(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p2, p0, Lio/sentry/s0;->a:Lio/sentry/q2;

    .line 25
    .line 26
    invoke-virtual {p2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {v1, p2, p1}, Lio/sentry/p0;->y(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p0;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method
