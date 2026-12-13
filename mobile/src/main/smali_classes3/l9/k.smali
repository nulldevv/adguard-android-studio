.class public Ll9/k;
.super Ll9/h;
.source "FormElement.java"


# instance fields
.field public final q:Lm9/c;


# direct methods
.method public constructor <init>(Lorg/jsoup/parser/h;Ljava/lang/String;Ll9/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Ll9/h;-><init>(Lorg/jsoup/parser/h;Ljava/lang/String;Ll9/b;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lm9/c;

    .line 5
    .line 6
    invoke-direct {p1}, Lm9/c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ll9/k;->q:Lm9/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public G(Ll9/m;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Ll9/m;->G(Ll9/m;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ll9/k;->q:Lm9/c;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public L0(Ll9/h;)Ll9/k;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/k;->q:Lm9/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public M0()Ll9/k;
    .locals 1

    .line 1
    invoke-super {p0}, Ll9/h;->d0()Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ll9/k;

    .line 6
    .line 7
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/k;->M0()Ll9/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic d0()Ll9/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/k;->M0()Ll9/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic k()Ll9/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/k;->M0()Ll9/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
