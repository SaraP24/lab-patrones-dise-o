// Clase existente (adaptee): mide la temperatura en grados Celsius.
public class TermometroCelsius {
    private double temperatura; // Temperatura medida en Celsius.

    // Constructor para inicializar la temperatura en Celsius.
    public TermometroCelsius(double temperatura) {
        // TODO 1: guardá la temperatura recibida.
    }

    // Método que retorna la temperatura en grados Celsius.
    public double getTemperaturaCelsius() {
        // TODO 2: devolvé la temperatura guardada.
        return 0;
    }
}

// Interfaz que espera el cliente (target).
interface TermometroFahrenheit {
    // Método para obtener la temperatura en grados Fahrenheit.
    double getTemperaturaFahrenheit();
}

// Adaptador: hace que un TermometroCelsius pueda usarse como TermometroFahrenheit.
public class AdaptadorTermometro implements TermometroFahrenheit {

    // TODO 3: declará un atributo de tipo TermometroCelsius.

    // TODO 4: escribí un constructor que reciba un TermometroCelsius y lo guarde.

    // Método que convierte la temperatura de Celsius a Fahrenheit.
    @Override
    public double getTemperaturaFahrenheit() {
        // TODO 5: obtené los grados Celsius del termómetro adaptado y convertílos.
        //         Fórmula: (celsius * 9 / 5) + 32   (¡ojo con la división entera!)
        return 0;
    }
}
