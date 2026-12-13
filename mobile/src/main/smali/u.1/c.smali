.class public final synthetic Lu/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lio/sentry/f1;


# instance fields
.field public final synthetic a:Ljava/util/Map;

.field public final synthetic b:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Map;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu/c;->a:Ljava/util/Map;

    .line 5
    .line 6
    iput-object p2, p0, Lu/c;->b:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/V;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lu/c;->a:Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p0, Lu/c;->b:Ljava/util/Map;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lu/f;->c(Ljava/util/Map;Ljava/util/Map;Lio/sentry/V;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
