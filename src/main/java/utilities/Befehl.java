package utilities;

import java.util.Objects;

public class Befehl {
    private String befehlsHeader;
    private String befehlsText;

    public Befehl(String befehlsHeader, String befehlsText) {
        this.befehlsHeader = befehlsHeader;
        this.befehlsText = befehlsText;
    }

    public String getBefehlsHeader() {
        return befehlsHeader;
    }

    public String getBefehlsText() {
        return befehlsText;
    }

    @Override
    public String toString() {
        return "Befehl{" +
                "befehlsHeader='" + befehlsHeader + '\'' +
                ", befehlsText='" + befehlsText + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Befehl befehl = (Befehl) o;
        return Objects.equals(befehlsHeader, befehl.befehlsHeader) && Objects.equals(befehlsText, befehl.befehlsText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(befehlsHeader, befehlsText);
    }
}
