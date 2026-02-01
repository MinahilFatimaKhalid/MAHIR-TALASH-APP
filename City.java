package backend;

public enum City {
    LAHORE(new String[]{"DHA", "Gulberg", "Johar", "Cantt"}),
    KARACHI(new String[]{"Clifton", "Gulshan", "Korangi", "Nazimabad"}),
    FAISALABAD(new String[]{"Gulshan-e-Iqbal", "Madina Town", "Chak Jhumra", "Samanabad"});

    private String[] towns;

    City(String[] towns) {
        this.towns = towns;
    }
    public String[] getTowns() {
        return towns;
    }
}
