public class Strategy {

}

public interface Calculo {
  double executar(double a, double b);
}

public class Soma implements Calculo {
  public double executar(double a, double b) {
    return a + b;
  }
}

public class Subtracao implements Calculo {
  public double executar(double a, double b) {
    return a - b;
  }
}

public class Calculadora {
  private Calculo estrategia;

  public void setEstrategia(Calculo estrategia) {
    this.estrategia = estrategia;
  }

  public double calcular(double a, double b) {
    return estrategia.executar(a, b);
  }
}
