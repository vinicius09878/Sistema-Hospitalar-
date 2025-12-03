package com.raven.form;

public interface TableActionEvent {
    void onEdit(int row);
    void onView(int row);
    void onDelete(int row);
}
