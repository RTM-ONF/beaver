/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ResSimpTableModelEL
extends AbstractTableModel {
    protected String[] columnNames = new String[]{"Nom", "Type de Situation", "ELU Mob. sol", "ELS Mob. sol", "ELU Glissement", "ELS Decomp. Sol", "ELU Renversement"};
    protected int columnCount = 7;
    protected Class[] columnClasses = new Class[0];
    protected List rowValues = new ArrayList();
    protected boolean editable = false;

    public int getColumnCount() {
        return this.columnCount;
    }

    public int getRowCount() {
        return this.rowValues.size();
    }

    public Object getValueAt(int row, int col) {
        return ((Object[])this.rowValues.get(row))[col];
    }

    public String getColumnName(int col) {
        return this.columnNames[col];
    }

    public Class getColumnClass(int col) {
        return this.getValueAt(0, col).getClass();
    }

    public void setValueAt(Object value, int row, int column) {
        String columnName = this.columnNames[column];
        int col = 0;
        while (col < this.columnCount) {
            String colName = this.columnNames[col];
            if (colName.equals("")) {
                // empty if block
            }
            ++col;
        }
        Object[] dataRow = (Object[])this.rowValues.get(row);
        dataRow[column] = value;
    }

    public void setEditable(boolean edit) {
        this.editable = edit;
    }

    public boolean isEditable() {
        return this.editable;
    }

    public void setLignes(ArrayList Lignes) {
        this.rowValues = Lignes;
    }

    public void setColumnNames(String[] columnNames) {
        this.columnNames = columnNames;
    }

    public String[] getColumnNames() {
        return this.columnNames;
    }

    public void setColumnCount(int columnCount) {
        this.columnCount = columnCount;
    }
}

