public class Temp {
    public double temperatura;
    public String unidade1;
    public String unidade2;
    public double temperaturafinal;

    public Temp(String unidade1, double temperatura, String unidade2) {
        this.unidade1 = validarUnidade(unidade1);
        this.temperatura = temperatura;
        this.unidade2 = validarUnidade(unidade2);
        this.temperaturafinal = DefinirTemp(this.unidade1, this.temperatura, this.unidade2);
    }

    public static String validarUnidade(String unidade) {
        if (unidade.equals("1")) return "Celsius";
        else if (unidade.equals("2")) return "Fahrenheit";
        else if (unidade.equals("3")) return "Kelvin";
        else return "Invalido";
    }

    public static double DefinirTemp(String unidade1, double temperatura, String unidade2) {
        if (unidade1.equals("Celsius") && unidade2.equals("Fahrenheit")) {
            return temperatura * 1.8 + 32;
        } else if (unidade1.equals("Celsius") && unidade2.equals("Kelvin")) {
            return temperatura + 273.15;
        } else if (unidade1.equals("Fahrenheit") && unidade2.equals("Celsius")) {
            return (temperatura - 32) * 5.0 / 9;
        } else if (unidade1.equals("Fahrenheit") && unidade2.equals("Kelvin")) {
            return (temperatura - 32) * 5.0 / 9 + 273.15;
        } else if (unidade1.equals("Kelvin") && unidade2.equals("Celsius")) {
            return temperatura - 273.15;
        } else if (unidade1.equals("Kelvin") && unidade2.equals("Fahrenheit")) {
            return (temperatura - 273.15) * 9.0 / 5 + 32;
        } else {
            return Double.NaN; 
        }
    }
}
