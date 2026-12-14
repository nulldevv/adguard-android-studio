package com.google.android.material.timepicker;

/** TimePickerTextInputKeyController.java */
class TimePickerTextInputKeyController implements android.widget.TextView.OnEditorActionListener, android.view.View.OnKeyListener {
    private final com.google.android.material.timepicker.ChipTextInputComboView hourLayoutComboView;
    private boolean keyListenerRunning;
    private final com.google.android.material.timepicker.ChipTextInputComboView minuteLayoutComboView;
    private final com.google.android.material.timepicker.TimeModel time;

    public TimePickerTextInputKeyController(com.google.android.material.timepicker.ChipTextInputComboView chipTextInputComboView, com.google.android.material.timepicker.ChipTextInputComboView chipTextInputComboView2, com.google.android.material.timepicker.TimeModel timeModel) {
        this.keyListenerRunning = false;
        this.hourLayoutComboView = chipTextInputComboView;
        this.minuteLayoutComboView = chipTextInputComboView2;
        this.time = timeModel;
    }

    private void clearPrefilledText(android.widget.EditText editText) {
        int value = ((android.widget.TextView) editText).getSelectionStart();
        if (value != 0) {
            return;
        }
        int value2 = ((android.widget.TextView) editText).length();
        if (value2 != 2) {
            return;
        }
        android.text.Editable editable = editText.getText();
        editable.clear();
    }

    private void moveSelection(int value) {
        com.google.android.material.timepicker.ChipTextInputComboView chipTextInputComboView = this.minuteLayoutComboView;
        if (value != 12) {
            chipTextInputComboView.setChecked(false);
            com.google.android.material.timepicker.ChipTextInputComboView chipTextInputComboView2 = this.hourLayoutComboView;
            if (value != 10) {
                chipTextInputComboView2.setChecked(false);
                com.google.android.material.timepicker.TimeModel timeModel = this.time;
                timeModel.selection = value;
                return;
            }
            chipTextInputComboView2.setChecked(true);
            com.google.android.material.timepicker.TimeModel timeModel2 = this.time;
            timeModel2.selection = value;
            return;
        }
        chipTextInputComboView.setChecked(true);
        com.google.android.material.timepicker.ChipTextInputComboView chipTextInputComboView3 = this.hourLayoutComboView;
        if (value != 10) {
            chipTextInputComboView3.setChecked(false);
            com.google.android.material.timepicker.TimeModel timeModel3 = this.time;
            timeModel3.selection = value;
            return;
        }
        chipTextInputComboView3.setChecked(true);
        com.google.android.material.timepicker.TimeModel timeModel4 = this.time;
        timeModel4.selection = value;
    }

    private boolean onHourKeyPress(int value, android.view.KeyEvent keyEvent, android.widget.EditText editText) {
        android.text.Editable editable = editText.getText();
        if (editable != null) {
            if (value < 7) {
                this.clearPrefilledText(editText);
                return false;
            }
            if (value > 16) {
                this.clearPrefilledText(editText);
                return false;
            }
            int value2 = keyEvent.getAction();
            if (value2 != 1) {
                this.clearPrefilledText(editText);
                return false;
            }
            int value3 = ((android.widget.TextView) editText).getSelectionStart();
            if (value3 != 2) {
                this.clearPrefilledText(editText);
                return false;
            }
            int value4 = ((CharSequence) editable).length();
            if (value4 != 2) {
                this.clearPrefilledText(editText);
                return false;
            }
            this.moveSelection(12);
            return true;
        }
        return false;
    }

    private boolean onMinuteKeyPress(int value, android.view.KeyEvent keyEvent, android.widget.EditText editText) {
        if (value != 67) {
            this.clearPrefilledText(editText);
            return false;
        }
        int value2 = keyEvent.getAction();
        if (value2 != 0) {
            this.clearPrefilledText(editText);
            return false;
        }
        android.text.Editable editable = editText.getText();
        boolean flag = android.text.TextUtils.isEmpty((CharSequence) editable);
        if (!flag) {
            this.clearPrefilledText(editText);
            return false;
        }
        this.moveSelection(10);
        return true;
    }

    public void bind() {
        com.google.android.material.timepicker.ChipTextInputComboView chipTextInputComboView = this.hourLayoutComboView;
        com.google.android.material.textfield.TextInputLayout textInputLayout = chipTextInputComboView.getTextInput();
        com.google.android.material.timepicker.ChipTextInputComboView chipTextInputComboView2 = this.minuteLayoutComboView;
        com.google.android.material.textfield.TextInputLayout textInputLayout2 = chipTextInputComboView2.getTextInput();
        android.widget.EditText editText = textInputLayout.getEditText();
        android.widget.EditText editText2 = textInputLayout2.getEditText();
        ((android.widget.TextView) editText).setImeOptions(0x10000005);
        ((android.widget.TextView) editText2).setImeOptions(0x10000006);
        ((android.widget.TextView) editText).setOnEditorActionListener((android.widget.TextView.OnEditorActionListener) this);
        ((android.view.View) editText).setOnKeyListener((android.view.View.OnKeyListener) this);
        ((android.view.View) editText2).setOnKeyListener((android.view.View.OnKeyListener) this);
    }

    public boolean onEditorAction(android.widget.TextView textView, int value, android.view.KeyEvent keyEvent) {
        if (value != 5) {
            if (0 == 0) {
                return false;
            }
            this.moveSelection(12);
            return false;
        }
        if (1 == 0) {
            return true;
        }
        this.moveSelection(12);
        return true;
    }

    public boolean onKey(android.view.View view, int value, android.view.KeyEvent keyEvent) {
        boolean flag = this.keyListenerRunning;
        if (!flag) {
            this.keyListenerRunning = true;
            android.widget.EditText editText = (android.widget.EditText) view;
            com.google.android.material.timepicker.TimeModel timeModel = this.time;
            int value2 = timeModel.selection;
            if (value2 != 12) {
                boolean flag2 = this.onHourKeyPress(value, keyEvent, editText);
                this.keyListenerRunning = false;
                return flag2;
            }
            boolean flag3 = this.onMinuteKeyPress(value, keyEvent, editText);
            this.keyListenerRunning = false;
            return flag3;
        }
        return false;
    }
}
