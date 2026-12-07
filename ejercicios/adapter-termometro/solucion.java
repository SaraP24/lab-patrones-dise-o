public class TermometroCelsius {
    private double temperatura;

    public TermometroCelsius(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getTemperaturaCelsius() {
        return temperatura;
    }
}

interface TermometroFahrenheit {
    double getTemperaturaFahrenheit();
}

public class AdaptadorTermometro implements TermometroFahrenheit {
    private TermometroCelsius termometroCelsius;

    public AdaptadorTermometro(TermometroCelsius termometroCelsius) {
        this.termometroCelsius = termometroCelsius;
    }

    @Override
    public double getTemperaturaFahrenheit() {
        return (termometroCelsius.getTemperaturaCelsius() * 9.0 / 5.0) + 32;
    }
}
