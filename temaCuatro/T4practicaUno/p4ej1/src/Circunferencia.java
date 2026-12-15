public class Circunferencia {
    private double radio;

    public Circunferencia(double radio) {
        setRadio(radio);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        if (radio >= 0) {
            this.radio = radio;
        } else {
            System.out.println("Error, el radio no puede ser menor que 0.");
        }
    }

    public double getLongitud() {
        return 2 * Math.PI * radio;
    }

    public double getArea() {
        return Math.PI * Math.pow(radio, 2);
    }

    public double getVolumen() {
        return ((double) 4 / 3) * Math.PI * Math.pow(radio, 3);
    }
}