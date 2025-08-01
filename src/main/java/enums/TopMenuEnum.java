package enums;

public enum TopMenuEnum {
    קצבאות("קצבאות והטבות"),
    ביטוח("דמי ביטוח לאומי"),
    מידע("מידע אישי"),
    צור_קשר("צור קשר");

    private final String label;

    TopMenuEnum(String label) {
        this.label = label;
    }

    public String getlabel() {
        return label;
    }
}
