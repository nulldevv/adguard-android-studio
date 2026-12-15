package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout$LayoutParams;

public class ConstraintProperties {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int END = 7;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int WRAP_CONTENT = -2;
    ConstraintLayout$LayoutParams mParams;
    View mView;

    public ConstraintProperties(View mView) {
        android.view.ViewGroup.LayoutParams layoutParams = mView.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout$LayoutParams) {
            this.mParams = (ConstraintLayout$LayoutParams)layoutParams;
            this.mView = mView;
        } else {
            throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
        }
    }

    private String sideToString(int number) {
        switch (number) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public ConstraintProperties addToHorizontalChain(int number, int number2) {
        byte octet;
        if (number == 0) {
            octet = 1;
        } else {
            octet = 2;
        }

        this.connect(1, number, octet, 0);
        if (number2 == 0) {
            octet = 2;
        } else {
            octet = 1;
        }

        this.connect(2, number2, octet, 0);
        if (number != 0) {
            new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number)).connect(2, this.mView.getId(), 1, 0);
        }

        if (number2 != 0) {
            new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number2)).connect(1, this.mView.getId(), 2, 0);
        }

        return this;
    }

    public ConstraintProperties addToHorizontalChainRTL(int number, int number2) {
        byte octet;
        if (number == 0) {
            octet = 6;
        } else {
            octet = 7;
        }

        this.connect(6, number, octet, 0);
        if (number2 == 0) {
            octet = 7;
        } else {
            octet = 6;
        }

        this.connect(7, number2, octet, 0);
        if (number != 0) {
            new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number)).connect(7, this.mView.getId(), 6, 0);
        }

        if (number2 != 0) {
            new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number2)).connect(6, this.mView.getId(), 7, 0);
        }

        return this;
    }

    public ConstraintProperties addToVerticalChain(int number, int number2) {
        byte octet;
        if (number == 0) {
            octet = 3;
        } else {
            octet = 4;
        }

        this.connect(3, number, octet, 0);
        if (number2 == 0) {
            octet = 4;
        } else {
            octet = 3;
        }

        this.connect(4, number2, octet, 0);
        if (number != 0) {
            new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number)).connect(4, this.mView.getId(), 3, 0);
        }

        if (number2 != 0) {
            new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number2)).connect(3, this.mView.getId(), 4, 0);
        }

        return this;
    }

    public ConstraintProperties alpha(float amount) {
        this.mView.setAlpha(amount);
        return this;
    }

    public void apply() {
    }

    public ConstraintProperties center(int number, int number2, int number3, int number4, int number5, int number6, float amount) {
        if (number3 >= 0) {
            if (number6 < 0) {
                throw new IllegalArgumentException("margin must be > 0");
            } else if (!(amount <= 0.0F) && !(amount > 1.0F)) {
                if (number2 == 1 || number2 == 2) {
                    this.connect(1, number, number2, number3);
                    this.connect(2, number4, number5, number6);
                    this.mParams.horizontalBias = amount;
                } else if (number2 != 6 && number2 != 7) {
                    this.connect(3, number, number2, number3);
                    this.connect(4, number4, number5, number6);
                    this.mParams.verticalBias = amount;
                } else {
                    this.connect(6, number, number2, number3);
                    this.connect(7, number4, number5, number6);
                    this.mParams.horizontalBias = amount;
                }

                return this;
            } else {
                throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
            }
        } else {
            throw new IllegalArgumentException("margin must be > 0");
        }
    }

    public ConstraintProperties centerHorizontally(int number) {
        if (number == 0) {
            this.center(0, 1, 0, 0, 2, 0, 0.5F);
        } else {
            this.center(number, 2, 0, number, 1, 0, 0.5F);
        }

        return this;
    }

    public ConstraintProperties centerHorizontally(int number, int number2, int number3, int number4, int number5, int number6, float amount) {
        this.connect(1, number, number2, number3);
        this.connect(2, number4, number5, number6);
        this.mParams.horizontalBias = amount;
        return this;
    }

    public ConstraintProperties centerHorizontallyRtl(int number) {
        if (number == 0) {
            this.center(0, 6, 0, 0, 7, 0, 0.5F);
        } else {
            this.center(number, 7, 0, number, 6, 0, 0.5F);
        }

        return this;
    }

    public ConstraintProperties centerHorizontallyRtl(int number, int number2, int number3, int number4, int number5, int number6, float amount) {
        this.connect(6, number, number2, number3);
        this.connect(7, number4, number5, number6);
        this.mParams.horizontalBias = amount;
        return this;
    }

    public ConstraintProperties centerVertically(int number) {
        if (number == 0) {
            this.center(0, 3, 0, 0, 4, 0, 0.5F);
        } else {
            this.center(number, 4, 0, number, 3, 0, 0.5F);
        }

        return this;
    }

    public ConstraintProperties centerVertically(int number, int number2, int number3, int number4, int number5, int number6, float amount) {
        this.connect(3, number, number2, number3);
        this.connect(4, number4, number5, number6);
        this.mParams.verticalBias = amount;
        return this;
    }

    public ConstraintProperties connect(int number, int number2, int number3, int number4) {
        switch (number) {
            case 1:
                if (number3 == 1) {
                    ConstraintLayout$LayoutParams mParams = this.mParams;
                    mParams.leftToLeft = number2;
                    mParams.leftToRight = -1;
                } else {
                    if (number3 != 2) {
                        StringBuilder builder = new StringBuilder();
                        builder.append("Left to ");
                        builder.append(this.sideToString(number3));
                        builder.append(" undefined");
                        throw new IllegalArgumentException(builder.toString());
                    }

                    ConstraintLayout$LayoutParams mParams2 = this.mParams;
                    mParams2.leftToRight = number2;
                    mParams2.leftToLeft = -1;
                }

                this.mParams.leftMargin = number4;
                break;
            case 2:
                if (number3 == 1) {
                    ConstraintLayout$LayoutParams mParams3 = this.mParams;
                    mParams3.rightToLeft = number2;
                    mParams3.rightToRight = -1;
                } else {
                    if (number3 != 2) {
                        StringBuilder builder2 = new StringBuilder();
                        builder2.append("right to ");
                        builder2.append(this.sideToString(number3));
                        builder2.append(" undefined");
                        throw new IllegalArgumentException(builder2.toString());
                    }

                    ConstraintLayout$LayoutParams mParams4 = this.mParams;
                    mParams4.rightToRight = number2;
                    mParams4.rightToLeft = -1;
                }

                this.mParams.rightMargin = number4;
                break;
            case 3:
                if (number3 == 3) {
                    ConstraintLayout$LayoutParams mParams5 = this.mParams;
                    mParams5.topToTop = number2;
                    mParams5.topToBottom = -1;
                    mParams5.baselineToBaseline = -1;
                    mParams5.baselineToTop = -1;
                    mParams5.baselineToBottom = -1;
                } else {
                    if (number3 != 4) {
                        StringBuilder builder3 = new StringBuilder();
                        builder3.append("right to ");
                        builder3.append(this.sideToString(number3));
                        builder3.append(" undefined");
                        throw new IllegalArgumentException(builder3.toString());
                    }

                    ConstraintLayout$LayoutParams mParams6 = this.mParams;
                    mParams6.topToBottom = number2;
                    mParams6.topToTop = -1;
                    mParams6.baselineToBaseline = -1;
                    mParams6.baselineToTop = -1;
                    mParams6.baselineToBottom = -1;
                }

                this.mParams.topMargin = number4;
                break;
            case 4:
                if (number3 == 4) {
                    ConstraintLayout$LayoutParams mParams7 = this.mParams;
                    mParams7.bottomToBottom = number2;
                    mParams7.bottomToTop = -1;
                    mParams7.baselineToBaseline = -1;
                    mParams7.baselineToTop = -1;
                    mParams7.baselineToBottom = -1;
                } else {
                    if (number3 != 3) {
                        StringBuilder builder4 = new StringBuilder();
                        builder4.append("right to ");
                        builder4.append(this.sideToString(number3));
                        builder4.append(" undefined");
                        throw new IllegalArgumentException(builder4.toString());
                    }

                    ConstraintLayout$LayoutParams mParams8 = this.mParams;
                    mParams8.bottomToTop = number2;
                    mParams8.bottomToBottom = -1;
                    mParams8.baselineToBaseline = -1;
                    mParams8.baselineToTop = -1;
                    mParams8.baselineToBottom = -1;
                }

                this.mParams.bottomMargin = number4;
                break;
            case 5:
                if (number3 == 5) {
                    ConstraintLayout$LayoutParams mParams9 = this.mParams;
                    mParams9.baselineToBaseline = number2;
                    mParams9.bottomToBottom = -1;
                    mParams9.bottomToTop = -1;
                    mParams9.topToTop = -1;
                    mParams9.topToBottom = -1;
                }

                if (number3 == 3) {
                    ConstraintLayout$LayoutParams mParams10 = this.mParams;
                    mParams10.baselineToTop = number2;
                    mParams10.bottomToBottom = -1;
                    mParams10.bottomToTop = -1;
                    mParams10.topToTop = -1;
                    mParams10.topToBottom = -1;
                } else {
                    if (number3 != 4) {
                        StringBuilder builder5 = new StringBuilder();
                        builder5.append("right to ");
                        builder5.append(this.sideToString(number3));
                        builder5.append(" undefined");
                        throw new IllegalArgumentException(builder5.toString());
                    }

                    ConstraintLayout$LayoutParams mParams11 = this.mParams;
                    mParams11.baselineToBottom = number2;
                    mParams11.bottomToBottom = -1;
                    mParams11.bottomToTop = -1;
                    mParams11.topToTop = -1;
                    mParams11.topToBottom = -1;
                }

                this.mParams.baselineMargin = number4;
                break;
            case 6:
                if (number3 == 6) {
                    ConstraintLayout$LayoutParams mParams12 = this.mParams;
                    mParams12.startToStart = number2;
                    mParams12.startToEnd = -1;
                } else {
                    if (number3 != 7) {
                        StringBuilder builder6 = new StringBuilder();
                        builder6.append("right to ");
                        builder6.append(this.sideToString(number3));
                        builder6.append(" undefined");
                        throw new IllegalArgumentException(builder6.toString());
                    }

                    ConstraintLayout$LayoutParams mParams13 = this.mParams;
                    mParams13.startToEnd = number2;
                    mParams13.startToStart = -1;
                }

                this.mParams.setMarginStart(number4);
                break;
            case 7:
                if (number3 == 7) {
                    ConstraintLayout$LayoutParams mParams14 = this.mParams;
                    mParams14.endToEnd = number2;
                    mParams14.endToStart = -1;
                } else {
                    if (number3 != 6) {
                        StringBuilder builder7 = new StringBuilder();
                        builder7.append("right to ");
                        builder7.append(this.sideToString(number3));
                        builder7.append(" undefined");
                        throw new IllegalArgumentException(builder7.toString());
                    }

                    ConstraintLayout$LayoutParams mParams15 = this.mParams;
                    mParams15.endToStart = number2;
                    mParams15.endToEnd = -1;
                }

                this.mParams.setMarginEnd(number4);
                break;
            default:
                StringBuilder builder8 = new StringBuilder();
                builder8.append(this.sideToString(number));
                builder8.append(" to ");
                builder8.append(this.sideToString(number3));
                builder8.append(" unknown");
                throw new IllegalArgumentException(builder8.toString());
        }

        return this;
    }

    public ConstraintProperties constrainDefaultHeight(int number) {
        this.mParams.matchConstraintDefaultHeight = number;
        return this;
    }

    public ConstraintProperties constrainDefaultWidth(int number) {
        this.mParams.matchConstraintDefaultWidth = number;
        return this;
    }

    public ConstraintProperties constrainHeight(int number) {
        this.mParams.height = number;
        return this;
    }

    public ConstraintProperties constrainMaxHeight(int number) {
        this.mParams.matchConstraintMaxHeight = number;
        return this;
    }

    public ConstraintProperties constrainMaxWidth(int number) {
        this.mParams.matchConstraintMaxWidth = number;
        return this;
    }

    public ConstraintProperties constrainMinHeight(int number) {
        this.mParams.matchConstraintMinHeight = number;
        return this;
    }

    public ConstraintProperties constrainMinWidth(int number) {
        this.mParams.matchConstraintMinWidth = number;
        return this;
    }

    public ConstraintProperties constrainWidth(int number) {
        this.mParams.width = number;
        return this;
    }

    public ConstraintProperties dimensionRatio(String text) {
        this.mParams.dimensionRatio = text;
        return this;
    }

    public ConstraintProperties elevation(float amount) {
        this.mView.setElevation(amount);
        return this;
    }

    public ConstraintProperties goneMargin(int number, int number2) {
        switch (number) {
            case 1:
                this.mParams.goneLeftMargin = number2;
                break;
            case 2:
                this.mParams.goneRightMargin = number2;
                break;
            case 3:
                this.mParams.goneTopMargin = number2;
                break;
            case 4:
                this.mParams.goneBottomMargin = number2;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.mParams.goneStartMargin = number2;
                break;
            case 7:
                this.mParams.goneEndMargin = number2;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }

        return this;
    }

    public ConstraintProperties horizontalBias(float amount) {
        this.mParams.horizontalBias = amount;
        return this;
    }

    public ConstraintProperties horizontalChainStyle(int number) {
        this.mParams.horizontalChainStyle = number;
        return this;
    }

    public ConstraintProperties horizontalWeight(float amount) {
        this.mParams.horizontalWeight = amount;
        return this;
    }

    public ConstraintProperties margin(int number, int number2) {
        switch (number) {
            case 1:
                this.mParams.leftMargin = number2;
                break;
            case 2:
                this.mParams.rightMargin = number2;
                break;
            case 3:
                this.mParams.topMargin = number2;
                break;
            case 4:
                this.mParams.bottomMargin = number2;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.mParams.setMarginStart(number2);
                break;
            case 7:
                this.mParams.setMarginEnd(number2);
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }

        return this;
    }

    public ConstraintProperties removeConstraints(int number) {
        switch (number) {
            case 1:
                ConstraintLayout$LayoutParams mParams = this.mParams;
                mParams.leftToRight = -1;
                mParams.leftToLeft = -1;
                mParams.leftMargin = -1;
                mParams.goneLeftMargin = Integer.MIN_VALUE;
                break;
            case 2:
                ConstraintLayout$LayoutParams mParams2 = this.mParams;
                mParams2.rightToRight = -1;
                mParams2.rightToLeft = -1;
                mParams2.rightMargin = -1;
                mParams2.goneRightMargin = Integer.MIN_VALUE;
                break;
            case 3:
                ConstraintLayout$LayoutParams mParams3 = this.mParams;
                mParams3.topToBottom = -1;
                mParams3.topToTop = -1;
                mParams3.topMargin = -1;
                mParams3.goneTopMargin = Integer.MIN_VALUE;
                break;
            case 4:
                ConstraintLayout$LayoutParams mParams4 = this.mParams;
                mParams4.bottomToTop = -1;
                mParams4.bottomToBottom = -1;
                mParams4.bottomMargin = -1;
                mParams4.goneBottomMargin = Integer.MIN_VALUE;
                break;
            case 5:
                this.mParams.baselineToBaseline = -1;
                break;
            case 6:
                ConstraintLayout$LayoutParams mParams5 = this.mParams;
                mParams5.startToEnd = -1;
                mParams5.startToStart = -1;
                mParams5.setMarginStart(-1);
                this.mParams.goneStartMargin = Integer.MIN_VALUE;
                break;
            case 7:
                ConstraintLayout$LayoutParams mParams6 = this.mParams;
                mParams6.endToStart = -1;
                mParams6.endToEnd = -1;
                mParams6.setMarginEnd(-1);
                this.mParams.goneEndMargin = Integer.MIN_VALUE;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }

        return this;
    }

    public ConstraintProperties removeFromHorizontalChain() {
        ConstraintLayout$LayoutParams mParams = this.mParams;
        int number = mParams.leftToRight;
        int number2 = mParams.rightToLeft;
        if (number == -1 && number2 == -1) {
            number2 = mParams.startToEnd;
            int number3 = mParams.endToStart;
            if (number2 != -1 || number3 != -1) {
                ConstraintProperties constraintProperties = new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number2));
                ConstraintProperties constraintProperties2 = new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number3));
                ConstraintLayout$LayoutParams mParams2 = this.mParams;
                if (number2 != -1 && number3 != -1) {
                    constraintProperties.connect(7, number3, 6, 0);
                    constraintProperties2.connect(6, number, 7, 0);
                } else if (number != -1 || number3 != -1) {
                    number = mParams2.rightToRight;
                    if (number != -1) {
                        constraintProperties.connect(7, number, 7, 0);
                    } else {
                        number = mParams2.leftToLeft;
                        if (number != -1) {
                            constraintProperties2.connect(6, number, 6, 0);
                        }
                    }
                }
            }

            this.removeConstraints(6);
            this.removeConstraints(7);
        } else {
            ConstraintProperties constraintProperties3 = new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number));
            ConstraintProperties constraintProperties4 = new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number2));
            mParams = this.mParams;
            if (number != -1 && number2 != -1) {
                constraintProperties3.connect(2, number2, 1, 0);
                constraintProperties4.connect(1, number, 2, 0);
            } else if (number != -1 || number2 != -1) {
                number = mParams.rightToRight;
                if (number != -1) {
                    constraintProperties3.connect(2, number, 2, 0);
                } else {
                    number = mParams.leftToLeft;
                    if (number != -1) {
                        constraintProperties4.connect(1, number, 1, 0);
                    }
                }
            }

            this.removeConstraints(1);
            this.removeConstraints(2);
        }

        return this;
    }

    public ConstraintProperties removeFromVerticalChain() {
        ConstraintLayout$LayoutParams mParams = this.mParams;
        int number = mParams.topToBottom;
        int number2 = mParams.bottomToTop;
        if (number != -1 || number2 != -1) {
            ConstraintProperties constraintProperties = new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number));
            ConstraintProperties constraintProperties2 = new ConstraintProperties(((ViewGroup)this.mView.getParent()).findViewById(number2));
            ConstraintLayout$LayoutParams mParams2 = this.mParams;
            if (number != -1 && number2 != -1) {
                constraintProperties.connect(4, number2, 3, 0);
                constraintProperties2.connect(3, number, 4, 0);
            } else if (number != -1 || number2 != -1) {
                number2 = mParams2.bottomToBottom;
                if (number2 != -1) {
                    constraintProperties.connect(4, number2, 4, 0);
                } else {
                    number2 = mParams2.topToTop;
                    if (number2 != -1) {
                        constraintProperties2.connect(3, number2, 3, 0);
                    }
                }
            }
        }

        this.removeConstraints(3);
        this.removeConstraints(4);
        return this;
    }

    public ConstraintProperties rotation(float amount) {
        this.mView.setRotation(amount);
        return this;
    }

    public ConstraintProperties rotationX(float amount) {
        this.mView.setRotationX(amount);
        return this;
    }

    public ConstraintProperties rotationY(float amount) {
        this.mView.setRotationY(amount);
        return this;
    }

    public ConstraintProperties scaleX(float amount) {
        this.mView.setScaleY(amount);
        return this;
    }

    public ConstraintProperties scaleY(float amount) {
        return this;
    }

    public ConstraintProperties transformPivot(float amount, float amount2) {
        this.mView.setPivotX(amount);
        this.mView.setPivotY(amount2);
        return this;
    }

    public ConstraintProperties transformPivotX(float amount) {
        this.mView.setPivotX(amount);
        return this;
    }

    public ConstraintProperties transformPivotY(float amount) {
        this.mView.setPivotY(amount);
        return this;
    }

    public ConstraintProperties translation(float amount, float amount2) {
        this.mView.setTranslationX(amount);
        this.mView.setTranslationY(amount2);
        return this;
    }

    public ConstraintProperties translationX(float amount) {
        this.mView.setTranslationX(amount);
        return this;
    }

    public ConstraintProperties translationY(float amount) {
        this.mView.setTranslationY(amount);
        return this;
    }

    public ConstraintProperties translationZ(float amount) {
        this.mView.setTranslationZ(amount);
        return this;
    }

    public ConstraintProperties verticalBias(float amount) {
        this.mParams.verticalBias = amount;
        return this;
    }

    public ConstraintProperties verticalChainStyle(int number) {
        this.mParams.verticalChainStyle = number;
        return this;
    }

    public ConstraintProperties verticalWeight(float amount) {
        this.mParams.verticalWeight = amount;
        return this;
    }

    public ConstraintProperties visibility(int number) {
        this.mView.setVisibility(number);
        return this;
    }
}
