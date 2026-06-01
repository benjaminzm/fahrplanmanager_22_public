package utilities;

import miscellaneous.Time;

import java.util.Objects;

public class Station {
    private String name;
    private Time fahrzeit;
    private Time aufenthaltszeit;
    private boolean istStartpunkt;
    private boolean istEndpunkt;

    public Station(String name, Time fahrzeit, Time aufenthaltszeit, String istStartEndpunkt) {
        this.name = name;
        this.fahrzeit = fahrzeit;
        this.aufenthaltszeit = aufenthaltszeit;
        switch (istStartEndpunkt) {
            case "a":
                this.istStartpunkt = true;
                this.istEndpunkt = false;
                break;
            case "b":
                this.istStartpunkt = true;
                this.istEndpunkt = true;
                break;
            case "e":
                this.istStartpunkt = false;
                this.istEndpunkt = true;
                break;
            default:
                this.istStartpunkt = false;
                this.istEndpunkt = false;
                break;
        }
    }

    public String getName() {
        return name;
    }

    public Time getFahrzeit() {
        return fahrzeit;
    }

    public Time getAufenthaltszeit() {
        return aufenthaltszeit;
    }

    public void extendAufenthalt(Time extension) {
        this.aufenthaltszeit.add(extension);
    }

    public boolean isIstStartpunkt() {
        return istStartpunkt;
    }

    public boolean isIstEndpunkt() {
        return istEndpunkt;
    }

    @Override
    public String toString() {
        return "Station: " + this.name +
                " | Fahrzeit: " + this.fahrzeit +
                " | Aufenthalt: " + this.aufenthaltszeit +
                " | Startpunkt: " + this.istStartpunkt +
                " | Endpunkt: " + this.istEndpunkt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Station station = (Station) o;
        return fahrzeit == station.fahrzeit && aufenthaltszeit == station.aufenthaltszeit && istStartpunkt == station.istStartpunkt && istEndpunkt == station.istEndpunkt && Objects.equals(name, station.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, fahrzeit, aufenthaltszeit, istStartpunkt, istEndpunkt);
    }
}
