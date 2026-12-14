package com.google.android.material.theme;

/** MaterialComponentsViewInflater.java */
public class MaterialComponentsViewInflater extends androidx.appcompat.app.AppCompatViewInflater {
    public MaterialComponentsViewInflater() {
        super();
    }

    public androidx.appcompat.widget.AppCompatAutoCompleteTextView createAutoCompleteTextView(android.content.Context context, android.util.AttributeSet attributeSet) {
        com.google.android.material.textfield.MaterialAutoCompleteTextView materialAutoCompleteTextView = new com.google.android.material.textfield.MaterialAutoCompleteTextView(context, attributeSet);
        return materialAutoCompleteTextView;
    }

    public androidx.appcompat.widget.AppCompatButton createButton(android.content.Context context, android.util.AttributeSet attributeSet) {
        com.google.android.material.button.MaterialButton materialButton = new com.google.android.material.button.MaterialButton(context, attributeSet);
        return materialButton;
    }

    public androidx.appcompat.widget.AppCompatCheckBox createCheckBox(android.content.Context context, android.util.AttributeSet attributeSet) {
        com.google.android.material.checkbox.MaterialCheckBox materialCheckBox = new com.google.android.material.checkbox.MaterialCheckBox(context, attributeSet);
        return materialCheckBox;
    }

    public androidx.appcompat.widget.AppCompatRadioButton createRadioButton(android.content.Context context, android.util.AttributeSet attributeSet) {
        com.google.android.material.radiobutton.MaterialRadioButton materialRadioButton = new com.google.android.material.radiobutton.MaterialRadioButton(context, attributeSet);
        return materialRadioButton;
    }

    public androidx.appcompat.widget.AppCompatTextView createTextView(android.content.Context context, android.util.AttributeSet attributeSet) {
        com.google.android.material.textview.MaterialTextView materialTextView = new com.google.android.material.textview.MaterialTextView(context, attributeSet);
        return materialTextView;
    }
}
