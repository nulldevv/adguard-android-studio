.class public abstract Lk8/a$a;
.super Ljava/lang/Object;
.source "AbstractMessageLite.java"

# interfaces
.implements Lk8/q$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk8/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk8/a$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<BuilderType:",
        "Lk8/a$a;",
        ">",
        "Ljava/lang/Object;",
        "Lk8/q$a;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static i(Lk8/q;)Lk8/w;
    .locals 1

    .line 1
    new-instance v0, Lk8/w;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lk8/w;-><init>(Lk8/q;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public bridge synthetic X(Lk8/e;Lk8/g;)Lk8/q$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lk8/a$a;->h(Lk8/e;Lk8/g;)Lk8/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk8/a$a;->g()Lk8/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract g()Lk8/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TBuilderType;"
        }
    .end annotation
.end method

.method public abstract h(Lk8/e;Lk8/g;)Lk8/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/e;",
            "Lk8/g;",
            ")TBuilderType;"
        }
    .end annotation
.end method
