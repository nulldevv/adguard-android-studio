.class public Lm9/a$a;
.super Ljava/lang/Object;
.source "Collector.java"

# interfaces
.implements Lm9/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Ll9/h;

.field public final b:Lm9/c;

.field public final c:Lm9/d;


# direct methods
.method public constructor <init>(Ll9/h;Lm9/c;Lm9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm9/a$a;->a:Ll9/h;

    .line 5
    .line 6
    iput-object p2, p0, Lm9/a$a;->b:Lm9/c;

    .line 7
    .line 8
    iput-object p3, p0, Lm9/a$a;->c:Lm9/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ll9/m;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public b(Ll9/m;I)V
    .locals 1

    .line 1
    instance-of p2, p1, Ll9/h;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    check-cast p1, Ll9/h;

    .line 6
    .line 7
    iget-object p2, p0, Lm9/a$a;->c:Lm9/d;

    .line 8
    .line 9
    iget-object v0, p0, Lm9/a$a;->a:Ll9/h;

    .line 10
    .line 11
    invoke-virtual {p2, v0, p1}, Lm9/d;->a(Ll9/h;Ll9/h;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, Lm9/a$a;->b:Lm9/c;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
